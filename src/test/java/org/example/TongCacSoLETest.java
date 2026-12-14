package org.example;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class TongCacSoLETest {

    TongCacSoLE tongCacSoLE;
    @BeforeEach

    public void SetUp(){
        tongCacSoLE = new TongCacSoLE();
    }

    @Test
    public void HL_Bien1(){
        assertEquals(1, tongCacSoLE.TinhTong(1,2));
    }

    @Test
    public void HL_Bien500(){
        assertEquals(0, tongCacSoLE.TinhTong(500,500));
    }

    @Test
    public void KHL_Bien0(){
        assertThrows(IllegalArgumentException.class, () -> tongCacSoLE.TinhTong(0,1));
    }
    @Test
    public void KHL_Bien501(){
        assertThrows(IllegalArgumentException.class, () -> tongCacSoLE.TinhTong(501,502));
    }

    @Test
    public void HL_tuongDuong(){
        assertEquals(6875, tongCacSoLE.TinhTong(250,300));
    }

}