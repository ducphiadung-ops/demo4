package org.example;

public class TongCacSoLE {
    public int TinhTong(int a, int b) {
        if (a < 1 || b > 500 || a > b)
            throw new IllegalArgumentException("chỉ nhận các số 1 -500");
        int tong = 0;
        for(int i = a; i < b; i++ ){
            if(i % 2 != 0){
                tong += i;
            }
        }
        return tong;
    }
}
