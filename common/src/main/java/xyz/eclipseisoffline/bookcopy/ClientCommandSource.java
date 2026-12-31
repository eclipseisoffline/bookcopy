package xyz.eclipseisoffline.bookcopy;

import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.builder.RequiredArgumentBuilder;
import net.minecraft.ChatFormatting;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.commands.suggestions.SuggestionContext;
import net.minecraft.network.chat.Component;

import java.util.Objects;

public interface ClientCommandSource extends SuggestionContext {

    default void sendFeedback(Component message) {
        getLocalPlayer().sendSystemMessage(message);
    }

    default void sendError(Component message) {
        sendFeedback(Component.empty().append(message).withStyle(ChatFormatting.RED));
    }

    default LocalPlayer getLocalPlayer() {
        return (LocalPlayer) Objects.requireNonNull(entity(), "player must not be null");
    }

    static LiteralArgumentBuilder<ClientCommandSource> literal(String literal) {
        return LiteralArgumentBuilder.literal(literal);
    }

    static <T> RequiredArgumentBuilder<ClientCommandSource, T> argument(String argument, ArgumentType<T> type) {
        return RequiredArgumentBuilder.argument(argument, type);
    }
}
