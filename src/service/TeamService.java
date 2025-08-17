package service;

import java.util.Scanner;

import entity.Team;
import repository.TeamRepository;

public class TeamService {
	
	public void selectOption(){
		Scanner sc = new Scanner(System.in);
		
		System.out.println("welcome to IPL portal");
		System.out.println("please select following option ");
		System.out.println("1 : Get All Team Detailas");
		System.out.println("2 : Get team details by short name");
		
		int input = sc.nextInt();
		System.err.println("you have select option : " + input);
		
		switch(input) {
		case 1:{
		      System.out.println(TeamRepository.getMITeamDetails());
		      System.out.println(TeamRepository.getCSKTeamDetails());
		      System.out.println(TeamRepository.getDCTeamDetails());
		      System.out.println(TeamRepository.getRCBTeamDetails());
		      System.out.println(TeamRepository.getKKRTeamDetails());
		      System.out.println(TeamRepository.getPBKSTeamDetails());
		      System.out.println(TeamRepository.getGTTeamDetails());
		      System.out.println(TeamRepository.getLSGTeamDetails());
		      System.out.println(TeamRepository.getSRHTeamDetails());
		      System.out.println(TeamRepository.getRRTeamDetails());
		      break;
		}
		
		case 2:{
		     
		      System.out.println("please enter your team's short name:  ");
		      String teamShortName = sc.next();
		      System.err.println("Entered team short name is : "+ teamShortName);
		      GetTeamByShortName(teamShortName);
		      break;
		}
		default :
			throw new IllegalArgumentException("Unexpected value : "+input);
		}
	}
	
	
	private Team GetTeamByShortName(String shortName) {
		
		switch (shortName) {
		case "MI": {
			
			System.out.println(TeamRepository.getMITeamDetails());
			break;
		}
        case "CSK": {
			
        	System.out.println(TeamRepository.getCSKTeamDetails());
        	break;
		}
case "DC": {
			
        	System.out.println(TeamRepository.getCSKTeamDetails());
        	break;
		}
case "RCB": {
	
	System.out.println(TeamRepository.getCSKTeamDetails());
	break;
}
case "KKR": {
	
	System.out.println(TeamRepository.getCSKTeamDetails());
	break;
}
case "GT": {
	
	System.out.println(TeamRepository.getCSKTeamDetails());
	break;
}
case "LSG": {
	
	System.out.println(TeamRepository.getCSKTeamDetails());
	break;
}
case "PBKS": {
	
	System.out.println(TeamRepository.getCSKTeamDetails());
	break;
}
case "SRH": {
	
	System.out.println(TeamRepository.getCSKTeamDetails());
	break;
}
case "RR": {
	
	System.out.println(TeamRepository.getCSKTeamDetails());
	break;
}
		default:
			throw new IllegalArgumentException("Unexpected value: " + shortName);
		}
		return null;
	}
	
	
	
	
	
	
}