package il.ac.tau.cs.software1.starfleet.model;

import java.util.Objects;
import java.util.Set;

public abstract class myAbstractSpaceship implements Spaceship{
    protected String name;
    protected int commissionYear;
    protected float maximalSpeed;
    protected Set<? extends CrewMember> crewMembers;

    protected static final int FIREPOWER = 10;

    public myAbstractSpaceship(String name, int commissionYear, float maximalSpeed, Set<? extends CrewMember> crewMembers){
        this.name = name;
        this.commissionYear = commissionYear;
        this.maximalSpeed = maximalSpeed;
        this.crewMembers = crewMembers;
    }

    @Override
    public String getName(){
        return this.name;
    }

    @Override
    public int getCommissionYear(){
        return this.commissionYear;
    }

    @Override
    public float getMaximalSpeed(){
        return this.maximalSpeed;
    }

    @Override
    public int getFirePower(){
        return FIREPOWER;
    }

    @Override
    public Set<? extends CrewMember> getCrewMembers(){
        return this.crewMembers;
    }

    @Override
    public boolean equals(Object o){
        if (o instanceof Spaceship){
            Spaceship other = (Spaceship) o;
            return Objects.equals(this.getName(), other.getName());
        }
        return false;
    }

    @Override 
    public int hashCode(){
        return Objects.hash(this.getName());
    }

    @Override
    public String toString() {
        String format = 
        this.getClass().getSimpleName() + "\n" +
        "\tName=" + this.getName() + "\n" +
        "\tCommissionYear=" + this.getCommissionYear() + "\n" +
        "\tMaximalSpeed=" + this.getMaximalSpeed() + "\n" +
        "\tFirePower=" + this.getFirePower() + "\n" +
        "\tCrewMembers=" + this.getCrewMembers().size() + "\n" +
        "\tAnnualMaintenanceCost=" + this.getAnnualMaintenanceCost();

        return format;
    }
}
