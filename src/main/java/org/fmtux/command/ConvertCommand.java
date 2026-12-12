package org.fmtux.command;

import picocli.CommandLine;
import picocli.CommandLine.Command;
import picocli.CommandLine.Option;
import picocli.CommandLine.Parameters;

@Command(name = "convert", description = "Convert between data formats")
public class ConvertCommand implements Runnable {

    @Option(names = {"-c", "--config"}, arity = "0..1", description = "Load global config if no value provided")
    private String configPath;

    @Parameters(index = "0", description = "Input file path")
    private String input;

    @Parameters(index = "1", description = "Output file path")
    private String output;

    @Override
    public void run() {
        System.out.printf("Convert: %s -> %s%n", input, output);
    }
}
