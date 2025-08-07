package cn.cyanbukkit.funnyArenaPixelList.holo;

import com.gmail.filoghost.holographicdisplays.api.Hologram;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.util.HashMap;

@Getter
@AllArgsConstructor
public class PlayerHologramData {

    private HashMap<String, Hologram> hologramMap; // 存储全息图的ID和对应的全息图对象
    private TimeCategory timeMode; // 当前选择的时间模式


}