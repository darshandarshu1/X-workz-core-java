class WaterHeater{
	static boolean isOn=true;
	static int maxTemp=75;
	static int minTemp=30;
	static int currentTemp=45;

	static void increaseTemp(){
		if(isOn){
			if(currentTemp<maxTemp){
				currentTemp++;
				System.out.println("Temperature increased to: "+currentTemp);
			}else{
				System.out.println("Reached maximum temperature");
			}
		}
	}

	static void decreaseTemp(){
		if(isOn){
			if(currentTemp>minTemp){
				currentTemp--;
				System.out.println("Temperature decreased to: "+currentTemp);
			}else{
				System.out.println("Reached minimum temperature");
			}
		}
	}
}