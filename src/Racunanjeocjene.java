import javax.swing.*; // Uvozi Swing komponente koje koristimo za prozor, dugmad, oznake i polja za unos.
import java.awt.*; // Uvozi klase za raspored elemenata, boje i fontove.

public class Racunanjeocjene extends JFrame { // Klasa predstavlja glavni prozor aplikacije za obračun ocjene.

    private JTextField imeField; // Polje u koje se unosi ime i prezime studenta.
    private JTextField bodoviField; // Polje u koje se unosi broj ostvarenih bodova.
    private JTextField ukupnoField; // Polje u kojem se prikazuje ukupan broj bodova.
    private JTextField ocjenaField; // Polje u kojem se prikazuje izračunata ocjena.
    private JLabel statusLabel; // Oznaka koja prikazuje da li je student položio ispit.

    public Racunanjeocjene() { // Konstruktor koji postavlja izgled i elemente aplikacije.

        setTitle("Obračun ocjene - Programiranje u Javi"); // Postavlja naziv prozora aplikacije.
        setSize(450, 400); // Određuje širinu i visinu prozora.
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // Zatvara aplikaciju kada korisnik zatvori prozor.
        setLocationRelativeTo(null); // Postavlja prozor na sredinu ekrana.
        setResizable(false); // Onemogućava promjenu veličine prozora.

        JPanel panel = new JPanel(new GridBagLayout()); // Kreira panel koji omogućava raspoređivanje elemenata po redovima i kolonama.
        panel.setBackground(new Color(240, 244, 248)); // Postavlja svijetlu boju pozadine panela.

        GridBagConstraints gbc = new GridBagConstraints(); // Kreira objekat koji određuje položaj elemenata na panelu.
        gbc.insets = new Insets(10, 10, 10, 10); // Postavlja razmak oko svakog elementa.
        gbc.fill = GridBagConstraints.HORIZONTAL; // Omogućava da se elementi šire horizontalno.

        JLabel naslov = new JLabel("OBRAČUN OCJENE"); // Kreira naslov aplikacije.
        naslov.setFont(new Font("Arial", Font.BOLD, 22)); // Postavlja font, debljinu i veličinu naslova.
        naslov.setHorizontalAlignment(SwingConstants.CENTER); // Poravnava naslov na sredinu.

        gbc.gridx = 0; // Postavlja naslov u prvu kolonu.
        gbc.gridy = 0; // Postavlja naslov u prvi red.
        gbc.gridwidth = 2; // Omogućava da naslov zauzima dvije kolone.
        panel.add(naslov, gbc); // Dodaje naslov na panel.

        gbc.gridwidth = 1; // Vraća širinu elemenata na jednu kolonu.

        dodajLabelu(panel, gbc, "Ime i prezime:", 1); // Dodaje tekst koji označava polje za ime i prezime.
        imeField = dodajPolje(panel, gbc, 1); // Kreira polje u koje se unosi ime i prezime studenta.

        dodajLabelu(panel, gbc, "Broj ostvarenih bodova:", 2); // Dodaje tekst koji označava polje za broj bodova.
        bodoviField = dodajPolje(panel, gbc, 2); // Kreira polje za unos ostvarenih bodova.

        dodajLabelu(panel, gbc, "Ukupno bodova:", 3); // Dodaje tekst koji označava prikaz ukupnog broja bodova.
        ukupnoField = dodajPolje(panel, gbc, 3); // Kreira polje za prikaz ukupnog broja bodova.
        ukupnoField.setEditable(false); // Onemogućava ručno mijenjanje vrijednosti u ovom polju.

        dodajLabelu(panel, gbc, "Ostvarena ocjena:", 4); // Dodaje tekst koji označava polje za prikaz ocjene.
        ocjenaField = dodajPolje(panel, gbc, 4); // Kreira polje za prikaz ostvarene ocjene.
        ocjenaField.setEditable(false); // Onemogućava ručno mijenjanje izračunate ocjene.

        JButton izracunajButton = new JButton("Izračunaj"); // Kreira dugme za pokretanje obračuna ocjene.
        izracunajButton.setFont(new Font("Arial", Font.BOLD, 15)); // Postavlja font i veličinu teksta na dugmetu.
        izracunajButton.setBackground(new Color(45, 110, 180)); // Postavlja plavu boju pozadine dugmeta.
        izracunajButton.setForeground(Color.WHITE); // Postavlja bijelu boju teksta na dugmetu.
        izracunajButton.setFocusPainted(false); // Uklanja okvir koji se pojavljuje kada dugme dobije fokus.

        gbc.gridx = 0; // Postavlja dugme u prvu kolonu.
        gbc.gridy = 5; // Postavlja dugme u šesti red.
        gbc.gridwidth = 2; // Omogućava da dugme zauzima obje kolone.
        panel.add(izracunajButton, gbc); // Dodaje dugme na panel.

        statusLabel = new JLabel("Unesite podatke studenta."); // Kreira poruku koja se prikazuje ispod dugmeta.
        statusLabel.setFont(new Font("Arial", Font.BOLD, 14)); // Postavlja font i veličinu statusne poruke.
        statusLabel.setHorizontalAlignment(SwingConstants.CENTER); // Poravnava statusnu poruku na sredinu.

        gbc.gridy = 6; // Postavlja statusnu poruku u sedmi red.
        panel.add(statusLabel, gbc); // Dodaje statusnu poruku na panel.

        izracunajButton.addActionListener(e -> izracunajOcjenu()); // Poziva metodu za obračun ocjene kada korisnik klikne na dugme.

        add(panel); // Dodaje kompletan panel u glavni prozor aplikacije.
    }

