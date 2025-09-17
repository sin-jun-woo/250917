package exercise; // 이 파일이 exercise 패키지에 속해 있음을 선언합니다.


public class Student { // Student 라는 이름의 public 클래스를 정의합니다.

    // --- 정적(static) 변수 ---
    // 이 변수들은 Student 클래스의 모든 인스턴스(객체)가 공유합니다.
    // 클래스에 직접 속해 있으며, 객체 생성 없이도 접근 가능합니다.

    // 학생이 생성될 때마다 고유한 ID를 부여하기 위한 정적 변수입니다.
    // 프로그램 시작 시 1로 초기화됩니다.
    private static int serialNum = 1;
    // 모든 학생 객체가 공유하는 '도시' 정보입니다.
    // 기본값으로 "Seoul"이 설정되어 있습니다.
    static String city = "Seoul";

    // --- 인스턴스 변수 (속성) ---
    // 이 변수들은 각 Student 인스턴스(객체)마다 개별적으로 가집니다.

    private String schoolName;      // 학교 이름
    private int classYear;          // 학년
    private int classroomNumbers;   // 반
    private int studentNumber;      // 번호
    private int studentID;          // student 고유 ID (serialNum으로 자동 부여됨)

    // 기본 정보
    private String name;   // 학생 이름
    private String gender; // 학생 성별

    // --- 정적(static) 메소드 ---
    // 클래스에 직접 속하며, 객체 생성 없이 'Student.메서드명()' 형태로 호출할 수 있습니다.

    /**
     * 정적 변수인 serialNum의 현재 값을 반환하는 메서드입니다.
     * @return 현재 serialNum 값
     */
    public static int getSerialNum() {
        return serialNum;
    }

    /**
     * 정적 변수인 serialNum의 값을 변경하는 메서드입니다.
     * @param num 새로 설정할 serialNum 값
     */
    public static void setSerialNum(int num) {
        serialNum = num;
        // 주석 처리된 코드: 정적 메서드 안에서는 인스턴스에 속하는 'this' 키워드를 사용할 수 없습니다.
        // this.serialNum = num;     // this 사용 불가능
    }

    // --- 인스턴스 메소드 (행위) ---
    // 각 Student 객체가 호출할 수 있는 메서드입니다.

    // 주석 처리된 study 메서드: Teacher 객체와 과목명을 받아 공부하는 내용을 출력하는 기능을 가졌을 것으로 추정됩니다.
//    void study(Teacher teacher, String subjectName) {
//        String teacherName = teacher.getName();
//        System.out.printf("학생 : 저는 %s 선생님에게 %s 과목을 배웁니다\n", teacherName, subjectName);
//    }

    /**
     * 학생의 모든 정보를 형식에 맞춰 콘솔에 출력하는 메서드입니다.
     */
    public void myInfo() {
        System.out.printf("[Student] schoolName : %s, classYear : %d, classroomNumber : %d, studentID : %d, name : %s, gender : %s\n", schoolName, classYear, classroomNumbers, studentID, name, gender);
    }

    // --- 생성자 (Constructor) ---
    // 'new Student(...)'를 통해 객체를 생성할 때 호출되는 특별한 메서드입니다.

    /**
     * 매개변수가 없는 기본 생성자입니다.
     * 내부 코드가 비어있으므로, 멤버 변수들이 각 타입의 기본값(null, 0 등)으로 초기화된 객체를 생성합니다.
     */
    Student() {

    }

    /**
     * 이름과 성별만 받는 생성자입니다.
     * @param name 학생 이름
     * @param gender 학생 성별
     */
    Student(String name, String gender) {
        // this(...)를 사용하여 다른 생성자를 호출합니다. (생성자 체이닝)
        // 학교, 학년, 반, 번호에 기본값을 넣고, 받은 이름과 성별을 전달하여
        // 아래의 모든 정보를 받는 생성자를 실행시킵니다.
        this("School", 1, 3, -1, name, gender);
    }

    /**
     * 학생의 모든 정보를 받아 객체를 초기화하는 생성자입니다.
     * @param schoolName 학교 이름
     * @param classYear 학년
     * @param classroomNumbers 반
     * @param studentNumber 번호
     * @param name 이름
     * @param gender 성별
     */
    Student(String schoolName, int classYear, int classroomNumbers, int studentNumber, String name, String gender) {
        // 1. 정적 변수 serialNum의 현재 값을 이 학생의 studentID에 할당합니다.
        // 2. 그 후, serialNum 값을 1 증가시켜 다음 학생을 준비합니다.
        this.studentID = serialNum++;
        // 매개변수로 받은 값들을 해당 인스턴스 변수에 할당합니다.
        this.schoolName = schoolName;
        this.classYear = classYear;
        this.classroomNumbers = classroomNumbers;
        this.studentNumber = studentNumber;
        this.name = name;
        this.gender = gender;
    }

    // --- Getter ---
    // private으로 선언된 인스턴스 변수의 값을 외부에서 읽을 수 있도록 제공하는 메서드입니다.

    /**
     * 학생의 이름을 반환합니다.
     * @return 학생 이름
     */
    public String getName() {
        return this.name;
    }
}
