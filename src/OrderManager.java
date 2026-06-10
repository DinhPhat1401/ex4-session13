import java.util.ArrayList;
import java.util.List;

public class OrderManager implements Manage<Order> {
    private final List<Order> orderList = new ArrayList<>();

    @Override
    public void add(Order item) {
        orderList.add(item);
        System.out.println("Thêm đơn hàng thành công!");
    }

    @Override
    public void update(int index, Order item) {
        if (index >= 0 && index < orderList.size()) {
            orderList.set(index, item);
            System.out.println("Sửa đơn hàng thành công!");
        } else {
            System.out.println("Sửa đơn hàng thất bại! Mã đơn hàng không tồn tại.");
        }
    }

    @Override
    public void delete(int index) {
        if (index >= 0 && index < orderList.size()) {
            orderList.remove(index);
            System.out.println("Xóa đơn hàng thành công!");
        } else {
            System.out.println("Xóa đơn hàng thất bại! Mã đơn hàng không tồn tại.");
        }
    }

    @Override
    public void display() {
        if (orderList.isEmpty()) {
            System.out.println("Danh sách đơn hàng trống.");
            return;
        }
        System.out.println("--- Danh sách đơn hàng ---");
        for (int i = 0; i < orderList.size(); i++) {
            System.out.println((i + 1) + ". " + orderList.get(i));
        }
    }

    public int findIndexById(String id) {
        for (int i = 0; i < orderList.size(); i++) {
            if (orderList.get(i).getId().equalsIgnoreCase(id)) {
                return i;
            }
        }
        return -1;
    }

    public List<Order> getOrderList() {
        return orderList;
    }
}
