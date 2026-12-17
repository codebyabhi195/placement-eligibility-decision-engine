public class Candidate {
    private String name;
    private double percentage;
    private int backlogs;
    private int graduationyear;
    private String[] skills;

    public Candidate(String name, double percentage, int backlogs, int graduationyear, String[] skills) {
        this.name = name;
        this.percentage = percentage;
        this.backlogs = backlogs;
        this.graduationyear = graduationyear;
        this.skills = skills;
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

    public String[] getSkills() {
        return skills;
    }

    public boolean hasSkill(String requiredSkill) {
        if (skills == null || requiredSkill == null) {
            return false;
        }
        for (int i = 0; i < skills.length; i++) {
            if (requiredSkill.equalsIgnoreCase(skills[i])) {
                return true;
            }
        }
        return false;
    }

}
