package data;
// Třída pro reprezentaci jednoho záznamu (testu)
public class Record {
    private String id;
    private String dayOfWeek;
    private String date;
    private int hourNumber;
    private boolean wasWriting;
    private int lastTestHoursAgo;
    private boolean teacherAngry;
    private boolean repeatSomething;

    public Record(String dayOfWeek, String date, int hourNumber, boolean wasWriting, int lastTestHoursAgo, boolean teacherAngry, boolean repeatSomething) {
        this.id = java.util.UUID.randomUUID().toString();
        this.dayOfWeek = dayOfWeek;
        this.date = date;
        this.hourNumber = hourNumber;
        this.wasWriting = wasWriting;
        this.lastTestHoursAgo = lastTestHoursAgo;
        this.teacherAngry = teacherAngry;
        this.repeatSomething = repeatSomething;
    }

    // Getters and setters
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getDayOfWeek() {
        return dayOfWeek;
    }

    public void setDayOfWeek(String dayOfWeek) {
        this.dayOfWeek = dayOfWeek;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public int getHourNumber() {
        return hourNumber;
    }

    public void setHourNumber(int hourNumber) {
        this.hourNumber = hourNumber;
    }

    public boolean isWasWriting() {
        return wasWriting;
    }

    public void setWasWriting(boolean wasWriting) {
        this.wasWriting = wasWriting;
    }

    public int getLastTestHoursAgo() {
        return lastTestHoursAgo;
    }

    public void setLastTestHoursAgo(int lastTestHoursAgo) {
        this.lastTestHoursAgo = lastTestHoursAgo;
    }

    public boolean isTeacherAngry() {
        return teacherAngry;
    }

    public void setTeacherAngry(boolean teacherAngry) {
        this.teacherAngry = teacherAngry;
    }

    public boolean isRepeatSomething() {
        return repeatSomething;
    }

    public void setRepeatSomething(boolean repeatSomething) {
        this.repeatSomething = repeatSomething;
    }

    public String toString() {
        return id + "," + dayOfWeek + "," + date + "," + hourNumber + "," + wasWriting + "," + lastTestHoursAgo + "," + teacherAngry + "," + repeatSomething;
    }

}
