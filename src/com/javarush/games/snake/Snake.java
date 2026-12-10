package com.javarush.games.snake;

import com.javarush.engine.cell.*;
import java.util.ArrayList;
import java.util.List;

public class Snake {
    private static final String HEAD_SIGN = "\uD83D\uDC7E";
    private static final String BODY_SIGN = "\u26AB";

    private List<GameObject> snakeParts = new ArrayList<>();
    public boolean isAlive = true;
    private Direction direction = Direction.LEFT;

    public Snake(int x, int y) {
        snakeParts.add(new GameObject(x, y));
        snakeParts.add(new GameObject(x + 1, y));
        snakeParts.add(new GameObject(x + 2, y));
    }

public void setDirection(Direction direction) {
    if (this.direction == Direction.LEFT && direction == Direction.RIGHT
            || this.direction == Direction.RIGHT && direction == Direction.LEFT
            || this.direction == Direction.UP && direction == Direction.DOWN
            || this.direction == Direction.DOWN && direction == Direction.UP) {
        return;
    }
    this.direction = direction;
}

    public void draw(Game game) {
        Color snakeColor = isAlive ? Color.BLACK : Color.RED;

        for (int i = 0; i < snakeParts.size(); i++) {
            GameObject part = snakeParts.get(i);
            String sign = (i == 0) ? HEAD_SIGN : BODY_SIGN;
            game.setCellValueEx(part.x, part.y, Color.NONE, sign, snakeColor, 75);
        } }
public void move() {
    GameObject newHead = createNewHead();

    if (newHead.x < 0 || newHead.x >= 15 || newHead.y < 0 || newHead.y >= 15) {
        isAlive = false;
        return;
    }

    snakeParts.add(0, newHead);
    removeTail();
}


    

public GameObject createNewHead() {
    GameObject oldHead = snakeParts.get(0);
    switch (direction) {
        case LEFT:
            return new GameObject(oldHead.x - 1, oldHead.y);
        case RIGHT:
            return new GameObject(oldHead.x + 1, oldHead.y);
        case UP:
            return new GameObject(oldHead.x, oldHead.y - 1);
        case DOWN:
            return new GameObject(oldHead.x, oldHead.y + 1);
    }
    return null;
}

public void removeTail() {
    snakeParts.remove(snakeParts.size() - 1);
}
}






    

