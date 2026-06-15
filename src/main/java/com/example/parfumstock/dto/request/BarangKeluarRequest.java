package com.example.parfumstock.dto.request;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.time.LocalDate;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class BarangKeluarRequest {

    @NotNull(message = "Tanggal tidak boleh kosong")
    private LocalDate tanggal;

    @NotEmpty(message = "Detail transaksi tidak boleh kosong")
    @Valid
    private List<BarangKeluarDetailRequest> details;
}
