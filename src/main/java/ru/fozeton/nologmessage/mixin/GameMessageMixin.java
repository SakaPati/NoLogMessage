package ru.fozeton.nologmessage.mixin;

import net.minecraft.client.network.message.MessageHandler;
import net.minecraft.text.Text;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

import java.time.Instant;

@Mixin(MessageHandler.class)
public class GameMessageMixin {
    @Redirect(method = "onGameMessage", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/network/message/MessageHandler;addToChatLog(Lnet/minecraft/text/Text;Ljava/time/Instant;)V"))
    public void chatLog(MessageHandler instance, Text message, Instant timestamp) {
        // We don't add anything
    }
}
