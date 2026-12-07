package com.heytap.wearable.support.watchface.gl.particle;

import android.renderscript.Float3;
import java.util.Iterator;
import java.util.LinkedList;

/* loaded from: classes7.dex */
public class DailyParticleInfluencer extends ParticleInfluencer {
    public static final float LINE_RATIO = 0.24157304f;

    @Override // com.heytap.wearable.support.watchface.gl.particle.ParticleInfluencer
    public boolean updateParticles(LinkedList<Particle> linkedList, ParticleEmitter particleEmitter) {
        float f = (r0 - this.mLastTime) / 1000.0f;
        this.mLastTime = System.currentTimeMillis();
        Iterator<Particle> it = linkedList.iterator();
        boolean z = false;
        while (it.hasNext()) {
            Particle next = it.next();
            float f2 = next.mSize;
            float f3 = next.mAcceleration;
            if (f2 <= 0.9f * f3 || f2 >= 1.1f * f3) {
                float f4 = next.mAccelerationOrign;
                float f5 = f4 * (1.0f - f4);
                next.mAccelerationOrign = f5;
                next.mSize = f2 + (f3 * 0.02f * (f5 - 0.5f));
            } else {
                next.mSize = f2 + (f3 * 0.02f * (next.mAccelerationOrign - 0.5f));
            }
            if (next.mAccelerationOrign > 0.5f) {
                next.mColor++;
            } else {
                next.mColor--;
            }
            float f6 = (next.mVelocity * f) + (f * f * 1.05f);
            Float3 float3 = next.mPosition;
            float f7 = float3.x;
            Float3 float32 = next.mDirection;
            float f8 = f7 + (float32.x * f6);
            float f9 = float3.y + (float32.y * f6);
            float f10 = float3.z + (float32.z * f6);
            if (particleEmitter.collisionWithExtent(f8, f9, f10)) {
                if (Math.abs(next.mPosition.y) > 0.5f) {
                    Float3 float33 = next.mDirection;
                    float f11 = float33.y * (-1.0f);
                    float33.y = f11;
                    next.mPosition.y += f6 * f11;
                }
                Float3 float34 = next.mPosition;
                if (float34.x > 2.0697675f) {
                    float34.x = -2.0697675f;
                }
                next.mIsShow = false;
            } else {
                Float3 float35 = next.mPosition;
                float35.x = f8;
                float35.y = f9;
                float35.z = f10;
                next.mVelocity += next.mAcceleration * f;
                next.mIsShow = true;
                z = true;
            }
        }
        return z;
    }
}
