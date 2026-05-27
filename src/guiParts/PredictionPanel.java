package guiParts;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import data.Model;
//panel ve kterém se dela predikce jestli se bude psát test :D
public class PredictionPanel extends JPanel {
    private JComboBox<String> dayComboBox;
    private JSpinner hourNumberSpinner;
    private JSpinner lastTestSpinner;
    private JCheckBox teacherAngryCheckBox;
    private JCheckBox repeatSomethingCheckBox;
    private JButton predictButton;
    private JLabel resultLabel;
    //inicilace panelu
    public PredictionPanel() {
        setLayout(new BorderLayout());
        setBorder(BorderFactory.createTitledBorder(BorderFactory.createLineBorder(Color.GRAY, 2), "Predikce", 0, 0, new Font("Arial", Font.BOLD, 16), Color.BLUE));
        setBackground(new Color(250, 250, 250));

        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBackground(new Color(250, 250, 250));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.anchor = GridBagConstraints.WEST;

        Font labelFont = new Font("Arial", Font.PLAIN, 14);
        Font fieldFont = new Font("Arial", Font.PLAIN, 12);

        // Den v týdnu
        gbc.gridx = 0;
        gbc.gridy = 0;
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
        gbc.gridy = 1;
        JLabel hourLabel = new JLabel("Číslo hodiny:");
        hourLabel.setFont(labelFont);
        formPanel.add(hourLabel, gbc);
        gbc.gridx = 1;
        hourNumberSpinner = new JSpinner(new SpinnerNumberModel(1, 1, 10, 1));
        hourNumberSpinner.setFont(fieldFont);
        formPanel.add(hourNumberSpinner, gbc);

        // Hodin od posledního testu
        gbc.gridx = 0;
        gbc.gridy = 2;
        JLabel testLabel = new JLabel("Hodin od posledního testu (0 pokud tuto hodinu):");
        testLabel.setFont(labelFont);
        formPanel.add(testLabel, gbc);
        gbc.gridx = 1;
        lastTestSpinner = new JSpinner(new SpinnerNumberModel(0, 0, 100, 1));
        lastTestSpinner.setFont(fieldFont);
        formPanel.add(lastTestSpinner, gbc);

        // Učitel naštvaný
        gbc.gridx = 0;
        gbc.gridy = 3;
        JLabel angryLabel = new JLabel("Učitel naštvaný:");
        angryLabel.setFont(labelFont);
        formPanel.add(angryLabel, gbc);
        gbc.gridx = 1;
        teacherAngryCheckBox = new JCheckBox();
        formPanel.add(teacherAngryCheckBox, gbc);

        // Řekl ať si něco zopakujeme
        gbc.gridx = 0;
        gbc.gridy = 4;
        JLabel repeatLabel = new JLabel("Řekl ať si něco zopakujeme:");
        repeatLabel.setFont(labelFont);
        formPanel.add(repeatLabel, gbc);
        gbc.gridx = 1;
        repeatSomethingCheckBox = new JCheckBox();
        formPanel.add(repeatSomethingCheckBox, gbc);

        // Tlačítko
        gbc.gridx = 0;
        gbc.gridy = 5;
        gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;
        gbc.insets = new Insets(20, 10, 10, 10);
        predictButton = new JButton("Predikovat");
        predictButton.setFont(new Font("Arial", Font.BOLD, 14));
        predictButton.setBackground(new Color(100, 150, 255));
        predictButton.setForeground(Color.WHITE);
        predictButton.setFocusPainted(false);
        formPanel.add(predictButton, gbc);

        resultLabel = new JLabel("Predikce: ");
        resultLabel.setHorizontalAlignment(SwingConstants.CENTER);
        resultLabel.setFont(new Font("Arial", Font.BOLD, 16));
        resultLabel.setForeground(Color.DARK_GRAY);

        add(formPanel, BorderLayout.NORTH);
        add(resultLabel, BorderLayout.CENTER);


        // Akce pro tlačítko predikce
        predictButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    String dayOfWeek = (String) dayComboBox.getSelectedItem();
                    int hourNumber = (Integer) hourNumberSpinner.getValue();
                    int lastTestHoursAgo = (Integer) lastTestSpinner.getValue();
                    boolean teacherAngry = teacherAngryCheckBox.isSelected();
                    boolean repeatSomething = repeatSomethingCheckBox.isSelected();

                    Model model = new Model("records.csv");

                    Object[] result = model.makePredict(
                            dayOfWeek,
                            hourNumber,
                            lastTestHoursAgo,
                            teacherAngry,
                            repeatSomething
                    );


                    boolean writing = (boolean) result[0];
                    double percent = (double) result[1];

                    String predictionText = writing ? "Ano" : "Ne";
                    String probabilityText = String.format("%.2f", percent) + "%";

                    resultLabel.setText(
                            "Predikce pro " + dayOfWeek + " " + hourNumber + ". hodinu: " + predictionText + " (" + probabilityText + ")"
                    );

                } catch (Exception ex) {
                    ex.printStackTrace(); // nebo log
                    resultLabel.setText("Chyba při predikci modelu.");
                }
            }
        });
    }
}
