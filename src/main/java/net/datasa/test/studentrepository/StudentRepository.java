package net.datasa.test.studentrepository;

import net.datasa.test.studententity.StudentEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface StudentRepository extends JpaRepository<StudentEntity, Integer> {
    boolean existsByEmail(String email);

    List<StudentEntity> findAllByOrderByTestDateAsc(); // 응시일 내림차순
    List<StudentEntity> findAllByOrderByNameAsc();     // 이름 오름차순
    List<StudentEntity> findAllByOrderByScoreDesc();    // 성적 내림차순

}
