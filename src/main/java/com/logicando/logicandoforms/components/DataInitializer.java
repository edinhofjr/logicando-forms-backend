package com.logicando.logicandoforms.components;

import com.logicando.logicandoforms.entities.EducationLevel;
import com.logicando.logicandoforms.enums.EducationLevelEnum;
import com.logicando.logicandoforms.repositories.EducationLevelRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {

    @Autowired
    private EducationLevelRepository repository;

    @Override
    public void run(String... args) throws Exception {
        if (repository.count() == 0) {
            repository.save(new EducationLevel(EducationLevelEnum.FUNDAMENTAL));
            repository.save(new EducationLevel(EducationLevelEnum.MEDIO));
            repository.save(new EducationLevel(EducationLevelEnum.SUPERIOR));
        }
    }
}
