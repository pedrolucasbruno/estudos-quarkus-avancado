package org.acme.entity;

import io.quarkus.hibernate.orm.panache.PanacheEntity;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
@Entity
@Table
@NoArgsConstructor
public class Conta extends PanacheEntity {
    private String email;
    private BigDecimal saldo;

    public Conta(String email) {
        this.email = email;
        this.saldo = BigDecimal.ZERO;
    }
}
