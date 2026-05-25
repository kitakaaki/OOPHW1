package StrategyFile;

import interfaceFile.QuestSelectionStrategy;
import recordFile.Quest;

import java.util.Objects;

public class TreasureStrategy implements QuestSelectionStrategy {
	@Override
	public boolean select(Quest quest) {
		return Objects.equals("Treasure", quest.getType());
	}

	@Override
	public String getName() {
		return "Treasure";
	}
}
