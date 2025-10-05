package com.tin.ecommerce.phone_store.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.Date;

@Getter
@Setter
@Entity
@Table(name = "giohang")
public class GioHang {

    @Id
    private int idGioHang;

    @Column(name = "trangThaiGioHang")
    private String trangThaiGioHang;

    @Column(name = "ngayTaoGioHang")
    private Date ngayTaoGioHang;

    @ManyToOne
    @JoinColumn(name = "idKhachHang")
    private DonHang donHang;
}
