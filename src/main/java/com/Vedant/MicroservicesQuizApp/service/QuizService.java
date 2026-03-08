package com.Vedant.MicroservicesQuizApp.service;

import com.Vedant.MicroservicesQuizApp.dao.QuestionDao;
import com.Vedant.MicroservicesQuizApp.dao.QuizDao;
import com.Vedant.MicroservicesQuizApp.entity.Question;
import com.Vedant.MicroservicesQuizApp.entity.Quiz;
import com.Vedant.MicroservicesQuizApp.entity.QuizQuestionDTO;
import com.Vedant.MicroservicesQuizApp.entity.QuizResponseDto;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class QuizService {

    @Autowired
    private QuizDao quizDao;

    @Autowired
    private QuestionDao questionDao;

    @Autowired
    private ModelMapper modelMapper;


    public ResponseEntity<Quiz> createQuiz(String category, int numQ, String title) {
        List<Question> q = questionDao.findRandomQuestions(category,numQ);

        Quiz quiz = new Quiz();
        quiz.setTitle(title);
        quiz.setQuestions(q);

        quizDao.save(quiz);

        return new ResponseEntity<>(quiz, HttpStatus.CREATED);


    }

    public ResponseEntity<List<QuizQuestionDTO>> getQuizQuestion(Integer id) {

        Optional<Quiz> quizOptional = quizDao.findById(id);
        Quiz quiz = quizOptional.get();
        List<Question> questions = quiz.getQuestions();
        List<QuizQuestionDTO> dtoList = new ArrayList<>();
        for (Question question : questions) {
            QuizQuestionDTO dto = modelMapper.map(question, QuizQuestionDTO.class);
            dtoList.add(dto);
        }
        return ResponseEntity.ok(dtoList);
    }

    public ResponseEntity<Integer> calculateResults(Integer id, List<QuizResponseDto> responses) {
        Quiz q = quizDao.findById(id).get();
        List<Question> questions = q.getQuestions();

        int right = 0;
        int i =0;
        for (QuizResponseDto resp : responses){
            if(resp.getResponse().equals(questions.get(i).getRightAnswer())){
                right++;
            }
            i++;
        }
        return ResponseEntity.ok(right);
    }
}
