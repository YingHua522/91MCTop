package cn.cyanbukkit.leaderboard.cyanlib;

import org.bukkit.Location;
import org.bukkit.entity.Player;

import java.util.ArrayList;
import java.util.List;

public class Holographic {

    Location location;

    public Location getLocation() {
        return location;
    }

    Double offset = 0.4;

    public Double getOffset() {
        return offset;
    }

    List<HolographicLine> lines;

    public List<HolographicLine> getLines() {
        return lines;
    }

    List<Player> players;

    public List<Player> getPlayers() {
        return players;
    }

    public Holographic(Location loc){
        location = loc;
        lines = new ArrayList<>();
        players = new ArrayList<>();
    }
    public void addLine(String title){
        HolographicLine line = new HolographicLine(location.clone().add(0, -offset * lines.size(), 0), title);
        lines.add(line);
        players.forEach(line::display);
    }
    public void setLine(Integer slot,String title){
        lines.get(slot).setTitle(title);
    }
    public void setLines(List<String> lines){
        this.lines.forEach(lines::remove);
        this.lines.clear();
        lines.forEach(this::addLine);
    }
    public void removeLine(Integer slot){
        lines.get(slot).remove();
        lines.remove(slot);
        sort();
    }

    public void display(Player p){
        if (!players.contains(p)) players.add(p);
        lines.forEach(holographicLine -> holographicLine.display(p));
    }
    public void destroy(Player p){
        players.remove(p);
        lines.forEach(holographicLine -> holographicLine.destroy(p));
    }
    public void destroyAll(){
        for (HolographicLine line : lines) {
            for (Player player : players) {
                line.destroy(player);
            }
        }
        players.clear();
    }
    public void remove(){
        destroyAll();
        for (HolographicLine line : lines) {
            line.remove();
        }
    }

    public boolean isSame(int i,Player player){
        for (HolographicLine line : lines) {
            int entityId = line.getEntityId(player);
            if (i == entityId) return true;
        }
        return false;
    }


    private void sort(){
        int i = 0;
        for (HolographicLine line : lines) {
            line.teleport(location.clone().add(0, -offset * lines.size(), 0));
            i++;
        }
    }

}
