package builder;

public class Person {
    private String name;
    private int age;
    private String city;

    private Person(Builder builder) {
        this.name = builder.name;
        this.age = builder.age;
        this.city = builder.city;
    }

    @Override
    public String toString() {
        return name + ", " + age + " лет, " + city;
    }

    public static class Builder {
        private String name;
        private int age;
        private String city;

        public Builder setName(String name) { this.name = name; return this; }
        public Builder setAge(int age) { this.age = age; return this; }
        public Builder setCity(String city) { this.city = city; return this; }

        public Person build() { return new Person(this); }
    }
}
