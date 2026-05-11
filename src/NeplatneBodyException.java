public class NeplatneBodyException extends Exception{
    public NeplatneBodyException (int nazov){
        super("Neplatny pocet bodov: "+ nazov);
    }
}
