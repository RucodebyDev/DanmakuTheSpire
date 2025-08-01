package danmaku.characters;

import basemod.ReflectionHacks;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.Preferences;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.Circle;
import com.badlogic.gdx.math.Polygon;
import com.badlogic.gdx.math.Vector2;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.core.CardCrawlGame;
import com.megacrit.cardcrawl.core.Settings;
import com.megacrit.cardcrawl.localization.CharacterStrings;
import com.megacrit.cardcrawl.screens.CharSelectInfo;
import com.megacrit.cardcrawl.screens.charSelect.CharacterOption;
import danmaku.DanmakuTheSpireMod;
import danmaku.dungeons.AbstractDungeon;
import danmaku.helpers.CollisionHelper;
import danmaku.helpers.ImagesStash;
import danmaku.interfaces.ICollidable;
import danmaku.patches.CharacterOptionPatch;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.logging.Logger;


public abstract class AbstractDanmakuChar implements ICollidable {

    public int hp, bombs, power = 0, maxPower = 130, speed = 4;
    public AbstractPlayer.PlayerClass choosenClass;
    public String ID;
    protected CharacterStrings charStrings;

    public CharacterOption option;

    private static Texture charimg;
    public static Circle hb;
    protected ICollidable.CollisionType contactFilter = CollisionType.PLAYER;
    protected ArrayList<ICollidable.CollisionType> contactCategory = new ArrayList<>(Collections.singletonList(CollisionType.ENEMY_BULLET));
    private final Vector2 centerPoint = AbstractDungeon.getStartingPoint();
    
    //private final Logger logger = new Logger(this.toString());

    public AbstractDanmakuChar(int hp, int bombs, AbstractPlayer.PlayerClass choosenClass, String id, String charimgPath) {
        this.hp = hp;
        this.bombs = bombs;
        this.choosenClass = choosenClass;
        ID = id;
        charStrings = CardCrawlGame.languagePack.getCharacterString(id);
        charimg = new Texture(charimgPath);
        float radius = 6f;
        hb = new Circle(centerPoint.x - radius, centerPoint.y - radius, radius);
        System.out.println("Circle pos is [" + hb.x + " : " + hb.y + "]");
    }

    public CharSelectInfo getLoadout() {
        return new DanmakuSelectInfo(getLocalizedCharacterName(), getFlavorText(), hp, bombs, this);
    }

    public String getTitle(AbstractPlayer.PlayerClass playerClass) {
        return null;
    }

    public abstract void doCharSelectScreenSelectEffect();

    public abstract String getLocalizedCharacterName();

    public abstract String getFlavorText();

    public abstract AbstractDanmakuChar newInstance();

    public CharacterOption getCharacterOption() {
        CharacterOptionPatch.DanmakuChar.field.set(option, this);
        CharSelectInfo info = this.getLoadout();
        ReflectionHacks.setPrivate(option, option.getClass(), "charInfo", info);
        ReflectionHacks.setPrivate(option, option.getClass(), "hp", info.hp);
        ReflectionHacks.setPrivate(option, option.getClass(), "gold", info.gold);
        ReflectionHacks.setPrivate(option, option.getClass(), "flavorText", info.flavorText);
        return option;
    }

    public CharacterStrings getCharStrings() { return charStrings; }

    public Preferences getPrefs() { return null; } //Mb rewrite it to save own prefs

    public void render(SpriteBatch sb) {
        sb.draw(charimg, hb.x - charimg.getWidth() / 2f + hb.radius, hb.y - charimg.getHeight() / 2f + hb.radius);
        //sb.setColor(Color.RED);
        if (Gdx.input.isKeyPressed(Input.Keys.SHIFT_LEFT)) {
            sb.draw(ImagesStash.charHitbox, hb.x - 12f + hb.radius, hb.y - 12f + hb.radius, 24f, 24f);
        }
        if (Settings.isDebug) {
            sb.setColor(DanmakuTheSpireMod.DEBUG_COLOR);
            sb.draw(ImagesStash.debugCircle, hb.x, hb.y, hb.radius * 2, hb.radius * 2);
        }
        sb.setColor(Color.WHITE);
    }

    public void update() {
        Vector2 endPoint = new Vector2();
        if (Gdx.input.isKeyPressed(Input.Keys.UP))
            endPoint.y += 0.1f;
        if (Gdx.input.isKeyPressed(Input.Keys.DOWN))
            endPoint.y -= 0.1f;
        if (Gdx.input.isKeyPressed(Input.Keys.LEFT))
            endPoint.x -= 0.1f;
        if (Gdx.input.isKeyPressed(Input.Keys.RIGHT))
            endPoint.x += 0.1f;
        if (Gdx.input.isKeyPressed(Input.Keys.Z)) {
            // Attack
        }
        if (Gdx.input.isKeyPressed(Input.Keys.X)) {
            // Bomb
        }
        endPoint.nor().scl(speed);
        if (Gdx.input.isKeyPressed(Input.Keys.SHIFT_LEFT)) {
            endPoint.scl(0.35f);
        }
        hb.setPosition(hb.x + endPoint.x,  hb.y + endPoint.y);
        centerPoint.set(hb.x + hb.radius, hb.y + hb.radius);
    }

    @Override
    public Polygon getHitbox() {
        return CollisionHelper.createPolygon(hb);
    }

    @Override
    public void setHitbox(float[] vertices) {

    }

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
        this.contactCategory = new ArrayList<>(Arrays.asList(value));
    }

    @Override
    public void doCollision(ICollidable other) {
        // Mb some collision logic
    }

    @Override
    public float getX() {
        return hb.x;
    }

    @Override
    public float getY() {
        return hb.y;
    }

    @Override
    public float getCX() {
        return hb.x + hb.radius;
    }

    @Override
    public float getCY() {
        return hb.y + hb.radius;
    }

    @Override
    public float getWidth() {
        return hb.radius * 2f;
    }

    @Override
    public float getHeight() {
        return hb.radius * 2f;
    }
}
