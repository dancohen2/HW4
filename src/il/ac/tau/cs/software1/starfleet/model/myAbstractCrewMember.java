package il.ac.tau.cs.software1.starfleet.model;
import java.util.Objects;

public abstract class myAbstractCrewMember implements CrewMember{
    protected String name;
    protected int age;
    protected int yearsInService;

    public myAbstractCrewMember(int age, int yearsInService, String name){
        this.age = age;
        this.yearsInService = yearsInService;
        this.name = name;
    }

    public String getName(){
        return this.name;
    }
    
    public int getAge(){
        return this.age;
    }

    public int getYearsInService(){
        return this.yearsInService;
    }

    @Override
    public boolean equals(Object o){
        if(o instanceof CrewMember){
            CrewMember other = (CrewMember) o;
            return Objects.equals(this.name, other.getName());
        }
        return false;
    }

    @Override 
    public int hashCode(){
        return Objects.hash(name);
    }
}