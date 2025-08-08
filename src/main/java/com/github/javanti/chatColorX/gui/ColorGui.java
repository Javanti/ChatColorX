package com.github.javanti.chatColorX.gui;


import com.github.javanti.chatColorX.config.ChatColorConfig;
import com.github.javanti.chatColorX.config.ChatColorDataConfig;
import com.github.javanti.chatColorX.model.ChatColorButton;
import com.github.javanti.chatColorX.util.ColorUtilities;
import lombok.NonNull;
import org.bukkit.Bukkit;
import org.bukkit.event.inventory.InventoryOpenEvent;
import org.bukkit.inventory.Inventory;
import org.jetbrains.annotations.NotNull;

import java.util.List;

public class ColorGui extends InventoryGui {
    private final Inventory inventory;
    @NotNull
    private final ChatColorConfig config;
    @NotNull
    private final ChatColorDataConfig dataConfig;

    public ColorGui(@NonNull String title, int size, @NotNull ChatColorConfig config, @NotNull ChatColorDataConfig dataConfig){
        this.config = config;
        this.dataConfig = dataConfig;
        this.inventory = Bukkit.createInventory(null,size, ColorUtilities.toColorText(title));
    }

    @Override
    public @NonNull Inventory getInventory() {
        return inventory;
    }

    @Override
    public void onOpen(InventoryOpenEvent openEvent) {
        GuiButton resetButton = config.getResetButton();
        GuiButton customColorButton = config.getCustomColorButton();
        List<ChatColorButton> colorButtons = config.getColorButtons();
        GuiButton stateButton = config.getStateButton();
        resetButton.setAction(event -> {
            dataConfig.resetColors(openEvent.getPlayer().getUniqueId());
            event.getWhoClicked().closeInventory();
            event.getWhoClicked().sendMessage(config.getText("color-reset"));
        });
        registerButton(resetButton);

        customColorButton.setAction(event -> {
            event.getWhoClicked().sendMessage(config.getText("write-colors"));
            event.getWhoClicked().closeInventory();
        });
        registerButton(customColorButton);



        for (ChatColorButton colorButton : colorButtons) {
            GuiButton guiButton = new GuiButton(colorButton.getSlot(),colorButton.getIcon());
            guiButton.setAction(event -> {
                dataConfig.setColor(colorButton.getColorProperties(),event.getWhoClicked().getUniqueId());
                event.getWhoClicked().closeInventory();
                event.getWhoClicked().sendMessage(config.getText("color-changed"));
            });
            registerButton(guiButton);
        }
    }
}
