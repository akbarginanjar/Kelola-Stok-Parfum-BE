package com.example.parfumstock.dto.request;

import com.example.parfumstock.entity.StatusSupplier;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SupplierRequest {

    @NotBlank(message = "Nama supplier tidak boleh kosong")
    private String namaSupplier;

    @NotBlank(message = "Nomor hp tidak boleh kosong")
    private String nomorHp;

    @Email(message = "Format email tidak valid")
    private String email;

    @NotNull(message = "Status tidak boleh kosong")
    private StatusSupplier status;
}
