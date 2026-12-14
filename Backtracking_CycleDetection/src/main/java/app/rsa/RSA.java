package app.rsa;

import java.nio.charset.StandardCharsets;
import java.util.Random;

public class RSA {

    public record PublicKey(int n, int e) {}

    public record PrivateKey(int n, int d) {}

    public record KeyPair(int p, int q, int phi, PublicKey publicKey, PrivateKey privateKey) {}

    //------------------------------------------------------------------------------------------------------------------

    public static KeyPair generateKeys() {

        int[] primes = {17, 19, 23, 29, 31, 37, 41, 43};

        Random random = new Random();

        int p = primes[random.nextInt(primes.length)];
        int q;

        do {
            q = primes[random.nextInt(primes.length)];

        } while (p == q);

        int n = p * q;
        int phi = (p - 1) * (q - 1);

        // Find a valid public exponent
        int e = 3;

        while (gcd(e, phi) != 1) {
            e += 2;
        }

        // Calculate the private exponent
        int d = modularInverse(e, phi);

        return new KeyPair(p, q, phi, new PublicKey(n, e), new PrivateKey(n, d));
    }

    //------------------------------------------------------------------------------------------------------------------

    // Euclidean algorithm
    public static int gcd(int a, int b) {

        while (b != 0) {

            int remainder = a % b;

            a = b;
            b = remainder;
        }

        return a;
    }

    //------------------------------------------------------------------------------------------------------------------

    // Extended Euclidean algorithm
    public static int modularInverse(int e, int phi) {

        int t = 0;
        int newT = 1;

        int r = phi;
        int newR = e;

        while (newR != 0) {

            int quotient = r / newR;

            int temp = newT;
            newT = t - quotient * newT;
            t = temp;

            temp = newR;
            newR = r - quotient * newR;
            r = temp;
        }

        if (r != 1) {

            throw new IllegalArgumentException("Modular inverse does not exist");
        }

        return Math.floorMod(t, phi);
    }

    //------------------------------------------------------------------------------------------------------------------

    // Modular exponentiation
    public static int modPow(int base, int exponent, int modulus) {

        long result = 1;
        long value = Math.floorMod(base, modulus);

        while (exponent > 0) {

            if (exponent % 2 == 1) {

                result = (result * value) % modulus;
            }

            value = (value * value) % modulus;

            exponent /= 2;
        }

        return (int) result;
    }

    //------------------------------------------------------------------------------------------------------------------

    public static int[] encrypt(String message, PublicKey key) {

        byte[] bytes = message.getBytes(StandardCharsets.UTF_8);

        int[] encrypted = new int[bytes.length];

        for (int i = 0; i < bytes.length; i++) {

            int value = bytes[i] & 0xFF;

            encrypted[i] = modPow(value, key.e(), key.n());
        }

        return encrypted;
    }

    //------------------------------------------------------------------------------------------------------------------

    public static String decrypt(int[] encrypted, PrivateKey key) {

        byte[] decrypted = new byte[encrypted.length];

        for (int i = 0; i < encrypted.length; i++) {

            decrypted[i] = (byte) modPow(encrypted[i], key.d(), key.n());
        }

        return new String(decrypted, StandardCharsets.UTF_8);
    }
}