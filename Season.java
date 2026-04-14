class Season {
	int year;
	Table table;

	public void getSeasonDetails() {
		System.out.println("--- IPL " + year + " -----");
		table.getTable();
	}
}