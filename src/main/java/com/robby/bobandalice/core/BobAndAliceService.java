package com.robby.bobandalice.core;

import org.springframework.stereotype.Service;

import java.math.BigInteger;

@Service
public class BobAndAliceService {

    public BigInteger getNthNumber(int n) {
        if (n < 1) {
            throw new IllegalArgumentException("n must be at least 1");
        }

        // default result for n = 1
        BigInteger result = BigInteger.ONE;

        for (int i = 2; i <= n; i++) {
            // even index: multiply position number to result
            if (i % 2 == 0) {
                result = result.multiply(BigInteger.valueOf(i));
            }
            // odd index: add position number to result
            else {
                result = result.add(BigInteger.valueOf(i));
            }
        }

        return result;
    }

    public String convertAs(String input) {
        if (input == null) {
            return null;
        }

        if (input.isEmpty()) {
            return input;
        }

        StringBuilder result = new StringBuilder();
        int i = 0;

        while (i < input.length()) {
            char currentChar = input.charAt(i);

            // is current character 'a' or 'A'
            if (Character.toLowerCase(currentChar) == 'a') {
                // Count consecutive 'a's
                int consecutiveAs = 1;
                int j = i + 1;

                while (j < input.length() && Character.toLowerCase(input.charAt(j)) == 'a') {
                    consecutiveAs++;
                    j++;
                }

                if (consecutiveAs == 1) {
                    // RULE 1: Single 'a' becomes '#'
                    result.append('#');
                } else {
                    // RULE 2: First 'a' stays, rest become '$'
                    result.append(currentChar); // Keep first 'a' with original case
                    for (int k = 1; k < consecutiveAs; k++) {
                        result.append('$');
                    }
                }

                // Move index past all processed 'a's
                i = j;
            } else {
                // Not an 'a', just append the character
                result.append(currentChar);
                i++;
            }
        }

        return result.toString();
    }
}
