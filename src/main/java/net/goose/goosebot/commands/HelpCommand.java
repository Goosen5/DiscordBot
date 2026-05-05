package net.goose.goosebot.commands;

import net.goose.goosebot.BotConfig;

public class HelpCommand implements ICommand {
    @Override
    public String getName() {
        return "help";
    }

    @Override
    public String getDescription() {
        return "List all available commands";
    }

    @Override
    public void execute(net.dv8tion.jda.api.events.message.MessageReceivedEvent event, String[] args) {
        StringBuilder helpMessage = new StringBuilder("Available commands:\n");
        BotConfig.getInstance().getCommandManager().getCommands().forEach((name, command) -> {
            helpMessage.append("**").append(name).append("**: ").append(command.getDescription()).append("\n");
        });
        event.getMessage().reply(helpMessage.toString()).queue();
    }
}
