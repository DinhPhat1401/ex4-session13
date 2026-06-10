import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        OrderManager orderManager = new OrderManager();
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("*************** MENU QUẢN LÝ ĐƠN HÀNG ***************");
            System.out.println("1. Thêm đơn hàng");
            System.out.println("2. Sửa đơn hàng");
            System.out.println("3. Xóa đơn hàng");
            System.out.println("4. Hiển thị danh sách đơn hàng");
            System.out.println("5. Thoát");
            System.out.print("Lựa chọn của bạn: ");
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    System.out.print("Nhập mã đơn hàng: ");
                    String id = scanner.nextLine().trim();
                    if (id.isEmpty()) {
                        System.out.println("Mã đơn hàng không được để trống!");
                        break;
                    }
                    if (orderManager.findIndexById(id) != -1) {
                        System.out.println("Thêm đơn hàng thất bại! Mã đơn hàng đã tồn tại.");
                        break;
                    }
                    System.out.print("Nhập tên khách hàng: ");
                    String customerName = scanner.nextLine().trim();
                    if (customerName.isEmpty()) {
                        System.out.println("Tên khách hàng không được để trống!");
                        break;
                    }
                    orderManager.add(new Order(id, customerName));
                    break;
                case "2":
                    System.out.print("Nhập mã đơn hàng cần sửa: ");
                    String updateId = scanner.nextLine().trim();
                    int updateIndex = orderManager.findIndexById(updateId);
                    if (updateIndex != -1) {
                        System.out.print("Nhập tên khách hàng mới: ");
                        String newCustomerName = scanner.nextLine().trim();
                        if (newCustomerName.isEmpty()) {
                            System.out.println("Tên khách hàng không được để trống!");
                            break;
                        }
                        orderManager.update(updateIndex, new Order(updateId, newCustomerName));
                    } else {
                        // Pass -1 to update to trigger the failure check in OrderManager
                        orderManager.update(-1, null);
                    }
                    break;
                case "3":
                    System.out.print("Nhập mã đơn hàng cần xóa: ");
                    String deleteId = scanner.nextLine().trim();
                    int deleteIndex = orderManager.findIndexById(deleteId);
                    orderManager.delete(deleteIndex);
                    break;
                case "4":
                    orderManager.display();
                    break;
                case "5":
                    System.out.println("Tạm biệt!");
                    scanner.close();
                    return;
                default:
                    System.out.println("Lựa chọn không hợp lệ, vui lòng chọn lại!");
                    break;
            }
            System.out.println();
        }
    }
}