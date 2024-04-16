package sg.edu.nus.iss.workshop21.exception;

public class InvalidIDException extends RuntimeException {
    

    public InvalidIDException(){
        super();
    }



    public InvalidIDException(String message){
        super(message);
    }
}
