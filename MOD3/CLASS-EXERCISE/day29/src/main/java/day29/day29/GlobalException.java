package day29.day29;

import java.io.IOException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.servlet.ModelAndView;

import jakarta.servlet.http.HttpServletRequest;


// these are for UNHANDLED EXCEPTION
@Controller
@ControllerAdvice
public class GlobalException {

    Logger logger = LoggerFactory.getLogger(GlobalException.class);

    @ExceptionHandler({DataAccessException.class})
    public ModelAndView handleDataAccessException(
        HttpServletRequest req, DataAccessException e
    ) throws IOException{
        req.getInputStream();
        return null;
    }
}
