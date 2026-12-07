package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.model.UserInfo;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u000f\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0003\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0003\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bR\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\"\u0010\u0006\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u0013\u001a\u0004\b\f\u0010\u0014\"\u0004\b\u0017\u0010\u0016¨\u0006\u0018"}, d2 = {"Lcom/oplus/aiunit/vision/szp;", "", "", "value", "", "startTimestamp", "endTimestamp", "<init>", "(FJJ)V", "", "toString", "()Ljava/lang/String;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, UserInfo.SEX_FEMALE, "c", "()F", "setValue", "(F)V", "b", "J", "()J", "setStartTimestamp", "(J)V", "setEndTimestamp", "wrist_temperature_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.szp, reason: from toString */
/* loaded from: classes2.dex */
public final class WristValue {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public float value;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public long startTimestamp;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public long endTimestamp;

    public WristValue() {
        this(0.0f, 0L, 0L, 7, null);
    }

    /* renamed from: a, reason: from getter */
    public final long getEndTimestamp() {
        return this.endTimestamp;
    }

    /* renamed from: b, reason: from getter */
    public final long getStartTimestamp() {
        return this.startTimestamp;
    }

    /* renamed from: c, reason: from getter */
    public final float getValue() {
        return this.value;
    }

    @NotNull
    public String toString() {
        return "WristValue(value=" + this.value + ", startTimestamp=" + this.startTimestamp + ", endTimestamp=" + this.endTimestamp + ")";
    }

    public WristValue(float f, @NonNull long j, @NonNull long j2) {
        this.value = f;
        this.startTimestamp = j;
        this.endTimestamp = j2;
    }

    public /* synthetic */ WristValue(float f, long j, long j2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? -10000.0f : f, (i & 2) != 0 ? 0L : j, (i & 4) != 0 ? 0L : j2);
    }
}
