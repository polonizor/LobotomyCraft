package com.grimm.lobotomycraft.abnormality;

public abstract class Abnormality {

    private final String code;
    private final String name;
    private final RiskLevel riskLevel;

    protected Abnormality(
            String code,
            String name,
            RiskLevel riskLevel
    ) {
        this.code = code;
        this.name = name;
        this.riskLevel = riskLevel;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public RiskLevel getRiskLevel() {
        return riskLevel;
    }

}