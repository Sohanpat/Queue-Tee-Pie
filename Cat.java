public class Cat implements Cutie {
    private String name;

    Cat(String name) {
        this.name = name;
    }

    @Override
    public String description() {
        return name + " is a fluffy little cat";
    }

    @Override
    public Integer cutenessRating() {
        return 10;
    }
}