package com.tin.ecommerce.phone_store.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "chitietdonhang")
@IdClass(ChiTietDonHangId.class)
public class ChiTietDonHang {

    @Id
    private int idDonHang;

    @Id
    private int idSanPham;

    private int soLuong;

    @ManyToOne
    @JoinColumn(name = "idDonHang")
    private DonHang donHang;

    @ManyToOne
    @JoinColumn(name = "idSanPham")
    private SanPham sanPham;
}
