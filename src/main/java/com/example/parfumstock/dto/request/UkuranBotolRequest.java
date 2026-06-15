package com.example.parfumstock.dto.request;

import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UkuranBotolRequest {

    @NotBlank(message = "Ukuran wajib diisi")
    private String ukuran;
}
