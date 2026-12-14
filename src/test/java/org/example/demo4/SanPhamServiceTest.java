package org.example.demo4;

import org.example.SanPham;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SanPhamServiceTest {
    SanPhamService sanPhamService = new SanPhamService();

    @BeforeEach
    public void SetUp(){
        sanPhamService = new SanPhamService();
    }

    @Test
    public  void HL_Bien1(){
        SanPham sp = new SanPham("SP001", "chill", 2025, 10000,1,"idk");
        sanPhamService.themSanPham(sp);
    }

    @Test
    public  void HL_Bien200(){
        SanPham sp = new SanPham("SP001", "chill", 2025, 10000,200,"idk");
        sanPhamService.themSanPham(sp);
    }

    @Test
    public  void KHL_Bien0(){
        assertThrows(IllegalArgumentException.class, () -> sanPhamService.themSanPham(new SanPham("SP001", "chill", 2025, 10000,0,"idk")));
    }
    @Test
    public  void KHL_Bien201(){
        assertThrows(IllegalArgumentException.class, () -> sanPhamService.themSanPham(new SanPham("SP001", "chill", 2025, 10000,201,"idk")));
    }

    @Test
    public  void HL_TongDuong(){
        SanPham sp = new SanPham("SP001", "chill", 2025, 10000,100,"idk");
        sanPhamService.themSanPham(sp);
    }

}