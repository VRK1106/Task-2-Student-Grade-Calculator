import java.util.Scanner;

class calcmarks {
    int sub_cnt, marks[], sum = 0;
    double average = 0;

    void getmarks(Scanner sc){
        System.out.print("Enter the number of subjects: ");
        sub_cnt = sc.nextInt();
        marks = new int[sub_cnt];
        for(int i = 0; i<sub_cnt; i++){
            System.out.print("\nEnter the mark of subject ");
            System.out.print(i+1);
            System.out.print(" : ");
            marks[i] = sc.nextInt();
        }
    }

    void calculatemarks(){
            for(int i: marks)
                sum += i;
            average = sum/sub_cnt;
        }
    
    void grade(){
        if(average >= 90)
            System.out.println("Grade: A");
        else if(average >= 80)
            System.out.println("Grade: B");
        else if(average >= 70)
            System.out.println("Grade: C");
        else if(average >= 60)
            System.out.println("Grade: D");
        else
            System.out.println("Grade: F");
        }

    void displayresults(){
        System.out.println("Report Card");
        System.out.println("---------------------");
        for(int i = 0; i<sub_cnt; i++){
            System.out.println("\nSubject " + (i+1) + ": " + marks[i]);
        }
        System.out.println("\nTotal Marks: " + sum);
        System.out.println("\nAverage Marks: " + average + "\n");
        grade();
    }
}

public class Marks {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        calcmarks m = new calcmarks();
        m.getmarks(sc);
        m.calculatemarks();
        m.displayresults();
        sc.close();
    }    
}
