package net.datasa.test.studentdto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class AnswerDTO {
    private Integer testID;
    private Integer correct1;
    private Integer correct2;
    private Integer correct3;
    private String correct4;
    private String correct5;
}
