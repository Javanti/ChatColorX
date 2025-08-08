package com.github.javanti.chatColorX.model;

import lombok.Getter;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;

import java.util.List;
import java.util.Objects;
import java.util.UUID;

@RequiredArgsConstructor
@Getter
public class ChatColorData {
    private final @NonNull UUID playerUuid;
    private final @NonNull List<String> colorIds;
    private final @NonNull String customColor;

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        ChatColorData that = (ChatColorData) o;
        return Objects.equals(playerUuid, that.playerUuid);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(playerUuid);
    }
}
