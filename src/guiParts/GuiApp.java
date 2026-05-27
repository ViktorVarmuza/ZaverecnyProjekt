package guiParts;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

import data.Record;
import data.dataManager;
import data.StatisticsCalculator;

//Hlavní třída pro GUI všechny panely a menu se zde načítají a spravují

public class GuiApp extends JFrame {
    private ArrayList<Record> records; // všechny záznamy načtené ze souboru

    //všechny panely pro přidávání záznamů, zobrazení tabulky a statistik jsou zde deklarovány
    private AddRecordPanel addPanel;
    private RecordsTablePanel tablePanel;
    private StatisticsPanel statisticsPanel;
    private JTabbedPane tabbedPane;

    // Konstruktor pro inicializaci GUI, načtení dat a nastavení menu
    public GuiApp() {

        dataManager db = new dataManager();

        records = db.loadData();

        setTitle("Predikce Sítí ");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1000, 800);
        setMinimumSize(new Dimension(800, 600));

        // Menubar with improved styling
        JMenuBar menuBar = new JMenuBar();
        menuBar.setBackground(new Color(240, 240, 240));

        // Soubor menu
        JMenu fileMenu = new JMenu("Soubor");
        fileMenu.setFont(new Font("Arial", Font.BOLD, 14));

        JMenuItem exportItem = new JMenuItem("Exportovat data");
        exportItem.setFont(new Font("Arial", Font.PLAIN, 12));

        exportItem.addActionListener(e -> {
            dataManager dm = new dataManager();
            dm.exportData(this);
        });

        JMenuItem importItem = new JMenuItem("Importovat data");
        importItem.setFont(new Font("Arial", Font.PLAIN, 12));

        importItem.addActionListener(e -> {
            dataManager dm = new dataManager();
            ArrayList<Record> importedRecords = dm.importData(this);
            if (importedRecords != null) {
                records = importedRecords;
                tablePanel.refreshTable(records);
                statisticsPanel.updateStatistics(records);
            }
        });

        JMenuItem backupItem = new JMenuItem("Backup dat");
        backupItem.setFont(new Font("Arial", Font.PLAIN, 12));
        backupItem.addActionListener(e -> {
            dataManager dm = new dataManager();
            dm.backupData(this);
        });

        JMenuItem deleteAllItem = new JMenuItem("Smazat všechny záznamy");
        deleteAllItem.setFont(new Font("Arial", Font.PLAIN, 12));
        deleteAllItem.addActionListener(e -> {
            dataManager dm = new dataManager();
            dm.deleteAllRecords(this);
            records.clear();
            tablePanel.refreshTable(records);
            statisticsPanel.updateStatistics(records);
        });

        JMenuItem filePathItem = new JMenuItem("Cesta k souboru");
        filePathItem.setFont(new Font("Arial", Font.PLAIN, 12));
        filePathItem.addActionListener(e -> {
            dataManager dm = new dataManager();
            dm.showFilePath(this);
        });

        fileMenu.add(exportItem);
        fileMenu.add(importItem);
        fileMenu.add(backupItem);
        fileMenu.addSeparator();
        fileMenu.add(deleteAllItem);
        fileMenu.addSeparator();
        fileMenu.add(filePathItem);

        // Možnosti menu
        JMenu optionsMenu = new JMenu("Možnosti");
        optionsMenu.setFont(new Font("Arial", Font.BOLD, 14));

// O aplikaci
        JMenuItem aboutItem = new JMenuItem("O aplikaci");
        aboutItem.setFont(new Font("Arial", Font.PLAIN, 12));
        aboutItem.addActionListener(e -> {
            JOptionPane.showMessageDialog(
                    this,
                    "Predikce Sítí\n\n" +
                            "Aplikace slouží pro zaznamenávání hodin sítí\n" +
                            "a predikci pravděpodobnosti psaní testu.\n\n" +
                            "Uživatel může přidávat záznamy,\n" +
                            "prohlížet statistiky a analyzovat data.",
                    "O aplikaci",
                    JOptionPane.INFORMATION_MESSAGE
            );
        });

// Jak používat
        JMenuItem helpItem = new JMenuItem("Jak používat");
        helpItem.setFont(new Font("Arial", Font.PLAIN, 12));
        helpItem.addActionListener(e -> {
            JOptionPane.showMessageDialog(
                    this,
                    "1. Přidejte záznam o hodině.\n" +
                            "2. Vyplňte informace o testu.\n" +
                            "3. Data se automaticky uloží.\n" +
                            "4. Ve statistikách lze sledovat výsledky.\n" +
                            "5. V záložce Predikce lze odhadnout další test.",
                    "Jak používat",
                    JOptionPane.INFORMATION_MESSAGE
            );
        });

// Autor
        JMenuItem authorItem = new JMenuItem("Autor");
        authorItem.setFont(new Font("Arial", Font.PLAIN, 12));
        authorItem.addActionListener(e -> {
            JOptionPane.showMessageDialog(
                    this,
                    "Autor aplikace:\nViktor Varmuža",
                    "Autor",
                    JOptionPane.INFORMATION_MESSAGE
            );
        });

// Restartovat
        JMenuItem restartItem = new JMenuItem("Restartovat");
        restartItem.setFont(new Font("Arial", Font.PLAIN, 12));
        restartItem.addActionListener(e -> {
            dispose();
            SwingUtilities.invokeLater(() -> new GuiApp());
        });

// Vypnout
        JMenuItem exitItem = new JMenuItem("Vypnout");
        exitItem.setFont(new Font("Arial", Font.PLAIN, 12));
        exitItem.addActionListener(e -> System.exit(0));

