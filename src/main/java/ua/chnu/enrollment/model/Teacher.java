package ua.chnu.enrollment.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "teachers")
public class Teacher {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Вкажіть прізвище")
    private String lastName;

    @NotBlank(message = "Вкажіть ім'я")
    private String firstName;

    private String position;

    @OneToMany(mappedBy = "teacher")
    @OrderBy("name")
    private List<Subject> subjects = new ArrayList<>();

    public String getFullName() {
        return lastName + " " + firstName;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getLastName() { return lastName; }
    public void setLastName(String lastName) { this.lastName = lastName; }
    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) { this.firstName = firstName; }
    public String getPosition() { return position; }
    public void setPosition(String position) { this.position = position; }
    public List<Subject> getSubjects() { return subjects; }
    public void setSubjects(List<Subject> subjects) { this.subjects = subjects; }
}
