package ibf2023.paf.day24.service;

public class OrderException extends RuntimeException{
    public OrderException(){};
    public OrderException(String msg){super(msg);};
}
