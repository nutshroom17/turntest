package entity;

    // 只读接口
public interface EntityInfo {
    
    public String getName();

    public String getType();
    
    public int getHP();

    public int getATK();

    public int getSHD();

    public boolean isDead();

}