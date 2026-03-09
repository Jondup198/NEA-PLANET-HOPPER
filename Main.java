package io.github.some_example_name;

import com.badlogic.gdx.ApplicationAdapter;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.utils.ScreenUtils;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.Gdx;
import sun.jvm.hotspot.gc.shared.Space;

import javax.swing.*;

/** {@link com.badlogic.gdx.ApplicationListener} implementation shared by all platforms. */
public class Main extends ApplicationAdapter {

    private Ball ball;
    private Planet planet;
    ShapeRenderer sr;

    @Override
    public void create() {
        ball = new Ball();
        planet = new Planet();

        sr = new ShapeRenderer();

    }

    @Override
    public void render() {
        ScreenUtils.clear(0, 0, 0, 0);
        sr.begin(ShapeRenderer.ShapeType.Filled);
        ball.draw(sr);
        planet.draw(sr);
        ball.gravity();
        /*
        ball.movement();
        if(Gdx.input.isKeyJustPressed(Input.Keys.SPACE)){
            ball.jump();
        }
        if(Gdx.input.isKeyPressed(Input.Keys.A)){
            ball.left();
        }
        if(Gdx.input.isKeyPressed(Input.Keys.D)){
            ball.right();
        }
        ball.bounce();
        */
        sr.end();
    }

    @Override
    public void dispose() {

    }
}
