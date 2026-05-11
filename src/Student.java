import java.util.Optional;

public class Student {
    private String meno;
    private int body;

    public Student(String meno, int body) {
        this.meno = meno;
        this.body = body;
    }

    public String getMeno() {
        return meno;
    }

    public int getBody() {
        return body;
    }
    public void pridajBody(int noveBody) throws NeplatneBodyException{
        if (noveBody < 0){
            throw new NeplatneBodyException(noveBody);
        } else {
            this.body = this.body + noveBody;
            System.out.println("body boli pridane" + noveBody);
        }
    }


}
