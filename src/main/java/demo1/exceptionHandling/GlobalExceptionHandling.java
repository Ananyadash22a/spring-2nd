package demo1.exceptionHandling;

import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandling {

	@ExceptionHandler(value = Exception.class)
	public String handleexception(Exception e) {
		return e.getMessage() + " exception handled ";
	}

//	@ExceptionHandler(InvalidID.class)
//	public String handleInvalidID(InvalidID ex) {
//		return ex.getMsg();
//	}

	@ExceptionHandler(InvalidID.class)
	public ResponseEntity<String> handleInvalidID(InvalidID ex) {
		String msg = "no id is present " + ex.getMsg();

		return new ResponseEntity<String>(msg, HttpStatus.NO_CONTENT);
	}
}
