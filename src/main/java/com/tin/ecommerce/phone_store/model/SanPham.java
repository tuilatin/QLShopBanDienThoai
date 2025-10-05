package com.tin.ecommerce.phone_store.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@Entity
@Table(name = "sanpham")
public class SanPham {

    @Id
    @Column(name = "idSanPham")
    private int idSanPham;

    @Column(name = "tenSanPham")
    private String tenSanPham;

    @Column(name = "mau")
    private String mau;

    @Column(name = "giaTien")
    private String giaTien;

    @Column(name = "soLuong")
    private String soLuong;

    @ManyToOne
    @JoinColumn(name = "idTheLoai")
    private TheLoai theLoai;

    @ManyToOne
    @JoinColumn(name = "idCongTySanXuat")
    private CongTySanXuat congTySanXuat;

    @OneToMany(mappedBy = "sanPham")
    private List<ChiTietDonHang> chiTietDonHangs;
}
