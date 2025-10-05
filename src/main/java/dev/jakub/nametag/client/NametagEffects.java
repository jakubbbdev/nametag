package dev.jakub.nametag.client;

import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.text.Text;

public class NametagEffects {
    
    public static void renderGlowEffect(Text text, MatrixStack matrices, VertexConsumerProvider vertexConsumers, 
                                       float x, float y, int light) {
        if (!NametagClient.isGradientEnabled()) {
            return;
        }
        matrices.push();

        for (int i = 0; i < 3; i++) {
            matrices.translate(0.1, 0.1, 0);
        }
        
        matrices.pop();
    }
    
    public static Text addRainbowEffect(Text originalText) {
        if (!NametagClient.isGradientEnabled()) {
            return originalText;
        }
        
        String textString = originalText.getString();
        StringBuilder rainbowText = new StringBuilder();
        
        String[] rainbowColors = {
            "§c", "§6", "§e", "§a", "§b", "§9", "§d"
        };
        
        for (int i = 0; i < textString.length(); i++) {
            char c = textString.charAt(i);
            String color = rainbowColors[i % rainbowColors.length];
            rainbowText.append(color).append(c);
        }
        
        return Text.literal(rainbowText.toString());
    }
    
    public static Text addPulseEffect(Text originalText) {
        if (!NametagClient.isGradientEnabled()) {
            return originalText;
        }

        String textString = originalText.getString();
        StringBuilder pulseText = new StringBuilder();
        
        for (int i = 0; i < textString.length(); i++) {
            char c = textString.charAt(i);
            if (i % 2 == 0) {
                pulseText.append("§l"); // Bold
            }
            pulseText.append(c);
        }
        
        return Text.literal(pulseText.toString());
    }
}
