import java.util.Scanner;

public class main {
    private static int readInt(Scanner scanner, String prompt) {
        System.out.print(prompt);
        while (true) {
            String token = scanner.next();
            try {
                return Integer.parseInt(token);
            } catch (NumberFormatException e) {
                System.out.print("Invalid number! " + prompt);
            }
        }
    }

    private static double readDouble(Scanner scanner, String prompt) {
        System.out.print(prompt);
        while (true) {
            String token = scanner.next();
            try {
                return Double.parseDouble(token);
            } catch (NumberFormatException e) {
                System.out.print("Invalid decimal number! " + prompt);
            }
        }
    }

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter candidate name (single word): ");
        String name = scanner.next();
        double percentage = readDouble(scanner, "Enter percentage: ");
        int backlogs = readInt(scanner, "Enter backlogs: ");
        int graduationYear = readInt(scanner, "Enter graduation year: ");

        int skillCount = readInt(scanner, "Enter number of skills: ");
        while (skillCount < 0) {
            skillCount = readInt(scanner, "Skill count cannot be negative. Enter number of skills: ");
        }
        String[] skills = new String[skillCount];

        for (int i = 0; i < skillCount; i++) {
            System.out.print("Enter skill " + (i + 1) + ": ");
            skills[i] = scanner.next();
        }

        Candidate candidate = new Candidate(
                name,
                percentage,
                backlogs,
                graduationYear,
                skills
        );

        int jobCount = readInt(scanner, "Enter number of jobs: ");
        while (jobCount <= 0) {
            jobCount = readInt(scanner, "At least 1 job is required. Enter number of jobs: ");
        }
        Job[] jobs = new Job[jobCount];

        for (int i = 0; i < jobCount; i++) {
            System.out.println("\n--- Enter details for Job " + (i + 1) + " ---");
            System.out.print("Enter company name (single word): ");
            String company = scanner.next();
            System.out.print("Enter role (single word): ");
            String role = scanner.next();
            double minimumPercentage = readDouble(scanner, "Enter minimum percentage: ");
            int maximumBacklogs = readInt(scanner, "Enter maximum backlogs: ");
            int requiredGraduationYear = readInt(scanner, "Enter required graduation year: ");

            int requiredSkillCount = readInt(scanner, "Enter number of required skills: ");
            while (requiredSkillCount < 0) {
                requiredSkillCount = readInt(scanner, "Skill count cannot be negative. Enter number of required skills: ");
            }
            String[] requiredSkills = new String[requiredSkillCount];

            for (int j = 0; j < requiredSkillCount; j++) {
                System.out.print("Enter required skill " + (j + 1) + ": ");
                requiredSkills[j] = scanner.next();
            }

            jobs[i] = new Job(
                    company,
                    role,
                    minimumPercentage,
                    maximumBacklogs,
                    requiredGraduationYear,
                    requiredSkills
            );
        }

        System.out.println("\nAVAILABLE JOBS");
        for (int i = 0; i < jobCount; i++) {
            System.out.println((i + 1) + ". " + jobs[i].getCompany() + " - " + jobs[i].getRole());
        }
        System.out.println();

        int selectedIndex = readInt(scanner, "Select job number: ") - 1;
        while (selectedIndex < 0 || selectedIndex >= jobCount) {
            selectedIndex = readInt(scanner, "Invalid choice! Select job number (1-" + jobCount + "): ") - 1;
        }
        Job selectedJob = jobs[selectedIndex];

        EligibilityChecker checker = new EligibilityChecker();

        System.out.println("================================");
        System.out.println("PLACEMENT ELIGIBILITY RESULT");
        System.out.println("================================");

        System.out.println();
        System.out.println("Candidate : " + candidate.getName());
        System.out.println("Company   : " + selectedJob.getCompany());
        System.out.println("Role      : " + selectedJob.getRole());
        System.out.println();

        boolean eligible = checker.evaluate(candidate, selectedJob);

        System.out.println();

        if (eligible) {
            System.out.println("Final Result : ELIGIBLE");
        } else {
            System.out.println("Final Result : NOT ELIGIBLE");
        }

        System.out.println("================================");

        scanner.close();
    }
}
