package net.goose.goosebot.commands;

import net.dv8tion.jda.api.events.message.MessageReceivedEvent;

public class PollCommand implements ICommand {
    @Override
    public String getName() {
        return "poll";
    }

    @Override
    public String getDescription() {
        return "Creates a poll with the given options.";
    }

    @Override
    public void execute(MessageReceivedEvent event, String[] args) {
        if (args.length == 0) {
            event.getChannel().sendMessage("Usage: !poll <question> | <option1> | <option2>").queue();
            return;
        }

        // Combine arguments into a single string and split by '|'
        String input = String.join(" ", args);
        String[] parts = input.split("\\|");

        if (parts.length < 2) {
            event.getChannel().sendMessage("You must provide a question and at least two options.").queue();
            return;
        }

        String question = parts[0].trim();
        StringBuilder pollMessage = new StringBuilder("**" + question + "**\n");

        // Add options to the poll message
        String[] emojis = {
                "1️⃣", "2️⃣", "3️⃣",
                "4️⃣", "5️⃣", "6️⃣",
                "7️⃣", "8️⃣", "9️⃣"
        };
        int optionCount = Math.min(parts.length - 1, emojis.length);

        for (int i = 0; i < optionCount; i++) {
            pollMessage.append(emojis[i]).append(" ").append(parts[i + 1].trim()).append("\n");
        }

        // Send the poll message and add reactions
        event.getChannel().sendMessage(pollMessage.toString()).queue(message -> {
            for (int i = 0; i < optionCount; i++) {
                message.addReaction(net.dv8tion.jda.api.entities.emoji.Emoji.fromUnicode(emojis[i])).queue();
            }
        });
    }
}