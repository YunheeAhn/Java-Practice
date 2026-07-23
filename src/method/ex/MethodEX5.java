package method.ex;

//
public class MethodEX5 {
    public static void main(String[] args) {

        int totalPrice = 0;

        totalPrice = order(0,"아메리카노",4500);
        totalPrice = order(totalPrice,"카페라떼", 5500);
        totalPrice = order(totalPrice,"케이크", 6500);

        System.out.println("총 금액은 " + totalPrice + "원 입니다.");
    }

    public static int order(int totalPrice, String menu, int price) {
        totalPrice += price;
        System.out.println(menu + " 를 주문 했습니다. 가격 : " + price + "원");

        return totalPrice;
    }
}
