package entity;

    // 只读接口
public interface EntityInfo {
    
    public String getName();

    public String getType();
    
    public int getHP();

    public int getATK();

    public int getDEF();

    public boolean isDead();

    public EntitySnapshot takeSnapshot();
}