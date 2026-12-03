/*
 * Моделі: студенти, предмети, викладачі (викладач читає предмети).
 * Сторінки: студенти, предмети, викладачі. Можна
 * додати нового студента і новий предмет та показати, хто з студентів зарахований на який предмет.
 */
package ua.chnu.enrollment;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.TimeZone;

@SpringBootApplication
public class EnrollmentApplication {

    public static void main(String[] args) {
        TimeZone.setDefault(TimeZone.getTimeZone("Europe/Kyiv"));
        SpringApplication.run(EnrollmentApplication.class, args);
    }
}
