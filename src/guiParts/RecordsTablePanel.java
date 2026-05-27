package guiParts;

import javax.swing.*;
import javax.swing.event.TableModelEvent;
import javax.swing.event.TableModelListener;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;
import data.Record;
import data.dataManager;
//panel pro zobrazení všech záznamů o testech
public class RecordsTablePanel extends JPanel {
    private JTable table;
    private DefaultTableModel model;
    private dataManager dm;
    private ArrayList<Record> records;
    private StatisticsPanel statisticsPanel;

    // Konstruktor pro inicializaci panelu s tabulkou záznamů a přidání listeneru pro detekci změn v tabulce
    public RecordsTablePanel(ArrayList<Record> records, StatisticsPanel statisticsPanel) {
        this.records = records;
        this.statisticsPanel = statisticsPanel;
        setLayout(new BorderLayout());
        setBorder(BorderFactory.createTitledBorder(BorderFactory.createLineBorder(Color.GRAY, 2), "Seznam záznamů", 0, 0, new Font("Arial", Font.BOLD, 16), Color.BLUE));
        setBackground(new Color(250, 250, 250));

        dm = new dataManager();
        this.records = records;

        model = new DefaultTableModel();
        model.addColumn("Den v týdnu");
        model.addColumn("Datum");
        model.addColumn("Číslo hodiny");
        model.addColumn("Psalo se");
        model.addColumn("Hodin od posledního testu");
        model.addColumn("Učitel naštvaný");
        model.addColumn("Řekl ať si něco zopakujeme");

        for (Record record : records) {
            model.addRow(new Object[]{record.getDayOfWeek(), record.getDate(), record.getHourNumber(), record.isWasWriting(), record.getLastTestHoursAgo(), record.isTeacherAngry(), record.isRepeatSomething()});
        }

        table = new JTable(model);
        table.setFont(new Font("Arial", Font.PLAIN, 12));
        table.setRowHeight(25);
        table.getTableHeader().setFont(new Font("Arial", Font.BOLD, 14));
        table.getTableHeader().setBackground(new Color(200, 200, 200));
        table.setSelectionBackground(new Color(173, 216, 230));
        table.setGridColor(Color.LIGHT_GRAY);
        table.setShowGrid(true);

        // Přidání TableModelListener pro detekci změn v tabulce
        model.addTableModelListener(new TableModelListener() {
            @Override
            public void tableChanged(TableModelEvent e) {
                if (e.getType() == TableModelEvent.UPDATE) {
                    try {
                        // Sbírám všechny data z tabulky do ArrayList
                        ArrayList<Record> updatedRecords = new ArrayList<>();
                        for (int i = 0; i < model.getRowCount(); i++) {
                            String dayOfWeek = String.valueOf(model.getValueAt(i, 0));
                            String date = String.valueOf(model.getValueAt(i, 1));
                            int hourNumber = Integer.parseInt(String.valueOf(model.getValueAt(i, 2)));
                            boolean wasWriting = Boolean.parseBoolean(String.valueOf(model.getValueAt(i, 3)));
                            int lastTestHoursAgo = Integer.parseInt(String.valueOf(model.getValueAt(i, 4)));
                            boolean teacherAngry = Boolean.parseBoolean(String.valueOf(model.getValueAt(i, 5)));
                            boolean repeatSomething = Boolean.parseBoolean(String.valueOf(model.getValueAt(i, 6)));
                            
                            // Získám ID z původního záznamu
                            String id = "";
                            if (i < records.size()) {
                                id = records.get(i).getId();
                            }
                            
                            Record record = new Record(dayOfWeek, date, hourNumber, wasWriting, lastTestHoursAgo, teacherAngry, repeatSomething);
                            record.setId(id);
                            updatedRecords.add(record);
                        }
                        
                        // Pošlu celou tabulku do dataManageru
                        dm.updateData(updatedRecords);
                        
                        // Aktualizuji lokální referenci
                        RecordsTablePanel.this.records = updatedRecords;
                        
                        // Aktualizuji statistiky
                        if (statisticsPanel != null) {
                            statisticsPanel.updateStatistics(updatedRecords);
                        }
                        
                        JOptionPane.showMessageDialog(RecordsTablePanel.this, "Tabulka byla uložena!");
                    } catch (NumberFormatException ex) {
                        JOptionPane.showMessageDialog(RecordsTablePanel.this, "Chyba: Neplatný formát dat! Čísla a boolean (true/false) musí být správně zadána.", "Chyba v datech", JOptionPane.ERROR_MESSAGE);
                    }
                }
            }
        });

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBorder(BorderFactory.createEmptyBorder());

        add(scrollPane, BorderLayout.CENTER);
    }
    //refreshne tabulku s aktualizovanými záznamy, například po přidání nového záznamu nebo po načtení záznamů ze souboru
    public void refreshTable(ArrayList<Record> records) {
        this.records = records;
        model.setRowCount(0);
        for (Record record : records) {
            model.addRow(new Object[]{record.getDayOfWeek(), record.getDate(), record.getHourNumber(), record.isWasWriting(), record.getLastTestHoursAgo(), record.isTeacherAngry(), record.isRepeatSomething()});
        }
    }
}
