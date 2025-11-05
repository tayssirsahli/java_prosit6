package tn.esprit.gestionzoo.entities;

public abstract class Aquatic extends Animal{


    protected String habitat;


    public Aquatic(String name, String family, int age, boolean isMammal, String habitat) {
        super(name, family, age, isMammal);
        this.habitat = habitat;
    }

    public String getHabitat() {
        return habitat;
    }

    public void setHabitat(String habitat) {
        this.habitat = habitat;
    }
/*@Override
    public String toString() {
        return "Aquatic{" +
                "habitat='" + habitat + '\'' +
                ", name='" + name + '\'' +
                ", family='" + family + '\'' +
                ", age=" + age +
                ", isMammal=" + isMammal +
                '}';
    }*/

  /*  @Override
    public String toString() {
        return super.toString() + "habitat=" + habitat;

    }*/
    public abstract void swim();

    @Override
    public boolean equals(Object o){
        if(o == null)return false;
        if(o == this)return true;
        if(o instanceof Aquatic a){
            return this.getName().equals(a.getName()) && this.getHabitat().equals(a.getHabitat()) && this.getAge()==a.getAge();
        };
        return false;
    }
}
