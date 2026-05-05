package net.goose.goosebot.commands;

public class JokeCommand implements ICommand {
    @Override
    public String getName() {
        return "joke";
    }

    @Override
    public String getDescription() {
        return "Tell a random joke";
    }

    @Override
    public void execute(net.dv8tion.jda.api.events.message.MessageReceivedEvent event, String[] args) {
        String[] jokes = {
            "Why don't scientists trust atoms? Because they make up everything!",
            "Why did the scarecrow win an award? Because he was outstanding in his field!",
            "Why don't skeletons fight each other? They don't have the guts.",
            "What do you call fake spaghetti? An impasta!",
            "Why did the bicycle fall over? Because it was two-tired!"
        };
        int randomIndex = (int) (Math.random() * jokes.length);
        event.getMessage().reply(jokes[randomIndex]).queue();
    }
}
