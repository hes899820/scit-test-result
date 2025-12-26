package net.datasa.test.studentdto;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Builder
public class StudentDTO {
    private Integer studentId;
    private String name;
    private String email;
    private String password;
    private Integer answer1;
    private Integer answer2;
    private Integer answer3;
    private String answer4;
    private String answer5;
    private Integer score;
    private LocalDateTime testDate;
    private String result;

}
