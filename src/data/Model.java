package data;

import weka.classifiers.trees.J48;
import weka.core.*;

import java.io.BufferedReader;
import java.io.FileReader;
import java.util.ArrayList;


public class Model {

    private J48 model;
    private Instances dataset;

    //Konstruktor načte model a data z CSV, připraví dataset a natrénuje model
    public Model(String csvPath) throws Exception {
        final String CSV_FILE = csvPath;

        // atributy
        ArrayList<Attribute> attributes = new ArrayList<>();

        attributes.add(new Attribute("day"));
        attributes.add(new Attribute("hour"));
        attributes.add(new Attribute("lastTestHoursAgo"));
        attributes.add(new Attribute("teacherAngry"));
        attributes.add(new Attribute("repeatSomething"));

        // class atribut (false/true)
        ArrayList<String> classValues = new ArrayList<>();
        classValues.add("false");
        classValues.add("true");

        attributes.add(new Attribute("wasWriting", classValues));

        dataset = new Instances("records", attributes, 0);

        dataset.setClassIndex(dataset.numAttributes() - 1);

        // čtení CSV
        BufferedReader br = new BufferedReader(new FileReader(CSV_FILE));

        String line;

        while ((line = br.readLine()) != null) {

            // Skip empty lines
            if (line.trim().isEmpty()) {
                continue;
            }

            String[] parts = line.split(",");

            // Skip lines with insufficient data (need at least 8 columns)
            if (parts.length < 8) {
                continue;
            }

            // CSV:
            // 0=id
            // 1=day
            // 2=date
            // 3=hour
            // 4=wasWriting
            // 5=lastTestHoursAgo
            // 6=teacherAngry
            // 7=repeatSomething

            double day = convertDay(parts[1]);

            double hour = Double.parseDouble(parts[3]);

            double wasWriting =
                    parts[4].equals("true") ? 1 : 0;

            double lastTest =
                    Double.parseDouble(parts[5]);

            double teacherAngry =
                    parts[6].equals("true") ? 1 : 0;

            double repeatSomething =
                    parts[7].equals("true") ? 1 : 0;

            DenseInstance instance =
                    new DenseInstance(dataset.numAttributes());

            instance.setValue(attributes.get(0), day);
            instance.setValue(attributes.get(1), hour);
            instance.setValue(attributes.get(2), lastTest);
            instance.setValue(attributes.get(3), teacherAngry);
            instance.setValue(attributes.get(4), repeatSomething);

            instance.setValue(
                    attributes.get(5),
                    wasWriting == 1 ? "true" : "false"
            );

            dataset.add(instance);
        }

        br.close();

        // model
        model = new J48();

        // train
        model.buildClassifier(dataset);
    }


    // vraci predikci modelu podle vlozených dat a pravděpodobnost že se bude psat test
    public Object[] makePredict(
            String dayName,
            int hour,
            int lastTestHoursAgo,
            boolean teacherAngry,
            boolean repeatSomething
    ) throws Exception {

        DenseInstance instance =
                new DenseInstance(dataset.numAttributes());

        instance.setDataset(dataset);

        // vstupní data
        instance.setValue(0, convertDay(dayName));
        instance.setValue(1, hour);
        instance.setValue(2, lastTestHoursAgo);
        instance.setValue(3, teacherAngry ? 1 : 0);
        instance.setValue(4, repeatSomething ? 1 : 0);

        // class atribut není známý
        instance.setMissing(dataset.classIndex());

        // predikce
        double prediction =
                model.classifyInstance(instance);

        // pravděpodobnosti
        double[] probabilities =
                model.distributionForInstance(instance);

        // výsledek classy
        String result =
                dataset.classAttribute()
                        .value((int) prediction);

        boolean isWriting =
                result.equals("true");

        // pravděpodobnost TRUE
        double percent =
                probabilities[1] * 100.0;

        return new Object[]{
                isWriting,
                percent
        };
    }
    //mění název dne v týdnu na číslo
    private int convertDay(String day) {

        switch (day) {
            case "Pondělí":
                return 1;

            case "Úterý":
                return 2;

            case "Středa":
                return 3;

            case "Čtvrtek":
                return 4;

            case "Pátek":
                return 5;

            default:
                return 0;
        }
    }
}