package exercise; // 이 파일이 exercise 패키지에 속해 있음을 선언합니다.

public class staticTest {
    // 자바 애플리케이션의 시작점인 main 메서드입니다.
    public static void main(String[] args) {

        // --- 객체 생성 전, 클래스 변수(정적 변수)에 접근 ---
        // Student 객체를 생성하지 않고도 '클래스명.메서드명()' 형태로 정적 메서드를 호출할 수 있습니다.
        // Student 클래스의 정적 변수 serialNum의 초기값(1)을 가져옵니다.
        int num = Student.getSerialNum();
        // Student 클래스의 정적 변수 city의 값("Seoul")을 가져옵니다.
        String city = Student.city;

        // 가져온 초기값들을 출력합니다.
        System.out.println(num);  // 출력: 1
        System.out.println(city); // 출력: Seoul

        // Student 클래스의 정적 메서드를 호출하여 모든 Student 객체가 공유하는
        // serialNum 값을 10으로 변경합니다.
        Student.setSerialNum(10);

        // --- 학생 객체 생성 ---
        // 생성자가 호출될 때마다 내부적으로 serialNum을 사용하여 studentID를 할당하고,
        // serialNum 값을 1씩 증가시킵니다.

        // student1 생성: studentID는 10이 되고, serialNum은 11로 증가합니다.
        Student student1 = new Student("Alice", "Female");
        // student2 생성: studentID는 11이 되고, serialNum은 12로 증가합니다.
        Student student2 = new Student("Tom", "Male");
        // student3 생성: studentID는 12가 되고, serialNum은 13으로 증가합니다.
        Student student3 = new Student("Taylor", "Female");
        // student4 생성: studentID는 13이 되고, serialNum은 14로 증가합니다.
        Student student4 = new Student("Mike", "Male");

        // 4명의 학생이 생성된 후의 serialNum 값을 가져옵니다.
        int num4 = Student.getSerialNum();
        // 현재 serialNum 값을 출력합니다.
        System.out.println(num4); // 출력: 14


        // --- 각 학생 정보 출력 ---
        // 각 학생 객체의 myInfo 메서드를 호출하여 정보를 출력합니다.
        // studentID가 10부터 순차적으로 부여된 것을 확인할 수 있습니다.
        student1.myInfo();
        student2.myInfo();
        student3.myInfo();
        student4.myInfo();
    }
}
