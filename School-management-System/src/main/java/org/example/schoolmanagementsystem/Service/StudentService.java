package org.example.schoolmanagementsystem.Service;

import lombok.Data;
import lombok.RequiredArgsConstructor;
import org.example.schoolmanagementsystem.Api.ApiException;
import org.example.schoolmanagementsystem.Model.Course;
import org.example.schoolmanagementsystem.Model.Student;
import org.example.schoolmanagementsystem.Repository.CourseRepository;
import org.example.schoolmanagementsystem.Repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor

public class StudentService {

    private  final StudentRepository studentRepository;
    private final CourseRepository courseRepository;




    public List<Student> getAll(){
      return   studentRepository.findAll();
    }



    public  void addStudent(Student student){
        studentRepository.save(student);
    }

    public void  updateStudent(Integer student_id, Student student){
        Student oldStudent = studentRepository.findStudentById(student_id);
        if(oldStudent ==null){
            throw  new ApiException("student not found");
        }

        oldStudent.setAge(student.getAge());
        oldStudent.setName(student.getName());
        studentRepository.save(oldStudent);

    }


    public void  deleteStudent(Integer student_id){
        Student student = studentRepository.findStudentById(student_id);

        if(student==null){
            throw  new ApiException("student Not found");
        }

        studentRepository.delete(student);

    }



    public void  ChangeStudentMajor (Integer student_id , String newMajor){
        Student student = studentRepository.findStudentById(student_id);
        if(student==null){
            throw  new ApiException("Student not found");
        }


        student.setMajor(newMajor);
        student.getCourses().clear();
        studentRepository.save(student);

    }




}
