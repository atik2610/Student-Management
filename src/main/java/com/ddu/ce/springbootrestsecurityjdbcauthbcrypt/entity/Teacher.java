package com.ddu.ce.springbootrestsecurityjdbcauthbcrypt.entity;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import jakarta.persistence.*;

@Entity
@Table(name = "teacher")
public class Teacher {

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

    @Column(name = "subject")
    private String subject;
    
//    @ManyToMany(cascade = CascadeType.ALL)
//    @JsonIgnoreProperties("teachers")
//    @JoinTable(
//    name = "teacher_student",
//    joinColumns = @JoinColumn(name = "teacher_id"),  // FK for Teacher
//    inverseJoinColumns = @JoinColumn(name = "student_id")  // FK for Student
//    )
//    
//    private List<Student> students;
    
    @ManyToMany(mappedBy="teachers", cascade = CascadeType.ALL)
    @JsonIgnoreProperties("teachers")
    private List<Student> students;
    
    public Teacher() {
    }

	public Teacher(int id, String firstName, String lastName, String email, String subject) {
		super();
		this.id = id;
		this.firstName = firstName;
		this.lastName = lastName;
		this.email = email;
		this.subject = subject;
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

	public String getSubject() {
		return subject;
	}

	public void setSubject(String subject) {
		this.subject = subject;
	}

	public List<Student> getStudents() {
		return students;
	}

	public void setStudents(List<Student> students) {
		this.students = students;
	}

	@Override
	public String toString() {
		return "Teacher [id=" + id + ", firstName=" + firstName + ", lastName=" + lastName + ", email=" + email
				+ ", subject=" + subject + ", students=" + students + "]";
	}

    

    
}
