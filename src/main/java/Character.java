abstract class Character implements Combatant {
    // 🗒️ PROPIEDADES
    protected String name;
    protected int health;
    protected Status status;

    @Override
    public int hashCode() {
        return super.hashCode();
    }

    // 🏗️ CONSTRUCTOR
    protected Character(String name, int health) {
        this.name = name;
        this.health = health;
        this.status = Status.REGULAR;
    }


    @Override
    public void receiveDamage(int damage) {
            health = health - damage;

            if(health < 0){
                health = 0;
            }
            if(health == 0){
                status = Status.DEAD;
            }
    }

    @Override
    public boolean isAlive() {
        boolean alive = false;
        if(getCurrentHealth() > 0){
            alive = true;
        }
        return alive;
    }

    @Override
    public int getCurrentHealth() {
        //health = 75;

        return health;
    }

    @Override
    public String getName() {
        name = "MyName";
        return name;
    }

    @Override
    public String getStatus() {
        String statusString = String.valueOf(status);
        return statusString;
    }
}