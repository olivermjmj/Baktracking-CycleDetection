package app.rsa;

public class RSATest {

    public static void main(String[] args) {

        check(RSA.gcd(48, 18) == 6, "Greatest common divisor");

        check(RSA.modularInverse(17, 3120) == 2753, "Modular inverse");

        check(RSA.modPow(65, 17, 3233) == 2790, "Modular exponentiation");

        RSA.KeyPair keys = RSA.generateKeys();

        check(keys.p() != keys.q(), "Different prime numbers");

        check(keys.publicKey().n() == keys.p() * keys.q(), "Modulus");

        check(keys.phi() == (keys.p() - 1) * (keys.q() - 1), "Euler's totient");

        check(RSA.gcd(keys.publicKey().e(), keys.phi()) == 1, "Valid public exponent");

        check((keys.publicKey().e() * keys.privateKey().d()) % keys.phi() == 1, "Valid private exponent");

        String[] messages = {

                "Hello Bob!",
                "RSA Encryption",
                "Hello 123!",
                "Danske bogstaver: æøå",
                ""
        };

        for (String message : messages) {

            int[] encrypted = RSA.encrypt(message, keys.publicKey());

            String decrypted = RSA.decrypt(encrypted, keys.privateKey());

            check(message.equals(decrypted), "Encryption and decryption: " + message);
        }

        System.out.println("\nAll RSA tests passed.");
    }

    //------------------------------------------------------------------------------------------------------------------

    private static void check(boolean condition, String title) {

        if (!condition) {

            throw new AssertionError("FAILED: " + title);
        }

        System.out.println("PASSED: " + title);
    }
}