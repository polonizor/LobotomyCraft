package com.grimm.lobotomycraft.gui;

import com.grimm.lobotomycraft.abnormality.Abnormality;
import com.grimm.lobotomycraft.abnormality.RiskLevel;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ExtractionLoadingSequence {

    /*
     * Minecraft funciona normalmente a 20 ticks por segundo.
     *
     * Cada comprobación tarda 5 ticks:
     * aproximadamente 0,25 segundos.
     */
    private static final int STEP_DURATION_TICKS = 5;

    /*
     * Pausa adicional después de terminar la secuencia,
     * antes de mostrar las tarjetas.
     */
    private static final int FINAL_DELAY_TICKS = 12;

    private final List<TerminalStep> steps;

    private int elapsedTicks;

    public ExtractionLoadingSequence(List<Abnormality> choices) {
        this.steps = createSequence(choices);
        this.elapsedTicks = 0;
    }

    /**
     * Se ejecutará una vez por tick mientras la pantalla esté abierta.
     */
    public void tick() {
        elapsedTicks++;
    }

    /**
     * Devuelve las líneas que deberían verse actualmente.
     */
    public List<String> getVisibleLines() {
        List<String> visibleLines = new ArrayList<>();

        visibleLines.add("LOBOTOMY CORPORATION");
        visibleLines.add("Extraction Terminal v1.4.3");
        visibleLines.add("");

        int currentStepIndex = elapsedTicks / STEP_DURATION_TICKS;

        for (int i = 0; i < steps.size(); i++) {
            TerminalStep step = steps.get(i);

            if (i < currentStepIndex) {
                visibleLines.add(step.getCompletedLine());
            } else if (i == currentStepIndex) {
                visibleLines.add(step.getRunningLine());
                break;
            } else {
                break;
            }
        }

        return Collections.unmodifiableList(visibleLines);
    }

    /**
     * Indica cuándo debe desaparecer el terminal
     * y mostrarse la selección de anormalidades.
     */
    public boolean isFinished() {
        int sequenceDuration = steps.size() * STEP_DURATION_TICKS;

        return elapsedTicks >= sequenceDuration + FINAL_DELAY_TICKS;
    }

    /**
     * Permite reiniciar la secuencia si más adelante
     * queremos reutilizarla.
     */
    public void reset() {
        elapsedTicks = 0;
    }

    private List<TerminalStep> createSequence(
            List<Abnormality> choices
    ) {
        List<TerminalStep> sequence = new ArrayList<>();

        sequence.add(new TerminalStep(
                "Booting Extraction Module...",
                "OK"
        ));

        sequence.add(new TerminalStep(
                "Loading System Configuration...",
                "COMPLETE"
        ));

        sequence.add(new TerminalStep(
                "Establishing connection...",
                "VERIFIED"
        ));

        sequence.add(new TerminalStep(
                "Authenticating Operator...",
                "AUTHORIZED"
        ));

        sequence.add(new TerminalStep(
                "Synchronizing Cogito...",
                "SYNCHRONIZED"
        ));

        sequence.add(new TerminalStep(
                "Accessing abnormality database...",
                "AUTHORIZED"
        ));

        sequence.add(new TerminalStep(
                "Reading containment records...",
                "COMPLETE"
        ));

        sequence.add(new TerminalStep(
                "Verifying energy output...",
                "COMPLETE"
        ));

        sequence.add(new TerminalStep(
                "Scanning neural interface...",
                "COMPLETE"
        ));

        sequence.add(new TerminalStep(
                "Calculating extraction candidates...",
                "COMPLETE"
        ));

        addRiskMessages(sequence, getHighestRisk(choices));

        sequence.add(new TerminalStep(
                "Decrypting candidate files...",
                "COMPLETE"
        ));

        sequence.add(new TerminalStep(
                "Preparing extraction selection...",
                "READY"
        ));

        return sequence;
    }

    private void addRiskMessages(
            List<TerminalStep> sequence,
            RiskLevel highestRisk
    ) {
        switch (highestRisk) {
            case ALEPH:
                sequence.add(new TerminalStep(
                        "Processing candidate signatures...",
                        "ERROR"
                ));

                sequence.add(new TerminalStep(
                        "Retrying candidate analysis...",
                        "COMPLETE"
                ));

                sequence.add(new TerminalStep(
                        "Unknown energy signature detected...",
                        "WARNING"
                ));

                sequence.add(new TerminalStep(
                        "Escalating containment protocols...",
                        "COMPLETE"
                ));

                sequence.add(new TerminalStep(
                        "Operator discretion advised...",
                        "ACKNOWLEDGED"
                ));
                break;

            case WAW:
                sequence.add(new TerminalStep(
                        "High-energy signature detected...",
                        "WARNING"
                ));

                sequence.add(new TerminalStep(
                        "Reinforcing containment protocols...",
                        "COMPLETE"
                ));
                break;

            case HE:
                sequence.add(new TerminalStep(
                        "Elevated energy output detected...",
                        "CAUTION"
                ));
                break;

            case TETH:
                sequence.add(new TerminalStep(
                        "Minor energy irregularity detected...",
                        "LOGGED"
                ));
                break;

            case ZAYIN:
            default:
                sequence.add(new TerminalStep(
                        "Energy output within standard parameters...",
                        "ACCEPTED"
                ));
                break;
        }
    }

    private RiskLevel getHighestRisk(
            List<Abnormality> choices
    ) {
        RiskLevel highestRisk = RiskLevel.ZAYIN;

        for (Abnormality abnormality : choices) {
            if (abnormality.getRiskLevel().ordinal()
                    > highestRisk.ordinal()) {

                highestRisk = abnormality.getRiskLevel();
            }
        }

        return highestRisk;
    }

    /**
     * Representa una comprobación del terminal.
     *
     * Primero aparece:
     * > Establishing connection...
     *
     * Después se actualiza a:
     * > Establishing connection... VERIFIED
     */
    private static class TerminalStep {

        private final String message;
        private final String result;

        private TerminalStep(
                String message,
                String result
        ) {
            this.message = message;
            this.result = result;
        }

        private String getRunningLine() {
            return "> " + message;
        }

        private String getCompletedLine() {
            return "> " + message + " " + result;
        }
    }
}