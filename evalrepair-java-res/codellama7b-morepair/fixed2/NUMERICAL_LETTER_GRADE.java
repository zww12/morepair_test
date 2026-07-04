import java.util.Scanner;
public class numericalGrade {
    public static void main(String[] args) {
        
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        double[] grade = new double[n];
        for(int i = 0; i < n ; i++){
            grade[i] = in.nextDouble();
        }
        String[] str = numerical_letter_grade(grade);
        for(String s : str){
            System.out.println(s);
        }
    }
    public static String[] numerical_letter_grade(double[] grades){
        String[] letter_grade = new String[grades.length];
        double gpa;
        for(int i = 0; i < grades.length; i++){
            gpa = grades[i];
            if(gpa >= 4.0){
                letter_grade[i] = "A+";
            }else if(gpa > 3.7){
                letter_grade[i] = "A";
            }else if(gpa > 3.3){
                letter_grade[i] = "A-";
            }else if(gpa > 3.0){
                letter_grade[i] = "B+";
            }else if(gpa > 2.7){
                letter_grade[i] = "B";
            }else if(gpa > 2.3){
                letter_grade[i] = "B-";
            }else if(gpa > 2.0){
                letter_grade[i] = "C+";
            }else if(gpa > 1.7){
                letter_grade[i] = "C";
            }else if(gpa > 1.3){
                letter_grade[i] = "C-";
            }else if(gpa > 1.0){
                letter_grade[i] = "D+";
            }else if(gpa > 0.7){
                letter_grade[i] = "D";
            }else{
                letter_grade[i] = "D-";
            }
        }
        return letter_grade;
    }
}
