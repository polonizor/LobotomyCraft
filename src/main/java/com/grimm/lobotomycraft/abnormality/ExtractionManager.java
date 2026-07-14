package com.grimm.lobotomycraft.abnormality;

import java.util.ArrayList;
import java.util.List;

public final class ExtractionManager {

    public static final int MAX_EXTRACTION_CHOICES = 3;

    private ExtractionManager() {
    }

    public static List<Abnormality> createExtractionChoices() {
        List<Abnormality> choices = new ArrayList<>();

        choices.add(AbnormalityRegistry.ONE_SIN);

        return choices;
    }
}