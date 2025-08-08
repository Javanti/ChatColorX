package com.github.javanti.chatColorX.gui;

import org.bukkit.entity.Player;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.inventory.InventoryDragEvent;
import org.bukkit.event.inventory.InventoryOpenEvent;
import org.bukkit.inventory.Inventory;

import java.util.HashMap;
import java.util.Map;

public class GuiManager {

    private final Map<Inventory,GuiHandler> handlers = new HashMap<>();

    public void open(InventoryGui gui, Player player){
        handlers.put(gui.getInventory(), gui);
        player.openInventory(gui.getInventory());
    }

    public void onOpen(InventoryOpenEvent event) {
        GuiHandler handler = handlers.get(event.getInventory());
        if(handler != null) handler.onOpen(event);
    }

    public void onClick(InventoryClickEvent event) {
        GuiHandler handler = handlers.get(event.getInventory());
        if(handler != null) handler.onClick(event);
    }

    public void onDrag(InventoryDragEvent event){
        GuiHandler handler = handlers.get(event.getInventory());
        if(handler != null) handler.onDrag(event);
    }

    public void onClose(InventoryOpenEvent event){
        handlers.remove(event.getInventory());
    }
}
