package cond;

// if문 else if문 심화 1
public class If5 {
    public static void main(String[] args) {
        // if문과 else if 를 함께 혹은 따로 실행 하는 경우가 각각 있음
        // => 조건이 서로 영향을 주지 않고 각각 수행 해야 하는 경우 분리해서 사용

        // 예시
        // 온라인 쇼핑몰 할인 시스템 개발
        // 각 할인의 조건은 다음과 같다.
        // - 아이템 가격이 10000원 이상 일 때, 1000원 할인
        // - 나이가 10살 이하일 때 1000원 할인
        // => 아이템 가격이 10000원 이상인 경우 1000원을 할인 받고,
        // => 동시에 나이 10살 이하인 경우 추가로 1000원 할인을 더 받음

        int price = 10000;
        int age = 10;
        int discount = 0;

        if (price >= 10000) {
            discount = discount + 1000;
            System.out.println("10000원 이상 구매, 1000원 할인");
        }

        if (age <= 10) {
            discount = discount + 1000;
            System.out.println("10살 이하 어린이 10000원 할인");
        }

        System.out.println("총 할인 금액 : " + discount + "원");


        // 여기서 만약 else if를 사용한다면?
        // If6에서 자세히 알아보자
    }
}
