package com.zetcode;

import java.awt.Graphics2D;

// composite component
// decorator component
public interface GameObject {

    public void draw(Graphics2D g2d);

    public void add(GameObject gameObject);

    public void remove(GameObject gameObject);

    public GameObject getChild(int i);
}
