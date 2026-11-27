import java.util.Random;

public class Dream extends BaseCharacter{

    public Dream(String name, Random rng){
        super(name, rng);
    }

    @Override
    public String getClassName(){
        return "Dream";
    }

    @Override
    public int rollMagicalDefense(){
        return super.rollMagicalDefense() + 2;
    }
}
