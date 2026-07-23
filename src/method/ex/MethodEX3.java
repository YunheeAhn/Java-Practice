package method.ex;

public class MethodEX3 {
    public static void main(String[] args) {
        int balance = 10000; // 최초 잔액

        // 입금 1000
        int depositAmount = 1000;
        balance += depositAmount;
        System.out.println(depositAmount + "원을 입금하였습니다. 현재 잔액: " + balance + "원");


        // 출금 2000
        int withdrawAmount = 2000;
        if (balance >= withdrawAmount) {
            balance -= withdrawAmount;
            System.out.println(withdrawAmount + "원을 출금하였습니다. 현재 잔액: " + balance + "원");
        } else {
            System.out.println(withdrawAmount + "원을 출금하려 했으나 잔액이 부족합니다.");
        }

        System.out.println("최종 잔액: " + balance + "원");
    }
}

// 실행 결과
// 1000원을 입금하였습니다. 현재 잔액: 11000원
// 2000원을 출금하였습니다. 현재 잔액: 9000원
// 최종 잔액: 9000원