package net.goose.goosebot.listeners;

import net.dv8tion.jda.api.events.message.MessageReceivedEvent;
import net.dv8tion.jda.api.hooks.ListenerAdapter;
import net.goose.goosebot.BotConfig;

public class CommandListener extends ListenerAdapter {
    @Override
    public void onMessageReceived(MessageReceivedEvent event) {
        BotConfig.getInstance().getCommandManager().handleCommand(event);
    }
}