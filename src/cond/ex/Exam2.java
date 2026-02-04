package cond.ex;

// 문제 2

// 거리에 따른 운송수단 선택하기
// 거리가 1km 이하면 도보
// 거리가 10km 이하면 자전거
// 거리가 100km 이하면 자동차
// 거리가 100km 초과면 비행기

public class Exam2 {
    public static void main(String[] args) {
        int instance = 16;

        if (instance <= 1) {
            System.out.println("도보를 이용하세요");
        } else if (instance <= 10) {
            System.out.println("자전거를 이용하세요");

        } else if (instance <= 100) {
            System.out.println("자동차를 이용하세요");

        } else {
            System.out.println("비행기를 이용하세요");

        }
    }
}
