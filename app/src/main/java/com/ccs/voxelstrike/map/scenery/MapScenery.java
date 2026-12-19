package com.ccs.voxelstrike.map.scenery;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Build-time lists; exposed read-only to the renderer and simulation. */
public final class MapScenery {
    private final List<DecorBox> boxes = new ArrayList<>();
    private final List<MovingProp> moving = new ArrayList<>();
    private final List<MovingProp> movingView = Collections.unmodifiableList(moving);
    private final List<Landmark> landmarks = new ArrayList<>();
    private final List<DecorBox> boxView = Collections.unmodifiableList(boxes);
    private final List<Landmark> landmarkView = Collections.unmodifiableList(landmarks);
    public List<DecorBox> boxes() { return boxView; }
    public List<Landmark> landmarks() { return landmarkView; }
    public List<MovingProp> moving() { return movingView; }
    public void clear() { boxes.clear(); landmarks.clear(); moving.clear(); }
    public MovingProp prop(MovingProp.Motion motion, float x, float y, float z, float speed, float amplitude) {
        MovingProp prop = new MovingProp(motion, x, y, z, speed, amplitude);
        moving.add(prop);
        return prop;
    }
    public MovingProp cabin(MovingProp.Cable line, float phase) {
        MovingProp prop = new MovingProp(line, phase);
        moving.add(prop);
        return prop;
    }
    public void box(float x, float y, float z, float w, float h, float d, int material) {
        boxes.add(new DecorBox(x, y, z, w, h, d, material));
    }
    public void windBox(float x, float y, float z, float w, float h, float d, int material,
                        float bottomWind, float topWind) {
        boxes.add(new DecorBox(x, y, z, w, h, d, material, bottomWind, topWind));
    }
    public void landmark(String name, float x, float z, float radius) {
        landmarks.add(new Landmark(name, x, z, radius));
    }
    public String area(float x, float z) {
        Landmark found = null;
        float closest = Float.MAX_VALUE;
        for (int i = 0; i < landmarks.size(); i++) {
            Landmark l = landmarks.get(i);
            float dx = x - l.x, dz = z - l.z, distance = dx * dx + dz * dz;
            if (distance <= l.radius * l.radius && distance < closest) { found = l; closest = distance; }
        }
        return found == null ? "" : found.name;
    }
}
