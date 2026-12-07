package com.oplus.aiunit.vision;

import com.oplus.nearx.track.internal.common.DataType;
import com.oplus.nearx.track.internal.common.UploadType;
import com.oplus.nearx.track.internal.storage.db.app.track.entity.TrackEventAllNet;
import com.oplus.nearx.track.internal.storage.db.app.track.entity.TrackEventHashAllNet;
import com.oplus.nearx.track.internal.storage.db.app.track.entity.TrackEventHashWifi;
import com.oplus.nearx.track.internal.storage.db.app.track.entity.TrackEventWifi;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes12.dex */
public class ihg implements mv9 {
    public final AtomicInteger a = new AtomicInteger(-1);
    public final AtomicInteger b = new AtomicInteger(-1);
    public final AtomicInteger c = new AtomicInteger(-1);
    public final AtomicInteger d = new AtomicInteger(-1);
    public final mpn e;

    public ihg(mpn mpnVar) {
        this.e = mpnVar;
    }

    @Override // com.oplus.aiunit.vision.mv9
    public int a(long j, int i, int i2, int i3) {
        DataType dataType = DataType.TECH;
        if (i == dataType.getDataType()) {
            if (i2 == UploadType.TIMING.getUploadType()) {
                if (this.b.get() != -1) {
                    return this.b.addAndGet(i3);
                }
                int iF = this.e.f(dataType.getDataType(), TrackEventAllNet.class) + this.e.f(dataType.getDataType(), TrackEventWifi.class);
                this.b.set(iF);
                return iF;
            }
            if (i2 == UploadType.HASH.getUploadType()) {
                if (this.d.get() != -1) {
                    return this.d.addAndGet(i3);
                }
                int iF2 = this.e.f(dataType.getDataType(), TrackEventHashAllNet.class) + this.e.f(dataType.getDataType(), TrackEventHashWifi.class);
                this.d.set(iF2);
                return iF2;
            }
        } else {
            if (i2 == UploadType.TIMING.getUploadType()) {
                if (this.a.get() != -1) {
                    return this.a.addAndGet(i3);
                }
                mpn mpnVar = this.e;
                DataType dataType2 = DataType.BIZ;
                int iF3 = mpnVar.f(dataType2.getDataType(), TrackEventAllNet.class) + this.e.f(dataType2.getDataType(), TrackEventWifi.class);
                this.a.set(iF3);
                return iF3;
            }
            if (i2 == UploadType.HASH.getUploadType()) {
                if (this.c.get() != -1) {
                    return this.c.addAndGet(i3);
                }
                mpn mpnVar2 = this.e;
                DataType dataType3 = DataType.BIZ;
                int iF4 = mpnVar2.f(dataType3.getDataType(), TrackEventHashAllNet.class) + this.e.f(dataType3.getDataType(), TrackEventHashWifi.class);
                this.c.set(iF4);
                return iF4;
            }
        }
        return i3;
    }

    @Override // com.oplus.aiunit.vision.mv9
    public void b(long j, int i, int i2) {
        if (i == DataType.TECH.getDataType()) {
            if (i2 == UploadType.TIMING.getUploadType()) {
                this.b.set(0);
                return;
            } else {
                if (i2 == UploadType.HASH.getUploadType()) {
                    this.d.set(0);
                    return;
                }
                return;
            }
        }
        if (i2 == UploadType.TIMING.getUploadType()) {
            this.a.set(0);
        } else if (i2 == UploadType.HASH.getUploadType()) {
            this.c.set(0);
        }
    }
}
