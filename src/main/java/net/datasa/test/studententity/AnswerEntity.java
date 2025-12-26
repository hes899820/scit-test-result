package net.datasa.test.studententity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;


@Builder
@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "answer_key")
public class AnswerEntity {
    @Id
    @Column(name = "test_id")
     Integer testId;
    @Column(name = "correct_1", columnDefinition = "TINYINT")
    private Integer correct1;

    @Column(name = "correct_2", columnDefinition = "TINYINT")
    private Integer correct2;

    @Column(name = "correct_3", columnDefinition = "TINYINT")
    private Integer correct3;

    @Column(name = "correct_4")
    private String correct4;

    @Column(name = "correct_5")
    private String correct5;
}
