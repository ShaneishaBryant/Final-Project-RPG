import java.util.Random;

public class BlackMoon extends BaseCharacter{
    public BlackMoon(String name, Random rng){
        super(name, rng);
    }

    @Override
    public String getClassName(){
        return "Black Moon";
    }

    @Override
    public int rollPhysicalDefense(){
        return super.rollPhysicalDefense() + 2;
    }
}
