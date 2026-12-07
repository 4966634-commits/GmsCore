package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u000f\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007B\t\b\u0016¢\u0006\u0004\b\u0006\u0010\bR\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\u000f\u001a\u0004\b\t\u0010\u0010\"\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/oplus/aiunit/vision/o80;", "", "", "timestamp", "", "recoveryHeartRate", "<init>", "(JI)V", "()V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "J", "b", "()J", "d", "(J)V", "I", "()I", "c", "(I)V", "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class o80 {

    /* renamed from: a, reason: from kotlin metadata */
    public long timestamp;

    /* renamed from: b, reason: from kotlin metadata */
    public int recoveryHeartRate;

    public o80(long j, int i) {
        this.timestamp = j;
        this.recoveryHeartRate = i;
    }

    /* renamed from: a, reason: from getter */
    public final int getRecoveryHeartRate() {
        return this.recoveryHeartRate;
    }

    /* renamed from: b, reason: from getter */
    public final long getTimestamp() {
        return this.timestamp;
    }

    public final void c(int i) {
        this.recoveryHeartRate = i;
    }

    public final void d(long j) {
        this.timestamp = j;
    }

    public o80() {
        this(0L, 0);
    }
}
