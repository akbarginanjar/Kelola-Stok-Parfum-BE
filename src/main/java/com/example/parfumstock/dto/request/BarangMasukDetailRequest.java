package com.example.parfumstock.dto.request;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class BarangMasukDetailRequest {

    @NotNull(message = "Produk ID tidak boleh kosong")
    private Long produkId;

    @NotNull(message = "Qty tidak boleh kosong")
    @Min(value = 1, message = "Qty minimal 1")
    private Integer qty;

    @NotNull(message = "Harga beli tidak boleh kosong")
    @DecimalMin(value = "0.01", message = "Harga beli harus lebih besar dari 0")
    private BigDecimal hargaBeli;
}
