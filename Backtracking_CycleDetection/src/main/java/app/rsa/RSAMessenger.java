package app.rsa;

import javax.swing.*;
import java.awt.*;
import java.util.Arrays;

public class RSAMessenger extends JFrame {

    private RSA.KeyPair keys;
    private RSA.PublicKey aliceKey;
    private int[] encrypted;

    private final JTextArea keyDetails = new JTextArea();
    private final JTextArea aliceMessage = new JTextArea();
    private final JTextArea alicePublicKey = new JTextArea();
    private final JTextArea evaMessage = new JTextArea();
    private final JTextArea bobEncrypted = new JTextArea();
    private final JTextArea bobDecrypted = new JTextArea();


    private final JLabel status = new JLabel("Bob must generate a key pair.");

    private final JButton generateButton = new JButton("1. Generate keys");

    private final JButton shareButton = new JButton("2. Share public key");

    private final JButton encryptButton = new JButton("3. Encrypt and send");

    private final JButton decryptButton = new JButton("4. Decrypt message");

    //------------------------------------------------------------------------------------------------------------------

    public RSAMessenger() {

        setTitle("RSA Secret Messenger");
        setSize(1100, 650);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        setLayout(new BorderLayout(10, 10));

        keyDetails.setEditable(false);

        JPanel keyPanel = new JPanel(new BorderLayout());

        keyPanel.setBorder(BorderFactory.createTitledBorder("Bob's key generation"));

        keyPanel.add(new JScrollPane(keyDetails));

        keyPanel.setPreferredSize(new Dimension(1000, 170));

        add(keyPanel, BorderLayout.NORTH);

        JPanel participants = new JPanel(new GridLayout(1, 3, 10, 10));

        participants.add(createParticipant(
                "Alice | Sender",
                "Secret message",
                aliceMessage,
                "Received public key",
                alicePublicKey
        ));

        participants.add(createParticipant(
                "Eva | Interceptor",
                "Intercepted communication",
                evaMessage,
                "Private key access",
                new JTextArea("No access to Bob's private key.")
        ));

        participants.add(createParticipant(

                "Bob | Receiver",
                "Received ciphertext",
                bobEncrypted,
                "Decrypted message",
                bobDecrypted
        ));

        add(participants, BorderLayout.CENTER);

        alicePublicKey.setEditable(false);
        evaMessage.setEditable(false);
        bobEncrypted.setEditable(false);
        bobDecrypted.setEditable(false);

        aliceMessage.setText("Hello Bob!");

        JPanel buttons = new JPanel();

        buttons.add(generateButton);
        buttons.add(shareButton);
        buttons.add(encryptButton);
        buttons.add(decryptButton);

        JPanel bottom = new JPanel(new BorderLayout());

        bottom.add(buttons, BorderLayout.CENTER);
        bottom.add(status, BorderLayout.SOUTH);

        add(bottom, BorderLayout.SOUTH);

        shareButton.setEnabled(false);
        encryptButton.setEnabled(false);
        decryptButton.setEnabled(false);

        generateButton.addActionListener(e -> generateKeys());
        shareButton.addActionListener(e -> shareKey());
        encryptButton.addActionListener(e -> sendMessage());
        decryptButton.addActionListener(e -> decryptMessage());
    }

    //------------------------------------------------------------------------------------------------------------------

    private JPanel createParticipant(String title, String firstLabel, JTextArea first, String secondLabel, JTextArea second) {

        JPanel panel = new JPanel(new GridLayout(4, 1));

        panel.setBorder(BorderFactory.createTitledBorder(title));

        first.setLineWrap(true);
        second.setLineWrap(true);

        panel.add(new JLabel(firstLabel));
        panel.add(new JScrollPane(first));

        panel.add(new JLabel(secondLabel));
        panel.add(new JScrollPane(second));

        return panel;
    }

    //------------------------------------------------------------------------------------------------------------------

    private void generateKeys() {

        keys = RSA.generateKeys();

        aliceKey = null;
        encrypted = null;

        keyDetails.setText(

                "p = " + keys.p() + "\n" +
                        "q = " + keys.q() + "\n" +
                        "n = " + keys.publicKey().n() + "\n" +
                        "phi(n) = " + keys.phi() + "\n" +
                        "e = " + keys.publicKey().e() + "\n" +
                        "d = " + keys.privateKey().d() + "\n" +
                        "Public key (n, e): " +
                        keys.publicKey() + "\n" +
                        "Private key (n, d): " +
                        keys.privateKey()
        );

        alicePublicKey.setText("");
        evaMessage.setText("");
        bobEncrypted.setText("");
        bobDecrypted.setText("");

        shareButton.setEnabled(true);
        encryptButton.setEnabled(false);
        decryptButton.setEnabled(false);

        status.setText("Bob generated a new key pair.");
    }

    //------------------------------------------------------------------------------------------------------------------

    private void shareKey() {

        aliceKey = keys.publicKey();

        alicePublicKey.setText(aliceKey.toString());

        evaMessage.setText("Public key:\n" + aliceKey);

        encryptButton.setEnabled(true);

        status.setText("Alice received Bob's public key.");
    }

    //------------------------------------------------------------------------------------------------------------------

    private void sendMessage() {

        encrypted = RSA.encrypt(aliceMessage.getText(), aliceKey);

        String ciphertext = Arrays.toString(encrypted);

        evaMessage.setText("Public key:\n" + aliceKey + "\n\nIntercepted ciphertext:\n" + ciphertext);

        bobEncrypted.setText(ciphertext);
        bobDecrypted.setText("");

        decryptButton.setEnabled(true);

        status.setText("Alice sent the encrypted message. " + "Eva intercepted a copy.");
    }

    //------------------------------------------------------------------------------------------------------------------

    private void decryptMessage() {

        String message = RSA.decrypt(encrypted, keys.privateKey());

        bobDecrypted.setText(message);

        status.setText("Bob decrypted the message using his private key.");
    }

    //------------------------------------------------------------------------------------------------------------------

    public static void launch() {

        SwingUtilities.invokeLater(() ->
                new RSAMessenger()
                        .setVisible(true));
    }

    //------------------------------------------------------------------------------------------------------------------

    public static void main(String[] args) {
        launch();
    }
}