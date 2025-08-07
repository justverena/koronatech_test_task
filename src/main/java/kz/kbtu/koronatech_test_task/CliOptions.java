package kz.kbtu.koronatech_test_task;

import java.util.ArrayList;
import java.util.List;

public class CliOptions {
    public boolean appendMode = false;
    public boolean shortStats = false;
    public boolean fullStats = false;
    public String outputPath = ".";
    public String prefix = "";
    public List<String> inputFiles = new ArrayList<>();
    public static CliOptions parse(String[] args) {
        CliOptions cliOptions = new CliOptions();
        for(int i = 0; i < args.length; i++) {
            switch (args[i]) {
                case "-a" -> cliOptions.appendMode = true;
                case "-f" -> cliOptions.fullStats = true;
                case "-s" -> cliOptions.shortStats = true;
                case "-o" -> {
                    if(i + 1 < args.length) {
                        cliOptions.outputPath = args[++i];
                    } else {
                        System.err.println("Missing required path");
                    }
                }
                case "-p" -> {
                    if(i + 1 < args.length) {
                        cliOptions.prefix = args[++i];
                    } else  {
                        System.err.println("Missing required prefix");
                    }
                }
                default -> cliOptions.inputFiles.add(args[i]);
            }
        }
        if(cliOptions.inputFiles.isEmpty()) {
            System.err.println("Missing required input files");
            System.exit(1);
        }
        return cliOptions;
    }
}
