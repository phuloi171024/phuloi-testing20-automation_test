import java.awt.desktop.SystemSleepEvent;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
// vong lap
//        for( khuyen dung cho outomation test), while, do... while
//        b1: dieu kiem bat dau vong lap
//        b2: buoc tien dien kien ket thuc vong lap
//        b3: nhay de tien toi dieu kien dung (QUAN TRONG)
//        for(<dieu kienbat dau vong lap>; <dieu kien dung>; <buoc nhay>)
//        bai 1 in cac so tu 1 den 50
//        vo bien i de chay xuyen suot vong lap (i)
//        b1 dieu kien bat dau vong lap i =1
//        b2 dieu kien dung :i<50
//        b3 buoc nhay :i =i +1 => i++
//        for (int i =1; i<=50; i++){

        inSo1Den50();
        tinhTong();


//        bai 2 tinh tong cac so tu  1 den 50
//        dieu kien bat dau vong lap
//        b1 : i = 1;
//        b2 i <=50;
//        b3 i++;

//        tinh tong cac so chan tu 1 den 100
//        b1 i = 1 b2 i<=100/2 b3 i++

        inBangCuuChuong(7);
    }
    public static void  inSo1Den50(){
        System.out.println("in cac so tu 1 den 50");
        for(int i = 1; i <= 50; i++){
            System.out.println(i);
        }
    }
    public static void tinhTong(){
        int sum = 0;
        for(int i = 1;i<=50; i++ ){
            sum = sum + i ;//sum +=i
        }
        System.out.println("tong cac so tu 1 den 50 la: " + sum);
    }
    public static void tinhTongChan(){

    }
    public static void inBangCuuChuong(int n) {
        System.out.println("Bang cuu chuong " + n);
        for (int i = 1; i <= 9; i++) {
            int a = n * i;
            System.out.println(n + " x " + i + " = " + a);
        }
    }
}