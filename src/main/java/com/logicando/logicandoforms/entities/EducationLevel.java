package com.logicando.logicandoforms.entities;

import com.logicando.logicandoforms.enums.EducationLevelEnum;
import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name="education_level")
public class EducationLevel {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, unique = true)
    private EducationLevelEnum educationLevel;

    public EducationLevel() {}

    public EducationLevel(EducationLevelEnum educationLevel) {
        this.educationLevel = educationLevel;
    }

    public EducationLevelEnum getEducationLevel() {
        return educationLevel;
    }
}
