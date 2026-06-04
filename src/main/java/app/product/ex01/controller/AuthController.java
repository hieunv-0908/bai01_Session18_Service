package app.product.ex01.controller;

import app.product.ex01.model.dto.request.LoginRequest;
import app.product.ex01.model.dto.request.RegisterRequest;
import app.product.ex01.model.dto.response.LoginResponse;
import app.product.ex01.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

	private final AuthService authService;

	@PostMapping("/register")
	public ResponseEntity<String> register(
			@RequestBody RegisterRequest request) {

		authService.register(request);

		return ResponseEntity.ok("Register success");
	}

	@PostMapping("/login")
	public ResponseEntity<LoginResponse> login(
			@RequestBody LoginRequest request) {

		return ResponseEntity.ok(
				authService.login(request)
		);
	}
}