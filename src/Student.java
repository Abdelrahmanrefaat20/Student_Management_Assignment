public class Student {
    private final int id;
    private String name;
    private double mathGrade, scienceGrade;

    private static int studentCount = 0;

    public Student(int id, String name) {
        this.name = name;
        this.id = id;
        this.mathGrade = 0.0;
        this.scienceGrade = 0.0;
    }

    public Student(int id, String name, double mathGrade, double scienceGrade) {
        this.id = id;
        this.name = name;
        this.mathGrade= mathGrade;
        this.scienceGrade=  scienceGrade;
        studentCount++;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getScienceGrade() {
        return scienceGrade;
    }

    public double getMathGrade() {
        return mathGrade;
    }

    public static int getStudentCount() {
        return studentCount;
    }

    public void setScienceGrade(double scienceGrade) {
        if (scienceGrade < 0.0 || scienceGrade > 100.0) {
            System.out.println("Invalid Science grade!");
        }
        this.scienceGrade = scienceGrade;
    }

    public void setMathGrade(double mathGrade) {
        if (mathGrade < 0.0 || mathGrade > 100.0) {
            System.out.println("Invalid Math grade!");
        }
        this.mathGrade = mathGrade;
    }
    public double getAverage() {
        return (scienceGrade + mathGrade)/2;
    }
    public String getStatus(){
        if (getAverage() >= 60) {
            return "Pass";
        } else {
            return "Fail";
        }
    }
    public void displayInfo() {
        System.out.println("-------------------------");
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Math Grade: " + mathGrade);
        System.out.println("Science Grade: " + scienceGrade);
        System.out.println("Average: " + getAverage());
        System.out.println("Status: " + getStatus());
        System.out.println("-------------------------");
    }
}
