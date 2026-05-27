package data;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileWriter;
import java.io.FileReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import javax.swing.JFileChooser;
import javax.swing.JOptionPane;
import javax.swing.filechooser.FileNameExtensionFilter;

public class dataManager {
    private static final String CSV_FILE = "records.csv";


    //načte data ze souboru

    public ArrayList<Record> loadData() {
        ArrayList<Record> records = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(CSV_FILE))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.trim().isEmpty()) continue;
                String[] parts = line.split(",");


                String id = parts[0];
                String dayOfWeek = parts[1];
                String date = parts[2];
                int hourNumber = Integer.parseInt(parts[3]);
                boolean wasWriting = Boolean.parseBoolean(parts[4]);
                int lastTestHoursAgo = Integer.parseInt(parts[5]);
                boolean teacherAngry = Boolean.parseBoolean(parts[6]);
                boolean repeatSomething = Boolean.parseBoolean(parts[7]);
                Record record = new Record(dayOfWeek, date, hourNumber, wasWriting, lastTestHoursAgo, teacherAngry, repeatSomething);
                record.setId(id); // Nastaví ID ze souboru
                records.add(record);

            }
        } catch (IOException e) {
            System.err.println("Chyba při čtení souboru: " + e.getMessage());
        } catch (NumberFormatException e) {
            System.err.println("Neplatný formát dat v souboru");
        }
        return records;
    }


    //ulozi novy zaznam do souboru
    public void saveData(Record record) {
        try (FileWriter writer = new FileWriter(CSV_FILE, true)) {
            // Append record to CSV file
            writer.append(record.getId()).append(",");
            writer.append(record.getDayOfWeek()).append(",");
            writer.append(record.getDate()).append(",");
            writer.append(String.valueOf(record.getHourNumber())).append(",");
            writer.append(String.valueOf(record.isWasWriting())).append(",");
            writer.append(String.valueOf(record.getLastTestHoursAgo())).append(",");
            writer.append(String.valueOf(record.isTeacherAngry())).append(",");
            writer.append(String.valueOf(record.isRepeatSomething()));
            writer.append("\n");
        } catch (IOException e) {
            System.err.println("Chyba při ukládání dat do CSV: " + e.getMessage());
        }
    }

    // Přepíšeme celý CSV soubor s novými daty
    public void updateData(ArrayList<Record> records) {

        try (FileWriter writer = new FileWriter(CSV_FILE, false)) {
            for (Record record : records) {
                writer.append(record.getId()).append(",");
                writer.append(record.getDayOfWeek()).append(",");
                writer.append(record.getDate()).append(",");
                writer.append(String.valueOf(record.getHourNumber())).append(",");
                writer.append(String.valueOf(record.isWasWriting())).append(",");
                writer.append(String.valueOf(record.getLastTestHoursAgo())).append(",");
                writer.append(String.valueOf(record.isTeacherAngry())).append(",");
                writer.append(String.valueOf(record.isRepeatSomething()));
                writer.append("\n");
            }
            System.out.println("CSV soubor byl aktualizován s " + records.size() + " záznamy");
        } catch (IOException e) {
            System.err.println("Chyba při aktualizaci dat: " + e.getMessage());
        }
    }

    // Export dat do vybraného souboru
    public void exportData(javax.swing.JFrame parentFrame) {
        JFileChooser fileChooser = new JFileChooser();
        fileChooser.setDialogTitle("Exportovat data");
        fileChooser.setFileFilter(new FileNameExtensionFilter("CSV soubory (*.csv)", "csv"));
        fileChooser.setSelectedFile(new File("export_zaznamy.csv"));

        int result = fileChooser.showSaveDialog(parentFrame);
        if (result == JFileChooser.APPROVE_OPTION) {
            try {
                File file = fileChooser.getSelectedFile();
                try (FileWriter writer = new FileWriter(file)) {
                    ArrayList<Record> records = loadData();
                    for (Record r : records) {
                        writer.write(r.toString() + "\n");
                    }
                }
                JOptionPane.showMessageDialog(parentFrame, "Data úspěšně exportována:\n" + file.getAbsolutePath(), "Úspěch", JOptionPane.INFORMATION_MESSAGE);
            } catch (IOException e) {
                JOptionPane.showMessageDialog(parentFrame, "Chyba při exportu: " + e.getMessage(), "Chyba", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    // Import dat z vybraného souboru
    public ArrayList<Record> importData(javax.swing.JFrame parentFrame) {
        JFileChooser fileChooser = new JFileChooser();
        fileChooser.setDialogTitle("Importovat data");
        fileChooser.setFileFilter(new FileNameExtensionFilter("CSV soubory (*.csv)", "csv"));

        int result = fileChooser.showOpenDialog(parentFrame);
        if (result == JFileChooser.APPROVE_OPTION) {
            try {
                File file = fileChooser.getSelectedFile();
                int confirm = JOptionPane.showConfirmDialog(parentFrame,
                        "Opravdu chceš nahradit stávající data novými?\nStará data ztracena!",
                        "Potvrzení", JOptionPane.YES_NO_OPTION);

                if (confirm == JOptionPane.YES_OPTION) {
                    // Nakopíruj vybraný soubor do records.csv
                    Files.copy(file.toPath(), new File(CSV_FILE).toPath(), StandardCopyOption.REPLACE_EXISTING);

                    // Znovu načti a vrať data
                    ArrayList<Record> records = loadData();
                    JOptionPane.showMessageDialog(parentFrame, "Data úspěšně importována!", "Úspěch", JOptionPane.INFORMATION_MESSAGE);
                    return records;
                }
            } catch (IOException e) {
                JOptionPane.showMessageDialog(parentFrame, "Chyba při importu: " + e.getMessage(), "Chyba", JOptionPane.ERROR_MESSAGE);
            }
        }
        return null;
    }

    // Backup dat do vybraného místa s časovým razítkem
    public void backupData(javax.swing.JFrame parentFrame) {
        JFileChooser fileChooser = new JFileChooser();
        fileChooser.setDialogTitle("Uložit backup");

        // Vytvoř výchozí jméno s časovým razítkem
        LocalDateTime now = LocalDateTime.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd_HH-mm-ss");
        String timestamp = now.format(formatter);
        String backupName = "records_backup_" + timestamp + ".csv";

        fileChooser.setSelectedFile(new File(backupName));
        fileChooser.setFileFilter(new FileNameExtensionFilter("CSV soubory (*.csv)", "csv"));

        int result = fileChooser.showSaveDialog(parentFrame);
        if (result == JFileChooser.APPROVE_OPTION) {
            try {
                File file = fileChooser.getSelectedFile();
                Files.copy(new File(CSV_FILE).toPath(), file.toPath(), StandardCopyOption.REPLACE_EXISTING);
                JOptionPane.showMessageDialog(parentFrame, "Backup úspěšně vytvořen:\n" + file.getAbsolutePath(), "Úspěch", JOptionPane.INFORMATION_MESSAGE);
            } catch (IOException e) {
                JOptionPane.showMessageDialog(parentFrame, "Chyba při backupu: " + e.getMessage(), "Chyba", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    // Smazat všechny záznamy
    public void deleteAllRecords(javax.swing.JFrame parentFrame) {
        int confirm = JOptionPane.showConfirmDialog(parentFrame,
                "Opravdu chceš smazat všechny záznamy?\nTato akce se nedá vrátit!",
                "Potvrzení", JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE);

        if (confirm == JOptionPane.YES_OPTION) {
            try {
                // Vymyž soubor
                FileWriter writer = new FileWriter(CSV_FILE);
                writer.close();

                JOptionPane.showMessageDialog(parentFrame, "Všechny záznamy byly smazány!", "Hotovo", JOptionPane.INFORMATION_MESSAGE);
            } catch (IOException e) {
                JOptionPane.showMessageDialog(parentFrame, "Chyba při mazání: " + e.getMessage(), "Chyba", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    // Zobrazit cestu k souboru
    public void showFilePath(javax.swing.JFrame parentFrame) {
        try {
            File file = new File(CSV_FILE);
            String absolutePath = file.getAbsolutePath();
            JOptionPane.showMessageDialog(parentFrame, "Cesta k souboru:\n" + absolutePath, "Informace", JOptionPane.INFORMATION_MESSAGE);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(parentFrame, "Chyba: " + e.getMessage(), "Chyba", JOptionPane.ERROR_MESSAGE);
        }
    }
}
