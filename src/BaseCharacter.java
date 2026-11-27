import java.util.Random;

public abstract class BaseCharacter implements Character {
    private String name;
    private int accuracy;
    private int attack;
    private int physicalDefense;
    private int magicalDefense;
    private int speed;
    protected final Random rng;

    protected BaseCharacter(String name, Random rng){
        this.name = name;
        if (rng == null){
            throw new IllegalArgumentException("Must not be null");
        }
        this.rng = rng;
    }

    @Override
    public String getName() {
        return name;
    }
    @Override
    public void setName(String name){this.name = name;}

    @Override
    public int getAccuracy(){return accuracy;}
    @Override
    public void setAccuracy(int accuracy){this.accuracy = accuracy;}

    @Override
    public int getAttack(){return attack;}
    @Override
    public void setAttack(int attack){this.attack = attack;}

    @Override
    public int getPhysicalDefense(){return physicalDefense;}
    @Override
    public void setPhysicalDefense(int physicalDefense){this.physicalDefense = physicalDefense;}

    @Override
    public int getMagicalDefense(){return magicalDefense;}
    @Override
    public void setMagicalDefense(int magicalDefense){this.magicalDefense = magicalDefense;}

    @Override
    public int getSpeed(){return speed;}
    @Override
    public void setSpeed(int speed){this.speed = speed;}


    //Rolls 1- 10 and add the corresponding stat
    @Override
    public int rollAttack(){
        return (rng.nextInt(10) + 1) + accuracy;
    }

    @Override
    public int rollDamage(){
        return (rng.nextInt(10) + 1) + attack;
    }

    @Override
    public int rollPhysicalDefense(){
        return (rng.nextInt(10) + 1) + physicalDefense;
    }

    @Override
    public int rollMagicalDefense(){
        return (rng.nextInt(10) + 1) + magicalDefense;
    }

    @Override
    public String toString(){
        return name + " the " + getClassName();
    }


}
