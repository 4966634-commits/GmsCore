package com.heytap.wearable.support.watchface.gl.physics;

import androidx.camera.video.AudioStats;
import com.heytap.wearable.support.watchface.gl.shape.Mesh;
import java.nio.FloatBuffer;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class BurstPhysics extends Physics {
    private static final short BURST_SAMPLES_Z = 5;
    private static final float EVERY_PHY_SCALE = 0.85f;
    private static final float EVERY_PHY_TRANS = 13.0f;
    private static final short MAX_COUNT_PHY = 13;
    private short mCountPhy;
    private boolean mIsBurstVBO;
    private boolean mIsBursting;

    public BurstPhysics(Mesh mesh) {
        super(mesh);
        this.mIsBursting = false;
        this.mIsBurstVBO = false;
        this.mCountPhy = (short) 0;
    }

    @Override // com.heytap.wearable.support.watchface.gl.physics.Physics
    public void createPhysicsVBO() {
        Mesh[] childMeshes = this.mMesh.getChildMeshes();
        char c = 2;
        int i = 0;
        if (childMeshes != null) {
            for (Mesh mesh : childMeshes) {
                float[] fArr = {Float.POSITIVE_INFINITY, this.mMesh.getEdgeBlendParam()[1], this.mMesh.getEdgeBlendParam()[2]};
                mesh.setPos((float[]) this.mMesh.getPos().clone());
                mesh.setScale(new float[]{1.0f, 1.0f, 1.0f});
                mesh.setColor((float[]) this.mMesh.getColor().clone());
                mesh.setEdgeBlendParam(fArr);
            }
            return;
        }
        float radius = getRadius();
        Mesh[] meshArr = new Mesh[36];
        double d = AudioStats.AUDIO_AMPLITUDE_NONE;
        int i2 = 0;
        short s = 0;
        while (true) {
            if (i2 >= 6) {
                this.mMesh.setChildMeshes(meshArr);
                return;
            }
            double d2 = -1.5707963267948966d;
            char c2 = c;
            int i3 = i;
            for (int i4 = 6; i3 < i4; i4 = 6) {
                meshArr[s] = new Mesh();
                int i5 = i;
                ArrayList<Float> arrayList = new ArrayList<>();
                ArrayList<Float> arrayList2 = new ArrayList<>();
                ArrayList<Float> arrayList3 = new ArrayList<>();
                ArrayList<Short> arrayList4 = new ArrayList<>();
                double d3 = d;
                float fSin = (float) (Math.sin(d) * Math.cos(d2));
                float fSin2 = (float) (Math.sin(d3) * Math.sin(d2));
                float fCos = (float) Math.cos(d3);
                float f = (i3 / 5.0f) / 2.0f;
                float f2 = radius;
                float f3 = i2 / 5.0f;
                arrayList3.add(Float.valueOf(fSin));
                arrayList3.add(Float.valueOf(fSin2));
                arrayList3.add(Float.valueOf(fCos));
                arrayList2.add(Float.valueOf(f));
                arrayList2.add(Float.valueOf(f3));
                double d4 = d2 + 0.6283185307179586d;
                float fSin3 = (float) (Math.sin(d3) * Math.cos(d4));
                float fSin4 = (float) (Math.sin(d3) * Math.sin(d4));
                float fCos2 = (float) Math.cos(d3);
                int i6 = i3 + 1;
                float f4 = (i6 / 5.0f) / 2.0f;
                arrayList3.add(Float.valueOf(fSin3));
                arrayList3.add(Float.valueOf(fSin4));
                arrayList3.add(Float.valueOf(fCos2));
                arrayList2.add(Float.valueOf(f4));
                arrayList2.add(Float.valueOf(f3));
                double d5 = d3 + 0.6283185307179586d;
                float fSin5 = (float) (Math.sin(d5) * Math.cos(d4));
                float fSin6 = (float) (Math.sin(d5) * Math.sin(d4));
                float fCos3 = (float) Math.cos(d5);
                float f5 = (i2 + 1) / 5.0f;
                arrayList3.add(Float.valueOf(fSin5));
                arrayList3.add(Float.valueOf(fSin6));
                arrayList3.add(Float.valueOf(fCos3));
                arrayList2.add(Float.valueOf(f4));
                arrayList2.add(Float.valueOf(f5));
                float fSin7 = (float) (Math.sin(d5) * Math.cos(d2));
                float fSin8 = (float) (Math.sin(d2) * Math.sin(d5));
                float fCos4 = (float) Math.cos(d5);
                arrayList3.add(Float.valueOf(fSin7));
                arrayList3.add(Float.valueOf(fSin8));
                arrayList3.add(Float.valueOf(fCos4));
                arrayList2.add(Float.valueOf(f));
                arrayList2.add(Float.valueOf(f5));
                arrayList4.add((short) 1);
                arrayList4.add((short) 0);
                arrayList4.add((short) 2);
                arrayList4.add((short) 0);
                arrayList4.add((short) 3);
                arrayList4.add((short) 2);
                float[] impulseVector = meshArr[s].getImpulseVector();
                float fRandom = (float) (Math.random() * 6.283185307179586d);
                impulseVector[i5] = 0.0f;
                double d6 = fRandom;
                impulseVector[1] = (float) Math.sin(d6);
                impulseVector[c2] = (float) Math.cos(d6);
                arrayList.add(Float.valueOf((fSin - impulseVector[i5]) * f2));
                arrayList.add(Float.valueOf((fSin2 - impulseVector[1]) * f2));
                arrayList.add(Float.valueOf(f2 * (fCos - impulseVector[c2])));
                arrayList.add(Float.valueOf((fSin3 - impulseVector[i5]) * f2));
                arrayList.add(Float.valueOf((fSin4 - impulseVector[1]) * f2));
                arrayList.add(Float.valueOf((fCos2 - impulseVector[c2]) * f2));
                arrayList.add(Float.valueOf((fSin5 - impulseVector[i5]) * f2));
                arrayList.add(Float.valueOf((fSin6 - impulseVector[1]) * f2));
                arrayList.add(Float.valueOf((fCos3 - impulseVector[c2]) * f2));
                arrayList.add(Float.valueOf((fSin7 - impulseVector[i5]) * f2));
                arrayList.add(Float.valueOf(f2 * (fSin8 - impulseVector[1])));
                arrayList.add(Float.valueOf(f2 * (fCos4 - impulseVector[c2])));
                int size = arrayList.size() / 3;
                int size2 = arrayList4.size();
                FloatBuffer floatBufferConvertToFloatBuffer = meshArr[s].convertToFloatBuffer(arrayList);
                FloatBuffer floatBufferConvertToFloatBuffer2 = meshArr[s].convertToFloatBuffer(arrayList2);
                FloatBuffer floatBufferConvertToFloatBuffer3 = meshArr[s].convertToFloatBuffer(arrayList3);
                meshArr[s].beginUpdateData(size);
                meshArr[s].updateData(floatBufferConvertToFloatBuffer, floatBufferConvertToFloatBuffer2, floatBufferConvertToFloatBuffer3);
                meshArr[s].endUpdateData();
                meshArr[s].updateIndexData(size2, meshArr[s].convertToShortBuffer(arrayList4));
                s = (short) (s + 1);
                i = i5;
                radius = f2;
                d = d3;
                i3 = i6;
                d2 = d4;
            }
            d += 0.6283185307179586d;
            i2++;
            c = c2;
        }
    }

    @Override // com.heytap.wearable.support.watchface.gl.physics.Physics
    public boolean doAction() {
        if (this.mIsBursting) {
            return false;
        }
        this.mIsBursting = true;
        return true;
    }

    @Override // com.heytap.wearable.support.watchface.gl.physics.Physics
    public boolean getIsActionDone() {
        return this.mIsBursting;
    }

    public float getRadius() {
        float[] boundingBox = this.mMesh.getBoundingBox();
        return Math.abs(boundingBox[3] - boundingBox[0]) / 2.0f;
    }

    @Override // com.heytap.wearable.support.watchface.gl.physics.Physics
    public void setIsActionDone(boolean z) {
        this.mIsBursting = z;
        if (z) {
            return;
        }
        this.mIsBurstVBO = false;
        this.mCountPhy = (short) 0;
        this.mMesh.setIsShow(true);
    }

    @Override // com.heytap.wearable.support.watchface.gl.physics.Physics
    public void updatePhy() {
        if (this.mIsBursting) {
            Mesh[] childMeshes = this.mMesh.getChildMeshes();
            if (this.mIsBurstVBO) {
                if (this.mCountPhy >= 13 || childMeshes == null) {
                    return;
                }
                float fRandom = (float) Math.random();
                for (Mesh mesh : childMeshes) {
                    float[] scale = mesh.getScale();
                    scale[0] = scale[0] * EVERY_PHY_SCALE;
                    scale[1] = scale[1] * EVERY_PHY_SCALE;
                    scale[2] = scale[2] * EVERY_PHY_SCALE;
                    float[] pos = mesh.getPos();
                    float[] impulseVector = mesh.getImpulseVector();
                    float f = 13.0f * fRandom * fRandom;
                    pos[1] = pos[1] + (impulseVector[1] * f);
                    pos[2] = pos[2] + (f * impulseVector[2]);
                }
                short s = (short) (this.mCountPhy + 1);
                this.mCountPhy = s;
                if (s >= 13) {
                    this.mMesh.setIsShow(false);
                    return;
                }
                return;
            }
            createPhysicsVBO();
            this.mIsBurstVBO = true;
            if (childMeshes != null) {
                for (Mesh mesh2 : childMeshes) {
                    float[] pos2 = mesh2.getPos();
                    float radius = getRadius();
                    pos2[0] = this.mMesh.getPos()[0] + (mesh2.getImpulseVector()[0] * radius);
                    pos2[1] = this.mMesh.getPos()[1] + (mesh2.getImpulseVector()[1] * radius);
                    pos2[2] = this.mMesh.getPos()[2] + (radius * mesh2.getImpulseVector()[2]);
                    float[] scale2 = mesh2.getScale();
                    scale2[0] = this.mMesh.getScale()[0] * 0.5f;
                    scale2[1] = this.mMesh.getScale()[1] * 0.5f;
                    scale2[2] = this.mMesh.getScale()[2] * 0.5f;
                    mesh2.setColor(this.mMesh.getColor());
                    float[] edgeBlendParam = mesh2.getEdgeBlendParam();
                    edgeBlendParam[0] = Float.POSITIVE_INFINITY;
                    edgeBlendParam[1] = this.mMesh.getEdgeBlendParam()[1];
                    edgeBlendParam[2] = this.mMesh.getEdgeBlendParam()[2];
                }
            }
        }
    }
}
