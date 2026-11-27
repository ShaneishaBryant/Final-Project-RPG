import java.util.Random;

public class Stars extends BaseCharacter{

    public Stars(String name, Random rng){
        super(name, rng);
    }

    @Override
    public String getClassName(){
        return "Stars";
    }

    @Override
    public int rollAttack(){
        return super.rollAttack() + 2;
    }
}
