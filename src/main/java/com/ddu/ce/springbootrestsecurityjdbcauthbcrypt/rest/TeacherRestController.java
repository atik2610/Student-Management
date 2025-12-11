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
public class TeacherRestController {

    private TeacherService teacherService;
    private StudentService studentService;

    @Autowired
    public TeacherRestController(TeacherService theTeacherService, StudentService theStudentService) {
        this.teacherService = theTeacherService;
        this.studentService = theStudentService;
    }

    // Get all teachers
    @GetMapping("/teacher")
    public List<Teacher> findAll() {
        return teacherService.findAll();
    }

    // Get teacher by ID
    @GetMapping("/teacher/{teacherId}")
    public Teacher getTeacher(@PathVariable int teacherId) {
        Teacher theTeacher = teacherService.findById(teacherId);

        if (theTeacher == null) {
            throw new RuntimeException("Teacher id not found - " + teacherId);
        }

        return theTeacher;
    }

    // Add a new teacher
    @PostMapping("/teacher")
    public Teacher addTeacher(@RequestBody Teacher theTeacher) {
        theTeacher.setId(0); // Ensure it's a new teacher
        teacherService.save(theTeacher);
        return theTeacher;
    }

//    // Update an existing teacher while preserving students
//    @PutMapping("/teacher")
//    public Teacher updateTeacher(@RequestBody Teacher theTeacher) {
//        // Fetch existing teacher from DB
//        Teacher existingTeacher = teacherService.findById(theTeacher.getId());
//
//        if (existingTeacher == null) {
//            throw new RuntimeException("Teacher id not found - " + theTeacher.getId());
//        }
//
//        // Handle student updates
//        List<Student> updatedStudents = null;
//        if (theTeacher.getStudents() != null) {
//            if (!theTeacher.getStudents().isEmpty()) {
//                updatedStudents = theTeacher.getStudents().stream()
//                    .map(student -> studentService.findById(student.getId()))
//                    .filter(student -> student != null) // Exclude null students
//                    .collect(Collectors.toList());
//            } else {
//                updatedStudents = List.of(); // Empty list means remove all students
//            }
//        } else {
//            updatedStudents = existingTeacher.getStudents(); // Preserve existing students
//        }
//
//        // Preserve existing fields if they are null in request
//        if (theTeacher.getFirstName() != null) existingTeacher.setFirstName(theTeacher.getFirstName());
//        if (theTeacher.getLastName() != null) existingTeacher.setLastName(theTeacher.getLastName());
//        if (theTeacher.getEmail() != null) existingTeacher.setEmail(theTeacher.getEmail());
//        if (theTeacher.getSubject() != null) existingTeacher.setSubject(theTeacher.getSubject());
//
//        existingTeacher.setStudents(updatedStudents); // Assign updated students
//
//        // Save updated teacher
//        teacherService.save(existingTeacher);
//        return existingTeacher;
//    }
    
    @PutMapping("/teacher")
    public Teacher updateTeacher(@RequestBody Teacher theTeacher) {
        // Fetch existing teacher
        Teacher existingTeacher = teacherService.findById(theTeacher.getId());

        if (existingTeacher == null) {
            throw new RuntimeException("Teacher id not found - " + theTeacher.getId());
        }

        // Handle student updates
        List<Student> updatedStudents = new ArrayList<>();
        if (theTeacher.getStudents() != null) {
            if (!theTeacher.getStudents().isEmpty()) {
                updatedStudents = theTeacher.getStudents().stream()
                    .map(student -> studentService.findById(student.getId()))
                    .filter(student -> student != null) // Exclude null students
                    .collect(Collectors.toList());
            } else {
                updatedStudents = List.of(); // Empty list means remove all students
            }
        } else {
            updatedStudents = existingTeacher.getStudents(); // Preserve existing students if no update
        }

        // Remove associations with students that are no longer associated
        for (Student student : existingTeacher.getStudents()) {
            if (!updatedStudents.contains(student)) {
                student.getTeachers().remove(existingTeacher); // Remove teacher from student's teacher list
                studentService.save(student); // Save the updated student
            }
        }

        // Preserve existing fields if they are null in request
        if (theTeacher.getFirstName() != null) existingTeacher.setFirstName(theTeacher.getFirstName());
        if (theTeacher.getLastName() != null) existingTeacher.setLastName(theTeacher.getLastName());
        if (theTeacher.getEmail() != null) existingTeacher.setEmail(theTeacher.getEmail());
        if (theTeacher.getSubject() != null) existingTeacher.setSubject(theTeacher.getSubject());

        // Update student associations
        existingTeacher.setStudents(updatedStudents);
        for (Student student : updatedStudents) {
            if (!student.getTeachers().contains(existingTeacher)) {
                student.getTeachers().add(existingTeacher); // Add teacher to student's teacher list
                studentService.save(student); // Save the updated student
            }
        }

        // Save updated teacher
        teacherService.save(existingTeacher);
        return existingTeacher;
    }

    // Delete teacher by ID
    @DeleteMapping("/teacher/{teacherId}")
    public String deleteTeacher(@PathVariable int teacherId) {
        Teacher tempTeacher = teacherService.findById(teacherId);

        if (tempTeacher == null) {
            throw new RuntimeException("Teacher id not found - " + teacherId);
        }

        teacherService.deleteById(teacherId);
        return "Deleted Teacher id - " + teacherId;
    }
}
