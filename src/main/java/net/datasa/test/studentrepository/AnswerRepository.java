package net.datasa.test.studentrepository;

import net.datasa.test.studententity.AnswerEntity;
import net.datasa.test.studententity.StudentEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AnswerRepository extends JpaRepository<AnswerEntity, Integer> {

}
