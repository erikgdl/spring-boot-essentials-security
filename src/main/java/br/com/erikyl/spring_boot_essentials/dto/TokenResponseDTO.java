package br.com.erikyl.spring_boot_essentials.dto;

public record TokenResponseDTO(String token, long expiresIn) {
}
