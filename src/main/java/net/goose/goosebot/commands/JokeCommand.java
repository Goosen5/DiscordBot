package net.goose.goosebot.commands;

import net.dv8tion.jda.api.events.message.MessageReceivedEvent;
import net.dv8tion.jda.api.entities.channel.concrete.TextChannel;
import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;

public class JokeCommand implements ICommand {

    @Override
    public String getName() {
        return "joke";
    }

    @Override
    public String getDescription() {
        return "Fetches a random joke from the official joke API.";
    }

    @Override
    public void execute(MessageReceivedEvent event, String[] args) {
        String joke = fetchRandomJoke();

        if (joke == null) {
            event.getChannel().sendMessage("Sorry, I couldn't fetch a joke at the moment.").queue();
            return;
        }

        TextChannel channel = event.getChannel().asTextChannel();
        channel.sendMessage(joke).queue();
    }

    private String fetchRandomJoke() {
        try {
            URL url = new URL("https://official-joke-api.appspot.com/random_joke");
            HttpURLConnection connection = (HttpURLConnection) url.openConnection();
            connection.setRequestMethod("GET");

            BufferedReader in = new BufferedReader(new InputStreamReader(connection.getInputStream()));
            StringBuilder response = new StringBuilder();
            String inputLine;

            while ((inputLine = in.readLine()) != null) {
                response.append(inputLine);
            }
            in.close();

            JSONObject json = new JSONObject(response.toString());
            String setup = json.getString("setup");
            String punchline = json.getString("punchline");

            return setup + "\n" + punchline;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}