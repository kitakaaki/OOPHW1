package Observer;

import interfaceFile.Adventurer;
import recordFile.Quest;

import java.util.ArrayList;
import java.util.List;

public class TavernMaster {
	private final List<Adventurer> adventurers = new ArrayList<>();

	public void register(Adventurer adventurer) {
		adventurers.add(adventurer);
	}

	public void notifyAdventurers(Quest quest) {
		System.out.println("[通知] 新任務發布:" + quest.getType()
				+ "（難度: " + quest.getDifficulty() + ", 報酬: " + quest.getReward() + " 金幣）");
		for (Adventurer adventurer : adventurers) {
			adventurer.update(quest);
		}
		System.out.println();
	}
}
