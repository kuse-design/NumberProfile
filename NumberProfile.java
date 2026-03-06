public class NumberProfile {

}

public boolean isPrime(int number){
    int counter = 0;
    for(int count = 0; count <= number; count++){
        if(number % count == 0) counter++;

        }
    return counter == 2;
    }
public