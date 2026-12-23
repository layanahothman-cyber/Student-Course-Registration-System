package service;

import model.Course;
import model.Student;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import static org.junit.jupiter.api.Assertions.*;

class RegistrationServiceTest {

    private RegistrationService service;
    private Student student;
    private Course course;

    @BeforeEach
    void setUp() {
        service = new RegistrationService();
        student = new Student("S101", "Roaa");
        course = new Course("SE301", "Software Tools", 30);

        service.addStudent(student);
        service.addCourse(course);
    }

    @Test
    void registerStudentToCourse_validIds_returnsTrue() {
        boolean result = service.registerStudentToCourse("S101", "SE301");
        assertTrue(result);
    }

    @Test
    void registerStudentToCourse_duplicateRegistration_returnsFalse() {
        assertTrue(service.registerStudentToCourse("S101", "SE301"));
        assertFalse(service.registerStudentToCourse("S101", "SE301"));
    }

    @Test
    void registerStudentToCourse_unknownStudent_returnsFalse() {
        assertFalse(service.registerStudentToCourse("S999", "SE301"));
    }

    @Test
    void registerStudentToCourse_unknownCourse_returnsFalse() {
        assertFalse(service.registerStudentToCourse("S101", "XX999"));
    }

    @Test
    void printStudentCourses_afterRegistration_printsCourseCode() {
        service.registerStudentToCourse("S101", "SE301");

        ByteArrayOutputStream out = new ByteArrayOutputStream();
        PrintStream originalOut = System.out;
        System.setOut(new PrintStream(out));
        try {
            service.printStudentCourses("S101");
        } finally {
            System.setOut(originalOut);
        }

        String output = out.toString();
        assertTrue(output.contains("SE301"));
    }
}
