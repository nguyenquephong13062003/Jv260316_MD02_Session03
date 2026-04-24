package example;

import java.util.Scanner;

public class Exercise03 {
    // Quản lý lương nhân viên
    /*
    *
    * Viết chương trình Java Console quản lý lương nhân viên:
    *
    * Hiển thị menu lựa chọn với 4 chức năng chính:
    *
    * Chức năng 1: Nhập lương nhân viên
    *   - Cho phép nhập lần lượt các lương nhân viên từ bàn phím
    *   - Nếu nhập -1 thì kết thúc quá trình nhập
    *   - Lương phải có giá trị từ 0 đến 500 triệu
    *   - Nhập hợp lệ, phân loại lương nhân viên
    *       +  Dưới 5 triệu: Thu nhập thấp
    *       + 5-15 triệu: Thu nhập trung bình
    *       + 15-50 triệu: Thu nhập khá
    *       + Trên 50 triệu: Thu nhập cao
    *   - Thực hiện tính:
    *       + Tổng nhân viên
    *       + Tổng lương
    *       + Lương cao nhất
    *       + Lương thấp nhất
    *
    * Chức năng 2: Hiển thị thống kê
    *   - Nếu chưa có nhân viên nào, hiển thị thông báo “Chưa có dữ liệu”
    *   - Ngược lại, in ra các thông tin sau:
    *       + Số nhân viên đã nhập
    *       + Lương trung bình
    *       + Lương cao nhất
    *       + Lương thấp nhất
    *       + Tổng tiền lương
    *
    * Chức năng 3: Tính tổng số tiền thưởng cho nhân viên
    *   - Chính sách thưởng cho nhân viên theo lương nhân viên
    *       + 0-5M  5M-15M  15M-50M     50M-100M    >100M
    *       + 5%    10%     15%         20%         25%
    *   - Hiển thị tổng số tiền thưởng cho nhân viên
    *
    * Chức năng 4: Thoát chương trình
    *   - In thông báo kết thúc và thoát chương trình bằng System.exit(0)
    *
    * */
    public static void main(String[] args) {
        // B1: Khai báo biến chung
        int countSalary = 0;
        long totalSalary = 0;
        int minSalary = 500000001;
        int maxSalary = -1;
        long totalBonus = 0;

        //B2: Khởi tạo Scanner
        Scanner scanner = new Scanner(System.in);

        // B3: Tạo Menu
        do {
            // B3.1: Hiển thị menu với 4 lựa chọn chức năng chính
            System.out.println("========== MENU ==========");
            System.out.println("1. Nhập lương nhân viên");
            System.out.println("2. Hiển thị thống kê");
            System.out.println("3. Tính tổng tiền thưởng nhân viên");
            System.out.println("4. Thoát");
            System.out.print("Lựa chọn của bạn: ");
            byte action = Byte.parseByte(scanner.nextLine());

            // B3.2: Dùng switch case để thực hiện Chức năng mà người dùng yêu cầu
            switch (action) {
                // B3.2.1: Chức năng 1: Nhập lương nhân viên
                case 1:
                    System.out.println("\n--- Nhập lương nhân viên (nhập -1 để dừng) ---");
                    int salary;
                    do {
                        // B3.2.1.1: Nhập lương nhân viên đến khi hợp lệ
                        do {
                            System.out.print(" Nhập lương: ");
                            salary = Integer.parseInt(scanner.nextLine());
                            if (salary < -1 || salary > 500000000) {
                                /*
                                * Cách khác (dùng serr):
                                * System.err.println("Lương không hợp lệ. Nhập lại.");
                                * // System.out.println();
                                * */
                                System.out.println("Lương không hợp lệ. Nhập lại.");
                            } else {
                                break;
                            }
                        } while (true);
                        // B3.2.1.2: Nếu nhập -1 thì kết thúc quá trình nhập
                        if (salary == -1) {
                            break;
                        }
                        // B3.2.1.3: Phân loại lương nhân viên
                        String salaryType;
                        if (salary < 5000000) {
                            salaryType = "Thấp";
                        } else if (salary < 15000000) {
                            salaryType = "Trung bình";
                        } else if (salary < 50000000) {
                            salaryType = "Khá";
                        } else {
                            salaryType = "Cao";
                        }
                        System.out.printf("→ Phân loại: %s\n", salaryType);
                        // B3.2.1.4: Tính toán lại thống kê lương nhân viên
                        countSalary += 1;
                        totalSalary += salary;
                        if (salary < minSalary) {
                            minSalary = salary;
                        }
                        if (salary > maxSalary) {
                            maxSalary = salary;
                        }
                        // B3.2.1.5: Tính tiền thưởng
                        if (salary < 5000000) {
                            totalBonus += salary / 20;
                        } else if (salary < 15000000) {
                            totalBonus += salary / 10;
                        } else if (salary < 50000000) {
                            totalBonus += salary * 3 / 20;
                        } else if (salary < 100000000) {
                            totalBonus += salary / 5;
                        } else {
                            totalBonus += salary / 4;
                        }
                    } while (true);
                    System.out.println();
                    break;
                // B3.2.2: Chức năng 2: Hiển thị thống kê
                case 2:
                    System.out.println("\n--- Thống kê ---");
                    if (countSalary == 0) {
                        System.out.println("Chưa có dữ liệu.\n");
                    } else {
                        System.out.printf("Số nhân viên: %d\n", countSalary);
                        System.out.printf("Tổng lương: %,d VNĐ\n", totalSalary);
                        System.out.printf("Lương trung bình: %,d VNĐ\n", totalSalary/countSalary);
                        System.out.printf("Lương cao nhất: %,d VNĐ\n", maxSalary);
                        System.out.printf("Lương thấp nhất: %,d VNĐ\n\n", minSalary);
                    }
                    break;
                // B3.2.3: Chức năng 3: Tính tổng số tiền thưởng cho nhân viên
                case 3:
                    System.out.println("\n--- Tính tổng số tiền thưởng nhân viên ---");
                    System.out.printf("Tổng tiền thưởng nhân viên: %,d VNĐ\n\n",totalBonus);
                    break;
                // B3.2.4: Chức năng 4: Thoát chương trình
                case 4:
                    System.out.println("Kết thúc chương trình.");
                    System.exit(0);
                // B3.2.5: Báo lỗi khi nhập chức năng không hợp lệ
                default:
                    System.err.println("Chức năng không tồn tại.");
                    System.out.println();
                    System.out.println();
            }
        } while (true);
    }
}
