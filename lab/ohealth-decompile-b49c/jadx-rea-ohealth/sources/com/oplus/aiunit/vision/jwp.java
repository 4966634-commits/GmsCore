package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.healthbase.bean.HealthChartDayBean;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000f\u0018\u00002\u00020\u0001B-\u0012\b\b\u0003\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0003\u0010\u0004\u001a\u00020\u0002\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fR\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\"\u0010\u0004\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u000e\u001a\u0004\b\r\u0010\u0010\"\u0004\b\u0013\u0010\u0012R*\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016\"\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Lcom/oplus/aiunit/vision/jwp;", "Lcom/heytap/health/healthbase/bean/HealthChartDayBean;", "", "startTimestamp", "endTimestamp", "", "Lcom/oplus/aiunit/vision/szp;", "wristList", "<init>", "(JJLjava/util/List;)V", "", "toString", "()Ljava/lang/String;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "J", "b", "()J", "e", "(J)V", "d", "c", "Ljava/util/List;", "()Ljava/util/List;", "f", "(Ljava/util/List;)V", "wrist_temperature_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class jwp extends HealthChartDayBean {

    /* renamed from: a, reason: from kotlin metadata */
    public long startTimestamp;

    /* renamed from: b, reason: from kotlin metadata */
    public long endTimestamp;

    /* renamed from: c, reason: from kotlin metadata */
    @Nullable
    public List<WristValue> wristList;

    public jwp() {
        this(0L, 0L, null, 7, null);
    }

    /* renamed from: a, reason: from getter */
    public final long getEndTimestamp() {
        return this.endTimestamp;
    }

    /* renamed from: b, reason: from getter */
    public final long getStartTimestamp() {
        return this.startTimestamp;
    }

    @Nullable
    public final List<WristValue> c() {
        return this.wristList;
    }

    public final void d(long j) {
        this.endTimestamp = j;
    }

    public final void e(long j) {
        this.startTimestamp = j;
    }

    public final void f(@Nullable List<WristValue> list) {
        this.wristList = list;
    }

    @NotNull
    public String toString() {
        return "WristDayBean startTimestamp=" + this.startTimestamp + ",endTimestamp=" + this.endTimestamp;
    }

    public /* synthetic */ jwp(long j, long j2, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? 0L : j, (i & 2) != 0 ? 0L : j2, (i & 4) != 0 ? null : list);
    }

    public jwp(@NonNull long j, @NonNull long j2, @Nullable List<WristValue> list) {
        this.startTimestamp = j;
        this.endTimestamp = j2;
        this.wristList = list;
    }
}
