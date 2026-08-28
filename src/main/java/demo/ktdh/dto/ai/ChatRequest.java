package demo.ktdh.dto.ai;

import jakarta.validation.constraints.NotBlank;

public record ChatRequest(@NotBlank String message) {}
