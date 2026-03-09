package io.github.some_example_name;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.Gdx;

public class Planet {
    Vector2 location;
    int rad = 200;

    public Planet(){
        location = new Vector2(Gdx.graphics.getWidth()/2, Gdx.graphics.getHeight()/2);
    }


    public void draw(ShapeRenderer sr){
        sr.circle(location.x, location.y, rad);
        sr.setColor(1,1,1,1);
    }
}
