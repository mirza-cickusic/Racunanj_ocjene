
import javax.swing.*;
import java.awt.*;

public class Racunanjeocjene extends JFrame {

    private JTextField imeField;
    private JTextField bodoviField;
    private JTextField ukupnoField;
    private JTextField ocjenaField;
    private JLabel statusLabel;

    public Racunanjeocjene() {

        setTitle("Obračun ocjene - Programiranje u Javi");
        setSize(450, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(new Color(240, 244, 248));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel naslov = new JLabel("OBRAČUN OCJENE");
        naslov.setFont(new Font("Arial", Font.BOLD, 22));
        naslov.setHorizontalAlignment(SwingConstants.CENTER);

        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        panel.add(naslov, gbc);

        gbc.gridwidth = 1;

        dodajLabelu(panel, gbc, "Ime i prezime:", 1);
        imeField = dodajPolje(panel, gbc, 1);

        dodajLabelu(panel, gbc, "Broj ostvarenih bodova:", 2);
        bodoviField = dodajPolje(panel, gbc, 2);

        dodajLabelu(panel, gbc, "Ukupno bodova:", 3);
        ukupnoField = dodajPolje(panel, gbc, 3);
        ukupnoField.setEditable(false);

        dodajLabelu(panel, gbc, "Ostvarena ocjena:", 4);
        ocjenaField = dodajPolje(panel, gbc, 4);
        ocjenaField.setEditable(false);

        JButton izracunajButton = new JButton("Izračunaj");
        izracunajButton.setFont(new Font("Arial", Font.BOLD, 15));
        izracunajButton.setBackground(new Color(45, 110, 180));
        izracunajButton.setForeground(Color.WHITE);
        izracunajButton.setFocusPainted(false);

        gbc.gridx = 0;
        gbc.gridy = 5;
        gbc.gridwidth = 2;
        panel.add(izracunajButton, gbc);

        statusLabel = new JLabel("Unesite podatke studenta.");
        statusLabel.setFont(new Font("Arial", Font.BOLD, 14));
        statusLabel.setHorizontalAlignment(SwingConstants.CENTER);

        gbc.gridy = 6;
        panel.add(statusLabel, gbc);

        izracunajButton.addActionListener(e -> izracunajOcjenu());

        add(panel);
    }

    private void dodajLabelu(JPanel panel,
                             GridBagConstraints gbc,
                             String tekst, int red) {

        gbc.gridx = 0;
        gbc.gridy = red;

        JLabel label = new JLabel(tekst);
        label.setFont(new Font("Arial", Font.PLAIN, 14));

        panel.add(label, gbc);
    }

    private JTextField dodajPolje(JPanel panel,
                                  GridBagConstraints gbc,
                                  int red) {

        gbc.gridx = 1;
        gbc.gridy = red;

        JTextField field = new JTextField(15);
        field.setFont(new Font("Arial", Font.PLAIN, 14));

        panel.add(field, gbc);

        return field;
    }

    private void izracunajOcjenu() {

        try {

            String ime = imeField.getText().trim();

            if (ime.isEmpty()) {
                JOptionPane.showMessageDialog(
                        this, "Unesite ime i prezime studenta!");
                return;
            }

            int bodovi = Integer.parseInt(
                    bodoviField.getText().trim()
            );

            if (bodovi < 0 || bodovi > 100) {
                JOptionPane.showMessageDialog(
                        this, "Broj bodova mora biti između 0 i 100!");
                return;
            }

            int ocjena;

            if (bodovi <= 54) {
                ocjena = 5;
            } else if (bodovi <= 64) {
                ocjena = 6;
            } else if (bodovi <= 74) {
                ocjena = 7;
            } else if (bodovi <= 84) {
                ocjena = 8;
            } else if (bodovi <= 94) {
                ocjena = 9;
            } else {
                ocjena = 10;
            }

            ukupnoField.setText(String.valueOf(bodovi));
            ocjenaField.setText(String.valueOf(ocjena));

            if (ocjena == 5) {
                statusLabel.setText(ime + " nije položio ispit.");
                statusLabel.setForeground(Color.RED);
            } else {
                statusLabel.setText(ime + " je položio ispit!");
                statusLabel.setForeground(new Color(20, 140, 70));
            }

        } catch (NumberFormatException ex) {

            JOptionPane.showMessageDialog(
                    this,
                    "Unesite ispravan cijeli broj bodova!"
            );
        }
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            Racunanjeocjene aplikacija = new Racunanjeocjene();
            aplikacija.setVisible(true);
        });
    }
}
