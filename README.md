# DiscordBot

A Java-based Discord bot built using the [JDA](https://github.com/DV8FromTheWorld/JDA) library, supporting weather lookups, jokes, polls, and more.

---

## Features

| Command            | Description                   |
|--------------------|-------------------------------|
| `!help`            | Lists all available commands  |
| `!joke`            | Fetches a random joke         |
| `!poll <question>` | Creates a poll in the channel |
| `!ping`            | Sends back pong               |

- **Modular command handling** — easy to extend with new commands
- **Random jokes** via the Official Joke API
- **User polls** with emoji reactions

---

## Prerequisites

- Java 17+
- Maven
- A Discord bot token

---

## Setup

**1. Clone the repository**
```bash
git clone https://github.com/your-username/DiscordBot.git
cd DiscordBot
```

**2. Create a `.env` file in the root directory**
```env
TOKEN="your_discord_bot_token"
```

**3. Build with Maven**
```bash
mvn clean install
```

**4. Run the bot**
```bash
java -jar target/DiscordBot-1.0-SNAPSHOT.jar
```

---

## Dependencies

- [JDA](https://github.com/DV8FromTheWorld/JDA)
- [dotenv-java](https://github.com/cdimascio/dotenv-java)
- [JSON](https://github.com/stleary/JSON-java)
- [Logback](https://logback.qos.ch/)

---

## License

This project is licensed under the **MIT License** — see the [LICENSE](LICENSE) file for details.