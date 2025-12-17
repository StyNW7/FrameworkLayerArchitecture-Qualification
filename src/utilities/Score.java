package utilities;

public class Score {
	
	private String restaurantName;
	private Integer score;
	
	public Score(String restaurantName, Integer score) {
		super();
		this.restaurantName = restaurantName;
		this.score = score;
	}

	public String getRestaurantName() {
		return restaurantName;
	}

	public void setRestaurantName(String restaurantName) {
		this.restaurantName = restaurantName;
	}

	public Integer getScore() {
		return score;
	}

	public void setScore(Integer score) {
		this.score = score;
	}

}
