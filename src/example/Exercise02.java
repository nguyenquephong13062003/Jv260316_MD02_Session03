package example;

import java.util.Scanner;

public class Exercise02 {
    // Quản lý điểm học viên
    /*
    *
    * Viết chương trình Java Console quản lý việc nhập điểm số của các học viên
    *   và cung cấp một số chức năng thống kê cơ bản:
    *
    * Hiển thị menu lựa chọn với 3 chức năng chính:
    *   - Nhập điễm học viên
    *   - Hiển thị thống kê
    *   - Thoát
    *
    * Chức năng 1: Nhập điểm học viên
    *   - Cho phép nhập lần lượt các điểm số từ bàn phím
    *   - Nếu nhập -1 thì kết thúc quá trình nhập
    *   - Nếu nhập sai (ngoài khoảng 0-10, trừ -1), in cảnh báo và yêu cầu nhập lại
    *   - Mỗi điểm nhập xong, in ra xếp loại học lực
    *   - Thực hiện tính:
    *       + Tổng số học viên đã nhập
    *       + Tổng điểm
    *       + Điểm cao nhất
    *       + Điểm thấp nhất
    *
    * Chức năng 2: Hiển thị thống kê
    *   - Nếu chưa có học viên nào, hiển thị thông báo “Chưa có dữ liệu”
    *   - Ngược lại, in ra các thông tin sau:
    *       + Số học viên đã nhập
    *       + Điểm trung bình
    *       + Điểm cao nhất
    *       + Điểm thấp nhất
    *
    * Chức năng 3: Thoát chương trình
    *   - In thông báo kết thúc và thoát chương trình bằng System.exit(0)
    *
     * */
    public static void main(String[] args) {
        // B1: Khai báo biến chung
        int studentNumber = 0; // Tổng số học viên đã nhập
        float totalScore = 0F; // Tổng số học viên đã nhập
        float maxScore = -1F; // Điểm cao nhất
        float minScore = 11F; // Điểm thấp nhất

        //B2: Khởi tạo Scanner
        Scanner scanner = new Scanner(System.in);

        // B3: Tạo Menu
        do {
            // B3.1: Hiển thị menu với 3 lựa chọn chức năng chính
            System.out.println("====== MENU ======");
            System.out.println("1. Nhập điểm học viên");
            System.out.println("2. Hiển thị thống kê");
            System.out.println("3. Thoát");
            System.out.print("Lựa chọn của bạn: ");
            byte action = Byte.parseByte(scanner.nextLine());

            // B3.2: Dùng switch case để thực hiện Chức năng mà người dùng yêu cầu
            switch (action) {
                // B3.2.1: Chức năng 1: Nhập điểm học viên
                case 1:
                    System.out.println("\n--- Nhập điểm học viên (nhập -1 để dừng) ---");
                    float score;
                    do {
                        // B3.2.1.1: Nhập điểm đến khi hợp lệ
                        do {
                            System.out.print("Nhập điểm: ");
                            score = Float.parseFloat(scanner.nextLine());
                            if ((score < 0F || score > 10F) && score != -1F) {
                                System.err.println("Điểm không hợp lệ. Nhập lại.");
                                // System.out.println();
                            } else {
                                break;
                            }
                        } while (true);
                        // B3.2.1.2: Nếu nhập -1 thì kết thúc quá trình nhập
                        if (score == -1F) {
                            break;
                        }
                        // B3.2.1.3: Kiểm tra học lực
                        String rank;
                        if (score < 5F) {
                            rank = "Yếu";
                        } else if (score < 7F) {
                            rank = "Trung bình";
                        } else if (score < 8F) {
                            rank = "Khá";
                        } else if (score < 9F) {
                            rank = "Giỏi";
                        } else {
                            rank = "Xuất sắc";
                        }
                        System.out.printf("Học lực: %s\n", rank);
                        // B3.2.1.4: Tính toán lại thống kê học sinh
                        studentNumber += 1; // Tổng số học viên đã nhập
                        totalScore += score; // Tổng điểm
                        if (score < minScore) {
                            minScore = score; // Điểm thấp nhất
                        }
                        if (score > maxScore) {
                            maxScore = score; // Điểm cao nhất
                        }
                    } while (true);
                    System.out.println();
                    break;
                // B3.2.2: Chức năng 2: Hiển thị thống kê
                case 2:
                    System.out.println("\n--- KẾT QUẢ ---");
                    if (studentNumber == 0) {
                        System.out.println("Chưa có dữ liệu.\n");
                    } else {
                        System.out.printf("Số học viên đã nhập: %d\n", studentNumber);
                        System.out.printf("Điểm trung bỉnh: %.2f\n", totalScore/studentNumber);
                        System.out.printf("Điểm cao nhất: %.2f\n", maxScore);
                        System.out.printf("Diểm thấp nhất: %.2f\n\n", minScore);
                    }
                    break;
                // B3.2.3: Chức năng 3: Thoát chương trình
                case 3:
                    System.out.println("Kết thúc chương trình.");
                    System.exit(0);
                // B3.2.4: Báo lỗi khi nhập chức năng không hợp lệ
                default:
                    System.err.println("Chức năng không tồn tại.");
                    System.out.println();
                    System.out.println();
            }
        }while (true);
    }
}
