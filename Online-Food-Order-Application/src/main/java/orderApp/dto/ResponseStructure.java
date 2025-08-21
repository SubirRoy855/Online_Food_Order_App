package orderApp.dto;


import lombok.Data;


@Data
public class ResponseStructure<T> {
	private int statusCode;
	private String massage;
    private T data;

}
