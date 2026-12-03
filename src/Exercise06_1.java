import java.util.Scanner;

public class Exercise06_1 {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        float[] scores = new float[100];
        int current = 0;
        int choice;
        do {
            System.out.println("\n ***************QUAN LY DIEM SV*************");
            System.out.println("1. Nhap danh sach diem sinh vien");
            System.out.println("2. In danh sach diem");
            System.out.println("3. Tinh diem trung binh cua cac sinh vien");
            System.out.println("4. Tim diem cao nhat va thap nhat");
            System.out.println("5. Dem so luong sinh vien dat va truot");
            System.out.println("6. Sap xep diem tang dan");
            System.out.println("7. Thong ke so luong sinh vien gioi va xuat sac");
            System.out.println("8. Thoat !!!!");
            System.out.println("Nhap lua chon cua ban:");
            choice = Integer.parseInt(sc.nextLine());
            switch (choice){
                case 1:
                    System.out.println("Nhap so luong sinh vien: ");
                    current = Integer.parseInt(sc.nextLine());
                    for (int i = 0; i < current; i++) {
                        System.out.print("Diem cua sinh vien " + (i+1) +" la : ");
                        scores[i]= Float.parseFloat(sc.nextLine());
                    }
                    break;
                case 2:
                    System.out.println("Danh sach diem: \n");
                    for (int i = 0; i < current; i++) {
                        System.out.println("Sinh vien "+(i+1)+" :"+scores[i]);
                    }
                    break;
                case 3:
                    float sum = 0;
                    for (int i = 0; i < current; i++) {
                        sum += scores[i];
                    }
                    System.out.println("\nDiem trung binh: "+ sum / current);
                    break;
                case 4:
                    float max = scores[0];
                    float min = scores[0];
                    for (int i = 0; i < current; i++) {
                        if (scores[i] > max) {
                            max = scores[i];
                        }
                        if (scores[i] < min) {
                            min = scores[i];

                        }
                    }
                    System.out.println("Diem cao nhat: "+max);
                    System.out.println("Diem thap nhat: "+min);
                    break;
                case 5:
                    int pass = 0;
                    int fail = 0;
                    for (int i = 0; i < current; i++) {
                        if (scores[i] >= 5) {
                            pass++;
                        }
                        if (scores[i] < 5){
                            fail++;
                        }
                    }
                    System.out.println("So luong sinh vien PASS: "+pass);
                    System.out.println("So luong sinh vien FAIL: "+fail);
                    break;
                case 6:
                    for (int i = 0; i < current - 1; i++) {
                        for (int j = i + 1; j <current ; j++) {
                            if (scores[i] < scores[j]) {
                                float temp = scores[i];
                                scores[i] = scores[j];
                                scores[j] = temp;
                            }
                        }
                    }
                    System.out.println("Diem sau khi duoc sap xep: ");
                    for (int i = 0; i < current; i++) {
                        System.out.println(scores[i]);
                    }
                    break;
                case 7:
                    int gioi = 0;
                    int xuatSac =0;
                    for (int i = 0; i < current; i++) {
                        if (scores[i] >= 9) {
                            xuatSac++;
                        }
                        if (scores[i] >= 8){
                            gioi++;
                        }
                    }
                    break;
                case 8:
                    System.out.println("Thoat!!!");
                    break;
                default:
                    System.out.println("Lua chon khong hop le !!!!");

            }
        }while (choice != 8);
    }
}
