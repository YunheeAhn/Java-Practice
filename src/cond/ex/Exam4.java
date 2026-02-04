package cond.ex;

// 문제 4
// 평점에 따른 영화 추천하기

// 어바웃타임 : 평점9
// 토이스토리 : 평점8
// 고질라 : 평점7

// 평점을 만족하는 모든 영화 추천 하기

public class Exam4 {
    public static void main(String[] args) {
        double rating = 8.1;

        if(rating <= 9) {
            System.out.println("어바웃타임을 추천합니다.");
        }
        if(rating <= 8) {
            System.out.println("토이스토리를 추천합니다.");
        }
        if(rating <= 7) {
            System.out.println("고질라를 추천합니다.");
        }
    }
}
