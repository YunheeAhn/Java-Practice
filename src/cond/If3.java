package cond;

// else if 문 1
public class If3 {
    public static void main(String[] args) {
        int age = 14;

        if (age <= 7) {
            System.out.println("미취학 아동 입니다");
        }
        if(age >= 8 && age <= 13) {
            System.out.println("초등학생 입니다.");
        }
        if(age >= 14 && age <=16) {
            System.out.println("중학생 입니다");
        }
        if(age >= 17 && age <=19) {
            System.out.println("고등학생 입니다");
        }
        if(age >= 20) {
            System.out.println("성인 입니다");
        }

        // 이렇게 조건이 많은 경우,
        // 불필요한 모든 조건 검사가 실행 된다.
        // 조건이 중복처럼 체크하게 된 것 -> 비효율적

        // 그래서 else if 로 불필요한 조건 검사를 피하고 코드의 효율성을 향상시킨다.
        // 특정 조건이 만족하면 해당 코드 실행 아니라면 다음 조건 체크
        // 맞는 조건이 있으면 그 조건 딱 1개만 실행

        // If4 에서 자세히 알아보자
    }
}
