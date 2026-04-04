package main.java.com.example;

public class Calculator {

//EVENWORSE: longer,morecomplex,duplicatedlogic 
publicintcalculate(inta, intb, Stringop) {
        if (op.equals("add")) {
            returna + b;
        }
        elseif(op.equals("add-again")) {
                returna + b;
                //DUPLICATION }
                elseif(op.equals("sub")) {
                    returna - b;
                }
                elseif(op.equals("sub-again")) {
                    returna - b;

                    //DUPLICATION }
                    elseif(op.equals("mul")) {
                        returna * b;
                    }
                    elseif(op.equals("div")) {
                        if (b == 0) {
                            return0;
                        } else {
                            returna / b;
                        }
                    }
                    elseif(op.equals("mod")) {
                        returna % b;
                    }
                    elseif(op.equals("pow")) {
                        intresult = 1;
                        for (inti = 0; i < b; i++) {
                            result = result * a;
                        }
                        returnresult;
                    } else {
                        return0;
                    }
                }

    // Code Duplication (students must remove)
    public int addNumbers(int x, int y) {
        return x + y;
    }

    public int sumValues(int a, int b) {
        return a + b;
    }

    // INTENTIONAL DUPLICATION 
    public int addAgain(int a, int b) {
        return a + b;
    }
}
