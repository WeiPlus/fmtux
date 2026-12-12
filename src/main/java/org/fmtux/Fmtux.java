package org.fmtux;

import org.fmtux.command.ConfigCommand;
import org.fmtux.command.ConvertCommand;
import picocli.CommandLine;
import picocli.CommandLine.Command;

@Command(
        name = "fmtux",
        description = "A Java CLI tool for converting between CSV, JSON, YAML and TOML.",
        subcommands = {
                ConvertCommand.class,
                ConfigCommand.class,
                CommandLine.HelpCommand.class
        }
)
public class Fmtux implements Runnable {

    @Override
    public void run() {
        // no SubCommand,Print Help
        new CommandLine(this).usage(System.out);
    }

    public static void main(String[] args) {
        int exitCode = new CommandLine(new Fmtux()).execute(args);
        System.exit(exitCode);
    }
}
