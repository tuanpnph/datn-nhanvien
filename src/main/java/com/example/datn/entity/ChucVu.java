package com.example.datn.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "ChucVu")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@ToString
public class ChucVu {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "TenChucVu", nullable = false, length = 100)
    private String tenChucVu;

    @Column(name = "MoTa")
    private String moTa;

    @Column(name = "TrangThai", length = 20)
    private String trangThai;
}
