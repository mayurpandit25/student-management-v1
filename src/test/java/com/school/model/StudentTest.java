
package com.school.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class StudentTest {

    @Test
    void testStudentCreation() {
        Student student = new Student(1, "Mayur", "mayur@gmail.com", "Java", 85);

        assertEquals(1, student.getId());
        assertEquals("Mayur", student.getName());
        assertEquals("mayur@gmail.com", student.getEmail());
        assertEquals("Java", student.getCourse());
        assertEquals(85, student.getMarks());
    }

    @Test
    void testStudentId() {
        Student student = new Student();
        student.setId(10);

        assertEquals(10, student.getId());
    }

    @Test
    void testStudentName() {
        Student student = new Student();
        student.setName("Rahul");

        assertEquals("Rahul", student.getName());
    }

    @Test
    void testStudentEmail() {
        Student student = new Student();
        student.setEmail("rahul@gmail.com");

        assertEquals("rahul@gmail.com", student.getEmail());
    }

    @Test
    void testStudentCourse() {
        Student student = new Student();
        student.setCourse("Python");

        assertEquals("Python", student.getCourse());
    }

    @Test
    void testStudentMarks() {
        Student student = new Student();
        student.setMarks(90);

        assertEquals(90, student.getMarks());
    }

    @Test
    void testDefaultConstructor() {
        Student student = new Student();

        assertEquals(0, student.getId());
        assertNull(student.getName());
        assertNull(student.getEmail());
        assertNull(student.getCourse());
        assertEquals(0, student.getMarks());
    }

}
