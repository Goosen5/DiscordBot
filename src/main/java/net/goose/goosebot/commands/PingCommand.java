package net.goose.goosebot.commands;

import net.dv8tion.jda.api.events.message.MessageReceivedEvent;

public class PingCommand implements ICommand {
    @Override
    public String getName() {
        return "ping";
    }

    @Override
    public String getDescription() {
        return "Return pong to ping";
    }

    @Override
    public void execute(MessageReceivedEvent event, String[] args) {
        event.getMessage().reply("pong\nhttps://tenor.com/view/dancing-goose-goose-dancing-funny-gif-15753903974694286482").queue();
    }
}