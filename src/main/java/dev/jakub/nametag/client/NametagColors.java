package dev.jakub.nametag.client;

import net.minecraft.entity.Entity;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.entity.passive.AnimalEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.ItemEntity;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;

public class NametagColors {
    
    public static Text getColoredNametag(Entity entity, Text originalText) {
        if (!NametagClient.isColorEnabled()) {
            return originalText;
        }
        
        Formatting color = getEntityColor(entity);
        Text coloredText = originalText.copy().formatted(color);
        
        // Apply gradient effect if enabled
        if (NametagClient.isGradientEnabled()) {
            coloredText = applyGradientEffect(coloredText, color);
        }
        
        return coloredText;
    }
    
    private static Formatting getEntityColor(Entity entity) {
        if (entity instanceof PlayerEntity) {
            return Formatting.AQUA; // Cyan for players
        } else if (entity instanceof AnimalEntity) {
            return Formatting.GREEN; // Green for animals
        } else if (entity instanceof MobEntity) {
            return Formatting.RED; // Red for hostile mobs
        } else if (entity instanceof ItemEntity) {
            return Formatting.YELLOW; // Yellow for items
        } else {
            return Formatting.WHITE; // White for everything else
        }
    }
    
    public static Text createRainbowNametag(Text originalText) {
        if (!NametagClient.isGradientEnabled()) {
            return originalText;
        }
        
        String textString = originalText.getString();
        StringBuilder rainbowText = new StringBuilder();
        
        String[] rainbowColors = {
            "§c", "§6", "§e", "§a", "§b", "§9", "§d", "§5"
        };
        
        for (int i = 0; i < textString.length(); i++) {
            char c = textString.charAt(i);
            String color = rainbowColors[i % rainbowColors.length];
            rainbowText.append(color).append(c);
        }
        
        return Text.literal(rainbowText.toString());
    }
    
    private static Text applyGradientEffect(Text text, Formatting baseColor) {
        // Create a cool gradient effect with multiple styles
        String textString = text.getString();
        StringBuilder gradientText = new StringBuilder();
        
        // Add some special effects
        gradientText.append("§l"); // Bold
        
        for (int i = 0; i < textString.length(); i++) {
            char c = textString.charAt(i);
            Formatting gradientColor = getGradientColor(baseColor, i, textString.length());
            gradientText.append(gradientColor);
            
            // Add italic for some characters to create a wave effect
            if (i % 3 == 0) {
                gradientText.append("§o"); // Italic
            }
            
            gradientText.append(c);
        }
        
        return Text.literal(gradientText.toString());
    }
    
    private static Formatting getGradientColor(Formatting baseColor, int position, int length) {
        // Create a simple gradient by mixing colors
        float ratio = (float) position / length;
        
        if (ratio < 0.33f) {
            return baseColor;
        } else if (ratio < 0.66f) {
            return getLighterColor(baseColor);
        } else {
            return getDarkerColor(baseColor);
        }
    }
    
    private static Formatting getLighterColor(Formatting color) {
        switch (color) {
            case RED: return Formatting.GOLD;
            case GREEN: return Formatting.YELLOW;
            case BLUE: return Formatting.LIGHT_PURPLE;
            case AQUA: return Formatting.WHITE;
            case YELLOW: return Formatting.WHITE;
            default: return color;
        }
    }
    
    private static Formatting getDarkerColor(Formatting color) {
        switch (color) {
            case RED: return Formatting.DARK_RED;
            case GREEN: return Formatting.DARK_GREEN;
            case BLUE: return Formatting.DARK_BLUE;
            case AQUA: return Formatting.DARK_AQUA;
            case YELLOW: return Formatting.GOLD;
            default: return color;
        }
    }
    
    public static boolean shouldRenderShadow() {
        return NametagClient.isShadowEnabled();
    }
    
    public static boolean shouldRenderGradient() {
        return NametagClient.isGradientEnabled();
    }
}
