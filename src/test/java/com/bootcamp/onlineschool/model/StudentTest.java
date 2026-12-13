package com.bootcamp.onlineschool.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;

import static org.junit.jupiter.api.Assertions.*;

/**
 * JUnit tests for Student class
 * Demonstrates:
 * - Test setup with @BeforeEach
 * - Assertions (assertEquals, assertTrue, assertThrows, etc.)
 * - Test naming conventions
 * - Test organization
 */
@DisplayName("Student Class Tests")
public class StudentTest {
    
    private Student student;
    
    @BeforeEach
    public void setUp() {
        student = new Student("STU001", "John Doe", "john@school.edu", 20);
    }
    
    @Test
    @DisplayName("Should create student with valid data")
    public void testStudentCreation() {
        assertNotNull(student);
        assertEquals("STU001", student.getStudentId());
        assertEquals("John Doe", student.getName());
        assertEquals("john@school.edu", student.getEmail());
        assertEquals(0.0, student.getGpa());
        assertEquals(20, student.getAge());
    }
    
    @Test
    @DisplayName("Should validate email format")
    public void testEmailValidation() {
        assertTrue(student.isValidEmail());
        
        Student invalidStudent = new Student("STU002", "Jane Doe", "invalid-email",20);
        assertFalse(invalidStudent.isValidEmail());
    }
    
    @Test
    @DisplayName("Should set and get GPA correctly")
    public void testGpaSetterGetter() {
        student.setGpa(3.5);
        assertEquals(3.5, student.getGpa());
        
        student.setGpa(4.0);
        assertEquals(4.0, student.getGpa());
        
        student.setGpa(0.0);
        assertEquals(0.0, student.getGpa());
    }
    
    @Test
    @DisplayName("Should throw exception for invalid GPA")
    public void testInvalidGpa() {
        assertThrows(IllegalArgumentException.class, () -> student.setGpa(4.5));
        assertThrows(IllegalArgumentException.class, () -> student.setGpa(-1.0));
    }
    
    @Test
    @DisplayName("Should update student information")
    public void testUpdateStudentInfo() {
        student.setName("Jane Doe");
        student.setEmail("jane@school.edu");
        
        assertEquals("Jane Doe", student.getName());
        assertEquals("jane@school.edu", student.getEmail());
    }
    
    @Test
    @DisplayName("Should generate correct toString representation")
    public void testToString() {
        student.setGpa(3.8);
        String result = student.toString();
        
        assertTrue(result.contains("STU001"));
        assertTrue(result.contains("John Doe"));
        assertTrue(result.contains("john@school.edu"));
        assertTrue(result.contains("3.80"));
    }
    
    @Test
    @DisplayName("Should compare students by ID")
    public void testEqualsAndHashCode() {
        Student student2 = new Student("STU001", "Different Name", "different@school.edu",20);
        Student student3 = new Student("STU002", "John Doe", "john@school.edu",25);
        
        assertEquals(student, student2);
        assertNotEquals(student, student3);
        assertEquals(student.hashCode(), student2.hashCode());
    }

    @Test
    @DisplayName("Should accept valid age values")
    public void testValidAge() {
        student.setAge(16);
        assertEquals(16, student.getAge());

        student.setAge(50);
        assertEquals(50, student.getAge());

        student.setAge(100);
        assertEquals(100, student.getAge());
    }

    @Test
    @DisplayName("Should throw an exception for unvalid age values")
    public void testUnValidAge() {
        assertThrows(IllegalArgumentException.class, () -> student.setAge(15));
        assertThrows(IllegalArgumentException.class, () -> student.setAge(101));
        assertThrows(IllegalArgumentException.class, () -> student.setAge(-5));
    }

    @Test
    @DisplayName("Should update age through setter")
    public void testUpdateAge(){
        student.setAge(25);
        assertEquals(25, student.getAge());
    }

    @Test
    @DisplayName("Should validate email domain")
    public void testEmailDomain() {

        assertTrue(new Student("S1", "farah", "student@school.edu", 20).isValidEmail());
        assertTrue(new Student("S2", "john", "john.doe@school.edu", 20).isValidEmail());

        assertFalse(new Student("S3", "sara", "student@gmail.com", 20).isValidEmail());
        assertFalse(new Student("S4", "malak", "student@school.com", 20).isValidEmail());
        assertFalse(new Student("S5", "reem", "invalid", 20).isValidEmail());
    }

    @Test
    @DisplayName("Should enroll student in a course")
    public void testEnrollInCourse() {
        Course course = new Course("C100", "Java", 3);
        student.enrollInCourse(course);

        assertEquals(1, student.getEnrolledCourses().size());
        assertTrue(student.getEnrolledCourses().contains(course));
    }

    @Test
    @DisplayName("Should prevent duplicate course enrollment")
    public void testDuplicateEnrollment() {
        Course course1 = new Course("C100", "Java", 3);
        Course course2 = new Course("C100", "Java Advanced", 4);

        student.enrollInCourse(course1);
        student.enrollInCourse(course2);

        assertEquals(1, student.getEnrolledCourses().size());
    }

    @Test
    @DisplayName("Should handle dropping non-existent course")
    public void testDropNonExistentCourse() {
        Course course = new Course("C100", "Java", 3);
        student.enrollInCourse(course);

        student.dropCourse("C200");

        assertEquals(1, student.getEnrolledCourses().size());
        assertTrue(student.getEnrolledCourses().contains(course));
    }
}
