package interfaceFile;
import java.util.Objects;
import recordFile.Quest;

public interface QuestSelectionStrategy {
    boolean select(Quest quest);    // 判斷職業是否與任務匹配
    String getName();               // 用於顯示策略名稱
}
