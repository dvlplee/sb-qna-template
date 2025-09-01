//package com.chacha;
//
//import com.chacha.domain.answer.Answer;
//import com.chacha.domain.answer.AnswerRepository;
//import com.chacha.domain.question.Question;
//import com.chacha.domain.question.QuestionRepository;
//import com.chacha.domain.question.QuestionService;
//import org.junit.jupiter.api.DisplayName;
//import org.junit.jupiter.api.Test;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.boot.test.context.SpringBootTest;
//import org.springframework.transaction.annotation.Transactional;
//
//import java.time.LocalDateTime;
//import java.util.List;
//import java.util.Optional;
//
//import static org.assertj.core.api.Assertions.assertThat;
//
//@SpringBootTest
//class SbQnaApplicationTests {
//    @Autowired
//    private QuestionRepository questionRepository;
//    @Autowired
//    private AnswerRepository answerRepository;
//    @Autowired
//    private QuestionService questionService;
//
//    @Test
//    @DisplayName("질문 저장")
//    public void t1() {
//        Question q1 = new Question();
//        q1.setSubject("sbb가 무엇인가요?");
//        q1.setContent("sbb에 대해서 알고 싶습니다.");
//        q1.setCreateDate(LocalDateTime.now());
//        q1.setModifyDate(LocalDateTime.now());
//        this.questionRepository.save(q1);  // 첫번째 질문 저장
//
//        Question q2 = new Question();
//        q2.setSubject("스프링부트 모델 질문입니다.");
//        q2.setContent("id는 자동으로 생성되나요?");
//        q2.setCreateDate(LocalDateTime.now());
//        q2.setModifyDate(LocalDateTime.now());
//        this.questionRepository.save(q2);  // 두번째 질문 저장
//    }
//
//    @Test
//    @DisplayName("findAll() 메서드")
//    public void t2() {
//        List<Question> questionList = questionRepository.findAll();
//        assertThat(questionList.size()).isEqualTo(2);
//    }
//
//    @Test
//    @DisplayName("findById() 메서드")
//    public void t3() {
//        Optional<Question> oq = this.questionRepository.findById(1);
//        if (oq.isPresent()) {
//            Question q = oq.get();
//            assertThat(q.getContent()).isEqualTo("sbb에 대해서 알고 싶습니다.");
//        }
//    }
//
//    @Test
//    @DisplayName("findBySubject() 메서드")
//    public void t4() {
//        Question question = this.questionRepository.findBySubject("스프링부트 모델 질문입니다.");
//        assertThat(question.getId()).isEqualTo(2);
//    }
//
//    @Test
//    @DisplayName("findBySubjectAndContent() 메서드")
//    public void t5() {
//        Question question = this.questionRepository.findBySubjectAndContent("스프링부트 모델 질문입니다.", "id는 자동으로 생성되나요?");
//        assertThat(question.getId()).isEqualTo(2);
//    }
//
//    @Test
//    @DisplayName("findBySubjectLike() 메서드")
//    public void t6() {
//        List<Question> questionList = this.questionRepository.findBySubjectLike("sbb%"); // 와일드카드 이영
//        assertThat(questionList.get(0).getSubject()).isEqualTo("sbb가 무엇인가요?");
//    }
//
//    @Test
//    @DisplayName("질문 수정")
//    public void t7() {
//        Question question = questionRepository.findById(1).get();
//
//        question.setSubject("수정된 제목");
//        question.setModifyDate(LocalDateTime.now());
//        questionRepository.save(question);
//
//        assertThat(question.getSubject()).isEqualTo("수정된 제목");
//    }
//
//    @Transactional
//    @Test
//    @DisplayName("질문 삭제")
//    public void t8() {
//        Question question = questionRepository.findById(2).get();
//        questionRepository.delete(question);
//
//        assertThat(questionRepository.count()).isEqualTo(1);
//    }
//
//    @Test
//    @DisplayName("답변 저장")
//    public void t9() {
//        Optional<Question> oq = questionRepository.findById(2);
//        assertThat(oq).isPresent();
//        Question question = oq.get();
//
//        Answer answer = new Answer();
//        answer.setContent("네 자동으로 생성됩니다.");
//        answer.setCreateDate(LocalDateTime.now());
//        answer.setModifyDate(LocalDateTime.now());
//        answer.setQuestion(question);
//
//        answerRepository.save(answer);
//    }
//
//    @Transactional
//    @Test
//    @DisplayName("answerList 필드로 답변 조회")
//    public void t10() {
//        Question question = questionRepository.findById(2).get();
//
//        List<Answer> answerList = question.getAnswerList();
//        assertThat(answerList.size()).isEqualTo(1);
//    }
//
//    @Test
//    @DisplayName("질문 테스트 데이터 생성")
//    void t11() {
//        for (int i = 1; i <= 300; i++) {
//            String subject = String.format("테스트 데이터입니다:[%03d]", i);
//            String content = "내용무";
//            this.questionService.create(subject, content);
//        }
//    }
//}
