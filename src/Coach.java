public class Coach {
    private String name;
    private String specialty;
    private int experienceYears;

    public Coach(String name, String specialty, int experienceYears) {
        this.name = name;
        this.specialty = specialty;
        this.experienceYears = experienceYears;
    }

    public String getName() {
        return name;
    }

    public String getSpecialty() {
        return specialty;
    }

    public int getExperienceYears() {
        return experienceYears;
    }

    @Override
    public String toString() {
        return name + " (" + specialty + " Coach, " + experienceYears + " yrs)";
    }
}