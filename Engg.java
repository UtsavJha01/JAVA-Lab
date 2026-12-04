//Single Inheritence

class Engg {
    Engg(){
        System.out.println("College Name is Government Engineering College, Munger");
    }
}
class Branch extends Engg{
    Branch(){
        System.out.println("There Are 6 Branches in This College");
    }
}

class AI {
    static void main(String[] args) {
        Branch obj = new Branch();
    }
}