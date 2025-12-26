package net.datasa.test.controller;

import lombok.extern.slf4j.Slf4j;
import net.datasa.test.studentdto.StudentDTO;
import net.datasa.test.studentservice.StudentService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
@Slf4j
public class StudentController {

    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @GetMapping("test")
    public String test() {

        return "test";
    }

    @PostMapping("test")
    public String testPost(@ModelAttribute StudentDTO studentDTO, Model model) {
        // 1. 서비스에 물어보기: "이 이메일 이미 있어?"
        if (studentService.chkEmail(studentDTO.getEmail())) {
            model.addAttribute("errorMsg", "이미 응시한 이메일입니다.");
            model.addAttribute("student", studentDTO); // 썼던 내용 그대로 다시 보내기
            return "test"; // 다시 시험 페이지 열기 (redirect 아님!)
        }

        // 2. 중복 아니면 채점 및 저장
        studentService.check(studentDTO);
        return "redirect:/"; // 성공 시 메인으로
    }

    @GetMapping("list")
    public String list(@RequestParam(value = "sort", defaultValue = "date") String sort, Model model) {
        List<StudentDTO> studentList;

        // 1. 파라미터(sort)에 따라 정렬된 리스트를 서비스에서 가져옵니다.
        if ("name".equals(sort)) {
            studentList = studentService.findAllOrderByName(); // 이름순
        } else if ("score".equals(sort)) {
            studentList = studentService.findAllOrderByScore(); // 성적순
        } else {
            studentList = studentService.findAllOrderByDate(); // 응시일순 (기본값)
        }

        // 2. HTML로 데이터를 전달합니다.
        model.addAttribute("studentList", studentList);

        return "list"; // list.html을 엽니다.
    }

    @GetMapping("deleteForm")
    public String deleteForm(@RequestParam("id") Integer id, Model model) {
        // 1. ID로 해당 학생 정보를 가져옵니다.
        StudentDTO student = studentService.findById(id);

        // 2. 모델에 담아서 HTML로 보냅니다.
        model.addAttribute("student", student);

        return "deleteForm";
    }

    @PostMapping("delete")
    public String delete(@RequestParam("studentId") Integer studentId,
                         @RequestParam("password") String password,
                         RedirectAttributes rttr) {


        StudentDTO dto = studentService.findById(studentId);


        if (dto.getPassword().equals(password)) {
            studentService.deleteById(studentId);
            return "redirect:/list";
        } else {

            rttr.addFlashAttribute("errorMsg", "비밀번호가 일치하지 않습니다.");
            return "redirect:/deleteForm?id=" + studentId;
        }
    }


    }

