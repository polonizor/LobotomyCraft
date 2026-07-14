package com.grimm.lobotomycraft.screen;

import com.grimm.lobotomycraft.LobotomyCraft;
import com.grimm.lobotomycraft.abnormality.Abnormality;
import com.grimm.lobotomycraft.abnormality.ExtractionManager;
import com.grimm.lobotomycraft.gui.AbnormalityCard;
import com.grimm.lobotomycraft.gui.ExtractionLoadingSequence;
import com.grimm.lobotomycraft.menu.ExtractionMenu;
import com.mojang.blaze3d.matrix.MatrixStack;
import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.AbstractGui;
import net.minecraft.client.gui.screen.inventory.ContainerScreen;
import net.minecraft.client.gui.widget.button.Button;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.StringTextComponent;

import java.util.ArrayList;
import java.util.List;

public class ExtractionScreen extends ContainerScreen<ExtractionMenu> {

    private static final ResourceLocation BACKGROUND =
            new ResourceLocation(
                    LobotomyCraft.MOD_ID,
                    "textures/gui/extraction_terminal.png"
            );

    private static final int TRANSITION_DURATION_TICKS = 8;

    private final List<AbnormalityCard> cards = new ArrayList<>();

    private ScreenState state = ScreenState.LOADING;
    private ExtractionLoadingSequence loadingSequence;

    private int transitionTicks;
    private Button closeButton;

    private enum ScreenState {
        LOADING,
        TRANSITION,
        READY
    }

    public ExtractionScreen(
            ExtractionMenu menu,
            PlayerInventory inventory,
            ITextComponent title
    ) {
        super(menu, inventory, title);
    }

    @Override
    protected void init() {
        super.init();

        state = ScreenState.LOADING;
        transitionTicks = 0;
        cards.clear();

        List<Abnormality> choices =
                ExtractionManager.createExtractionChoices();

        loadingSequence = new ExtractionLoadingSequence(choices);

        int startX = this.width / 2 - 210;
        int cardY = this.height / 2 - 70;

        for (int i = 0; i < choices.size(); i++) {
            cards.add(
                    new AbnormalityCard(
                            choices.get(i),
                            startX + i * 145,
                            cardY,
                            120,
                            170
                    )
            );
        }

        int buttonWidth = 100;
        int buttonHeight = 20;
        int buttonX = (this.width - buttonWidth) / 2;
        int buttonY = this.height - 35;

        closeButton = this.addButton(
                new Button(
                        buttonX,
                        buttonY,
                        buttonWidth,
                        buttonHeight,
                        new StringTextComponent("Close"),
                        button -> this.onClose()
                )
        );

        closeButton.visible = false;
    }

    @Override
    public void tick() {
        super.tick();

        if (state == ScreenState.LOADING) {
            loadingSequence.tick();

            if (loadingSequence.isFinished()) {
                state = ScreenState.TRANSITION;
                transitionTicks = 0;
            }

        } else if (state == ScreenState.TRANSITION) {
            transitionTicks++;

            if (transitionTicks >= TRANSITION_DURATION_TICKS) {
                state = ScreenState.READY;
                closeButton.visible = true;
            }
        }
    }

    @Override
    public void render(
            MatrixStack matrixStack,
            int mouseX,
            int mouseY,
            float partialTicks
    ) {
        this.renderBackground(matrixStack);

        super.render(matrixStack, mouseX, mouseY, partialTicks);

        if (state == ScreenState.LOADING) {
            renderTerminal(matrixStack);
        }

        if (state == ScreenState.READY) {
            for (AbnormalityCard card : cards) {
                card.render(matrixStack);
            }
        }

        this.renderTooltip(matrixStack, mouseX, mouseY);
    }

    private void renderTerminal(MatrixStack matrixStack) {
        int textX = 20;
        int textY = 20;

        for (String line : loadingSequence.getVisibleLines()) {
            this.font.draw(
                    matrixStack,
                    line,
                    textX,
                    textY,
                    0xFFDDDDDD
            );

            textY += 12;
        }
    }

    @Override
    protected void renderBg(
            MatrixStack matrixStack,
            float partialTicks,
            int mouseX,
            int mouseY
    ) {
        // El terminal CMD se muestra sobre una pantalla completamente negra.
        AbstractGui.fill(
                matrixStack,
                0,
                0,
                this.width,
                this.height,
                0xFF000000
        );

        if (state == ScreenState.LOADING) {
            return;
        }

        Minecraft.getInstance()
                .getTextureManager()
                .bind(BACKGROUND);

        if (state == ScreenState.TRANSITION) {
            float alpha =
                    (transitionTicks + partialTicks)
                            / TRANSITION_DURATION_TICKS;

            alpha = Math.min(alpha, 1.0F);

            RenderSystem.enableBlend();
            RenderSystem.defaultBlendFunc();
            RenderSystem.color4f(1.0F, 1.0F, 1.0F, alpha);

            drawTerminalBackground(matrixStack);

            RenderSystem.color4f(1.0F, 1.0F, 1.0F, 1.0F);
            RenderSystem.disableBlend();

            return;
        }

        drawTerminalBackground(matrixStack);
    }

    private void drawTerminalBackground(MatrixStack matrixStack) {
        blit(
                matrixStack,
                0,
                0,
                0,
                0,
                this.width,
                this.height,
                this.width,
                this.height
        );
    }

    @Override
    protected void renderLabels(
            MatrixStack matrixStack,
            int mouseX,
            int mouseY
    ) {
        // Oculta los textos vanilla del menú.
    }
}