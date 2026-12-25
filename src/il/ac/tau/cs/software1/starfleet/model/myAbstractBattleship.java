package il.ac.tau.cs.software1.starfleet.model;

import java.util.Set;
import java.util.List;

public abstract class myAbstractBattleship extends myAbstractSpaceship{

    protected List<Weapon> weapons;

    public myAbstractBattleship(String name, int commissionYear, float maximalSpeed, Set<? extends CrewMember> crewMembers, List<Weapon> weapons){
        super(name, commissionYear, maximalSpeed, crewMembers);
        this.weapons = weapons;
    }

    @Override
    public int getFirePower(){
        int firePower = super.getFirePower();
        for(Weapon weapon: weapons){
            firePower += weapon.getFirePower();
        }
        return firePower;
    }

    public List<Weapon> getWeapon(){
        return this.weapons;
    }

    protected int getWeaponsCost(){
        int cost = 0;
        for(Weapon weapon: weapons){
            cost += weapon.getAnnualMaintenanceCost();
        }
        return cost;
    }

    @Override
	public String toString(){
		return super.toString() + "\n" +
		"\tWeaponArray=" + this.getWeapon();
	}
}
