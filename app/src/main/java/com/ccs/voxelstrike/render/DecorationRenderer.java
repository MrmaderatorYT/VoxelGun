package com.ccs.voxelstrike.render;

import com.ccs.voxelstrike.map.scenery.DecorationBatch;
import com.ccs.voxelstrike.map.scenery.DecorationMesher;
import com.ccs.voxelstrike.map.scenery.MapScenery;
import com.ccs.voxelstrike.map.scenery.MovingProp;
import com.ccs.voxelstrike.math.Frustum;
import com.ccs.voxelstrike.math.Mat4;

/** Static spatial batches and one cached local mesh per moving assembly. */
public final class DecorationRenderer {
    private final DecorationBatch[] batches;
    private final GpuMesh[] meshes;
    private final float[] identity = Mat4.create();
    private final float[] pose = Mat4.create(), previous = Mat4.create();
    private final MovingProp[] moving;
    private final GpuMesh[] movingMeshes;
    public DecorationRenderer(MapScenery scenery) {
        batches = DecorationMesher.build(scenery);
        meshes = new GpuMesh[batches.length];
        Mat4.identity(identity);
        for (int i = 0; i < batches.length; i++) meshes[i] = new GpuMesh(batches[i].mesh);
        moving = scenery.moving().toArray(new MovingProp[0]);
        movingMeshes = new GpuMesh[moving.length];
        for (int i = 0; i < moving.length; i++) {
            movingMeshes[i] = new GpuMesh(DecorationMesher.mesh(moving[i].parts()).mesh);
        }
    }
    public void draw(Shader shader, Frustum frustum, float x, float y, float z, float distance,
                     float time, float previousTime) {
        shader.setMatrix("uModel", identity);
        shader.setMatrix("uPreviousModel", identity);
        shader.set("uCharacterTeam", 0f); shader.set("uViewModel", 0f);
        float limit = Math.min(distance, 160f); // tiny lettering/flowers do not need battlefield-scale LOD
        for (int i = 0; i < batches.length; i++) {
            DecorationBatch b = batches[i];
            float dx = Math.max(b.minX - x, Math.max(0, x - b.maxX));
            float dy = Math.max(b.minY - y, Math.max(0, y - b.maxY));
            float dz = Math.max(b.minZ - z, Math.max(0, z - b.maxZ));
            if (dx * dx + dy * dy + dz * dz > limit * limit) continue;
            if (frustum.containsBox(b.minX,b.minY,b.minZ,b.maxX,b.maxY,b.maxZ)) meshes[i].draw();
        }
        for (int i = 0; i < moving.length; i++) {
            MovingProp p = moving[i];
            float dx = Math.max(0, Math.abs(p.x - x) - p.extentX());
            float dy = Math.max(0, Math.abs(p.y - y) - p.extentY());
            float dz = Math.max(0, Math.abs(p.z - z) - p.extentZ());
            if (dx * dx + dy * dy + dz * dz > limit * limit) continue;
            if (!frustum.containsBox(p.x - p.extentX(), p.y - p.extentY(), p.z - p.extentZ(),
                    p.x + p.extentX(), p.y + p.extentY(), p.z + p.extentZ())) continue;
            p.pose(pose, time);
            p.pose(previous, previousTime);
            shader.setMatrix("uModel", pose);
            shader.setMatrix("uPreviousModel", previous);
            movingMeshes[i].draw();
        }
        shader.setMatrix("uModel", identity);
        shader.setMatrix("uPreviousModel", identity);
    }
    public void release() {
        for (GpuMesh mesh : meshes) mesh.release();
        for (GpuMesh mesh : movingMeshes) mesh.release();
    }
}
