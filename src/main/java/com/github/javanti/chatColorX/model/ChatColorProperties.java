package com.github.javanti.chatColorX.model;

import lombok.Getter;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;

import java.util.List;
import java.util.Objects;

@RequiredArgsConstructor
@Getter
public class ChatColorProperties {
    private final @NonNull String id;
    private final @NonNull String color;
    private final @NonNull String permission;
    private final @NonNull String permissionMessage;
    private final @NonNull List<String> replaceColors;

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        ChatColorProperties that = (ChatColorProperties) o;
        return Objects.equals(id, that.id);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }
}
