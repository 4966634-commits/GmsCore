package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\r\"\u0004\b\u0015\u0010\u0016R$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0017\u001a\u0004\b\u0018\u0010\u000b\"\u0004\b\u0019\u0010\u001aR\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u0012\u0010\u001d\"\u0004\b\u001b\u0010\u001e¨\u0006\u001f"}, d2 = {"Lcom/oplus/aiunit/vision/sr;", "", "", "swimType", "", "actionName", "", "duration", "<init>", "(ILjava/lang/String;J)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "I", "b", "d", "(I)V", "Ljava/lang/String;", "getActionName", "setActionName", "(Ljava/lang/String;)V", "c", "J", "()J", "(J)V", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final /* data */ class sr {

    /* renamed from: a, reason: from kotlin metadata */
    public int swimType;

    /* renamed from: b, reason: from kotlin metadata */
    @Nullable
    public String actionName;

    /* renamed from: c, reason: from kotlin metadata */
    public long duration;

    public sr() {
        this(0, null, 0L, 7, null);
    }

    /* renamed from: a, reason: from getter */
    public final long getDuration() {
        return this.duration;
    }

    /* renamed from: b, reason: from getter */
    public final int getSwimType() {
        return this.swimType;
    }

    public final void c(long j) {
        this.duration = j;
    }

    public final void d(int i) {
        this.swimType = i;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof sr)) {
            return false;
        }
        sr srVar = (sr) other;
        return this.swimType == srVar.swimType && Intrinsics.areEqual(this.actionName, srVar.actionName) && this.duration == srVar.duration;
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.swimType) * 31;
        String str = this.actionName;
        return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Long.hashCode(this.duration);
    }

    @NotNull
    public String toString() {
        return "ActionData:{swimType:" + this.swimType + ",actionName:" + this.actionName + ",duration:" + this.duration + "}";
    }

    public sr(int i, @Nullable String str, long j) {
        this.swimType = i;
        this.actionName = str;
        this.duration = j;
    }

    public /* synthetic */ sr(int i, String str, long j, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? -1 : i, (i2 & 2) != 0 ? null : str, (i2 & 4) != 0 ? 0L : j);
    }
}
