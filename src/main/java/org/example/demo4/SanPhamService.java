package org.example.demo4;

import org.example.SanPham;

import java.util.ArrayList;
import java.util.List;

public class SanPhamService {

    public void themSanPham(SanPham sp) {
        List<SanPham> ListSanPham = new ArrayList<>();
        if (sp == null)
            throw new IllegalArgumentException("San pham khong duoc de trong");
        if (sp.getSoLuong() < 1 || sp.getSoLuong() > 200)
            throw new IllegalArgumentException("So luong san pham phai tu 1 den 200");
        for (SanPham sanPham : ListSanPham) {
            if (sp.getMa().equals(sanPham.getMa())) {
                throw new IllegalArgumentException("San pham da ton tai");
            }
        }
        ListSanPham.add(sp);
    }
}
