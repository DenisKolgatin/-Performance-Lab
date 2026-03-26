package task3;

// Файл: task3/task3.java
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.HashMap;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class task3 {
    public static void main(String[] args) throws IOException {
        if (args.length < 3) return;

        String valuesContent = Files.readString(Paths.get(args[0])); // values.json
        String testsContent = Files.readString(Paths.get(args[1]));  // tests.json

        // Парсим значения в Map
        Map<String, String> valuesMap = new HashMap<>();
        Pattern valuePattern = Pattern.compile("\"id\"\\s*:\\s*(\\d+),\\s*\"value\"\\s*:\\s*\"(.*?)\"");
        Matcher valueMatcher = valuePattern.matcher(valuesContent);
        while (valueMatcher.find()) {
            valuesMap.put(valueMatcher.group(1), valueMatcher.group(2));
        }

        // Подставляем значения в структуру tests.json
        Pattern testPattern = Pattern.compile("(\"id\"\\s*:\\s*(\\d+)[^{}]*?\"value\"\\s*:\\s*\")(.*?)(\")");
        Matcher testMatcher = testPattern.matcher(testsContent);
        StringBuilder result = new StringBuilder();

        while (testMatcher.find()) {
            String id = testMatcher.group(2);
            String newValue = valuesMap.getOrDefault(id, testMatcher.group(3));
            testMatcher.appendReplacement(result, Matcher.quoteReplacement(testMatcher.group(1) + newValue + testMatcher.group(4)));
        }
        testMatcher.appendTail(result);

        // Записываем результат в report.json
        Files.writeString(Paths.get(args[2]), result.toString());
    }
}