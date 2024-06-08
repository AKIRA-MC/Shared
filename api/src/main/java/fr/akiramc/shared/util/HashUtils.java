package fr.akiramc.shared.util;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.Base64;

/**
 * Utility class for hashing strings
 */
public class HashUtils {
    /**
     * Hashes the input using SHA-256, then encodes it to Base64
     * A hashed input should not be reversible
     *
     * @param input The input to hash
     * @return The hashed input
     */
    public static String hash(String input) {
        try {
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            final byte[] hash = digest.digest(input.getBytes(StandardCharsets.UTF_8));
            return Base64.getEncoder().encodeToString(hash);
        } catch (Exception e) {
            throw new IllegalStateException("Hashing Failed for (" + input + ")");
        }
    }
}
