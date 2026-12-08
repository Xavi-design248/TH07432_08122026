package com.exam;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class SinhVienServiceTest {
    private SinhVienService service;

    @BeforeEach
    public void setUp() {
        service = new SinhVienService();
        service.themSinhVien(new SinhVien("TH07432", "Minh Dung", 18, 8.5f, 3, "PTPM"));
    }

    @Test
    public void testSuaDiem_ValidPartition() {
        SinhVien svMoi = new SinhVien("TH07432", "Minh Dung", 18, 7.5f, 3, "PTPM");
        SinhVien ketQua = service.suaSinhVien("TH07432", svMoi);
        assertEquals(7.5f, ketQua.getDiemTrungBinh());
    }

    @Test
    public void testSuaDiem_LowerBoundaryValid() {
        SinhVien svMoi = new SinhVien("TH07432", "Minh Dung", 18, 0.0f, 3, "PTPM");
        SinhVien ketQua = service.suaSinhVien("TH07432", svMoi);
        assertEquals(0.0f, ketQua.getDiemTrungBinh());
    }

    @Test
    public void testSuaDiem_UpperBoundaryValid() {
        SinhVien svMoi = new SinhVien("TH07432", "Minh Dung", 18, 10.0f, 3, "PTPM");
        SinhVien ketQua = service.suaSinhVien("TH07432", svMoi);
        assertEquals(10.0f, ketQua.getDiemTrungBinh());
    }

    @Test
    public void testSuaDiem_LowerBoundaryInvalid() {
        SinhVien svMoi = new SinhVien("TH07432", "Minh Dung", 18, -0.1f, 3, "PTPM");
        assertThrows(IllegalArgumentException.class, () -> service.suaSinhVien("TH07432", svMoi));
    }

    @Test
    public void testSuaDiem_UpperBoundaryInvalid() {
        SinhVien svMoi = new SinhVien("TH07432", "Minh Dung", 18, 10.1f, 3, "PTPM");
        assertThrows(IllegalArgumentException.class, () -> service.suaSinhVien("TH07432", svMoi));
    }

    @Test
    public void testSua_TenDeTrong() {
        SinhVien svMoi = new SinhVien("TH07432", "   ", 18, 8.0f, 3, "PTPM");
        assertThrows(IllegalArgumentException.class, () -> service.suaSinhVien("TH07432", svMoi));
    }

    @Test
    public void testSua_ChuyenNganhNull() {
        SinhVien svMoi = new SinhVien("TH07432", "Minh Dung", 18, 8.0f, 3, null);
        assertThrows(IllegalArgumentException.class, () -> service.suaSinhVien("TH07432", svMoi));
    }

    @Test
    public void testSua_MaSVTrong() {
        SinhVien svMoi = new SinhVien("TH07432", "Minh Dung", 18, 8.0f, 3, "PTPM");
        assertThrows(IllegalArgumentException.class, () -> service.suaSinhVien("", svMoi));
    }
}
