package com.titanworkshop;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.options.controls.KeyBindsScreen;
import net.minecraft.network.chat.Component;

public class TitanConfigScreen extends Screen {
    private final Screen parent;

    public TitanConfigScreen(Screen parent) {
        super(Component.translatable("config.titanworkshop.title"));
        this.parent = parent;
    }

    @Override
    protected void init() {
        TitanConfig config = TitanConfig.INSTANCE;
        int x = width / 2 - 100;

        addRenderableWidget(Button.builder(steeringText(), button -> {
            config.cameraSteering = !config.cameraSteering;
            button.setMessage(steeringText());
        }).bounds(x, 50, 200, 20).build());

        addRenderableWidget(Button.builder(speedText(), button -> {
            config.driveSpeed = config.driveSpeed >= 150 ? 50 : config.driveSpeed + 25;
            button.setMessage(speedText());
        }).bounds(x, 75, 200, 20).build());

        addRenderableWidget(Button.builder(turnText(), button -> {
            config.turnSpeed = config.turnSpeed >= 8 ? 2 : config.turnSpeed + 2;
            button.setMessage(turnText());
        }).bounds(x, 100, 200, 20).build());

        addRenderableWidget(Button.builder(Component.translatable("config.titanworkshop.keys"),
                button -> minecraft.setScreen(new KeyBindsScreen(this, minecraft.options)))
                .bounds(x, 125, 200, 20).build());

        addRenderableWidget(Button.builder(Component.translatable("gui.done"), button -> onClose())
                .bounds(x, 160, 200, 20).build());
    }

    private Component steeringText() {
        return Component.translatable(TitanConfig.INSTANCE.cameraSteering
                ? "config.titanworkshop.steering.camera" : "config.titanworkshop.steering.keys");
    }

    private Component speedText() {
        return Component.translatable("config.titanworkshop.drive_speed", TitanConfig.INSTANCE.driveSpeed);
    }

    private Component turnText() {
        return Component.translatable("config.titanworkshop.turn_speed", TitanConfig.INSTANCE.turnSpeed);
    }

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float delta) {
        super.render(graphics, mouseX, mouseY, delta);
        graphics.drawCenteredString(font, title, width / 2, 25, 0xFFFFFFFF);
    }

    @Override
    public void onClose() {
        TitanConfig.INSTANCE.save();
        minecraft.setScreen(parent);
    }
}
