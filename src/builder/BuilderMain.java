package builder;

public class BuilderMain {
    public static void main(String[] args) {
        Person person = new Person.Builder()
                .setName("Иван")
                .setAge(36)
                .setCity("Саратов")
                .build();

        System.out.println(person);
    }
}
