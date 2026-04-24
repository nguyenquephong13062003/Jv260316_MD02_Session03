package example;

import java.util.Scanner;

public class Exercise01 {
    // Tính tiền hóa đơn siêu thị
    /*
    *
    * Viết chương trình Java Console cho phép người dùng nhập:
    *   - Tên khách hàng
    *   - Tên sản phẩm
    *   - Giá sản phẩm
    *   - Số lượng mua
    *   - Khách có thẻ thành viên hay không (true/false)
    *
    * Chương trình thực hiện tính:
    *   - Thành tiền = giá * số lượng mua
    *   - Nếu là thành viên giảm 10%
    *   - Tính tiền VAT 8%
    *   - Tổng tiền thanh toán = Thành tiền – Giảm giá + VAT
    *
    * In thông tin khách hàng gồm các thông tin:
    *   Khách hàng, sản phẩm, số lượng, Đơn giá, thành tiền, giảm giá, tiền VAT, tổng thanh toán
    *       Theo định dạng yêu cầu
    *
    * */
    public static void main(String[] args) {
        // B1: Khai báo biến cố định
        /*
         * Phần trăm giá giảm thành nếu là thành viên
         * Phần trăm phí VAT
         * */
        final int MEMBERSHIP_DISCOUNT = 10;
        final int VAT = 8;

        // B2: Nhập vào thông tin khác hàng
        Scanner scanner = new Scanner(System.in);
        System.out.println("========= NHẬP THÔNG TIN HÓA ĐƠN =====");
        // Tên khách hàng
        System.out.print("Nhập tên khách hàng: ");
        String customerName = scanner.nextLine();
        // Tên sản phẩm
        System.out.print("Nhập tên sản phẩm: ");
        String productName = scanner.nextLine();
        // Giá sản phẩm
        System.out.print("Nhập giá sản phẩm: ");
        int productPrice = Integer.parseInt(scanner.nextLine());
        // Số lượng mua
        System.out.print("Nhập số lượng mua: ");
        int purchaseQuantity = Integer.parseInt(scanner.nextLine());
        // Khách có thẻ thành viên hay không (true/false)
        System.out.print("Khách có thẻ thành viên? (true/false): ");
        boolean haveMembershipCard = Boolean.parseBoolean(scanner.nextLine());

        // B3: Tính toán
        // Thành tiền
        int productAmount = productPrice * purchaseQuantity;
        // Kiểm tra nếu là thành viên giảm giá
        int discountAmount = 0;
        if (haveMembershipCard) {
            discountAmount = productAmount * MEMBERSHIP_DISCOUNT / 100;
        }
        // Tính tiền VAT
        int taxAmount = productAmount * VAT / 100;
        // Tổng tiền thanh toán
        int finalProductAmount = productAmount - discountAmount + taxAmount;

        // B4: In thông tin khách hàng
        System.out.println("================ HÓA ĐƠN =============");
        System.out.printf("Khách hàng: %s\n", customerName);
        System.out.printf("Sản phẩm: %s\n", productName);
        System.out.printf("Số lượng: %d\n", purchaseQuantity);
        System.out.printf("Đơn giá: %,d VNĐ\n", productPrice);
        System.out.printf("Thành tiền: %,d VNĐ\n", productAmount);
        System.out.printf("Giảm giá thành viên(%d%%): %,d VNĐ\n", MEMBERSHIP_DISCOUNT, discountAmount);
        System.out.printf("Tiền VAT (%d%%): %,d\n", VAT, taxAmount);
        System.out.printf("Tổng thanh toán: %,d VNĐ\n", finalProductAmount);
        System.out.println("======================================");
    }
}
