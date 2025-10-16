package com.logicando.logicandoforms.entities;

import jakarta.persistence.*;
import jakarta.validation.constraints.Size;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Entity
@Table(name = "answer")
@Getter
@Setter
public class Answer {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    protected Answer() {
    }

    @ManyToOne
    @JoinColumn(name = "education_level_id")
    private EducationLevel educationLevel;

    @ElementCollection
    @CollectionTable(name = "answer_array", joinColumns = @JoinColumn(name = "answer_id"))
    @Column(name = "answer_value")
    @Size(min = 6, max = 6, message = "O vetor deve conter exatamente 6 inteiros")
    private List<Integer> answers;

    public Answer(EducationLevel educationLevel, List<Integer> answers) {
        this.educationLevel = educationLevel;
        this.answers = answers;
    }
    public Answer(Long id, EducationLevel educationLevel, List<Integer> answerArray) {
        this.id = id;
        this.educationLevel = educationLevel;
        this.answers = answerArray;
    }


}
