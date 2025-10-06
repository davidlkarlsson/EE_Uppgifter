package com.david.uppgift_1;


// Note that the NotBlank import comes from javax package, not jakarta.

// import javax.validation.constraints.NotBlank;

// jakarta packages were introduced in Java EE 9 (starting around Java 11+).

//import jakarta.validation.constraints.NotBlank;

import java.util.List;

public class SwitchTest {

    public void test() {

        // List.of was introduced in Java 9, so it's not available in Java 8.
        // The same goes for Set.of and Map.of.

        List<String> names = List.of("Alice", "Bob", "Charlie");

        int day = 3;

        // Enhanced switch was introduced in Java 14+
        String result = switch (day) {

            case 1 -> "Monday";
            case 2 -> "Tuesday";
            case 3 -> "Wednesday";
            default -> "Unknown";
        };

        System.out.println(result);

    }

    public void test2() {

        // Regular switch statement — note the difference!
        int day = 2;
        String result2;

        switch (day) {
            case 1:
                result2 = "Monday";
                break;   // <- important, will fall through otherwise
            case 2:
                result2 = "Tuesday";
                break;
            case 3:
                result2 = "Wednesday";
                break;
            default:
                result2 = "Unknown";
                break;
        }
        System.out.println(result2);
    }
}



