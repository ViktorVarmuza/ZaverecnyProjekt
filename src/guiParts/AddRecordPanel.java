package guiParts;

import javax.swing.*;
import javax.swing.text.MaskFormatter;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.text.ParseException;
import java.util.ArrayList;

import data.Record;
import data.dataManager;

//Panel pro přidání nového záznamu do tabulky a aktualizaci statistik
public class AddRecordPanel extends JPanel {
    private JComboBox<String> dayComboBox;
    private JFormattedTextField dateField;
    private JSpinner hourNumberSpinner;
    private JCheckBox wasWritingCheckBox;
    private JSpinner lastTestSpinner;
    private JCheckBox teacherAngryCheckBox;
    private JCheckBox repeatSomethingCheckBox;
    private JButton addButton;
    private ArrayList<Record> records;
    private RecordsTablePanel tablePanel;
    private StatisticsPanel statisticsPanel;

    // Konstruktor pro inicializaci panelu s formulářem pro přidání záznamu
    public AddRecordPanel(ArrayList<Record> records, RecordsTablePanel tablePanel, StatisticsPanel statisticsPanel) {
        this.records = records;
        this.tablePanel = tablePanel;
        this.statisticsPanel = statisticsPanel;

        setLayout(new BorderLayout());
        setBorder(BorderFactory.createTitledBorder(BorderFactory.createLineBorder(Color.GRAY, 2), "Přidat nový záznam", 0, 0, new Font("Arial", Font.BOLD, 16), Color.BLUE));
        setBackground(new Color(250, 250, 250));

        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBackground(new Color(250, 250, 250));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.anchor = GridBagConstraints.WEST;

        Font labelFont = new Font("Arial", Font.PLAIN, 14);
        Font fieldFont = new Font("Arial", Font.PLAIN, 12);

        // Datum
        gbc.gridx = 0;
        gbc.gridy = 0;
        JLabel dateLabel = new JLabel("Datum (MM-DD):");
        dateLabel.setFont(labelFont);
        formPanel.add(dateLabel, gbc);
        gbc.gridx = 1;
        try {
            MaskFormatter dateMask = new MaskFormatter("##-##");
            dateMask.setPlaceholderCharacter('_');
            dateField = new JFormattedTextField(dateMask);
            dateField.setColumns(5);
            dateField.setFont(fieldFont);
        } catch (ParseException e) {
            dateField = new JFormattedTextField();
        }
        formPanel.add(dateField, gbc);

        // Den v týdnu
        gbc.gridx = 0;
        gbc.gridy = 1;
        JLabel dayLabel = new JLabel("Den v týdnu:");
        dayLabel.setFont(labelFont);
        formPanel.add(dayLabel, gbc);
        gbc.gridx = 1;
        String[] days = {"Pondělí", "Úterý", "Středa", "Čtvrtek", "Pátek"};
        dayComboBox = new JComboBox<>(days);
        dayComboBox.setFont(fieldFont);
        formPanel.add(dayComboBox, gbc);

        // Číslo hodiny
        gbc.gridx = 0;
        gbc.gridy = 2;
        JLabel hourLabel = new JLabel("Číslo hodiny:");
        hourLabel.setFont(labelFont);
        formPanel.add(hourLabel, gbc);
        gbc.gridx = 1;
        hourNumberSpinner = new JSpinner(new SpinnerNumberModel(1, 1, 10, 1));
        hourNumberSpinner.setFont(fieldFont);
        formPanel.add(hourNumberSpinner, gbc);

        // Psalo se
        gbc.gridx = 0;
        gbc.gridy = 3;
        JLabel writingLabel = new JLabel("Psalo se:");
        writingLabel.setFont(labelFont);
        formPanel.add(writingLabel, gbc);
        gbc.gridx = 1;
        wasWritingCheckBox = new JCheckBox();
        formPanel.add(wasWritingCheckBox, gbc);

        // Hodin od posledního testu
        gbc.gridx = 0;
        gbc.gridy = 4;
        JLabel testLabel = new JLabel("Hodin od posledního testu (0 pokud tuto hodinu):");
        testLabel.setFont(labelFont);
        formPanel.add(testLabel, gbc);
        gbc.gridx = 1;
        lastTestSpinner = new JSpinner(new SpinnerNumberModel(0, 0, 100, 1));
        lastTestSpinner.setFont(fieldFont);
        formPanel.add(lastTestSpinner, gbc);

        // Učitel naštvaný
        gbc.gridx = 0;
        gbc.gridy = 5;
        JLabel angryLabel = new JLabel("Učitel naštvaný:");
        angryLabel.setFont(labelFont);
        formPanel.add(angryLabel, gbc);
        gbc.gridx = 1;
        teacherAngryCheckBox = new JCheckBox();
        formPanel.add(teacherAngryCheckBox, gbc);

        // Řekl ať si něco zopakujeme
        gbc.gridx = 0;
        gbc.gridy = 6;
        JLabel repeatLabel = new JLabel("Řekl ať si něco zopakujeme:");
        repeatLabel.setFont(labelFont);
        formPanel.add(repeatLabel, gbc);
        gbc.gridx = 1;
        repeatSomethingCheckBox = new JCheckBox();
        formPanel.add(repeatSomethingCheckBox, gbc);

        // Tlačítko
        gbc.gridx = 0;
        gbc.gridy = 7;
        gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;
        gbc.insets = new Insets(20, 10, 10, 10);
        addButton = new JButton("Přidat záznam");
        addButton.setFont(new Font("Arial", Font.BOLD, 14));
        addButton.setBackground(new Color(100, 150, 255));
        addButton.setForeground(Color.WHITE);
        addButton.setFocusPainted(false);
        formPanel.add(addButton, gbc);

        add(formPanel, BorderLayout.CENTER);

        // Akce pro přidání záznamu po kliknutí na tlačítko

        addButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    String date = dateField.getText().replace("_", "").trim();
                    if (date.length() != 5) {
                        JOptionPane.showMessageDialog(null, "Neplatné datum!");
                        return;
                    }
                    String dayOfWeek = (String) dayComboBox.getSelectedItem();
                    int hourNumber = (Integer) hourNumberSpinner.getValue();
                    boolean wasWriting = wasWritingCheckBox.isSelected();
                    int lastTestHoursAgo = (Integer) lastTestSpinner.getValue();
                    boolean teacherAngry = teacherAngryCheckBox.isSelected();
                    boolean repeatSomething = repeatSomethingCheckBox.isSelected();

                    Record newRecord = new Record(dayOfWeek, date, hourNumber, wasWriting, lastTestHoursAgo, teacherAngry, repeatSomething);


                    records.add(new Record(dayOfWeek, date, hourNumber, wasWriting, lastTestHoursAgo, teacherAngry, repeatSomething));

                    dataManager dm = new dataManager();

                    dm.saveData(newRecord);

                    tablePanel.refreshTable(records);

                    statisticsPanel.updateStatistics(records);

                    refreshTable();

                    JOptionPane.showMessageDialog(null, "Záznam přidán!");

                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(null, "Neplatný vstup!");
                }
            }
        });
    }

    //refreshTable() pro vyčištění formuláře po přidání záznamu
    public void refreshTable() {
        dateField.setText("");
        dayComboBox.setSelectedIndex(0);
        hourNumberSpinner.setValue(1);
        wasWritingCheckBox.setSelected(false);
        lastTestSpinner.setValue(0);
        teacherAngryCheckBox.setSelected(false);
        repeatSomethingCheckBox.setSelected(false);

    }
}


