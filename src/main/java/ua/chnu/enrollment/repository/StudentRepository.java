package ua.chnu.enrollment.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ua.chnu.enrollment.model.Student;

import java.util.List;

public interface StudentRepository extends JpaRepository<Student, Long> {

    List<Student> findAllByOrderByLastNameAscFirstNameAsc();
}
