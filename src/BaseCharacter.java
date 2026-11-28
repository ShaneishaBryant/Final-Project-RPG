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


    public String getName() {
        return name;
    }

    public void setName(String name){this.name = name;}


    public int getAccuracy(){return accuracy;}

    public void setAccuracy(int accuracy){this.accuracy = accuracy;}


    public int getAttack(){return attack;}

    public void setAttack(int attack){this.attack = attack;}


    public int getPhysicalDefense(){return physicalDefense;}

    public void setPhysicalDefense(int physicalDefense){this.physicalDefense = physicalDefense;}


    public int getMagicalDefense(){return magicalDefense;}

    public void setMagicalDefense(int magicalDefense){this.magicalDefense = magicalDefense;}


    public int getSpeed(){return speed;}

    public void setSpeed(int speed){this.speed = speed;}





    //Rolls 1- 10 and add the corresponding stat
    @Override
    public String rollAttack(){
     int roll = rng.nextInt(10) + 1;
     return formatRoll(roll, accuracy);
    }

    @Override
    public String rollDamage(){
        int roll = rng.nextInt(10) + 1;
        return formatRoll(roll, attack);
    }

    @Override
    public String rollPhysicalDefense(){
        int roll = rng.nextInt(10) + 1;
        return formatRoll(roll, physicalDefense);
    }

    @Override
    public String rollMagicalDefense(){
        int roll = rng.nextInt(10) + 1;
        return formatRoll(roll, magicalDefense);
    }

   private String formatRoll(int dieRoll, int statModifier){
        int total = dieRoll + statModifier;
        if(statModifier < 0){
            return name + " rolls a " + dieRoll + " - " + Math.abs(statModifier) + " for a total of " + total + ".";
        }
        return name + " rolls a " + dieRoll + " + " + statModifier + " for a total of " + total + ".";
   }

   @Override
   public String toString() {
       return "Character Name: " + getName()
               + "\nSailor Class: " + getClassName()
               + "\nAccuracy: " + getAccuracy()
               + ", Attack: " + getAttack()
               + ", Physical Defense: " + getPhysicalDefense()
               + ", Magical Defense: " + getMagicalDefense()
               + ", Speed: " + getSpeed();
   }


}
