package kz.kbtu.koronatech_test_task;

import java.util.Optional;

public class FileUtil {

    public static Optional<DataType> detectType(String line) {
        if (line == null || line.isBlank()) {
            return Optional.empty();
        }
            try{
                Integer.parseInt(line.trim());
                return Optional.of(DataType.INTEGER);
            }
            catch (NumberFormatException e) {}
            try{
                Long.parseLong(line.trim());
                return Optional.of(DataType.INTEGER);
            }
            catch (NumberFormatException e) {}

        try {
            Float.parseFloat(line.trim());
            return Optional.of(DataType.FLOAT);
        }
        catch (NumberFormatException e) {}

        try{
            Double.parseDouble(line.trim());
            return Optional.of(DataType.FLOAT);
        }
        catch (NumberFormatException e) {}


        return Optional.of(DataType.STRING);
    }
}
