package net.goose.goosebot;

import net.dv8tion.jda.api.JDABuilder;
import net.dv8tion.jda.api.requests.GatewayIntent;
import net.goose.goosebot.listeners.CommandListener;

public class Main {
    public static void main(String[] args) {
        try {
            BotConfig config = BotConfig.getInstance();
            String token = config.getToken();

            JDABuilder.createDefault(token)
                    .enableIntents(GatewayIntent.MESSAGE_CONTENT)
                    .addEventListeners(new CommandListener())
                    .build();

            System.out.println("Bot is now online!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}