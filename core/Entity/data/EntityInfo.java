package entity.data;

    // 只读接口
public interface EntityInfo {
    
    String getName();

    String getType();
    
    int getHP();

    int getMaxHP();

    int getATK();

    int getSHD();

    boolean isDead();

}