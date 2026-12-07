package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\r\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006B\t\b\u0016¢\u0006\u0004\b\u0005\u0010\u0007R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u0010\t\u001a\u0004\b\b\u0010\n\"\u0004\b\u000b\u0010\fR\"\u0010\u0004\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010\t\u001a\u0004\b\r\u0010\n\"\u0004\b\u000e\u0010\f¨\u0006\u000f"}, d2 = {"Lcom/oplus/aiunit/vision/m80;", "", "", "restHeartRate", "sleepBaseHeartRate", "<init>", "(II)V", "()V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "I", "()I", "c", "(I)V", "b", "d", "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class m80 {

    /* renamed from: a, reason: from kotlin metadata */
    public int restHeartRate;

    /* renamed from: b, reason: from kotlin metadata */
    public int sleepBaseHeartRate;

    public m80(int i, int i2) {
        this.restHeartRate = i;
        this.sleepBaseHeartRate = i2;
    }

    /* renamed from: a, reason: from getter */
    public final int getRestHeartRate() {
        return this.restHeartRate;
    }

    /* renamed from: b, reason: from getter */
    public final int getSleepBaseHeartRate() {
        return this.sleepBaseHeartRate;
    }

    public final void c(int i) {
        this.restHeartRate = i;
    }

    public final void d(int i) {
        this.sleepBaseHeartRate = i;
    }

    public m80() {
        this(0, 0);
    }
}
