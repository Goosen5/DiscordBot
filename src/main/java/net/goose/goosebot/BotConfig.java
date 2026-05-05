package net.goose.goosebot;

import io.github.cdimascio.dotenv.Dotenv;
import net.goose.goosebot.commands.CommandManager;

public class BotConfig {
    private static BotConfig instance;
    private final String token;
    private final CommandManager commandManager;

    private BotConfig() {
        Dotenv dotenv = Dotenv.load();
        token = dotenv.get("TOKEN");
        if (token == null || token.isEmpty()) {
            throw new IllegalArgumentException("Bot token is missing. Set the TOKEN environment variable.");
        }
        commandManager = new CommandManager();
    }

    public static BotConfig getInstance() {
        if (instance == null) {
            instance = new BotConfig();
        }
        return instance;
    }

    public String getToken() {
        return token;
    }

    public CommandManager getCommandManager() {
        return commandManager;
    }
}