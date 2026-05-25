package StrategyFile;

import interfaceFile.QuestSelectionStrategy;
import recordFile.Quest;

import java.util.Objects;

public class PuzzleStrategy implements QuestSelectionStrategy {
	@Override
	public boolean select(Quest quest) {
		return Objects.equals("Puzzle", quest.getType());
	}

	@Override
	public String getName() {
		return "Puzzle";
	}
}