    private void dodajLabelu(JPanel panel, // Metoda prima panel na koji dodaje tekstualnu oznaku.
                             GridBagConstraints gbc, // Prima podešavanja za položaj oznake na panelu.
                             String tekst, int red) { // Prima tekst oznake i broj reda u kojem će se prikazati.

        gbc.gridx = 0; // Postavlja oznaku u prvu kolonu.
        gbc.gridy = red; // Postavlja oznaku u red koji je proslijeđen metodi.

        JLabel label = new JLabel(tekst); // Kreira oznaku sa tekstom koji je proslijeđen metodi.
        label.setFont(new Font("Arial", Font.PLAIN, 14)); // Postavlja font i veličinu teksta oznake.

        panel.add(label, gbc); // Dodaje oznaku na panel prema zadatom rasporedu.
    }

    private JTextField dodajPolje(JPanel panel, // Metoda prima panel na koji dodaje polje za unos.
                                  GridBagConstraints gbc, // Prima podešavanja za položaj polja.
                                  int red) { // Prima broj reda u kojem će se polje prikazati.

        gbc.gridx = 1; // Postavlja polje u drugu kolonu.
        gbc.gridy = red; // Postavlja polje u red koji je proslijeđen metodi.

        JTextField field = new JTextField(15); // Kreira tekstualno polje širine 15 znakova.
        field.setFont(new Font("Arial", Font.PLAIN, 14)); // Postavlja font i veličinu teksta u polju.

        panel.add(field, gbc); // Dodaje polje na panel prema zadatom rasporedu.

        return field; // Vraća kreirano polje kako bi se moglo koristiti u ostatku programa.
    }

    private void izracunajOcjenu() { // Metoda provjerava unesene podatke i računa ocjenu studenta.

        try { // Pokreće dio koda u kojem može doći do greške prilikom pretvaranja teksta u broj.

            String ime = imeField.getText().trim(); // Preuzima ime studenta i uklanja praznine s početka i kraja teksta.

            if (ime.isEmpty()) { // Provjerava da li je polje za ime i prezime prazno.
                JOptionPane.showMessageDialog( // Prikazuje poruku korisniku.
                        this, "Unesite ime i prezime studenta!"); // Objašnjava da je potrebno unijeti ime i prezime.
                return; // Prekida metodu jer ime nije uneseno.
            }

            int bodovi = Integer.parseInt( // Pretvara uneseni tekst u cijeli broj.
                    bodoviField.getText().trim() // Preuzima broj bodova i uklanja nepotrebne praznine.
            );

            if (bodovi < 0 || bodovi > 100) { // Provjerava da li je broj bodova manji od nule ili veći od 100.
                JOptionPane.showMessageDialog( // Prikazuje poruku o neispravnom broju bodova.
                        this, "Broj bodova mora biti između 0 i 100!"); // Objašnjava dozvoljeni raspon bodova.
                return; // Prekida metodu ako broj bodova nije ispravan.
            }

            int ocjena; // Priprema promjenljivu u koju će se smjestiti izračunata ocjena.

            if (bodovi <= 54) { // Provjerava da li je student ostvario najviše 54 boda.
                ocjena = 5; // Dodjeljuje ocjenu 5 ako student nije položio ispit.
            } else if (bodovi <= 64) { // Provjerava da li student ima između 55 i 64 boda.
                ocjena = 6; // Dodjeljuje ocjenu 6.
            } else if (bodovi <= 74) { // Provjerava da li student ima između 65 i 74 boda.
                ocjena = 7; // Dodjeljuje ocjenu 7.
            } else if (bodovi <= 84) { // Provjerava da li student ima između 75 i 84 boda.
                ocjena = 8; // Dodjeljuje ocjenu 8.
            } else if (bodovi <= 94) { // Provjerava da li student ima između 85 i 94 boda.
                ocjena = 9; // Dodjeljuje ocjenu 9.
            } else { // Izvršava se ako student ima od 95 do 100 bodova.
                ocjena = 10; // Dodjeljuje ocjenu 10.
            }

            ukupnoField.setText(String.valueOf(bodovi)); // Pretvara broj bodova u tekst i prikazuje ga u polju za ukupan broj bodova.
            ocjenaField.setText(String.valueOf(ocjena)); // Pretvara ocjenu u tekst i prikazuje je u odgovarajućem polju.

            if (ocjena == 5) { // Provjerava da li je student dobio ocjenu 5.
                statusLabel.setText(ime + " nije položio ispit."); // Prikazuje poruku da student nije položio ispit.
                statusLabel.setForeground(Color.RED); // Postavlja crvenu boju poruke.
            } else { // Izvršava se ako je student dobio prolaznu ocjenu.
                statusLabel.setText(ime + " je položio ispit!"); // Prikazuje poruku da je student položio ispit.
                statusLabel.setForeground(new Color(20, 140, 70)); // Postavlja zelenu boju poruke.
            }

        } catch (NumberFormatException ex) { // Hvata grešku ako uneseni broj bodova nije moguće pretvoriti u cijeli broj.

            JOptionPane.showMessageDialog( // Prikazuje poruku o grešci korisniku.
                    this, // Poruku povezuje sa glavnim prozorom aplikacije.
                    "Unesite ispravan cijeli broj bodova!" // Objašnjava da je potrebno unijeti cijeli broj.
            );
        }
    }

    public static void main(String[] args) { // Glavna metoda od koje počinje pokretanje programa.

        SwingUtilities.invokeLater(() -> { // Pokreće kreiranje prozora na odgovarajućoj Swing niti.
            Racunanjeocjene aplikacija = new Racunanjeocjene(); // Kreira novi objekat aplikacije za obračun ocjene.
            aplikacija.setVisible(true); // Prikazuje prozor aplikacije na ekranu.
        });
    }
}
