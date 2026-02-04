package cond;

// if문 else if문 심화 2
public class If6 {
    public static void main(String[] args) {
        int price = 10000;
        int age = 10;
        int discount = 0;

        if (price >= 10000) {
            discount = discount + 1000;
            System.out.println("10000원 이상 구매, 1000원 할인");
        }else if (age <= 10) {
            discount = discount + 1000;
            System.out.println("10살 이하 어린이 10000원 할인");
        } else {
            System.out.println("할인 없음");
        }

        System.out.println("총 할인 금액 : " + discount + "원");


        // 실행 결과
        // 10000원 이상 구매, 1000원 할인
        // 총 할인 금액 : 1000원

        // 이 경우 상품 가격도 10000원 이상이고, 나이도 10이하임을 만족하지만
        // if-else if 문에서 처음 조건인 가격이 10000원 이상일 때의 조건이 참이기에
        // 이후 조건은 실행 되지 않고 if문이 종료 된다.

        // 따라서 이 경우는 else if를 사용하는게 옳지 않다.


        // if와 else if문은 사용자의 요구사항에 따라 묶어서 사용할 지 따로 사용할지 달라짐




        // 추가
        // if문에서 코드 블럭 {} 이걸 생략 할 수 있다.
        // 단, if문의 결과로 실행 될 코드가 한 줄인 경우에만 가능 하다.
        // 그래도, 유지보수-가독성 관점에서 코드블럭을 사용하는걸 권장 한다.

        // 예시
        if (true) System.out.println("if문에서 실행 됨");
    }
}
