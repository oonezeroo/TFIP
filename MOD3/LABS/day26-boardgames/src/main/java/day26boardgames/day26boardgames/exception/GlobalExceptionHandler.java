package day26boardgames.day26boardgames.exception;

import java.util.Date;
import java.util.logging.Logger;

import org.springframework.http.HttpStatus;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import jakarta.servlet.http.HttpServletRequest;

@ControllerAdvice
public class GlobalExceptionHandler {
    

    private static final Logger log = Logger.getLogger(GlobalExceptionHandler.class.getName());

    @ExceptionHandler({GameNotFoundException.class})
    public String handleException(Exception ex, HttpServletRequest request, Model model){
        log.info(ex.getMessage());
        model.addAttribute("error_date", new Date());
        model.addAttribute("error_msg", ex.getMessage());
        model.addAttribute("error_statuscode", HttpStatus.NOT_FOUND);
        model.addAttribute("url", request.getRequestURL().toString());
        return "error.html";
    }
}
