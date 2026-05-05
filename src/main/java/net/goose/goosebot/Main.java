package net.goose.goosebot;

import io.github.cdimascio.dotenv.Dotenv;
import net.dv8tion.jda.api.JDABuilder;

public class Main {
    public static void main(String[] args) {
        try {
            Dotenv dotenv = Dotenv.load();
            String token = dotenv.get("TOKEN");
            if (token == null || token.isEmpty()) {
                throw new IllegalArgumentException("Bot token is missing. Set the TOKEN environment variable.");
            }
            JDABuilder.createDefault(token).build();
            System.out.println("Bot is now online!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}