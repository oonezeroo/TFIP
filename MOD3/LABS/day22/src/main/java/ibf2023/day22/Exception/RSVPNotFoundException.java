package ibf2023.day22.Exception;

public class RSVPNotFoundException extends RuntimeException{
    
    public RSVPNotFoundException() {
        super();
    }

    public RSVPNotFoundException(String msg){
        super(msg);
    }
}
