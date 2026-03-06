package io.github.some_example_name;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;

public class Ball {

    Vector2 location;
    Vector2 velocity;
    Vector2 gravity;
    Vector2 jumppower;
    Vector2 friction;
    int rad = 10;

    public Ball(){
        location = new Vector2(320, 10);
        velocity = new Vector2(0,0);
        gravity = new Vector2(0,-0.9f);
        jumppower = new Vector2(0,12);
        friction = new Vector2(0.6f, 1);
    }

    public void movement(){
        if(location.y > 11){
            velocity.add(gravity);
        }
        if(location.y <= rad+1 ){
            velocity.scl(friction);
        }
        location.add(velocity);
    }

    public void bounce(){
        if(location.y < rad && velocity.y < 0){
            velocity.y = velocity.y * -0.2f;
        }
    }

    public void right(){
        velocity.x = 1.6f;
    }

    public void left(){
        velocity.x = -1.6f;
    }

    public void jump(){
        if(location.y <= 15){
            velocity.add(jumppower);
        }

    }

    public void draw(ShapeRenderer sr){
        sr.circle(location.x, location.y, rad);
        sr.setColor(1,1,1,1);
    }
}
