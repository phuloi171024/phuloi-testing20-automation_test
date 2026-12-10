// //TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
// tên class trùng voi tên file
public class Main {
//    tên main không được sửa vì là nơi java sẽ chạy code
    public static void main(String[] args) {
//     đây là commet code

//        System.out.println("Hello word");
//        System.out.println("Toi hoc");

//      khai baos bien
//         kieu du lieu   ten bien
//        kieu du lieu  ten bien  = gia tri mac dinh
//        int SotestCase = 10;
//        double thoigian = 2.5;
//        String ten = "nguyen phu loi";
//        boolean isTrue = true;
//        System.out.println(SotestCase);
//        System.out.println(thoigian);
////        phep toan logic
//        int expected = 200;
//        int actual = 404;
//        boolean result1 = expected == actual; // false
//        boolean result2 = expected != actual; //true
//        luu y : cac phep toan so sanh luon di kem voi condition statement
//        va toan tu 3 ngoi (ban gut gon cua if else)
//        noi nhieu dieu kien voi nhau (&& ,||)
//        &&: chi true khi cac dieu kien la true
//         ||: chi False khi cac deu kien la false
//        !(phu dinh ) = lam gon code

//        bai 1 kiem tra tinh chan le cua so nguyen
        int soNguyen = 11;
         kiemTraChanLe(soNguyen);
// bai 2 sep loai hoc luc trung binh cua hoc sinh dua  vao diem  trung binh
        double diemTB = 7.5;
//        lava khong ho tro viet 9<= diemTB <=10
//        tach thanh 2 dieu kien do can thoa  2 dieu kien
        xepLoaiHocLuc(diemTB);
// bai 3 tim so lon nhat trong 3 so nguyen
//        maximum = 10;
//         gan 1 so bat ki lam so lon nhat
//        lay so nay va so sanh voi cac so con lai
//        neu so dang  set > so lon nhat gan so  dang set la so lon nhat
//         nguoc lai bo qua va va set tiep cac so con lai
//         cach nay dung co viec duyrt mang so
        int so1 =10;
         int so2 = 3;
         int so3 = 9;
        int maximum = soLonNhat(so1,so2,so1);



//        cach 2 swcih case
        String browser ="edge";
        switch (browser){
            case "chrome"
        }

    }

//     viet ham kiem tra tinh chan le  cua mot so nguyen
//    nguyen tac mo hinh 3 khoi
//    input-output - process
//    input: so nguyen -> int soNguyen -> tham so cua ham
//    output: tuy yeu cau
//     -in true/false=> boolean -> kieu du lieu  cua ham
//    - in thong bao => void
//    process:
//    soNguyen % 2 == 0 => so chan
//    nguoc lao => so le
    public static void kiemTraChanLe(int soNguyen){
        if(soNguyen % 2 == 0){
            System.out.println("So" + soNguyen +" la so chan");
        }else {
            System.out.println("so"+ soNguyen+"la sole");
        }
    }
//    bai 2 tim so lon nhat trong 3 so
//    input : 3 so nguyen, int so1, int so2, int so3
//    output: so lon nhat => kieu du lieu: int
//    process:
    public static int soLonNhat (int so1, int so2, int so3){
        int maximum = so1;
        if(so2 > maximum){
            maximum = so2;
        }
        if (so3 > maximum){
            maximum = so3;
        }
        return maximum;
    }
//    xep laoi hoc luc hoc sinh dua vao diemTb
//    intput double diem Tb
//     output in ra hoc luc void
//    process
    public static void xepLoaiHocLuc(double diemTB){
        if(9 <= diemTB && diemTB <=10 ){
            System.out.println("Xuat sac");
        } else if (8 <= diemTB && diemTB <9) {
            System.out.println("gioi");
        } else if (6.5 <= diemTB && diemTB <8) {
            System.out.println("kha");

        } else if (5<= diemTB && diemTB < 6.5) {
            System.out.println("trung binh");
        }else {
            System.out.println("Yeu");
        }
    }
}
