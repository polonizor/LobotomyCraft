package com.grimm.lobotomycraft.abnormality;

import com.grimm.lobotomycraft.abnormality.zayin.OneSin;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class AbnormalityRegistry {

    private static final List<Abnormality> ABNORMALITIES = new ArrayList<>();

    public static final Abnormality ONE_SIN = register(new OneSin());

    private AbnormalityRegistry() {
    }

    private static Abnormality register(Abnormality abnormality) {
        ABNORMALITIES.add(abnormality);
        return abnormality;
    }

    public static List<Abnormality> getAll() {
        return Collections.unmodifiableList(ABNORMALITIES);
    }
}