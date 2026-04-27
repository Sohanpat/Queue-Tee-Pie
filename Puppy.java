public class Puppy implements Cutie {
    private String name;

    Puppy(String name) {
        this.name = name;
    }

    @Override
    public String description() {
        return name + " is a tiny little puppy";
    }

    @Override
    public Integer cutenessRating() {
        return 9;
    }
}