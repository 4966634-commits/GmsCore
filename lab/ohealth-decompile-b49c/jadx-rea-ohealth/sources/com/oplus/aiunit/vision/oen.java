package com.oplus.aiunit.vision;

import com.heytap.health.protocol.fitness.FitnessProto$TimeRangeRequest;

/* loaded from: classes8.dex */
public abstract class oen extends gy4 {
    public int l = -1;
    public int m = -1;

    public FitnessProto$TimeRangeRequest x(int i) {
        if (this.l == -1) {
            this.l = g25.d(i, this.e, this.f);
        }
        if (this.m == -1) {
            this.m = (int) (System.currentTimeMillis() / 1000);
        }
        return FitnessProto$TimeRangeRequest.newBuilder().setStartTimestamp(this.l).setEndTimestamp(this.m).build();
    }

    public void y(int i) {
        this.m = i;
    }

    public void z(int i) {
        this.l = i;
    }
}
