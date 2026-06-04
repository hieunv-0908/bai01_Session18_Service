package app.product.ex01.model.dto.response;

import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
@Getter
public class LoginResponse {

	private String accessToken;

	private String refreshToken;
}