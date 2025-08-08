package com.github.javanti.chatColorX.gui;

import lombok.NonNull;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.inventory.InventoryDragEvent;
import org.bukkit.inventory.Inventory;

import java.util.HashMap;
import java.util.Map;

public abstract class InventoryGui implements GuiHandler{
    private final Map<Integer, GuiButton> buttons = new HashMap<>();

    public void registerButton(GuiButton button){
        buttons.put(button.getSlot(), button);
    }

    @Override
    public void onClick(InventoryClickEvent event) {
        GuiButton button = buttons.get(event.getRawSlot());
        if(button != null) button.getAction().accept(event);
    }


    @Override
    public void onDrag(InventoryDragEvent event) {
        event.setCancelled(true);
    }

    public abstract @NonNull Inventory getInventory();
}
