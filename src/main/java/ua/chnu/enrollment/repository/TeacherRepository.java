package ua.chnu.enrollment.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ua.chnu.enrollment.model.Teacher;

import java.util.List;

public interface TeacherRepository extends JpaRepository<Teacher, Long> {

    List<Teacher> findAllByOrderByLastNameAscFirstNameAsc();
}
