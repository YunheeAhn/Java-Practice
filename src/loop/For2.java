package loop;

// for문 2
public class For2 {
    public static void main(String[] args) {
        int sum = 0;
        int endNum = 3;

        for (int i = 1; i < endNum; i++) {
            sum = sum + i;
            System.out.println("i= " + i + " sum= " + sum);
        }
        // 실행 결과
        // i= 1 sum= 1
        // i= 2 sum= 3

        // while 문과 비슷하지만, for문으로 작성하는 것을 권장
        // 이유?
        // for문은 초기화, 조건검사, 반복 후 작업 등이 규칙적으로
        // 한 줄에 모두 들어 있어 코드 이해하기 더 쉽다.
        // 또한 반복 횟수에 직접적인 영향을 주는 변수를
        // 선언부터 값 증가, 조건식에 활용까지 for문 구조 한 번에 해결
        // => 개발자가 명확하게 코드 구분이 가능(구조적으로 깔끔)

        // while 문은 핵심 변수 선언을 while문 밖에서 선언,
        // i++ 로 증가하는 부분이 기존 코드에 분산되어 있음
    }
}
