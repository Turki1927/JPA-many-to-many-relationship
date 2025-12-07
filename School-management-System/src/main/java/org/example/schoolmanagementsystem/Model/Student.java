package org.example.schoolmanagementsystem.Model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.Set;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Student {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
     private Integer id;


    @NotEmpty(message = "name cannot be empty")
    @Column(columnDefinition = "VARCHAR(20) NOT NULL")
    private String name;

    @NotNull(message = "age cannot be empty")
    @Positive
    @Column(columnDefinition = "INT NOT NULL")
    private  Integer age;

    @NotEmpty(message = "major cannot be empty")
    @Column(columnDefinition = "VARCHAR(20) NOT NULL")

    private String major;

@ManyToMany(mappedBy = "students")
@JsonIgnore
    private Set<Course> courses;

}
