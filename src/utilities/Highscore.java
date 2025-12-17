package utilities;

import java.util.Vector;

public class Highscore {
	
	private static Highscore highscoreInstance;
	private Utilities util = Utilities.getInstance();
	private Vector<Score> scoreList = new Vector<Score>();
	private Score currentScore;
	
	
	// Highscore Properties
	

	public static Highscore getInstance() {
		if (highscoreInstance == null) {
			highscoreInstance = new Highscore();
			highscoreInstance.readHighscore();
		}
		return highscoreInstance;
	}

	public void displayHighScore() {
		
		int index = 1;
		
		System.out.println("== Top 10 Highscores ==\n");
		
		for (Score score : scoreList) {
			
			if (score == currentScore) {
				System.out.printf(">>> %-3d %-20s [%-6d] <<<", index++, score.getRestaurantName(), score.getScore());
			} 
			
			else {
				System.out.printf("    %-3d %-20s [%-6d]    ", index++, score.getRestaurantName(), score.getScore());
			}
			
			System.out.println();
			
			if (index == 11) break;
			
		}
		
	}
	
	
	// Current Score
	
	
	public Score getCurrentScore() {
		return currentScore;
	}

	public void setCurrentScore(Score currentScore) {
		this.currentScore = currentScore;
	}
	
	public void setCurrentScore(String name, Integer score) {
		
		currentScore = new Score(name, score);
		scoreList.add(currentScore);
		sortScore();
		saveScore();
		
	}
	
	
	// Score Utilities
	
	
	public void saveScore()
	{
		
		Vector<String> dataList = new Vector<String>();
		
		for (Score curr : scoreList) {
			String serealizedData = curr.getRestaurantName() + "#" + curr.getScore();
			dataList.add(serealizedData);
			util.write(dataList, "./src/highscore.txt");
		}
		
	}
	

	public void sortScore() {
		
		int n = scoreList.size();
		
		Score tempScore = null;
		
		for (int i = 0; i < n; i++) {
			for (int j = 1; j < (n - i); j++) {
				
				if (scoreList.get(j - 1).getScore() < scoreList.get(j).getScore()) {
					tempScore = scoreList.get(j - 1);
					scoreList.set(j - 1, scoreList.get(j));
					scoreList.set(j, tempScore);
				}
				
			}
		}
		
	}
	
	
	public void readHighscore() {
		
		Vector<String> dataList = util.read("./src/highscore.txt");
		
		for (String str : dataList) {
			String[] splittedStr = str.split("#", 2);
			Integer score = Integer.parseInt(splittedStr[1]);
			String restaurantName = splittedStr[0];
			scoreList.add(new Score(restaurantName, score));
		}
		
		sortScore();
		
	}
	

}
