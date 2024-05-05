package day26boardgames.day26boardgames.exception;


public class GameNotFoundException extends RuntimeException{
    public GameNotFoundException(){super();}    
    public GameNotFoundException(String message){super(message);}
}
