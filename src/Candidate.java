public class Candidate {
    private String name;
    private double percentage;
    private int backlogs;
    private int graduationyear;

    public Candidate(String name, double percentage, int backlogs, int graduationyear) {
        this.name = name;
        this.percentage = percentage;
        this.backlogs = backlogs;
        this.graduationyear = graduationyear;
    }

    public String getName() {
        return name;
    }

    public double getPercentage() {
        return percentage;
    }

    public int getBacklogs() {
        return backlogs;
    }

    public int getGraduationyear() {
        return graduationyear;
    }

}
