package com.example.parfumstock.dto.request;

import jakarta.validation.constraints.*;
import lombok.*;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProdukRequest {

    @NotBlank(message = "Nama produk tidak boleh kosong")
    private String namaProduk;

    @NotNull(message = "Aroma ID tidak boleh kosong")
    private Long aromaId;

    @NotNull(message = "Stok awal tidak boleh kosong")
    @Min(value = 0, message = "Stok awal tidak boleh negatif")
    private Integer stokAwal;

    @NotNull(message = "Harga beli tidak boleh kosong")
    @DecimalMin(value = "0.01", message = "Harga beli harus lebih besar dari 0")
    private BigDecimal hargaBeli;

    @NotNull(message = "Harga jual tidak boleh kosong")
    @DecimalMin(value = "0.01", message = "Harga jual harus lebih besar dari 0")
    private BigDecimal hargaJual;

    @NotNull(message = "Stok minimum tidak boleh kosong")
    @Min(value = 0, message = "Stok minimum tidak boleh negatif")
    private Integer stokMinimum;
}
