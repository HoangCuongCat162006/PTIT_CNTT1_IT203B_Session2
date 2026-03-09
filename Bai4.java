package Session2;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Supplier;

class ThanhVien {
    private String tenDangNhap;

    public ThanhVien() {
        this.tenDangNhap = "mac dinh";
    }

    public ThanhVien(String tenDangNhap) {
        this.tenDangNhap = tenDangNhap;
    }

    public String getTenDangNhap() {
        return tenDangNhap;
    }
}

public class Bai4 {
    public static void main(String[] args) {
        List<ThanhVien> danhSach = new ArrayList<>();
        danhSach.add(new ThanhVien("an"));
        danhSach.add(new ThanhVien("binh"));
        danhSach.add(new ThanhVien("cuong"));

        Function<ThanhVien, String> layTen = ThanhVien::getTenDangNhap;
        Consumer<String> inRa = System.out::println;
        Supplier<ThanhVien> taoMoi = ThanhVien::new;

        for (ThanhVien tv : danhSach) {
            inRa.accept(layTen.apply(tv));
        }

        ThanhVien tvMoi = taoMoi.get();
        inRa.accept(tvMoi.getTenDangNhap());
    }
}