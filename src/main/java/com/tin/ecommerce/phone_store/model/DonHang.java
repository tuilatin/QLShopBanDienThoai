package com.tin.ecommerce.phone_store.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.Date;
import java.util.List;

@Getter
@Setter
@Entity
@Table(name = "donhang")
public class DonHang {

    @Id
    @Column(name = "idDonHang")
    private int idDonHang;

    @Column(name = "ngayDatHang")
    private Date ngayDatHang;

    @Column(name = "trangThaiDonHang")
    private String trangThaiDonHang;

    @ManyToOne
    @JoinColumn(name = "idKhachHang")
    private KhachHang idKhachHang;

    @OneToMany(mappedBy = "donHang")
    private List<ChiTietDonHang> chiTietDonHangs;
}
