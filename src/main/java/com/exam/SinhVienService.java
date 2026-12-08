package com.exam;

import java.util.ArrayList;
import java.util.List;

public class SinhVienService {
    private final List<SinhVien> danhSachSV = new ArrayList<>();

    public void themSinhVien(SinhVien sv) {
        danhSachSV.add(sv);
    }

    public SinhVien suaSinhVien(String maSV, SinhVien svMoi) {
        if (svMoi == null) {
            throw new IllegalArgumentException("Doi tuong sinh vien khong duoc null");
        }
        if (maSV == null || maSV.trim().isEmpty() ||
            svMoi.getTen() == null || svMoi.getTen().trim().isEmpty() ||
            svMoi.getChuyenNganh() == null || svMoi.getChuyenNganh().trim().isEmpty()) {
            throw new IllegalArgumentException("Cac truong thong tin khong duoc de trong");
        }
        if (svMoi.getTuoi() <= 0 || svMoi.getKyHoc() <= 0) {
            throw new IllegalArgumentException("Tuoi va ky hoc phai lon hon 0");
        }
        if (svMoi.getDiemTrungBinh() < 0.0f || svMoi.getDiemTrungBinh() > 10.0f) {
            throw new IllegalArgumentException("Diem trung binh phai nam trong khoang tu 0 den 10");
        }

        for (SinhVien sv : danhSachSV) {
            if (sv.getMaSV().equals(maSV)) {
                sv.setTen(svMoi.getTen());
                sv.setTuoi(svMoi.getTuoi());
                sv.setDiemTrungBinh(svMoi.getDiemTrungBinh());
                sv.setKyHoc(svMoi.getKyHoc());
                sv.setChuyenNganh(svMoi.getChuyenNganh());
                return sv;
            }
        }
        throw new IllegalArgumentException("Khong tim thay sinh vien voi ma: " + maSV);
    }
}
