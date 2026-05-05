package net.goose.goosebot.commands;

import net.dv8tion.jda.api.events.message.MessageReceivedEvent;

import java.util.HashMap;
import java.util.Map;
import java.util.ServiceLoader;

public class CommandManager {
    private final Map<String, ICommand> commands = new HashMap<>();

    public CommandManager() {
        loadCommands();
    }

    private void loadCommands() {
        System.out.println("Loading commands...");
        ServiceLoader<ICommand> loader = ServiceLoader.load(ICommand.class);
        for (ICommand command : loader) {
            System.out.println("Found command: " + command.getName());
            registerCommand(command);
        }
    }

    public void registerCommand(ICommand command) {
        String commandName = command.getName().toLowerCase();
        commands.put(commandName, command);
        System.out.println("Registered command: " + commandName);
    }

    public void handleCommand(MessageReceivedEvent event) {
        String message = event.getMessage().getContentRaw();

        // Check for prefix
        if (!message.startsWith("!")) {
            return;
        }

        // Parse command and arguments
        String[] parts = message.substring(1).split(" ");
        String commandName = parts[0].toLowerCase();
        String[] args = new String[parts.length - 1];
        System.arraycopy(parts, 1, args, 0, args.length);

        // Execute the command
        ICommand command = commands.get(commandName);
        if (command != null) {
            command.execute(event, args);
            return;
        }

        // If no command is found, send "Unknown command" message
        event.getChannel().sendMessage("Unknown command: " + commandName).queue();
    }

    public Map<String, ICommand> getCommands() {
        return commands;
    }
}