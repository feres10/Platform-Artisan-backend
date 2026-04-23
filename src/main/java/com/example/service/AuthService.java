package com.example.service;

import com.example.dto.*;
import com.example.entity.*;
import com.example.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import java.util.Date;

@Service
public class AuthService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private AdminRepository adminRepository;

    @Autowired
    private ArtisanRepository artisanRepository;

    @Autowired
    private ClientRepository clientRepository;

    @Autowired
    private RefreshTokenService refreshTokenService;

    @Autowired
    private JwtTokenProvider jwtTokenProvider;

    private BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    public AuthResponse register(RegisterRequest request) {
        if (userRepository.existsByEmail(request.getEmail())) {
            throw new RuntimeException("Email already exists");
        }

        User user = null;
        String encodedPassword = passwordEncoder.encode(request.getPassword());

        if ("ADMIN".equalsIgnoreCase(request.getRole())) {
            Admin admin = new Admin();
            admin.setEmail(request.getEmail());
            admin.setPassword(encodedPassword);
            admin.setNom(request.getNom());
            admin.setPhone(request.getPhone());
            admin.setFirstName(request.getFirstName());
            admin.setLastName(request.getLastName());
            admin.setEnabled(true);
            user = adminRepository.save(admin);

        } else if ("ARTISAN".equalsIgnoreCase(request.getRole())) {
            Artisan artisan = new Artisan();
            artisan.setEmail(request.getEmail());
            artisan.setPassword(encodedPassword);
            artisan.setNom(request.getNom());
            artisan.setPhone(request.getPhone());
            artisan.setSpecialite(request.getSpecialite());
            artisan.setEnabled(true);
            user = artisanRepository.save(artisan);

        } else if ("CLIENT".equalsIgnoreCase(request.getRole())) {
            Client client = new Client();
            client.setEmail(request.getEmail());
            client.setPassword(encodedPassword);
            client.setNom(request.getNom());
            client.setPhone(request.getPhone());
            client.setFirstName(request.getFirstName());
            client.setLastName(request.getLastName());
            client.setEnabled(true);
            user = clientRepository.save(client);

        } else {
            throw new RuntimeException("Invalid role");
        }

        String accessToken = jwtTokenProvider.generateTokenFromEmail(request.getEmail());
        RefreshToken refreshToken = refreshTokenService.createRefreshToken(user.getId());

        return new AuthResponse(
                accessToken,
                refreshToken.getToken(),
                jwtTokenProvider.getExpirationTime(),
                toUserResponse(user)
        );
    }

    public AuthResponse login(LoginRequest request) {
        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            throw new RuntimeException("Invalid password");
        }

        if (!user.getEnabled()) {
            throw new RuntimeException("User account is disabled");
        }

        String accessToken = jwtTokenProvider.generateTokenFromEmail(request.getEmail());
        refreshTokenService.deleteByUserId(user.getId());
        RefreshToken refreshToken = refreshTokenService.createRefreshToken(user.getId());

        return new AuthResponse(
                accessToken,
                refreshToken.getToken(),
                jwtTokenProvider.getExpirationTime(),
                toUserResponse(user)
        );
    }

    public AuthResponse refreshAccessToken(String refreshToken) {
        RefreshToken token = refreshTokenService.findByToken(refreshToken)
                .orElseThrow(() -> new RuntimeException("Refresh token not found"));

        token = refreshTokenService.verifyExpiration(token);
        User user = token.getUser();

        String accessToken = jwtTokenProvider.generateTokenFromEmail(user.getEmail());

        return new AuthResponse(
                accessToken,
                refreshToken,
                jwtTokenProvider.getExpirationTime(),
                toUserResponse(user)
        );
    }

    public void logout(Long userId) {
        refreshTokenService.deleteByUserId(userId);
    }

    private UserResponse toUserResponse(User user) {
        UserResponse response = new UserResponse();
        response.setId(user.getId());
        response.setEmail(user.getEmail());
        response.setNom(user.getNom());
        response.setPhone(user.getPhone());
        response.setRole(user.getRole());
        response.setEnabled(user.getEnabled());
        response.setCreatedAt(user.getCreatedAt());

        if (user instanceof Admin) {
            Admin admin = (Admin) user;
            response.setFirstName(admin.getFirstName());
            response.setLastName(admin.getLastName());
        } else if (user instanceof Artisan) {
            Artisan artisan = (Artisan) user;
            response.setSpecialite(artisan.getSpecialite());
            response.setServiceCount(artisan.getServices().size());
        } else if (user instanceof Client) {
            Client client = (Client) user;
            response.setFirstName(client.getFirstName());
            response.setLastName(client.getLastName());
        }

        return response;
    }
}
