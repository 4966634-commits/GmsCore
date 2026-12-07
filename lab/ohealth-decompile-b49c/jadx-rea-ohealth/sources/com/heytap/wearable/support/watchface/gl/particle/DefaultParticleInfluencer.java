package com.heytap.wearable.support.watchface.gl.particle;

import android.renderscript.Float3;
import com.heytap.wearable.support.watchface.gl.math.VectorMath;
import java.util.Iterator;
import java.util.LinkedList;

/* loaded from: classes7.dex */
public class DefaultParticleInfluencer extends ParticleInfluencer {
    private final float MIN_VElOCITY = 0.001f;

    @Override // com.heytap.wearable.support.watchface.gl.particle.ParticleInfluencer
    public boolean updateParticles(LinkedList<Particle> linkedList, ParticleEmitter particleEmitter) {
        float f = (r0 - this.mLastTime) / 1000.0f;
        this.mLastTime = System.currentTimeMillis();
        Iterator<Particle> it = linkedList.iterator();
        while (it.hasNext()) {
            Particle next = it.next();
            if (Math.abs(next.mVelocity) < 0.001f) {
                next.mDirection.x = ((float) Math.random()) * (0.5f - ((float) Math.random()));
                next.mDirection.y = ((float) Math.random()) * (0.5f - ((float) Math.random()));
                Float3 float3 = next.mDirection;
                float3.z = 0.0f;
                VectorMath.normalize(float3);
                next.mAcceleration = 0.01f;
            }
            if (Math.abs(next.mVelocity) > 0.1f) {
                next.mAcceleration = -next.mAccelerationOrign;
            }
            float f2 = (next.mVelocity * f) + (next.mAcceleration * 0.5f * f * f);
            Float3 float32 = next.mPosition;
            float f3 = float32.x;
            Float3 float33 = next.mDirection;
            float f4 = f3 + (float33.x * f2);
            float f5 = float32.y + (f2 * float33.y);
            if (particleEmitter.collisionWithExtent(f4, f5, 0.0f)) {
                next.mVelocity = 0.0f;
            } else {
                Float3 float34 = next.mPosition;
                float34.x = f4;
                float34.y = f5;
                next.mVelocity += next.mAcceleration * f;
            }
        }
        return true;
    }
}
