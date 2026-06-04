package app.product.ex01.service;

import app.product.ex01.model.dto.request.LoginRequest;
import app.product.ex01.model.dto.request.RegisterRequest;
import app.product.ex01.model.dto.response.LoginResponse;
import app.product.ex01.model.entity.User;
import app.product.ex01.repository.UserRepository;
import app.product.ex01.security.JwtService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {

	private final UserRepository userRepository;

	private final PasswordEncoder passwordEncoder;

	private final JwtService jwtService;

	private final AuthenticationManager authenticationManager;

	public void register(RegisterRequest request) {

		if (userRepository.existsByEmail(
				request.getEmail())) {
			throw new RuntimeException("Email existed");
		}

		User user = User.builder()
				            .email(request.getEmail())
				            .phone(request.getPhone())
				            .password(
						            passwordEncoder.encode(
								            request.getPassword()
						            )
				            )
				            .role("ROLE_USER")
				            .build();

		userRepository.save(user);
	}

	public LoginResponse login(
			LoginRequest request) {

		authenticationManager.authenticate(
				new UsernamePasswordAuthenticationToken(
						request.getEmail(),
						request.getPassword()
				)
		);

		String accessToken =
				jwtService.generateToken(
						request.getEmail());

		String refreshToken =
				jwtService.generateToken(
						request.getEmail());

		return new LoginResponse(
				accessToken,
				refreshToken
		);
	}
}
