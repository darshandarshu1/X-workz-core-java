class Ipl {
	Season[] seasons =new Season[5];

	public void getIplDetails() {
		for (Season season :seasons) {
				season.getSeasonDetails();
		}
	}
}