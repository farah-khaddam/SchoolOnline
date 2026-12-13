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



}
