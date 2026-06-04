package app.product.ex01.model.dto.request;

import lombok.Data;

@Data
public class RegisterRequest {

	private String phone;

	private String email;

	private String password;
}
