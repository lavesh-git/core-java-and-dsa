import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.Duration;
import java.util.List;
import java.util.concurrent.TimeUnit;

public class run {
    private static final Path INPUT_FILE = Path.of("input.txt");
    private static final Path OUTPUT_FILE = Path.of("output.txt");
    private static final String CONFIGURABLE_RUN_FILE = "";
    private static final Duration RUN_TIMEOUT = Duration.ofSeconds(10);

    public static void main(String[] args) throws Exception {
        String selectedRunFile = resolveRunFile(args);
        writeOutput("");

        if (selectedRunFile == null) {
            writeOutput("Please provide a Java file path. Example: java run graph/bfs.java" + System.lineSeparator());
            return;
        }

        Path runFile = Path.of(selectedRunFile).normalize();
        if (!Files.exists(runFile)) {
            writeOutput("Run file not found: " + runFile + System.lineSeparator());
            return;
        }

        CompileTarget target = readCompileTarget(runFile);
        int compileExit = runAndAppendOutput(List.of("javac", runFile.toString()), null);
        if (compileExit != 0) {
            return;
        }

        int runExit = runAndAppendOutput(
                List.of("java", "-cp", ".", target.fullyQualifiedClassName()),
                INPUT_FILE
        );

        if (runExit != 0) {
            appendOutput(System.lineSeparator() + "Process exited with code " + runExit + System.lineSeparator());
        }
    }

    private static String resolveRunFile(String[] args) {
        String fromArgs = args.length > 0 ? args[0] : null;
        String fromProperty = System.getProperty("run.file");
        String fromEnv = System.getenv("RUN_FILE");
        return firstNonBlank(fromArgs, fromProperty, fromEnv, CONFIGURABLE_RUN_FILE);
    }

    private static String firstNonBlank(String... values) {
        for (String value : values) {
            if (value != null && !value.isBlank()) {
                return value;
            }
        }
        return null;
    }

    private static CompileTarget readCompileTarget(Path runFile) throws IOException {
        String packageName = null;
        try (BufferedReader reader = Files.newBufferedReader(runFile)) {
            String line;
            while ((line = reader.readLine()) != null) {
                String trimmed = line.trim();
                if (trimmed.startsWith("package ") && trimmed.endsWith(";")) {
                    packageName = trimmed.substring("package ".length(), trimmed.length() - 1).trim();
                    break;
                }
            }
        }

        String className = runFile.getFileName().toString().replaceFirst("\\.java$", "");
        return new CompileTarget(packageName, className);
    }

    private static int runAndAppendOutput(List<String> command, Path inputFile) throws Exception {
        ProcessBuilder processBuilder = new ProcessBuilder(command);
        processBuilder.redirectErrorStream(true);
        if (inputFile != null) {
            processBuilder.redirectInput(inputFile.toFile());
        }

        Process process = processBuilder.start();
        boolean completed = process.waitFor(RUN_TIMEOUT.toMillis(), TimeUnit.MILLISECONDS);
        String output = new String(process.getInputStream().readAllBytes());

        if (!completed) {
            process.destroyForcibly();
            appendOutput(output + "Process timed out after " + RUN_TIMEOUT.toSeconds() + " seconds" + System.lineSeparator());
            return 124;
        }

        appendOutput(output);
        return process.exitValue();
    }

    private static void writeOutput(String content) throws IOException {
        Files.writeString(OUTPUT_FILE, content);
    }

    private static void appendOutput(String content) throws IOException {
        if (!Files.exists(OUTPUT_FILE)) {
            writeOutput("");
        }
        Files.writeString(OUTPUT_FILE, Files.readString(OUTPUT_FILE) + content);
    }

    private record CompileTarget(String packageName, String className) {
        String fullyQualifiedClassName() {
            return packageName == null || packageName.isBlank() ? className : packageName + "." + className;
        }
    }
}
