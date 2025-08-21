package orderApp.exception;

import java.util.NoSuchElementException;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

import orderApp.dto.ResponseStructure;

@RestControllerAdvice
public class GlobalExceptionHandler extends ResponseEntityExceptionHandler {
	
	@ExceptionHandler(NoSuchElementException.class)
	 public ResponseEntity<ResponseStructure<String>> noSuchElementException(NoSuchElementException exception){
		 ResponseStructure<String> responseStructure=new ResponseStructure<String>();
		 responseStructure.setData(exception.getMessage());
		 responseStructure.setMassage("Exception created and handel!!");
		 responseStructure.setStatusCode(HttpStatus.NOT_FOUND.value());
		 
		return new ResponseEntity<>(responseStructure,HttpStatus.NOT_FOUND);
		 
	 }

}
