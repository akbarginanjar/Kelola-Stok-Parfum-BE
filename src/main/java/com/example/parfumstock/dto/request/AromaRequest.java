package com.example.parfumstock.dto.request;

import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AromaRequest {

    @NotBlank(message = "Nama aroma tidak boleh kosong")
    private String namaAroma;

    @NotBlank(message = "Kategori tidak boleh kosong")
    private String kategori;
}
