
package com.training.projects.studentmanagement.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.training.projects.studentmanagement.entity.Student;

public interface StudentRepository extends JpaRepository<Student, Long> {

    boolean existsByEmail(String email);

}
