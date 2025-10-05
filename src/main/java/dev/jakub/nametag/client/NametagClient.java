package dev.jakub.nametag.client;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import net.minecraft.text.Text;
import org.lwjgl.glfw.GLFW;

import java.io.*;
import java.util.Properties;

public class NametagClient implements ClientModInitializer {

    private static KeyBinding toggleNametagsKey;
    private static KeyBinding toggleColorsKey;
    private static KeyBinding toggleEffectsKey;
    private static KeyBinding toggleRainbowKey;
    private static boolean nametagsVisible = true;

    private static boolean colorEnabled = true;
    private static boolean shadowEnabled = true;
    private static boolean gradientEnabled = false;
    
    private static final File CONFIG_DIR = new File("config");
    private static final File CONFIG_FILE = new File(CONFIG_DIR, "nametag.properties");

    @Override
    public void onInitializeClient() {
        // Load configuration
        loadConfig();
        
        // Register keybinds (user can change in Minecraft settings)
        toggleNametagsKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.nametag.toggle",
                InputUtil.Type.KEYSYM,
                GLFW.GLFW_KEY_F4,
                "category.nametag.general"
        ));
        
        toggleColorsKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.nametag.colors",
                InputUtil.Type.KEYSYM,
                GLFW.GLFW_KEY_F5,
                "category.nametag.general"
        ));
        
        toggleEffectsKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.nametag.effects",
                InputUtil.Type.KEYSYM,
                GLFW.GLFW_KEY_F6,
                "category.nametag.general"
        ));
        
        toggleRainbowKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.nametag.rainbow",
                InputUtil.Type.KEYSYM,
                GLFW.GLFW_KEY_F7,
                "category.nametag.general"
        ));
        

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            boolean configChanged = false;
            
            if (toggleNametagsKey.wasPressed()) {
                nametagsVisible = !nametagsVisible;
                configChanged = true;
                
                if (client.player != null) {
                    String status = nametagsVisible ? "visible" : "hidden";
                    client.player.sendMessage(
                            Text.literal("§fNametags: §" +
                                    (nametagsVisible ? "a" : "c") + status.toUpperCase()),
                            true
                    );
                }
            }
            
            if (toggleColorsKey.wasPressed()) {
                colorEnabled = !colorEnabled;
                configChanged = true;
                
                if (client.player != null) {
                    String status = colorEnabled ? "enabled" : "disabled";
                    Text message = Text.literal("§fNametag Colors: §" +
                            (colorEnabled ? "a" : "c") + status.toUpperCase() + 
                            " §7| §ePlayers: §bCyan §7| §eMobs: §cRed §7| §eAnimals: §aGreen");
                    client.player.sendMessage(message, true);
                }
            }
            
            if (toggleEffectsKey.wasPressed()) {
                shadowEnabled = !shadowEnabled;
                gradientEnabled = !gradientEnabled;
                configChanged = true;
                
                if (client.player != null) {
                    String shadowStatus = shadowEnabled ? "ON" : "OFF";
                    String gradientStatus = gradientEnabled ? "ON" : "OFF";
                    client.player.sendMessage(
                            Text.literal("§fEffects - Shadows: §" +
                                    (shadowEnabled ? "a" : "c") + shadowStatus +
                                    " §7| Gradients: §" + (gradientEnabled ? "a" : "c") + gradientStatus),
                            true
                    );
                }
            }
            
            if (toggleRainbowKey.wasPressed()) {
                gradientEnabled = !gradientEnabled;
                configChanged = true;
                
                if (client.player != null) {
                    String status = gradientEnabled ? "ON" : "OFF";
                    Text rainbowMessage = Text.literal("§f§lRainbow Nametags: §" +
                            (gradientEnabled ? "a" : "c") + status.toUpperCase() + 
                            " §7| §cR§6a§ei§an§bb§9o§dw §5Mode!");
                    client.player.sendMessage(rainbowMessage, true);

                    if (gradientEnabled) {
                        client.player.sendMessage(Text.literal("§7Demo: §cP§6l§ea§ay§be§9r§dN§5a§cm§6e"), true);
                        client.player.sendMessage(Text.literal("§7Demo: §aA§en§bi§cm§da§el"), true);
                        client.player.sendMessage(Text.literal("§7Demo: §cM§6o§eb§aN§ba§9m§de"), true);
                    }
                }
            }

            if (configChanged) {
                saveConfig();
            }
        });
    }
    
    private static void loadConfig() {
        if (!CONFIG_FILE.exists()) {
            saveConfig();
            return;
        }
        
        Properties props = new Properties();
        try (FileInputStream fis = new FileInputStream(CONFIG_FILE)) {
            props.load(fis);
            nametagsVisible = Boolean.parseBoolean(props.getProperty("nametags.visible", "true"));
            colorEnabled = Boolean.parseBoolean(props.getProperty("nametags.colors", "true"));
            shadowEnabled = Boolean.parseBoolean(props.getProperty("nametags.shadows", "true"));
            gradientEnabled = Boolean.parseBoolean(props.getProperty("nametags.gradients", "false"));
        } catch (IOException e) {
            System.err.println("Failed to load nametag config: " + e.getMessage());
        }
    }
    
    private static void saveConfig() {
        if (!CONFIG_DIR.exists()) {
            CONFIG_DIR.mkdirs();
        }
        
        Properties props = new Properties();
        props.setProperty("nametags.visible", String.valueOf(nametagsVisible));
        props.setProperty("nametags.colors", String.valueOf(colorEnabled));
        props.setProperty("nametags.shadows", String.valueOf(shadowEnabled));
        props.setProperty("nametags.gradients", String.valueOf(gradientEnabled));
        props.setProperty("config.version", "1.0");
        
        try (FileOutputStream fos = new FileOutputStream(CONFIG_FILE)) {
            props.store(fos, "Nametag Mod Configuration");
        } catch (IOException e) {
            System.err.println("Failed to save nametag config: " + e.getMessage());
        }
    }

    public static boolean isNametagsVisible() {
        return nametagsVisible;
    }
    
    public static boolean isColorEnabled() {
        return colorEnabled;
    }
    
    public static boolean isShadowEnabled() {
        return shadowEnabled;
    }
    
    public static boolean isGradientEnabled() {
        return gradientEnabled;
    }
}
