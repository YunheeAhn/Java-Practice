package method;

// MethodValue2
// 자바의 대원칙 : "자바는 항상 변수의 값을 복사해서 대입한다"

public class MethodValue2 {
    public static void main(String[] args) {
        int number = 5;
        System.out.println("1. changeNumber 호출 전, number : " + number);
        changeNumber(number);
        System.out.println("4. changeNumber 호출 후 number : " + number);

    }

    public static void changeNumber(int number) {
        System.out.println("2. changeNumber 변경전 number : " + number);
        number = number + 2;
        System.out.println("3. changeNumber 변경후 number : " + number);

    }
}

// 샐행결과
// 1. changeNumber 호출 전, number : 5
// 2. changeNumber 변경전 number : 5
// 3. changeNumber 변경후 number : 7
// 4. changeNumber 호출 후 number : 5

// main()도 메서드
// main()의 number와 number()의 number는 다른 변수임
// void changeNumber(int number)는 void 이기 때문에 돌려줄 값이 없어서
// changeNumber의 number는 7이고 값을 반환하지 않음
// main의 number는 5

// 그리고 changeNumber의 메서드는 void라서 반환 값 없이 종료가 되었기에
// changeNumber의 number값은 사라짐
