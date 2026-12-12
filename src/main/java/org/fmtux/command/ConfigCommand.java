package org.fmtux.command;

import picocli.CommandLine;
import picocli.CommandLine.Command;
import picocli.CommandLine.Parameters;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

import org.fmtux.util.AppFilePath;

@Command(
        name = "config",
        description = "Manage global config",
        subcommands = {
                ConfigCommand.ConfigInit.class,
                ConfigCommand.ConfigGet.class,
                ConfigCommand.ConfigSet.class,
                ConfigCommand.ConfigPath.class
        }
)
public class ConfigCommand implements Runnable {
    @Override
    public void run() {
        new CommandLine(this).usage(System.out);
    }

    @Command(name = "init", description = "Create global fmtux.toml template")
    static class ConfigInit implements Runnable {
        @Override
        public void run() {
            Path configFile = AppFilePath.getGlobalConfigFile();
            Path parentDir = configFile.getParent();

            try {
                // Create Folder
                Files.createDirectories(parentDir);

                if (Files.exists(configFile)) {
                    System.err.println("Config file already exists: " + configFile);
                    return;
                }

                // Default Template
                String template = """
                # Fmtux global configuration
                [convert]
                default-input-format = "json"
                default-output-format = "yaml"
                """;

                Files.writeString(configFile, template);
                System.out.println("Created config: " + configFile);
            } catch (IOException e) {
                System.err.println("Failed to create config: " + e.getMessage());
            }
        }
    }


    @Command(name = "get", description = "Get config value")
    static class ConfigGet implements Runnable {
        @Parameters(index = "0", description = "Config key")
        private String key;

        @Override
        public void run() {
            System.out.println("get " + key + " todo");
        }
    }

    @Command(name = "set", description = "Set config value")
    static class ConfigSet implements Runnable {
        @Parameters(index = "0", description = "Config key")
        private String key;
        @Parameters(index = "1", description = "Config value")
        private String value;

        @Override
        public void run() {
            System.out.println("set " + key + " = " + value + " todo");
        }
    }

    @Command(name = "path", description = "Print global config file path")
    static class ConfigPath implements Runnable {
        @Override
        public void run() {
            System.out.println("config path todo");
        }
    }
}
