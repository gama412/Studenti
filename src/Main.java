import java.util.Optional;

public class Main {
    public static void main(String[] args) {
        Studenti studenti = new Studenti();

        studenti.pridaj(new Student("David", 5));
        studenti.pridaj(new Student("Kamila", 10));

        Optional<Student> opt = studenti.najdiStudenta("Kamila");

        if (opt.isPresent()) {
            try {
                opt.get().pridajBody(-1);
            } catch (NeplatneBodyException e) {
                System.out.println(e.getMessage());
            }
        }








        System.out.println("Hello world!");
    }
}