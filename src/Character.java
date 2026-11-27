public interface Character {
    String getName();
    void setName(String name);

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

    int rollAttack();
    int rollDamage();
    int rollPhysicalDefense();
    int rollMagicalDefense();



}
