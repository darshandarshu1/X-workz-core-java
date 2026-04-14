class Table {
	Team[] teams =new Team[10];
	public void getTable() {
		for (Team team:teams) {
				System.out.println("Team: " +team.teamName);
				System.out.println("Played: "+ team.playedMatches);
				System.out.println("Won: " +team.won);
				System.out.println("Loss: " +team.loss);
				System.out.println("NRR: " + team.nrr);
				String lastFiveStr ="";
						for (int r : team.lastFive) {
							lastFiveStr =lastFiveStr+r;
					}
				System.out.println("Last 5: "+ lastFiveStr);
			   System.out.println("--------------");		
		}
	}
}