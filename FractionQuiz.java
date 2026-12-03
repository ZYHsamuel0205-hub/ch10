import java.util.Random;
import java.util.Scanner;

public class FractionQuiz {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        Random random = new Random();
        boolean playing = true;
        double questionsCorrect = 0.0;
        double totalQuestions = 0.0;
     
        System.out.println(
            "Let the Fraction Quiz Begin. Answer should be in lowest terms. Good luck!");

        while (playing) {
            Fraction f1 = new Fraction();
            Fraction f2 = new Fraction();
            int s = random.nextInt(4);
            String sign = Fraction.setSign(s);
            Fraction answer = new Fraction(1,1);
            
                if (s == 0)
            answer = Fraction.add(f1, f2);
        if (s == 1)
              answer = Fraction.minus(f1, f2);
        if (s == 2)
           answer = Fraction.mult(f1, f2);
        if (s == 3)
           answer = Fraction.div(f1, f2);
            
            System.out.print(f1 + " " + sign + " " + f2 + " = ");
            String entered = in.nextLine();
            
if (entered.equals("quit")) {
	    playing = false;
} else {
Fraction studentAnswer = new Fraction(entered); //comparing fraction rather than string
  if (studentAnswer.equals(answer)) {
	 System.out.println ("Correct!");
	 questionsCorrect += 1;
	 totalQuestions += 1;
	} else if (!studentAnswer.equals(answer)) {
	 System.out.println ("Wrong, the answer is " + answer);
	 totalQuestions += 1;
		}
    
      }

    }

        
        if (!playing) {
		int finalPercent = (int)((questionsCorrect/totalQuestions)*100 + 0.5);
                System.out.println ("Congrats, you answered " + (int)(questionsCorrect) + "/" + (int)(totalQuestions) + " correctly, with a final score of " + finalPercent + "% :D");
			}
        
    }
}
