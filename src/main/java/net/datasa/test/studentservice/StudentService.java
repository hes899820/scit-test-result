package net.datasa.test.studentservice;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import net.datasa.test.studentdto.StudentDTO;
import net.datasa.test.studententity.AnswerEntity;
import net.datasa.test.studententity.StudentEntity;
import net.datasa.test.studentrepository.AnswerRepository;
import net.datasa.test.studentrepository.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class StudentService {

    private final StudentRepository studentRepository;
    private final AnswerRepository answerKeyRepository;

    @Transactional
    public void check(StudentDTO dto) {
        // 1. DB에서 미리 넣어둔 정답지(1번) 가져오기
        AnswerEntity key = answerKeyRepository.findById(1)
                .orElseThrow(() -> new RuntimeException("정답지가 존재하지 않습니다."));

        int totalScore = 0;

        // 2. 객관식 채점 (1, 2, 3번)
        if (dto.getAnswer1() != null && dto.getAnswer1().equals(key.getCorrect1())) totalScore += 20;
        if (dto.getAnswer2() != null && dto.getAnswer2().equals(key.getCorrect2())) totalScore += 20;
        if (dto.getAnswer3() != null && dto.getAnswer3().equals(key.getCorrect3())) totalScore += 20;

        // 3. 주관식 채점 (4, 5번) - 대소문자 무시(equalsIgnoreCase)
        if (dto.getAnswer4() != null && dto.getAnswer4().trim().equalsIgnoreCase(key.getCorrect4())) totalScore += 20;
        if (dto.getAnswer5() != null && dto.getAnswer5().trim().equalsIgnoreCase(key.getCorrect5())) totalScore += 20;

        // 4. 합격 여부 (60점 이상 합격)
        String result = (totalScore >= 60) ? "Pass" : "Fail";

        // 5. 엔티티로 변환해서 DB에 저장
        // (주의: 아까 엔티티 필드명을 언더바(_)로 바꾸셨다면 그에 맞춰 빌더를 호출하세요!)
        StudentEntity entity = StudentEntity.builder()
                .name(dto.getName())
                .email(dto.getEmail())
                .password(dto.getPassword())
                .answer1(dto.getAnswer1())
                .answer2(dto.getAnswer2())
                .answer3(dto.getAnswer3())
                .answer4(dto.getAnswer4())
                .answer5(dto.getAnswer5())
                .score(totalScore)
                .result(result)
                .build();

        studentRepository.save(entity);
    }

    public boolean chkEmail(String email) {

        return studentRepository.existsByEmail(email);
    }

    // 1. 이름순 조회
    public List<StudentDTO> findAllOrderByName() {
        List<StudentEntity> entities = studentRepository.findAllByOrderByNameAsc();
        return entities.stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    // 2. 성적순 조회 (높은 점수부터)
    public List<StudentDTO> findAllOrderByScore() {
        List<StudentEntity> entities = studentRepository.findAllByOrderByScoreDesc();
        return entities.stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    public List<StudentDTO> findAllOrderByDate() {
        // 엔티티 리스트를 가져와서 DTO 리스트로 변환하는 로직 (생략 가능 시 바로 반환)
        return studentRepository.findAllByOrderByTestDateAsc().stream().map(this::toDTO).collect(Collectors.toList());
    }

    private StudentDTO toDTO(StudentEntity entity) {
        return StudentDTO.builder()
                .studentId(entity.getStudentId())
                .name(entity.getName())
                .email(entity.getEmail())
                .password(entity.getPassword())
                .answer1(entity.getAnswer1())
                .answer2(entity.getAnswer2())
                .answer3(entity.getAnswer3())
                .answer4(entity.getAnswer4())
                .answer5(entity.getAnswer5())
                .score(entity.getScore())
                .testDate(entity.getTestDate())
                .result(entity.getResult())
                .build();
    }


        public StudentDTO findById(Integer id) {

            StudentEntity entity = studentRepository.findById(id)
                    .orElseThrow(() -> new RuntimeException("해당 응시 정보를 찾을 수 없습니다."));


            return toDTO(entity);
        }

    @Transactional
    public void deleteById(Integer id) {

        if (!studentRepository.existsById(id)) {
            throw new RuntimeException("삭제하려는 정보가 존재하지 않습니다.");
        }

        studentRepository.deleteById(id);
    }
}