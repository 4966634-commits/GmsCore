package com.heytap.wearable.support.watchface.gl.animation;

import android.renderscript.Float3;
import com.heytap.wearable.support.watchface.gl.Camera;
import com.heytap.wearable.support.watchface.gl.math.Interpolate;
import com.heytap.wearable.support.watchface.gl.math.VectorMath;

/* loaded from: classes7.dex */
public class CenterCamera {
    private Camera mCamera;
    private Float3 mCenter;
    private float mDegree;
    private long mDelayTime;
    private float mDis;
    private float mDisTarget;
    private long mDuration;
    private long mStartTime;
    private Float3 mUp;
    private Float3 mLook = new Float3();
    private Float3 mPosTarget = new Float3(0.0f, 0.0f, -1.0f);
    private Float3 mLookTarget = new Float3();
    private Float3 mRotateAxis = new Float3();
    private Float3 mLookCur = new Float3();
    private Float3 mPosCur = new Float3();
    private Float3 mRightCur = new Float3();
    private Float3 mUpCur = new Float3();
    private boolean mRunning = false;

    public CenterCamera(Camera camera, Float3 float3, Float3 float32) {
        this.mCamera = camera;
        this.mCenter = new Float3(float3.x, float3.y, float3.z);
        this.mUp = new Float3(float32.x, float32.y, float32.z);
    }

    public boolean IsRunning() {
        return this.mRunning;
    }

    public void TranslateTo(Float3 float3, Float3 float32, long j, long j2) {
        this.mRunning = true;
        this.mPosTarget = float3;
        Float3 float33 = this.mLook;
        float f = float32.x;
        Float3 float34 = this.mCenter;
        float33.x = f - float34.x;
        float33.y = float32.y - float34.y;
        float33.z = float32.z - float34.z;
        this.mDis = VectorMath.length(float33);
        VectorMath.normalize(this.mLook);
        Float3 float35 = this.mLookTarget;
        Float3 float36 = this.mPosTarget;
        float f2 = float36.x;
        Float3 float37 = this.mCenter;
        float35.x = f2 - float37.x;
        float35.y = float36.y - float37.y;
        float35.z = float36.z - float37.z;
        this.mDisTarget = VectorMath.length(float35);
        VectorMath.normalize(this.mLookTarget);
        VectorMath.cross(this.mRotateAxis, this.mLook, this.mLookTarget);
        this.mDegree = VectorMath.angle(this.mLookTarget, this.mLook);
        this.mStartTime = System.currentTimeMillis();
        this.mDuration = j2;
        this.mDelayTime = j;
    }

    public void update() {
        if (this.mRunning) {
            long jCurrentTimeMillis = (System.currentTimeMillis() - this.mStartTime) - this.mDelayTime;
            if (jCurrentTimeMillis < 0) {
                return;
            }
            long j = this.mDuration;
            if (jCurrentTimeMillis >= j) {
                this.mCamera.setLookAtM(this.mPosTarget, this.mCenter, this.mUp);
                this.mRunning = false;
                return;
            }
            float f = ((float) j) > 0.001f ? jCurrentTimeMillis / j : 1.0f;
            float fInterpolateLinear = Interpolate.interpolateLinear(f, this.mDis, this.mDisTarget);
            float f2 = this.mDegree * f;
            Float3 float3 = this.mLookCur;
            Float3 float32 = this.mLook;
            Float3 float33 = this.mRotateAxis;
            VectorMath.rotate(float3, float32, f2, float33.x, float33.y, float33.z);
            Float3 float34 = this.mPosCur;
            Float3 float35 = this.mCenter;
            float f3 = float35.x;
            Float3 float36 = this.mLookCur;
            float34.x = f3 + (float36.x * fInterpolateLinear);
            float34.y = float35.y + (float36.y * fInterpolateLinear);
            float34.z = float35.z + (float36.z * fInterpolateLinear);
            VectorMath.cross(this.mRightCur, float36, this.mUp);
            VectorMath.cross(this.mUpCur, this.mRightCur, this.mLookCur);
            this.mCamera.setLookAtM(this.mPosCur, this.mCenter, this.mUp);
        }
    }

    public void TranslateTo(Float3 float3) {
        this.mRunning = false;
        this.mCamera.setLookAtM(float3, this.mCenter, this.mUp);
    }
}
