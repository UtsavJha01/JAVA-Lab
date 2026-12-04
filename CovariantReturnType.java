class PieceOfJewelry{
    public String getDescription(){
        return "A Generic piece of jewelry";
    }
}

class DiamondRing extends PieceOfJewelry{
    @Override
    public String getDescription(){
        return "A beautiful 2-carat diamond ring";
    }
}

class JewelryStore{
    public PieceOfJewelry createItem(){
        return new PieceOfJewelry();
    }
}

class LuxuryStore extends JewelryStore{
    @Override
    public DiamondRing createItem(){
        return new DiamondRing();
    }
}
public class CovariantReturnType {
    static void main(String[] args) {
       JewelryStore store = new LuxuryStore();
       PieceOfJewelry item = store.createItem();
        System.out.println(item.getDescription());
    }
}