package data;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

// Třída pro výpočet statistik z dat

public class StatisticsCalculator {
    private ArrayList<Record> records;


    public StatisticsCalculator(ArrayList<Record> records) {
        this.records = records;
    }

    // Celkový počet testů (záznamů)
    public int getTotalTests() {
        return records.size();
    }

    // Procento hodin, kdy se psalo
    public double calculateWritingPercentage() {
        if (records.isEmpty()) return 0;
        
        int writingCount = 0;
        for (Record record : records) {
            if (record.isWasWriting()) {
                writingCount++;
            }
        }
        return (double) writingCount / records.size() * 100;
    }

    // Den se nejvíce testy (psaním)
    public String getDayWithMostWriting() {
        Map<String, Integer> dayWriting = new HashMap<>();
        
        String[] days = {"Pondělí", "Úterý", "Středa", "Čtvrtek", "Pátek"};
        for (String day : days) {
            dayWriting.put(day, 0);
        }
        
        for (Record record : records) {
            if (record.isWasWriting()) {
                String day = record.getDayOfWeek();
                dayWriting.put(day, dayWriting.getOrDefault(day, 0) + 1);
            }
        }
        
        String maxDay = "";
        int maxCount = 0;
        for (Map.Entry<String, Integer> entry : dayWriting.entrySet()) {
            if (entry.getValue() > maxCount) {
                maxCount = entry.getValue();
                maxDay = entry.getKey();
            }
        }
        
        return maxDay.isEmpty() ? "Žádné testy" : maxDay + " (" + maxCount + " testů)";
    }


    // Datum posledního testu
    public String getLastTestDate() {
        if (records.isEmpty()) return "Žádné testy";
        
        Record lastTest = records.get(records.size() - 1);
        return lastTest.getDate();
    }

    // Statické metody pro StatisticsPanel - psaní statistiky
    public Map<String, Integer> getDayWritingCount() {
        Map<String, Integer> dayWriting = new HashMap<>();
        Map<String, Integer> dayCount = new HashMap<>();
        
        String[] days = {"Pondělí", "Úterý", "Středa", "Čtvrtek", "Pátek"};
        for (String day : days) {
            dayWriting.put(day, 0);
            dayCount.put(day, 0);
        }
        
        for (Record record : records) {
            String day = record.getDayOfWeek();
            dayCount.put(day, dayCount.getOrDefault(day, 0) + 1);
            if (record.isWasWriting()) {
                dayWriting.put(day, dayWriting.getOrDefault(day, 0) + 1);
            }
        }
        
        return dayWriting;
    }

    // Získá počet hodin v každý den
    public Map<String, Integer> getDayTotalCount() {
        Map<String, Integer> dayCount = new HashMap<>();
        
        String[] days = {"Pondělí", "Úterý", "Středa", "Čtvrtek", "Pátek"};
        for (String day : days) {
            dayCount.put(day, 0);
        }
        
        for (Record record : records) {
            String day = record.getDayOfWeek();
            dayCount.put(day, dayCount.getOrDefault(day, 0) + 1);
        }
        
        return dayCount;
    }

    // Vrací počet psaní celkem
    public int getWritingCount() {
        int writingCount = 0;
        for (Record record : records) {
            if (record.isWasWriting()) {
                writingCount++;
            }
        }
        return writingCount;
    }
}

