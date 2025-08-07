package kz.kbtu.koronatech_test_task;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class Application implements  CommandLineRunner {
    private final FileService fileService;
    public Application(FileService fileService) {
        this.fileService = fileService;
    }
    public static void main(String[] args) {
        SpringApplication.run(Application.class, args);
    }

    @Override
    public void run(String... args) throws Exception {
        fileService.processFile(args);
    }
}
