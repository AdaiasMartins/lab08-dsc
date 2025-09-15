package br.ufpb.dcx.dsc.repositorios.exceptions;

import com.fasterxml.jackson.annotation.JsonFormat;
import org.springframework.http.HttpStatus;

import java.time.LocalDateTime;
import java.util.List;

public record ErrorResponse(
        @JsonFormat(pattern = "dd-MM-yyyy HH:mm:ss")
        LocalDateTime timestamp,
        Integer code,
        String status,
        List<String> errors
) {
    public static ErrorResponse of(HttpStatus httpStatus, List<String> errors) {
        return new ErrorResponse(LocalDateTime.now(), httpStatus.value(), httpStatus.name(), errors);
    }

    public static ErrorResponse of(HttpStatus httpStatus, String error) {
        return of(httpStatus, List.of(error));
    }
}
