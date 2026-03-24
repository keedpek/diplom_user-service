package com.example.user_service.exceptions;

import com.example.user_service.DTO.ErrorResponseDto;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

  @ResponseStatus(HttpStatus.BAD_REQUEST)
  @ExceptionHandler(MethodArgumentNotValidException.class)
  public ErrorResponseDto handleMethodArgumentNotValid(
          MethodArgumentNotValidException ex,
          HttpServletRequest request
  ) {
    StringBuilder messageBuilder = new StringBuilder();

    ex.getBindingResult().getFieldErrors().forEach(error -> {
      if (!messageBuilder.isEmpty()) messageBuilder.append("; ");

      messageBuilder.append(error.getDefaultMessage())
              .append(": ")
              .append(error.getDefaultMessage());
    });

    return new ErrorResponseDto(
            HttpStatus.BAD_REQUEST.value(),
            HttpStatus.BAD_REQUEST.getReasonPhrase(),
            messageBuilder.toString(),
            request.getRequestURI()
    );
  }

  @ResponseStatus(HttpStatus.NOT_FOUND)
  @ExceptionHandler(NotFoundException.class)
  public ErrorResponseDto handleNotFoundException(
          NotFoundException ex,
          HttpServletRequest request
  ) {
    return new ErrorResponseDto(
            HttpStatus.NOT_FOUND.value(),
            HttpStatus.NOT_FOUND.getReasonPhrase(),
            ex.getMessage(),
            request.getRequestURI()
    );
  }

  @ResponseStatus(HttpStatus.CONFLICT)
  @ExceptionHandler(AlreadyExistsException.class)
  public ErrorResponseDto handleAlreadyExistsException(
          AlreadyExistsException ex,
          HttpServletRequest request
  ) {
    return new ErrorResponseDto(
            HttpStatus.CONFLICT.value(),
            HttpStatus.CONFLICT.getReasonPhrase(),
            ex.getMessage(),
            request.getRequestURI()
    );
  }

  @ResponseStatus(HttpStatus.BAD_REQUEST)
  @ExceptionHandler(IllegalArgumentException.class)
  public ErrorResponseDto handleIllegalArgumentException(
          IllegalArgumentException ex,
          HttpServletRequest request
  ) {
    return new ErrorResponseDto(
            HttpStatus.BAD_REQUEST.value(),
            HttpStatus.BAD_REQUEST.getReasonPhrase(),
            ex.getMessage(),
            request.getRequestURI()
    );
  }
}

