package recordFile;

// 任務類別：包含任務類型、難度和獎勵
public class Quest {
	private final String type;
	private final int difficulty;
	private final int reward;

	public Quest(String type, int difficulty, int reward) {
		this.type = type;
		this.difficulty = difficulty;
		this.reward = reward;
	}

	public String getType() {
		return type;
	}

	public int getDifficulty() {
		return difficulty;
	}

	public int getReward() {
		return reward;
	}
}
