package com.example.mod;

import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.GuiTextField;
import org.lwjgl.input.Keyboard;

public class GuiAccountManager extends GuiScreen {
    private GuiTextField usernameField;
    private final GuiScreen parentScreen;

    public GuiAccountManager(GuiScreen parentScreen) {
        this.parentScreen = parentScreen;
    }

    @Override
    public void initGui() {
        Keyboard.enableRepeatEvents(true);
        this.buttonList.clear();

        // Buttons
        this.buttonList.add(new GuiButton(1, this.width / 2 - 100, this.height / 4 + 72, "Login Cracked"));
        this.buttonList.add(new GuiButton(3, this.width / 2 - 100, this.height / 4 + 96, "§6Restore Premium"));
        this.buttonList.add(new GuiButton(2, this.width / 2 - 100, this.height / 4 + 120, "Back"));

        // Text Field
        this.usernameField = new GuiTextField(0, this.fontRendererObj, this.width / 2 - 100, 60, 200, 20);
        this.usernameField.setFocused(true);
        this.usernameField.setMaxStringLength(16);
        this.usernameField.setText(this.mc.getSession().getUsername());
    }

    @Override
    public void onGuiClosed() {
        Keyboard.enableRepeatEvents(false);
    }

    @Override
    protected void actionPerformed(GuiButton button) {
        if (button.id == 1) { // Login Cracked
            if (!usernameField.getText().isEmpty()) {
                CrackedLogin.setUsername(usernameField.getText());
            }
        } else if (button.id == 3) { // Restore Premium
            CrackedLogin.restorePremium();
            this.usernameField.setText(this.mc.getSession().getUsername());
        } else if (button.id == 2) { // Back
            this.mc.displayGuiScreen(this.parentScreen);
        }
    }

    @Override
    protected void keyTyped(char typedChar, int keyCode) {
        if (this.usernameField.textboxKeyTyped(typedChar, keyCode)) {
            return;
        }

        if (keyCode == Keyboard.KEY_ESCAPE) {
            this.mc.displayGuiScreen(this.parentScreen);
        }

        if (keyCode == Keyboard.KEY_RETURN) {
            this.actionPerformed((GuiButton) this.buttonList.get(0));
        }
    }

    @Override
    protected void mouseClicked(int mouseX, int mouseY, int mouseButton) {
        super.mouseClicked(mouseX, mouseY, mouseButton);
        this.usernameField.mouseClicked(mouseX, mouseY, mouseButton);
    }

    @Override
    public void updateScreen() {
        this.usernameField.updateCursorCounter();
        super.updateScreen();
    }

    @Override
    public void drawScreen(int mouseX, int mouseY, float partialTicks) {
        this.drawDefaultBackground();
        this.drawCenteredString(this.fontRendererObj, "XBS Account Manager", this.width / 2, 20, 16777215);
        this.drawCenteredString(this.fontRendererObj, "Current: §b" + this.mc.getSession().getUsername(), this.width / 2, 45, 16777215);
        this.usernameField.drawTextBox();
        super.drawScreen(mouseX, mouseY, partialTicks);
    }
}
