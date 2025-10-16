package com.logicando.logicandoforms.controllers;

import com.logicando.logicandoforms.dto.AnswerDTO;
import com.logicando.logicandoforms.entities.Answer;
import com.logicando.logicandoforms.entities.EducationLevel;
import com.logicando.logicandoforms.repositories.AnswerRepository;
import com.logicando.logicandoforms.repositories.EducationLevelRepository;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/answers")
public class AnswersController {

    private final Map<String, EducationLevel> educationLevelCache = new HashMap<>();

    @Autowired
    private EducationLevelRepository educationLevelRepository;

    @Autowired
    private AnswerRepository answerRepository;

    @PostConstruct
    public void initCache() {
        educationLevelRepository.findAll().forEach(level ->
                educationLevelCache.put(level.getEducationLevel().name(), level)
        );
        System.out.println("Cache carregado com níveis de educação: " + educationLevelCache.keySet());
    }

    @PostMapping("/submit")
    public Answer handle(@RequestBody AnswerDTO answerDTO) {
        if (answerDTO.educationLevel == null) {
            throw new IllegalArgumentException("O campo 'educationLevel' é obrigatório.");
        }

        EducationLevel educationLevel = educationLevelCache.get(answerDTO.educationLevel.toUpperCase());
        if (educationLevel == null) {
            throw new IllegalArgumentException("Nível de educação inválido: " + answerDTO.educationLevel);
        }

        return answerRepository.save(
                new Answer(
                        educationLevel,
                        answerDTO.answers
                )
        );
    }

    @GetMapping("/get")
    public Answer getAnswerById(@RequestParam Long id) {
        return answerRepository.findById(id).orElse(null);
    }

    @PostMapping("/refresh-cache")
    public String refreshCache() {
        educationLevelCache.clear();
        initCache();
        return "Cache recarregado: " + educationLevelCache.keySet();
    }
}
