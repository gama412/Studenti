import java.util.ArrayList;
import java.util.Optional;

public class Studenti {
    private ArrayList<Student> studenti;

    public Studenti() {
        this.studenti = new ArrayList<>();
    }

    public void pridaj(Student student){
        this.studenti.add(student);
    }

    public Optional<Student> najdiStudenta(String meno){
        for (Student s: this.studenti) {
            if (s.getMeno().equals(meno)) {
                return Optional.of(s);

            }
        }
        return Optional.empty();

    }
}
