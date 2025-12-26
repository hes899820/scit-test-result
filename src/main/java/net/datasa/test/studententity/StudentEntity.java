package net.datasa.test.studententity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Builder
@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "student")
public class StudentEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // AUTO_INCREMENT와 매칭됩니다
    @Column(name = "student_id")
    private Integer studentId;

    @Column(nullable = false, length = 100)
    private String name;

    @Column(nullable = false, unique = true, length = 200) // 이메일 유니크 설정!
    private String email;

    @Column(nullable = false)
    private String password;

    @Column(name = "answer_1", columnDefinition = "TINYINT")
    private Integer answer1;

    @Column(name = "answer_2", columnDefinition = "TINYINT")
    private Integer answer2;

    @Column(name = "answer_3", columnDefinition = "TINYINT")
    private Integer answer3;

    @Column(name = "answer_4", nullable = false, length = 50)
    private String answer4;

    @Column(name = "answer_5", nullable = false, length = 50)
    private String answer5;

    @Column(nullable = false)
    private Integer score;

    @Column(name = "test_date", insertable = false, updatable = false,
            columnDefinition = "TIMESTAMP DEFAULT CURRENT_TIMESTAMP")
    private LocalDateTime testDate;

    @Column(length = 10)
    private String result;
}



