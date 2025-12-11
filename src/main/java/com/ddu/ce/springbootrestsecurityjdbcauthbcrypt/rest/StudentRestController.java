package com.ddu.ce.springbootrestsecurityjdbcauthbcrypt.rest;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.ddu.ce.springbootrestsecurityjdbcauthbcrypt.entity.Student;
import com.ddu.ce.springbootrestsecurityjdbcauthbcrypt.entity.Teacher;
import com.ddu.ce.springbootrestsecurityjdbcauthbcrypt.service.StudentService;
import com.ddu.ce.springbootrestsecurityjdbcauthbcrypt.service.TeacherService;

@RestController
@RequestMapping("/api")
public class StudentRestController {

    private TeacherService teacherService;
    private StudentService studentService;

    @Autowired
    public StudentRestController(TeacherService theTeacherService, StudentService theStudentService) {
        this.teacherService = theTeacherService;
        this.studentService = theStudentService;
    }

    // Get all students
    @GetMapping("/student")
    public List<Student> findAll() {
        return studentService.findAll();
    }

    // Get student by ID
    @GetMapping("/student/{studentId}")
    public Student getStudent(@PathVariable int studentId) {
        Student theStudent = studentService.findById(studentId);

        if (theStudent == null) {
            throw new RuntimeException("Student id not found - " + studentId);
        }

        return theStudent;
    }

    // Add a new student
    @PostMapping("/student")
    public Student addStudent(@RequestBody Student theStudent) {
        theStudent.setId(0); // Ensure it's a new student
        studentService.save(theStudent);
        return theStudent;
    }

    
//    @PutMapping("/student")
//    public Student updateStudent(@RequestBody Student theStudent) {
//        // Fetch existing student
//        Student existingStudent = studentService.findById(theStudent.getId());
//
//        if (existingStudent == null) {
//            throw new RuntimeException("Student id not found - " + theStudent.getId());
//        }
//
//        // Handle teacher updates
//        List<Teacher> updatedTeachers = new ArrayList<>();
//        if (theStudent.getTeachers() != null) {
//            if (!theStudent.getTeachers().isEmpty()) {
//                updatedTeachers = theStudent.getTeachers().stream()
//                    .map(teacher -> teacherService.findById(teacher.getId()))
//                    .filter(teacher -> teacher != null) // Exclude null teachers
//                    .collect(Collectors.toList());
//            } else {
//                updatedTeachers = List.of(); // Empty list means remove all teachers
//            }
//        } else {
//            updatedTeachers = existingStudent.getTeachers(); // Preserve existing teachers if no update
//        }
//
//        // Remove associations with teachers that are no longer associated
//        for (Teacher teacher : existingStudent.getTeachers()) {
//            if (!updatedTeachers.contains(teacher)) {
//                teacher.getStudents().remove(existingStudent); // Remove student from teacher's student list
//                teacherService.save(teacher); // Save the updated teacher
//            }
//        }
//
//        // Preserve existing fields if they are null in request
//        if (theStudent.getFirstName() != null) existingStudent.setFirstName(theStudent.getFirstName());
//        if (theStudent.getLastName() != null) existingStudent.setLastName(theStudent.getLastName());
//        if (theStudent.getEmail() != null) existingStudent.setEmail(theStudent.getEmail());
//        if (theStudent.getPhysicsMark() != 0) existingStudent.setPhysicsMark(theStudent.getPhysicsMark());
//        if (theStudent.getChemistryMark() != 0) existingStudent.setChemistryMark(theStudent.getChemistryMark());
//        if (theStudent.getMathMark() != 0) existingStudent.setMathMark(theStudent.getMathMark());
//
//        // Update teacher associations
//        existingStudent.setTeachers(updatedTeachers);
//        for (Teacher teacher : updatedTeachers) {
//            if (!teacher.getStudents().contains(existingStudent)) {
//                teacher.getStudents().add(existingStudent); // Add student to teacher's student list
//                teacherService.save(teacher); // Save the updated teacher
//            }
//        }
//
//        // Save updated student
//        studentService.save(existingStudent);
//        return existingStudent;
//    }

     //Update an existing student while preserving teachers
    @PutMapping("/student")
    public Student updateStudent(@RequestBody Student theStudent) {
        // Fetch existing student
        Student existingStudent = studentService.findById(theStudent.getId());

        if (existingStudent == null) {
            throw new RuntimeException("Student id not found - " + theStudent.getId());
        }

        // Handle teacher updates
        List<Teacher> updatedTeachers = null;
        if (theStudent.getTeachers() != null) {
            if (!theStudent.getTeachers().isEmpty()) {
                updatedTeachers = theStudent.getTeachers().stream()
                    .map(teacher -> teacherService.findById(teacher.getId()))
                    .filter(teacher -> teacher != null) // Exclude null teachers
                    .collect(Collectors.toList());
            } else {
                updatedTeachers = List.of(); // Empty list means remove all teachers
            }
        } else {
            updatedTeachers = existingStudent.getTeachers(); // Preserve existing teachers
        }

        // Preserve existing fields if they are null in request
        if (theStudent.getFirstName() != null) existingStudent.setFirstName(theStudent.getFirstName());
        if (theStudent.getLastName() != null) existingStudent.setLastName(theStudent.getLastName());
        if (theStudent.getEmail() != null) existingStudent.setEmail(theStudent.getEmail());
        if (theStudent.getPhysicsMark() != 0) existingStudent.setPhysicsMark(theStudent.getPhysicsMark());
        if (theStudent.getChemistryMark() != 0) existingStudent.setChemistryMark(theStudent.getChemistryMark());
        if (theStudent.getMathMark() != 0) existingStudent.setMathMark(theStudent.getMathMark());

        existingStudent.setTeachers(updatedTeachers); // Assign updated teachers

        // Save updated student
        studentService.save(existingStudent);
        return existingStudent;
    }


    // Delete student by ID
    @DeleteMapping("/student/{studentId}")
    public String deleteStudent(@PathVariable int studentId) {
        Student tempStudent = studentService.findById(studentId);

        if (tempStudent == null) {
            throw new RuntimeException("Student id not found - " + studentId);
        }

        studentService.deleteById(studentId);
        return "Deleted Student id - " + studentId;
    }
}
