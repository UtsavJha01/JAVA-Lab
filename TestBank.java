class bank{
    public double getRateOfInterest(){
        return 0.0;
    }
}

class SBI extends bank{
    @Override
    public double getRateOfInterest(){
        return 7.2;
    }
}

class ICICI extends bank{
    @Override
    public double getRateOfInterest(){
        return 7.5;
    }
}

public class TestBank {
    static void main(String[] args) {
        bank sbi = new SBI();
        bank icici = new ICICI();
        System.out.println("SBI Rate of Interest: "+ sbi.getRateOfInterest() + "%");
        System.out.println("ICICI Rate of Interest: "+ icici.getRateOfInterest() +"%");
    }
}
