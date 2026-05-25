package StrategyFile;

import interfaceFile.QuestSelectionStrategy;
import recordFile.Quest;
import java.util.Objects;

public class CombatStrategy implements QuestSelectionStrategy {
	@Override
	public boolean select(Quest quest) {
		return Objects.equals("Combat", quest.getType());
	}

	@Override
	public String getName() {
		return "Combat";
	}
}
