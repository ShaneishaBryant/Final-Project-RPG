public interface Character {
    String getName();
    String getClassName();

    int getAccuracy();
    void setAccuracy(int accuracy);

    int getAttack();
    void setAttack(int attack);

    int getPhysicalDefense();
    void setPhysicalDefense(int physicalDefense);

    int getMagicalDefense();
    void setMagicalDefense(int magicalDefense);

    int getSpeed();
    void setSpeed(int speed);

    String rollAttack();
    String rollDamage();
    String rollPhysicalDefense();
    String rollMagicalDefense();



}
