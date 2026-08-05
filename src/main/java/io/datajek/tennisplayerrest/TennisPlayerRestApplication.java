package io.datajek.tennisplayerrest;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.time.ZonedDateTime;

@SpringBootApplication
public class TennisPlayerRestApplication {

    public static void main(String[] args) {
        SpringApplication.run(TennisPlayerRestApplication.class, args);
    }
    
}
