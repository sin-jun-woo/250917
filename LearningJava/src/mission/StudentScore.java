package mission;

import java.util.Arrays;

public class StudentScore {

    // --- 정적(static) 변수 영역 ---
    // 이 변수들은 StudentScore 클래스의 모든 인스턴스(객체)가 공유합니다.

    // 새로 생성되는 학생에게 고유한 인덱스(순번)를 부여하기 위한 변수입니다.
    // 학생이 한 명씩 생길 때마다 1씩 증가합니다.
    private static int serialIndex;
    // 모든 학생의 점수를 담아두는 배열입니다.
    // static이므로 모든 StudentScore 객체가 이 배열 하나를 공유합니다.
    private static int[] allScores;


    // --- 인스턴스 변수 영역 ---
    // 이 변수들은 각 StudentScore 인스턴스(객체)마다 개별적으로 가집니다.

    // 현재 학생 객체의 고유한 인덱스(순번)를 저장하는 변수입니다.
    private int myIndex;
    // 현재 학생 객체의 점수를 저장하는 변수입니다.
    private int score;

    /**
     * 모든 학생의 점수가 담긴 배열(allScores)을 반환하는 정적(static) 메서드입니다.
     * @return 모든 학생의 점수 배열
     */
    public static int[] getAllScores() {
        return allScores;
    }

    /**
     * 특정 학생 인스턴스(객체)의 점수를 반환하는 메서드입니다.
     * @return 해당 학생의 점수
     */
    public int getScore() {
        return score;
    }

    /**
     * 특정 학생의 점수를 변경하는 메서드입니다.
     * @param score 새로 변경할 점수
     */
    public void setScore(int score) {
        // 1. 이 학생 객체의 점수(this.score)를 새로운 점수로 변경합니다.
        this.score = score;
        // 2. 모든 학생의 점수를 모아놓은 공용 배열(allScores)에서도
        //    이 학생의 인덱스(myIndex)에 해당하는 위치의 점수를 변경합니다.
        allScores[myIndex] = score;
    }

    /**
     * StudentScore 객체를 생성할 때 호출되는 생성자입니다.
     * @param score 생성되는 학생의 초기 점수
     */
    public StudentScore(int score) {
        // 1. 현재의 static serialIndex 값을 이 학생의 myIndex에 할당하고,
        //    그 후에 serialIndex 값을 1 증가시킵니다. (다음 학생을 위해)
        this.myIndex = serialIndex++;
        // 2. 이 학생의 점수(score)를 매개변수로 받은 값으로 설정합니다.
        this.score = score;
        // 3. 모든 학생의 점수를 관리하는 allScores 배열에 이 학생의 점수를 추가합니다.
        addAllScore(score);
    }

    /**
     * 모든 학생의 점수를 관리하는 allScores 배열에 새로운 점수를 추가하는 정적(static) 메서드입니다.
     * @param score 추가할 점수
     */
    private static void addAllScore(int score) {
        // 만약 allScores 배열이 아직 한 번도 생성되지 않았다면 (null 상태, 즉 첫 학생)
        if(allScores == null) {
            // 배열을 초기화하는 메서드를 호출합니다.
            initAllScores(score);
            // 메서드 실행을 종료합니다.
            return;
        }

        // 배열이 이미 존재한다면, 현재 배열의 길이를 가져옵니다.
        int length  = allScores.length;
        // 기존 배열을 복사하고 길이를 1 늘린 새 배열을 만듭니다.
        allScores = Arrays.copyOf(allScores, length + 1);
        // 새로 생긴 마지막 칸에 새로운 학생의 점수를 추가합니다.
        allScores[length] = score;
    }

    /**
     * 첫 학생이 등록될 때 allScores 배열을 처음으로 생성하고 초기화하는 메서드입니다.
     * @param score 첫 학생의 점수
     */
    private static void initAllScores(int score) {
        // 점수 하나만 들어있는 크기 1의 정수 배열을 새로 만들어 allScores에 할당합니다.
        allScores = new int[]{score};
    }
}
