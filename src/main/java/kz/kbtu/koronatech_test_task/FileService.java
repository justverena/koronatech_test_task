package kz.kbtu.koronatech_test_task;

import org.springframework.stereotype.Service;

import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.*;
import java.util.ArrayList;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Stream;
@Service
public class FileService {

    private final StatCollector statCollector = new StatCollector();

    public void processFile(String[] args) throws IOException {
        CliOptions cliOptions = CliOptions.parse(args);
        Map<DataType, List<String>> out = new EnumMap<>(DataType.class);

        for(String fileName : cliOptions.inputFiles) {
            try (Stream<String> lines = Files.lines(Paths.get(fileName))) {
                lines.forEach(line -> {
                    FileUtil.detectType(line).ifPresent(type -> {
                        out.computeIfAbsent(type, k -> new ArrayList<>()).add(line);
                        statCollector.collect(type, line);
                    });
                });
            } catch (IOException e) {
                System.err.println("Reading file " + fileName + " failed." + e.getMessage());
            }
        }
        out.forEach((type, lines) -> {
            String outputFileName = String.format("%s%s.txt", cliOptions.prefix, type.name().toLowerCase());
        try {
            Path path = Paths.get(cliOptions.outputPath).resolve(outputFileName);
            Files.createDirectories(path.getParent());
            OpenOption[] options = cliOptions.appendMode
                    ? new OpenOption[]{StandardOpenOption.CREATE, StandardOpenOption.APPEND}
                    : new OpenOption[]{StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING};
            try (BufferedWriter writer = Files.newBufferedWriter(path, options)) {
                for (String line : lines) {
                    writer.write(line);
                    writer.newLine();
                }
            }
        } catch (IOException e) {
            System.err.println("Writing file " + outputFileName + " failed." + e.getMessage());
        }
        });
        if (cliOptions.shortStats) statCollector.printShortStats();
        if (cliOptions.fullStats) statCollector.printFullStats();
    }
}
