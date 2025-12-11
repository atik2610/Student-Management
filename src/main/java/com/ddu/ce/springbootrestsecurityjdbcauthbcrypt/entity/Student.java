package com.ddu.ce.springbootrestsecurityjdbcauthbcrypt.entity;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import jakarta.persistence.*;

@Entity
@Table(name = "student")
public class Student {

    // Define fields
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private int id;

    @Column(name = "first_name")
    private String firstName;

    @Column(name = "last_name")
    private String lastName;

    @Column(name = "email")
    private String email;

    @Column(name = "physics_mark")
    private int physicsMark;

    @Column(name = "chemistry_mark")
    private int chemistryMark;

    @Column(name = "math_mark")
    private int mathMark;
    
//    @ManyToMany(mappedBy="students", cascade = CascadeType.ALL)
//    @JsonIgnoreProperties("students")
//    private List<Teacher> teachers;
    
    @ManyToMany(cascade = CascadeType.ALL)
    @JsonIgnoreProperties("students")
    @JoinTable(
    name = "student_teacher",
    joinColumns = @JoinColumn(name = "student_id"),  // FK for Teacher
    inverseJoinColumns = @JoinColumn(name = "teacher_id")  // FK for Student
    )
    
    private List<Teacher> teachers;    
    
    public Student() {
    }

	public Student(int id, String firstName, String lastName, String email, int physicsMark, int chemistryMark,
			int mathMark) {
		super();
		this.id = id;
		this.firstName = firstName;
		this.lastName = lastName;
		this.email = email;
		this.physicsMark = physicsMark;
		this.chemistryMark = chemistryMark;
		this.mathMark = mathMark;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getFirstName() {
		return firstName;
	}

	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}

	public String getLastName() {
		return lastName;
	}

	public void setLastName(String lastName) {
		this.lastName = lastName;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public int getPhysicsMark() {
		return physicsMark;
	}

	public void setPhysicsMark(int physicsMark) {
		this.physicsMark = physicsMark;
	}

	public int getChemistryMark() {
		return chemistryMark;
	}

	public void setChemistryMark(int chemistryMark) {
		this.chemistryMark = chemistryMark;
	}

	public int getMathMark() {
		return mathMark;
	}

	public void setMathMark(int mathMark) {
		this.mathMark = mathMark;
	}

	public List<Teacher> getTeachers() {
		return teachers;
	}

	public void setTeachers(List<Teacher> teachers) {
		this.teachers = teachers;
	}

	@Override
	public String toString() {
		return "Student [id=" + id + ", firstName=" + firstName + ", lastName=" + lastName + ", email=" + email
				+ ", physicsMark=" + physicsMark + ", chemistryMark=" + chemistryMark + ", mathMark=" + mathMark
				+ ", teachers=" + teachers + "]";
	}

    
}
