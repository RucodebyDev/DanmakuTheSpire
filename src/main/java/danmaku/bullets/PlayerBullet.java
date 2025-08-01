package danmaku.bullets;

import danmaku.interfaces.IBullet;

import java.util.ArrayList;
import java.util.Arrays;

public abstract class PlayerBullet implements IBullet {

    protected CollisionType contactFilter = CollisionType.PLAYER_BULLET;
    protected ArrayList<CollisionType> contactCategory = new ArrayList<>(Arrays.asList(CollisionType.ENEMY, CollisionType.BOSS));
    protected int damage = 1;

    @Override
    public CollisionType getContactFilter() {
        return this.contactFilter;
    };

    @Override
    public void setContactFilter(CollisionType value) {
        this.contactFilter = value;
    };

    @Override
    public ArrayList<CollisionType> getContactCategory() {
        return this.contactCategory;
    };

    @Override
    public void setContactCategory(CollisionType[] value) {
        this.contactCategory = new ArrayList<CollisionType>(Arrays.asList(value));
    };

    @Override
    public int getDamage() {
        return damage;
    };

    @Override
    public void setDamage(int value) {
        damage = value;
    };

}
