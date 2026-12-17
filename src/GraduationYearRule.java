public class GraduationYearRule extends EligibilityRule {

    @Override
    public String getRuleName() {
        return "Graduation Year";
    }

    @Override
    public boolean check(Candidate candidate, Job job) {
        return candidate.getGraduationyear() == job.getRequiredGraduationYear();
    }
}