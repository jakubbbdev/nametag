package dev.jakub.nametag.client;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.entity.Entity;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.entity.passive.AnimalEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.ItemEntity;
import net.minecraft.text.Text;
import net.minecraft.util.math.Box;

import java.util.List;

public class NametagOverlay {
    
    public static void renderNametagInfo(DrawContext context, MinecraftClient client) {
        if (!NametagClient.isNametagsVisible()) {
            return;
        }

        if (client.player == null || client.world == null) return;
        
        Box searchBox = client.player.getBoundingBox().expand(10.0);
        List<Entity> entities = client.world.getOtherEntities(client.player, searchBox);
        
        int yOffset = 10;
        
        for (Entity entity : entities) {
            if (entity.distanceTo(client.player) <= 10.0) {
                String entityName = entity.getName().getString();
                String entityType = getEntityType(entity);
                String entityColor = getEntityColorCode(entity);

                Text nametagText = createNametagText(entityName, entityType, entityColor);

                context.drawText(client.textRenderer, nametagText, 10, yOffset, 0xFFFFFF, true);
                yOffset += 12;

                if (yOffset > 200) break;
            }
        }
    }
    
    private static String getEntityType(Entity entity) {
        if (entity instanceof PlayerEntity) {
            return "Player";
        } else if (entity instanceof AnimalEntity) {
            return "Animal";
        } else if (entity instanceof MobEntity) {
            return "Mob";
        } else if (entity instanceof ItemEntity) {
            return "Item";
        } else {
            return "Entity";
        }
    }
    
    private static String getEntityColorCode(Entity entity) {
        if (entity instanceof PlayerEntity) {
            return "§b"; // Cyan
        } else if (entity instanceof AnimalEntity) {
            return "§a"; // Green
        } else if (entity instanceof MobEntity) {
            return "§c"; // Red
        } else if (entity instanceof ItemEntity) {
            return "§e"; // Yellow
        } else {
            return "§f"; // White
        }
    }
    
    private static Text createNametagText(String name, String type, String color) {
        StringBuilder text = new StringBuilder();
        
        if (NametagClient.isGradientEnabled()) {
            // Create rainbow effect
            String[] rainbowColors = {"§c", "§6", "§e", "§a", "§b", "§9", "§d", "§5"};
            for (int i = 0; i < name.length(); i++) {
                text.append(rainbowColors[i % rainbowColors.length]).append(name.charAt(i));
            }
        } else if (NametagClient.isColorEnabled()) {
            text.append(color).append(name);
        } else {
            text.append("§f").append(name);
        }
        
        text.append(" §7(").append(type).append(")");
        
        if (NametagClient.isShadowEnabled()) {
            text.append(" §8[Shadow]");
        }
        
        return Text.literal(text.toString());
    }
}
