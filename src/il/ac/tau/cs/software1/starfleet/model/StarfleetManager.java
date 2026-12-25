package il.ac.tau.cs.software1.starfleet.model;


import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;


public class StarfleetManager {
	/**
	 * Returns a list containing string representation of all fleet ships, sorted in descending order by
	 * fire power, and then in descending order by commission year, and finally in ascending order by
	 * name
	 */
	public static List<String> getShipDescriptionsSortedByFirePowerAndCommissionYear (Collection<Spaceship> fleet) {
		Comparator<Spaceship> comp = (s1,s2) -> {
			int firePowerDiff = Integer.compare(s2.getFirePower(), s1.getFirePower());
			if(firePowerDiff != 0)
				return firePowerDiff;
			int commissionYearDiff = Integer.compare(s2.getCommissionYear(), s1.getCommissionYear());
			if(commissionYearDiff != 0)
				return commissionYearDiff;
			return s1.getName().compareTo(s2.getName());
		};

		List<Spaceship> fleetList = new ArrayList<>(fleet);
		Collections.sort(fleetList, comp);
		List<String> descriptions = new ArrayList<>(fleetList.size());
		for(Spaceship s: fleetList){
			descriptions.add(s.toString());
		}
		return descriptions;
	}

	/**
	 * Returns a map containing ship type names as keys (the class name) and the number of instances created for each type as values
	 */
	public static Map<String, Integer> getInstanceNumberPerClass(Collection<Spaceship> fleet) {
		Map<String, Integer> fleetMap = new HashMap<>();
		for(Spaceship s: fleet){
			String key = s.getClass().getSimpleName();
			fleetMap.put(key, fleetMap.getOrDefault(key, 0) + 1);
		}
		return fleetMap;
	}


	/**
	 * Returns the total annual maintenance cost of the fleet (which is the sum of maintenance costs of all the fleet's ships)
	 */
	public static int getTotalMaintenanceCost (Collection<Spaceship> fleet) {
		int totalMaintenanceCost = 0;
		for(Spaceship s: fleet){
			totalMaintenanceCost += s.getAnnualMaintenanceCost();
		}
		return totalMaintenanceCost;
	}


	/**
	 * Returns a set containing the names of all the fleet's weapons installed on any ship
	 */
	public static Set<String> getFleetWeaponNames(Collection<Spaceship> fleet) {
		Set<String> fleetWeaponNames = new HashSet<>();
		for(Spaceship s: fleet){
			if(s instanceof myAbstractBattleship){
				myAbstractBattleship battleship = (myAbstractBattleship) s;
				for(Weapon weapon: battleship.getWeapon()){
					fleetWeaponNames.add(weapon.getName());
				}
			}
		}
		return fleetWeaponNames;
	}

	/*
	 * Returns the total number of crew-members serving on board of the given fleet's ships.
	 * This method is given to you as an example. Do not change it.
	 */
	public static int getTotalNumberOfFleetCrewMembers(Collection<Spaceship> fleet) {
		int numberOfCrewMembers = 0;
		for (Spaceship ship : fleet) {
			numberOfCrewMembers += ship.getCrewMembers().size();
		}
		return numberOfCrewMembers;

	}

	/*
	 * Returns the average age of all officers serving on board of the given fleet's ships.
	 * This method is given to you as well, but it has a bug: see Question 10.
	 */
	public static float getAverageAgeOfFleetOfficers(Collection<Spaceship> fleet) {
		int sumOfAges = 0;
		int numberOfOfficers = 0;
		for (Spaceship ship : fleet) {
			for (CrewMember crewMember : ship.getCrewMembers()) {
				if (crewMember instanceof Officer) {
					sumOfAges += crewMember.getAge();
					numberOfOfficers++;
				}
			}
		}
		return (float)(sumOfAges / numberOfOfficers);
	}

	/*
	 * Returns a map mapping the highest ranking officer on each ship (as keys), to his ship (as values).
	 * Ships that have no officers are ignored.
	 */
	public static Map<Officer, Spaceship> getHighestRankingOfficerPerShip(Collection<Spaceship> fleet) {
		Map<Officer, Spaceship> highestRankingOfficerPerShip = new HashMap<>();
		Officer highestRankOfficer;

		for(Spaceship s: fleet){
			highestRankOfficer = null;
			for(CrewMember member: s.getCrewMembers()){
				if(member instanceof Officer){
					Officer officer = (Officer) member;
					if(highestRankOfficer == null)
						highestRankOfficer = officer;
					highestRankOfficer = officer.getRank().compareTo(highestRankOfficer.getRank()) > 0 ? officer : highestRankOfficer; 
				}
			}
			if(highestRankOfficer != null){
				highestRankingOfficerPerShip.put(highestRankOfficer, s);
			}
		}
		return highestRankingOfficerPerShip;
	}

	/*
	 * Returns a List of entries representing ranks and their occurrences.
	 * Each entry represents a pair composed of an officer rank, and the number of its occurrences among starfleet personnel.
	 * The returned list is sorted ascendingly based on the number of occurrences, and ranks with the same
	 * number of occurrences are sorted ascendingly by rank. Ranks that no officer has are not included.
	 */
	public static List<Map.Entry<OfficerRank, Integer>> getOfficerRanksSortedByPopularity(Collection<Spaceship> fleet) {
		List<Map.Entry<OfficerRank, Integer>> officerRanks = new ArrayList<>();
		for(Spaceship s: fleet){
			for(CrewMember member: s.getCrewMembers()){
				if(member instanceof Officer){
					Officer officer = (Officer) member;
					boolean flag = false;
					for(Map.Entry<OfficerRank,Integer> entry : officerRanks){
						if(entry.getKey().equals(officer.getRank())){
							entry.setValue(entry.getValue() + 1);
							flag = true;
							break;
						}
					}
					if(!flag){
						Map.Entry<OfficerRank, Integer> newEntry = new AbstractMap.SimpleEntry<>(officer.getRank(), 1);
						officerRanks.add(newEntry);
					}
				}
			}
		}

		Comparator<Map.Entry<OfficerRank,Integer>> comp = (e1,e2) -> {
			int valueDiff = Integer.compare(e1.getValue(),e2.getValue());
			if(valueDiff != 0)
				return valueDiff;
			return e1.getKey().compareTo(e2.getKey());
		};

		Collections.sort(officerRanks, comp);
		return  officerRanks;
	}

}
