import java.util.Random;

public class Infinity extends BaseCharacter{
    public Infinity(String name, Random rng){
        super(name, rng);
    }

    @Override
    public String getClassName(){
        return "Infinity";
    }

    @Override
    public String rollDamage(){
        return super.rollDamage() + 2;
    }
}
