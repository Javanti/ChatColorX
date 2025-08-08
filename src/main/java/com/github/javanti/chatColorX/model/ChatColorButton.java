package com.github.javanti.chatColorX.model;

import lombok.Getter;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import org.bukkit.inventory.ItemStack;


import java.util.Objects;

@RequiredArgsConstructor
@Getter
public class ChatColorButton {
    private final @NonNull ItemStack icon;
    private final @NonNull ChatColorProperties colorProperties;
    private final int slot;

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        ChatColorButton that = (ChatColorButton) o;
        return Objects.equals(colorProperties, that.colorProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(colorProperties);
    }
}
