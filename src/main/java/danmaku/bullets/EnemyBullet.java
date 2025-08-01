package danmaku.bullets;

import danmaku.interfaces.IBullet;
import danmaku.interfaces.ICollidable;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;

public abstract class EnemyBullet implements IBullet {
    protected ICollidable.CollisionType contactFilter = ICollidable.CollisionType.ENEMY_BULLET;
    protected ArrayList<ICollidable.CollisionType> contactCategory = new ArrayList<>(Collections.singletonList(ICollidable.CollisionType.PLAYER));
    protected int damage = 1;

    @Override
    public ICollidable.CollisionType getContactFilter() {
        return this.contactFilter;
    }

    @Override
    public void setContactFilter(ICollidable.CollisionType value) {
        this.contactFilter = value;
    }

    @Override
    public ArrayList<ICollidable.CollisionType> getContactCategory() {
        return this.contactCategory;
    }

    @Override
    public void setContactCategory(ICollidable.CollisionType[] value) {
        this.contactCategory = new ArrayList<ICollidable.CollisionType>(Arrays.asList(value));
    }

    @Override
    public int getDamage() {
        return damage;
    }

    @Override
    public void setDamage(int value) {
        damage = value;
    }

}
