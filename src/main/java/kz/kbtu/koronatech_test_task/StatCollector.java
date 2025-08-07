package kz.kbtu.koronatech_test_task;

import java.util.*;

public class StatCollector {

    private final Map<DataType, List<String>> dataMap = new EnumMap<>(DataType.class);

    public void collect(DataType type, String line) {
        dataMap.computeIfAbsent(type, k -> new ArrayList<>()).add(line);
    }

    public void printShortStats() {
        System.out.println("\n Short Statistics");
        dataMap.forEach((k, v) ->
            System.out.printf("Type: " + k.name() + "\t" + "Count: " + v.size() + ";" + "\t")
        );
    }
    public void printFullStats() {
        System.out.println("\n Full Statistics");
        for (var entry : dataMap.entrySet()) {
            List<String> values = entry.getValue();
            System.out.printf("Type: " + entry.getKey().name() + "\t" + "Count: " + values.size() + ";" + "\t");

            switch (entry.getKey()) {
                case INTEGER -> printIntegerStats(values);
                case FLOAT -> printFloatStats(values);
                case STRING -> printStringStats(values);
            }
            System.out.println();
        }
    }

    private void printIntegerStats(List<String> values) {
        try{
            List<Long> nums = values.stream().map(Long::parseLong).toList();
            long min = Collections.min(nums);
            long max = Collections.max(nums);
            long sum = nums.stream().mapToLong(Long::longValue).sum();
            long avg = nums.stream().mapToLong(Long::longValue).sum() / nums.size();

            System.out.println( "\n" + "Min: " + min + "; Max: " + max + "; Sum: " + sum + "; Average: " + avg);
        } catch (Exception e){
            System.err.println(e.getMessage());
        }
    }
    private void printFloatStats(List<String> values) {
        try{
            List<Double> nums = values.stream().map(Double::parseDouble).toList();
            double min = Collections.min(nums);
            double max = Collections.max(nums);
            double sum = nums.stream().mapToDouble(Double::doubleValue).sum();
            double avg = nums.stream().mapToDouble(Double::doubleValue).sum() / nums.size();

            System.out.println( "\n" + "Min: " + min + "; Max: " + max + "; Sum: " + sum + "; Average: " + avg);
        } catch (Exception e){
            System.err.println(e.getMessage());
        }
    }
    private void printStringStats(List<String> values) {
        int MinLen = values.stream().mapToInt(String::length).min().orElse(0);
        int MaxLen = values.stream().mapToInt(String::length).max().orElse(0);
        System.out.println( "\n" + "Min length: " + MinLen + "; Max length: " + MaxLen);

    }

}
