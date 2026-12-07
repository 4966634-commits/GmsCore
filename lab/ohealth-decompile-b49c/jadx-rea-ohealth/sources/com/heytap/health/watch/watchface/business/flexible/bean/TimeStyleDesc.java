package com.heytap.health.watch.watchface.business.flexible.bean;

import androidx.annotation.Keep;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Keep
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u0000 \u00172\u00020\u0001:\u0001\u0018B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\bJ$\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000f\u0010\bJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0014\u001a\u0004\b\u0016\u0010\b¨\u0006\u0019"}, d2 = {"Lcom/heytap/health/watch/watchface/business/flexible/bean/TimeStyleDesc;", "", "", "timeStyleIndex", "type", "<init>", "(II)V", "component1", "()I", "component2", "copy", "(II)Lcom/heytap/health/watch/watchface/business/flexible/bean/TimeStyleDesc;", "", "toString", "()Ljava/lang/String;", "hashCode", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", "I", "getTimeStyleIndex", "getType", "Companion", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final /* data */ class TimeStyleDesc {
    public static final int $stable = 0;
    public static final int TYPE_NUMBER = 0;
    public static final int TYPE_POINT = 1;
    private final int timeStyleIndex;
    private final int type;

    public TimeStyleDesc(int i, int i2) {
        this.timeStyleIndex = i;
        this.type = i2;
    }

    public static /* synthetic */ TimeStyleDesc copy$default(TimeStyleDesc timeStyleDesc, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = timeStyleDesc.timeStyleIndex;
        }
        if ((i3 & 2) != 0) {
            i2 = timeStyleDesc.type;
        }
        return timeStyleDesc.copy(i, i2);
    }

    /* renamed from: component1, reason: from getter */
    public final int getTimeStyleIndex() {
        return this.timeStyleIndex;
    }

    /* renamed from: component2, reason: from getter */
    public final int getType() {
        return this.type;
    }

    @NotNull
    public final TimeStyleDesc copy(int timeStyleIndex, int type) {
        return new TimeStyleDesc(timeStyleIndex, type);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TimeStyleDesc)) {
            return false;
        }
        TimeStyleDesc timeStyleDesc = (TimeStyleDesc) other;
        return this.timeStyleIndex == timeStyleDesc.timeStyleIndex && this.type == timeStyleDesc.type;
    }

    public final int getTimeStyleIndex() {
        return this.timeStyleIndex;
    }

    public final int getType() {
        return this.type;
    }

    public int hashCode() {
        return (Integer.hashCode(this.timeStyleIndex) * 31) + Integer.hashCode(this.type);
    }

    @NotNull
    public String toString() {
        return "TimeStyleDesc(timeStyleIndex=" + this.timeStyleIndex + ", type=" + this.type + ")";
    }
}
