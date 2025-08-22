package builder;

public class BuilderMain {
    public static void main(String[] args) {
        Person person = new Person.Builder()
                .setName("Анна")
                .setAge(25)
                .setCity("Москва")
                .build();

        System.out.println(person);
    }
}
