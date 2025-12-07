package org.example.schoolmanagementsystem.Service;

import lombok.RequiredArgsConstructor;
import org.example.schoolmanagementsystem.Api.ApiException;
import org.example.schoolmanagementsystem.DTO.TeacherDTO;
import org.example.schoolmanagementsystem.Model.Course;
import org.example.schoolmanagementsystem.Model.Student;
import org.example.schoolmanagementsystem.Model.Teacher;
import org.example.schoolmanagementsystem.Repository.CourseRepository;
import org.example.schoolmanagementsystem.Repository.StudentRepository;
import org.example.schoolmanagementsystem.Repository.TeacherRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Set;

@Service
@RequiredArgsConstructor
public class CourseService {

    private final CourseRepository courseRepository;
    private final TeacherRepository teacherRepository;
    private final StudentRepository studentRepository;


    public List<Course> getAllCourse(){
        return courseRepository.findAll();
    }


    public  void addCourse(Course course){
        courseRepository.save(course);

    }




    public void assignedTeacherToCourse(Integer teacher_id,Integer course_id){
        Teacher teacher =teacherRepository.findTeacherById(teacher_id);
        Course course = courseRepository.findCourseById(course_id);
        if(teacher==null || course==null ){
            throw new ApiException("teacher or course not found");
        }

        course.setTeacher(teacher);
        courseRepository.save(course);
    }

    public void  updateCourse(Integer course_id, Course course){
        Course course1 = courseRepository.findCourseById(course_id);
        if(course1==null){
            throw  new ApiException("Course not found");
        }
        course1.setName(course.getName());

    }

    public  void  deleteCourse(Integer course_id){
        Course course =courseRepository.findCourseById(course_id);
        if(course==null){
            throw new ApiException("course  not found");
        }

        courseRepository.delete(course);
    }


    public  void  studentAssignedCourse(Integer student_id ,Integer course_id){
        Course course = courseRepository.findCourseById(course_id);
        Student student = studentRepository.findStudentById(student_id);
        if(student==null || course ==null){
            throw new ApiException("Student or course not found");
        }

        course.getStudents().add(student);
        student.getCourses().add(course);
        courseRepository.save(course);
        studentRepository.save(student);
    }




public TeacherDTO getTeacherCourse(Integer course_id){
        Course course = courseRepository.findCourseById(course_id);
        if(course==null){
            throw  new ApiException("not found");
        }
        return  new TeacherDTO(course.getTeacher().getName());
}





    public Set<Student> getStudentCourse(Integer course_id){
        Course course = courseRepository.findCourseById(course_id);

        if(course ==null){
            throw new ApiException("Course Not found");
        }

        return course.getStudents();

    }







}
