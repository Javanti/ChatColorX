package com.github.javanti.chatColorX.gui;

import lombok.*;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.inventory.ItemStack;

import java.util.function.Consumer;

@RequiredArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class GuiButton {
    private final int slot;
    private final @NonNull ItemStack icon;
    private Consumer<InventoryClickEvent> action;
}
