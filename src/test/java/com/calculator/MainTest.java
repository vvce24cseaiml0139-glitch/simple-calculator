package com.calculator;

import org.junit.jupiter.api.Test;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;

import static org.junit.jupiter.api.Assertions.assertTrue;

class MainTest {

    private String runWithInput(String input) {
        ByteArrayInputStream in = new ByteArrayInputStream(input.getBytes(StandardCharsets.UTF_8));
        ByteArrayOutputStream outBytes = new ByteArrayOutputStream();
        PrintStream out = new PrintStream(outBytes, true, StandardCharsets.UTF_8);
        Main.run(in, out);
        return outBytes.toString(StandardCharsets.UTF_8);
    }

    @Test
    void executesAllOperationsAndExits() {
        String input = String.join("\n",
                "1", "4", "2",
                "2", "10", "3",
                "3", "3", "5",
                "4", "9", "2",
                "5", ""
        );
        String output = runWithInput(input);
        assertTrue(output.contains("Result: 6.0000"));
        assertTrue(output.contains("Result: 7.0000"));
        assertTrue(output.contains("Result: 15.0000"));
        assertTrue(output.contains("Result: 4.5000"));
        assertTrue(output.contains("Goodbye!"));
    }

    @Test
    void handlesInvalidMenuChoiceInvalidNumberAndDivideByZero() {
        String input = String.join("\n",
                "9",
                "1", "abc",
                "1", "5", "xyz",
                "4", "8", "0",
                "5", ""
        );
        String output = runWithInput(input);
        assertTrue(output.contains("Invalid choice. Please enter 1-5."));
        assertTrue(output.contains("Invalid number: abc"));
        assertTrue(output.contains("Invalid number: xyz"));
        assertTrue(output.contains("Error: Cannot divide by zero."));
    }

    @Test
    void exitsGracefullyOnEndOfStream() {
        String output = runWithInput("1\n5\n");
        assertTrue(output.contains("=== Simple Calculator ==="));
    }
}
