package com.heytap.wearable.support.watchface.gl.shape;

import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes7.dex */
public class CombinedMesh extends Mesh {
    private float mExtend;
    private float mMinX;
    private ArrayList<CurveLine> mCurveLines = new ArrayList<>();
    private int mVertexCount = 0;
    private int mIndexCount = 0;

    public CombinedMesh(float f, float f2) {
        this.mMinX = f;
        this.mExtend = f2;
    }

    public void addCurveLine(CurveLine curveLine) {
        this.mCurveLines.add(curveLine);
        this.mVertexCount += curveLine.getVertexCount();
        this.mIndexCount += curveLine.getIndexCount();
    }

    @Override // com.heytap.wearable.support.watchface.gl.shape.Mesh
    public void create() {
        beginUpdateVertex(this.mVertexCount, CurveLine.getVertexElementsNum());
        beginUpdateIndex(this.mIndexCount);
        Iterator<CurveLine> it = this.mCurveLines.iterator();
        int vertexCount = 0;
        int indexCount = 0;
        while (it.hasNext()) {
            CurveLine next = it.next();
            next.createCombined(this, vertexCount, indexCount);
            vertexCount += next.getVertexCount();
            indexCount += next.getIndexCount();
        }
        endUpdateVertex();
        endUpdateIndex();
    }

    @Override // com.heytap.wearable.support.watchface.gl.shape.Mesh
    public float getExtendX() {
        return this.mExtend;
    }

    @Override // com.heytap.wearable.support.watchface.gl.shape.Mesh
    public float getMinX() {
        return this.mMinX;
    }
}
