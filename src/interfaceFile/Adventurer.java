package interfaceFile;

import recordFile.Quest;

public abstract class Adventurer implements behavior {
    private final String name;
    private final QuestSelectionStrategy strategy;

    protected Adventurer(String name, QuestSelectionStrategy strategy) {
        this.name = name;
        this.strategy = strategy;
    }

    public String getName() {
        return name;
    }

    public QuestSelectionStrategy getStrategy() {
        return strategy;
    }

    @Override
    public void update(Quest quest) {
        if (strategy.select(quest)) {
            System.out.println(name + "接受了任務（因為偏好 " + strategy.getName() + "）");
        } else {
            System.out.println(name + "拒絕了任務（偏好不符）");
        }
    }
}

