package com.tin.ecommerce.phone_store.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "CongTySanXuat")
public class CongTySanXuat {

    @Id
    @Column(name = "idCongTySanXuat")
    private int idCongTySanXuat;

    @Column(name = "tenCongTy")
    private String tenCongTy;

    public int getIdCongTySanXuat() {
        return idCongTySanXuat;
    }

    public void setIdCongTySanXuat(int idCongTySanXuat) {
        this.idCongTySanXuat = idCongTySanXuat;
    }

    public String getTenCongTy() {
        return tenCongTy;
    }

    public void setTenCongTy(String tenCongTy) {
        this.tenCongTy = tenCongTy;
    }
}
