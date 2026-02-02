package variable;

// 변수의 명명 규칙
public class Var9 {
    public static void main(String[] args) {

        // 규칙은 필수, 안 지키면 컴파일 오류 발생
        // 규칙
        // 1. 숫자로 시작 할 수 없음
        // 2. 예약어를 변수 이름으로 사용 할 수 없음(int, class, public)
        // 3. 공백이 없음
        // 4. 영문자(a~z,A~Z) 숫자(0~9), $(달러기호), _(밑줄) 만 사용 가능

        // 관례
        // 1. 낙타표기법 camelCase
        // 2. 클래스는 대문자, 나머지는 소문자로 시작
            // 클래스 : Pearson, OrderDetail
            // 그 외 : firstName, userAccount
        // 3. 변수 이름은 의미 있고, 용도를 명확하게 설명 해야 함
            // ex) userCount, orderCount, userAccount
    }
}
