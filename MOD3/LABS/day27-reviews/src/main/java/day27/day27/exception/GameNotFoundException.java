package day27.day27.exception;

public class GameNotFoundException extends Exception{
    public GameNotFoundException(){};
    public GameNotFoundException(String msg){super(msg);};
}
