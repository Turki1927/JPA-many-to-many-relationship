package org.example.schoolmanagementsystem.Controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.schoolmanagementsystem.Api.ApiResponse;
import org.example.schoolmanagementsystem.Model.Student;
import org.example.schoolmanagementsystem.Service.StudentService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/student")
@RequiredArgsConstructor
public class StudentController {

    private  final StudentService studentService;

    @GetMapping("/get")
    public ResponseEntity getAll(){
        return ResponseEntity.status(200).body(studentService.getAll());
    }

    @PostMapping("/add")
    public ResponseEntity addStudent(@RequestBody @Valid Student student){
        studentService.addStudent(student);
        return ResponseEntity.status(200).body(new ApiResponse("Student Add successfully"));
    }

    @PostMapping("/update/{student_id}")
    public  ResponseEntity updateStudent (@PathVariable Integer student_id, Student student){
        studentService.updateStudent(student_id,student);

        return ResponseEntity.status(200).body(new ApiResponse("Student updated successfully "));
    }



    @DeleteMapping("/delete/{student_id}")
    public  ResponseEntity deleteStudent(@PathVariable Integer student_id ){
        studentService.deleteStudent(student_id);
        return ResponseEntity.status(200).body(new ApiResponse("Student deleted successfully"));
    }



    @PutMapping("/change-major/{student_id}/{newMajor}")
    public ResponseEntity ChangeStudentMajor(@PathVariable  Integer student_id ,@PathVariable String newMajor ){
        studentService.ChangeStudentMajor(student_id,newMajor);
        return ResponseEntity.status(200).body(new ApiResponse("student has been change his major successfully"));
    }


}