        optionsMenu.add(aboutItem);
        optionsMenu.add(helpItem);
        optionsMenu.add(authorItem);
        optionsMenu.addSeparator();
        optionsMenu.add(restartItem);
        optionsMenu.add(exitItem);

        // Statistiky menu
        JMenu statisticsMenu = new JMenu("Statistiky");
        statisticsMenu.setFont(new Font("Arial", Font.BOLD, 14));

        JMenuItem totalTestsItem = new JMenuItem("Celkový počet testů");
        totalTestsItem.setFont(new Font("Arial", Font.PLAIN, 12));
        totalTestsItem.addActionListener(e -> showTotalTests());

        JMenuItem writingPercentageItem = new JMenuItem("Procento psaní");
        writingPercentageItem.setFont(new Font("Arial", Font.PLAIN, 12));
        writingPercentageItem.addActionListener(e -> showWritingPercentage());

        JMenuItem maxWritingDayItem = new JMenuItem("Den se nejvíce testy");
        maxWritingDayItem.setFont(new Font("Arial", Font.PLAIN, 12));
        maxWritingDayItem.addActionListener(e -> showDayWithMostWriting());

        JMenuItem testRequiredItem = new JMenuItem("Statistiky");
        testRequiredItem.setFont(new Font("Arial", Font.PLAIN, 12));
        testRequiredItem.addActionListener(e -> showTestRequired());

        JMenuItem lastTestDateItem = new JMenuItem("Datum posledního testu");
        lastTestDateItem.setFont(new Font("Arial", Font.PLAIN, 12));
        lastTestDateItem.addActionListener(e -> showLastTestDate());

        statisticsMenu.add(totalTestsItem);
        statisticsMenu.add(writingPercentageItem);
        statisticsMenu.add(maxWritingDayItem);

        statisticsMenu.add(lastTestDateItem);
        statisticsMenu.add(testRequiredItem);

        menuBar.add(fileMenu);
        menuBar.add(optionsMenu);
        menuBar.add(statisticsMenu);

        setJMenuBar(menuBar);

        // Tabs with custom colors
        tabbedPane = new JTabbedPane();
        tabbedPane.setFont(new Font("Arial", Font.BOLD, 14));
        tabbedPane.setBackground(new Color(220, 220, 220));

        statisticsPanel = new StatisticsPanel(records);
        tablePanel = new RecordsTablePanel(records, statisticsPanel);
        addPanel = new AddRecordPanel(records, tablePanel, statisticsPanel);

        tabbedPane.addTab("Přidat záznam", addPanel);
        tabbedPane.addTab("Predikce", new PredictionPanel());
        tabbedPane.addTab("Záznamy", tablePanel);
        tabbedPane.addTab("Statistiky", statisticsPanel);

        add(tabbedPane);

        setLocationRelativeTo(null);
        setVisible(true);
    }


    // Metody pro zobrazení statistik v dialogových oknech

    private void showTotalTests() {
        StatisticsCalculator calc = new StatisticsCalculator(records);
        int totalTests = calc.getTotalTests();
        JOptionPane.showMessageDialog(this, "Celkový počet testů:\n" + totalTests + " testů", "Statistika", JOptionPane.INFORMATION_MESSAGE);
    }

    private void showWritingPercentage() {
        StatisticsCalculator calc = new StatisticsCalculator(records);
        double percentage = calc.calculateWritingPercentage();
        JOptionPane.showMessageDialog(this, "Procento psaní:\n" + String.format("%.1f", percentage) + "%", "Statistika", JOptionPane.INFORMATION_MESSAGE);
    }

    private void showDayWithMostWriting() {
        StatisticsCalculator calc = new StatisticsCalculator(records);
        String day = calc.getDayWithMostWriting();
        JOptionPane.showMessageDialog(this, "Den se nejvíce testy:\n" + day, "Statistika", JOptionPane.INFORMATION_MESSAGE);
    }

    private void showTestRequired() {
        tabbedPane.setSelectedIndex(3); // Přepne na tab "Statistiky"
    }

    private void showLastTestDate() {
        StatisticsCalculator calc = new StatisticsCalculator(records);
        String date = calc.getLastTestDate();
        JOptionPane.showMessageDialog(this, "Datum posledního testu:\n" + date, "Statistika", JOptionPane.INFORMATION_MESSAGE);
    }


    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new GuiApp());
    }
}
