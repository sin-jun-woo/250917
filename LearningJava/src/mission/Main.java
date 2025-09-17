package mission;

//[ 예상 출력 ]
//학생들이 아무도 없을 때, 전체 시험 점수: null
//학생이 한명 추가 되었을 떄, 전체 시험 점수: [85]
//여러 명 추가후 전체 시험 점수: [85, 90, 77]
//변경된 전체 시험 점수: [95, 88, 55]
//추가후 전체 시험 점수: [95, 88, 55, 20]
//Student1 점수: 95
//Student2 점수: 88
//Student3 점수: 55
//Student4 점수: 20


import java.util.Arrays;

public class Main {
    // 자바 애플리케이션의 시작점인 main 메서드입니다.
    public static void main(String[] args) {
        // 1. 아직 아무 학생 객체도 생성되지 않은 시점입니다.
        // StudentScore 클래스의 정적(static) 메서드인 getAllScores()를 호출합니다.
        // 이 때 정적 변수 allScores는 초기화 전이라 null 상태이므로, "null"이 출력됩니다.
        System.out.println("학생들이 아무도 없을 때, 전체 시험 점수: " + Arrays.toString(StudentScore.getAllScores()));

        // 2. 점수가 85점인 첫 번째 학생(student1) 객체를 생성합니다.
        // 이 과정에서 StudentScore의 생성자가 호출되어 allScores 배열이 `[85]`로 초기화됩니다.
        StudentScore student1 = new StudentScore(85);

        // 3. 학생이 한 명 추가된 후의 전체 점수 배열을 출력합니다. `[85]`가 출력됩니다.
        System.out.println("학생이 한명 추가 되었을 떄, 전체 시험 점수: " + Arrays.toString(StudentScore.getAllScores()));

        // 4. 두 번째 학생(student2, 90점)과 세 번째 학생(student3, 77점)을 순서대로 생성합니다.
        // 객체가 생성될 때마다 allScores 배열에 점수가 추가되어 `[85, 90, 77]`이 됩니다.
        StudentScore student2 = new StudentScore(90);
        StudentScore student3 = new StudentScore(77);

        // 5. 학생이 총 3명이 된 후의 전체 점수 배열을 출력합니다. `[85, 90, 77]`이 출력됩니다.
        System.out.println("여러 명 추가후 전체 시험 점수: " + Arrays.toString(StudentScore.getAllScores()));

        // 6. 각 학생 객체의 setScore 메서드를 호출하여 점수를 변경합니다.
        // 이 메서드는 학생 객체 자신의 점수와, 공유되는 allScores 배열의 해당 위치 점수를 모두 바꿉니다.
        student1.setScore(95); // allScores[0]이 95로 변경
        student2.setScore(88); // allScores[1]이 88로 변경
        student3.setScore(55); // allScores[2]이 55로 변경

        // 7. 점수가 변경된 후의 전체 점수 배열을 출력합니다. `[95, 88, 55]`가 출력됩니다.
        System.out.println("변경된 전체 시험 점수: " + Arrays.toString(StudentScore.getAllScores()));

        // 8. 네 번째 학생(student4, 20점)을 새로 생성합니다.
        // allScores 배열의 끝에 20이 추가되어 `[95, 88, 55, 20]`이 됩니다.
        StudentScore student4 = new StudentScore(20);

        // 9. 학생이 4명이 된 후의 전체 점수 배열을 출력합니다. `[95, 88, 55, 20]`이 출력됩니다.
        System.out.println("추가후 전체 시험 점수: " + Arrays.toString(StudentScore.getAllScores()));

        // 10. 각 학생 객체의 getScore 메서드를 호출하여 개별 점수를 가져와 출력합니다.
        // 이 점수들은 위에서 setScore로 변경된 최종 점수들입니다.
        System.out.println("Student1 점수: " + student1.getScore());
        System.out.println("Student2 점수: " + student2.getScore());
        System.out.println("Student3 점수: " + student3.getScore());
        System.out.println("Student4 점수: " + student4.getScore());
    }
}
