package io.github.some_example_name;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;

public class Ball {

    Planet planet = new Planet();

    Vector2 ballLocation;
    Vector2 velocity;
    float gravityStrength = 0.9f;
    Vector2 jumppower;
    Vector2 friction;
    Vector2 ballToPlanet;
    Vector2 gravityDirection;
    int rad = 10;

    public Ball(){
        ballLocation = new Vector2(320, 10);
        velocity = new Vector2(0,0);
        jumppower = new Vector2(0,12);
        friction = new Vector2(0.6f, 1);
        ballToPlanet = new Vector2(planet.location.x - ballLocation.x, planet.location.y - ballLocation.y);
    }

    public void gravity(){
        gravityDirection = ballToPlanet.nor();
        velocity.add(gravityDirection.scl(gravityStrength));
        ballLocation.add(velocity);
    }

    public void initialVelocity(){

    }

    /*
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
    */

    public void draw(ShapeRenderer sr){
        sr.circle(ballLocation.x, ballLocation.y, rad);
        sr.setColor(1,1,1,1);
    }

}

