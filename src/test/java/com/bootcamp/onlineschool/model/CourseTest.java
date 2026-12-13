package com.bootcamp.onlineschool.model;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;

import static org.junit.jupiter.api.Assertions.*;

public class CourseTest {
    private Course course;

    @BeforeEach
    public void setUp(){ course = new Course("C100" , "SW Course", 100);}

    @Test
    @DisplayName("Should create course with valid data")
    public void testCourseCreation(){
        assertNotNull(course);
        assertEquals("C100", course.getCourseId());
        assertEquals("SW Course", course.getName());
        assertEquals(100, course.getCredits());
    }

    @Test
    @DisplayName("Should update course information")
    public void testUpdateCourseInfo() {
        course.setCourseId("C200");
        course.setName("Java");
        course.setCredits(4);

        assertEquals("C200", course.getCourseId());
        assertEquals("Java", course.getName());
        assertEquals(4, course.getCredits());
    }

    @Test
    @DisplayName("Should compare courses by ID")
    public void testEqualsAndHashCode() {
        Course course2 = new Course("C100", "Different Name", 5);

        assertEquals(course, course2);
        assertEquals(course.hashCode(), course2.hashCode());
    }

    @Test
    @DisplayName("Should generate correct toString representation")
    public void testToString() {
        String result = course.toString();

        assertTrue(result.contains("C100"));
        assertTrue(result.contains("SW Course"));
    }


}
