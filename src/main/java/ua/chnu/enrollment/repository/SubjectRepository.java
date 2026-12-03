package ua.chnu.enrollment.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ua.chnu.enrollment.model.Subject;

import java.util.List;

public interface SubjectRepository extends JpaRepository<Subject, Long> {

    List<Subject> findAllByOrderByNameAsc();
}
