package com.example.parfumstock.dto.request;

import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class KualitasBibitRequest {

    @NotBlank(message = "Nama kualitas wajib diisi")
    private String nama;
}
