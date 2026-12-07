public class Student {
    private final int id;
    private String name;
    private double mathGrade, scienceGrade;
    private static int studentCount;

    public Student(int id, String name, double mathGrade, double scienceGrade) {
        this.id = id;
        this.name = name;
        this.setMathGrade(mathGrade);
        this.setScienceGrade(scienceGrade);
        increamentStudentCount();
    }

    public Student(int id, String name) {

        this(id, name, 0.0, 0.0);
        increamentStudentCount();
    }


    public static void increamentStudentCount(){
        studentCount++;
    }

    public void setMathGrade(double mathGrade) {
        if(mathGrade > 0 && mathGrade < 100){
            this.mathGrade = mathGrade;
        }else {
            System.out.println("Math grade must be between 0 and 100");
        }

    }

    public void setScienceGrade(double scienceGrade) {

        if(scienceGrade > 0 && scienceGrade < 100){
            this.scienceGrade = scienceGrade;
        }else {
            System.out.println("Science grade must be between 0 and 100");
        }

    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getMathGrade() {
        return mathGrade;
    }

    public double getScienceGrade() {
        return scienceGrade;
    }
    public double getAverage(){
        return (getMathGrade() + getScienceGrade())/2;
    }

    public String getStatus(){
        if (getAverage() >=60){
            return "Pass";
        }else  {
            return "Fail";
        }
    }

    public static int getStudentCount() {
        return studentCount;
    }

    public void displayInfo(){
        System.out.println("Student ID: " + id);
        System.out.println("Student Name: " + name);
        System.out.println("Student Math Grade: " + mathGrade);
        System.out.println("Student Science Grade: " + scienceGrade);
        System.out.println("Average: " + getAverage());
        System.out.println("Status: " + getStatus());
   }
   public void displayAllStudentsCount(){
        System.out.println("number of student is :" + getStudentCount());
    }

}
