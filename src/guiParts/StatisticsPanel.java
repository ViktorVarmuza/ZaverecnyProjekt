package guiParts;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.Map;
import data.Record;
import data.StatisticsCalculator;

// panel pro statistiky záznamů, zobrazuje celkové statistiky a statistiky podle dne v týdnu
public class StatisticsPanel extends JPanel {
    private ArrayList<Record> records;

    public StatisticsPanel(ArrayList<Record> records) {
        this.records = records;
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        setBackground(new Color(250, 250, 250));
        setBorder(BorderFactory.createTitledBorder(BorderFactory.createLineBorder(Color.GRAY, 2), "Statistiky", 0, 0, new Font("Arial", Font.BOLD, 16), Color.BLUE));

        // Vytvoříme a přidáme jednotlivé statistiky
        add(createWritingStatistics());
        add(Box.createVerticalStrut(20));
        add(createDayStatistics());
        add(Box.createVerticalGlue());
    }

    // Vytvoří panel pro zobrazení celkových statistik psaní a procenta psaní
    private JPanel createWritingStatistics() {
        JPanel panel = new JPanel();
        panel.setLayout(new FlowLayout(FlowLayout.LEFT));
        panel.setBackground(new Color(220, 240, 255));
        panel.setBorder(BorderFactory.createLineBorder(Color.GRAY, 1));

        if (records.isEmpty()) {
            panel.add(new JLabel("Žádné záznamy"));
            return panel;
        }

        StatisticsCalculator calc = new StatisticsCalculator(records);
        int writingCount = calc.getWritingCount();
        double percentage = calc.calculateWritingPercentage();

        JLabel label = new JLabel(String.format("Psalo se: %d/%d hodin (%.1f%%)", writingCount, records.size(), percentage));
        label.setFont(new Font("Arial", Font.BOLD, 14));
        label.setForeground(new Color(0, 100, 200));

        panel.add(label);
        return panel;
    }


    // Vytvoří panel pro zobrazení statistik psaní podle dne v týdnu, včetně počtu a procenta pro každý den
    private JPanel createDayStatistics() {
        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(0, 2, 10, 10));
        panel.setBackground(new Color(240, 255, 240));
        panel.setBorder(BorderFactory.createLineBorder(Color.GRAY, 1));
        panel.setBorder(BorderFactory.createTitledBorder(BorderFactory.createLineBorder(Color.GRAY, 1), "Statistiky podle dne v týdnu", 0, 0, new Font("Arial", Font.BOLD, 12), Color.BLACK));

        StatisticsCalculator calc = new StatisticsCalculator(records);
        Map<String, Integer> dayWriting = calc.getDayWritingCount();
        Map<String, Integer> dayCount = calc.getDayTotalCount();

        String[] daysOfWeek = {"Pondělí", "Úterý", "Středa", "Čtvrtek", "Pátek"};

        // Přidáváme do panelu
        for (String day : daysOfWeek) {
            int total = dayCount.get(day);
            int writing = dayWriting.get(day);
            double percentage = total > 0 ? (double) writing / total * 100 : 0;
            
            JLabel dayLabel = new JLabel(day + ":");
            dayLabel.setFont(new Font("Arial", Font.PLAIN, 12));
            
            JLabel statsLabel = new JLabel(String.format("Psalo se: %d/%d (%.1f%%)", writing, total, percentage));
            statsLabel.setFont(new Font("Arial", Font.BOLD, 12));
            statsLabel.setForeground(new Color(0, 100, 200));

            panel.add(dayLabel);
            panel.add(statsLabel);
        }

        return panel;
    }
    // Metoda pro aktualizaci statistik při změně záznamů, znovu vytvoří všechny statistiky
    public void updateStatistics(ArrayList<Record> records) {
        this.records = records;
        removeAll();
        add(createWritingStatistics());
        add(Box.createVerticalStrut(20));
        add(createDayStatistics());
        revalidate();
        repaint();
    }
}

