package com.onitsag.hytale;

import com.hypixel.hytale.server.core.plugin.JavaPlugin;
import com.hypixel.hytale.server.core.plugin.JavaPluginInit;
import javax.annotation.Nonnull;

public class HelloWorld extends JavaPlugin {

    public HelloWorld(@Nonnull JavaPluginInit init) {
        super(init);
    }

    @Override
    protected void setup() {
        super.setup();
        // On enregistre la commande "/hello"
        this.getCommandRegistry().registerCommand(
                new HelloCommand("hello", "Affiche un titre de bienvenue", false)
        );
    }
}