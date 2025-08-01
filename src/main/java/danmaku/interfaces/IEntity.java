package danmaku.interfaces;

import com.badlogic.gdx.graphics.g2d.SpriteBatch;

public interface IEntity {

    float getX();
    float getY();
    float getCX();
    float getCY();
    float getWidth();
    float getHeight();
    void update();
    void render(SpriteBatch sb);

}
