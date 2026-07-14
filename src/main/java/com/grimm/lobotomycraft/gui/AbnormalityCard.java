package com.grimm.lobotomycraft.gui;

import com.grimm.lobotomycraft.abnormality.Abnormality;
import com.mojang.blaze3d.matrix.MatrixStack;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.AbstractGui;
import net.minecraft.client.gui.FontRenderer;

public class AbnormalityCard {

    private final Abnormality abnormality;
    private final int x;
    private final int y;
    private final int width;
    private final int height;

    public AbnormalityCard(
            Abnormality abnormality,
            int x,
            int y,
            int width,
            int height
    ) {
        this.abnormality = abnormality;
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
    }

    public void render(MatrixStack matrixStack) {
        renderBackground(matrixStack);
        renderBorder(matrixStack);
        renderCode(matrixStack);
        renderSelectText(matrixStack);
    }

    private void renderBackground(MatrixStack matrixStack) {
        AbstractGui.fill(
                matrixStack,
                x,
                y,
                x + width,
                y + height,
                0xCC111111
        );
    }

    private void renderBorder(MatrixStack matrixStack) {
        int borderColor = 0xFFFFFFFF;
        int borderThickness = 2;

        AbstractGui.fill(
                matrixStack,
                x,
                y,
                x + width,
                y + borderThickness,
                borderColor
        );

        AbstractGui.fill(
                matrixStack,
                x,
                y + height - borderThickness,
                x + width,
                y + height,
                borderColor
        );

        AbstractGui.fill(
                matrixStack,
                x,
                y,
                x + borderThickness,
                y + height,
                borderColor
        );

        AbstractGui.fill(
                matrixStack,
                x + width - borderThickness,
                y,
                x + width,
                y + height,
                borderColor
        );
    }

    private void renderCode(MatrixStack matrixStack) {
        FontRenderer font = Minecraft.getInstance().font;
        String code = abnormality.getCode();

        float textX = x + (width - font.width(code)) / 2f;
        float textY = y + 18;

        font.draw(
                matrixStack,
                code,
                textX,
                textY,
                0xFFFFFF
        );
    }

    private void renderSelectText(MatrixStack matrixStack) {
        FontRenderer font = Minecraft.getInstance().font;
        String selectText = "SELECT";

        float textX = x + (width - font.width(selectText)) / 2f;
        float textY = y + height - 20;

        font.draw(
                matrixStack,
                selectText,
                textX,
                textY,
                0xFFFFFF
        );
    }

    public Abnormality getAbnormality() {
        return abnormality;
    }
}