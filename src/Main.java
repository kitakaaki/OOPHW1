import AdventurerFile.Alice;
import AdventurerFile.Bob;
import AdventurerFile.Clara;
import Observer.TavernMaster;
import interfaceFile.Adventurer;
import recordFile.Quest;

public class Main {
    public static void main(String[] args) {
        // 酒館老闆
        TavernMaster master = new TavernMaster();

        // 定義所有任務
        Quest quest1 = new Quest("Combat", 3, 100);
        Quest quest2 = new Quest("Treasure", 2, 150);
        Quest quest3 = new Quest("Puzzle", 4, 80);

        // 定義所有冒險者
        Adventurer alice = new Alice();
        Adventurer bob = new Bob();
        Adventurer clara = new Clara();

        // 冒險者註冊到酒館老闆
        master.register(alice);
        master.register(bob);
        master.register(clara);

        // 任務發布 通知冒險者
        master.notifyAdventurers(quest1);
        master.notifyAdventurers(quest2);
        master.notifyAdventurers(quest3);

        /* ================== OUTPUT ================== */ 
        // [通知] 新任務發布:Combat (難度: 3, 報酬: 100 金幣)
        // Alice接受了任務（因為偏好 Combat)
        // Bob拒絕了任務（偏好不符)
        // Clara拒絕了任務（偏好不符)

        // [通知] 新任務發布:Treasure (難度: 2, 報酬: 150 金幣)
        // Alice拒絕了任務（偏好不符)
        // Bob拒絕了任務（偏好不符)
        // Clara接受了任務（因為偏好 Treasure)

        // [通知] 新任務發布:Puzzle (難度: 4, 報酬: 80 金幣)
        // Alice拒絕了任務（偏好不符)
        // Bob接受了任務（因為偏好 Puzzle)
        // Clara拒絕了任務（偏好不符)
    }
}
