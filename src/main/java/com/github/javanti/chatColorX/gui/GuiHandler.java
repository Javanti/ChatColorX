package com.github.javanti.chatColorX.gui;

import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.inventory.InventoryDragEvent;
import org.bukkit.event.inventory.InventoryOpenEvent;

public interface GuiHandler {
    void onOpen(InventoryOpenEvent event);
    void onClick(InventoryClickEvent event);
    void onDrag(InventoryDragEvent event);
}
