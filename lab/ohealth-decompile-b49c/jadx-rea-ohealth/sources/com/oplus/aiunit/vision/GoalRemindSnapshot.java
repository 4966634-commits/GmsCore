package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.sports.cast.watch.protocol.GoalRemindType;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000eR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018R#\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0019\u001a\u0004\b\u0013\u0010\u001a¨\u0006\u001b"}, d2 = {"Lcom/oplus/aiunit/vision/bh8;", "", "", "sportType", "Lcom/heytap/sports/cast/watch/protocol/GoalRemindType;", "remindType", "", "data", "<init>", "(ILcom/heytap/sports/cast/watch/protocol/GoalRemindType;Ljava/util/Map;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "I", "c", "b", "Lcom/heytap/sports/cast/watch/protocol/GoalRemindType;", "()Lcom/heytap/sports/cast/watch/protocol/GoalRemindType;", "Ljava/util/Map;", "()Ljava/util/Map;", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.bh8, reason: from toString */
/* loaded from: classes7.dex */
public final /* data */ class GoalRemindSnapshot {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final int sportType;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final GoalRemindType remindType;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final Map<Integer, Integer> data;

    public GoalRemindSnapshot(int i, @NotNull GoalRemindType remindType, @NotNull Map<Integer, Integer> data) {
        Intrinsics.checkNotNullParameter(remindType, "remindType");
        Intrinsics.checkNotNullParameter(data, "data");
        this.sportType = i;
        this.remindType = remindType;
        this.data = data;
    }

    @NotNull
    public final Map<Integer, Integer> a() {
        return this.data;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final GoalRemindType getRemindType() {
        return this.remindType;
    }

    /* renamed from: c, reason: from getter */
    public final int getSportType() {
        return this.sportType;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GoalRemindSnapshot)) {
            return false;
        }
        GoalRemindSnapshot goalRemindSnapshot = (GoalRemindSnapshot) other;
        return this.sportType == goalRemindSnapshot.sportType && this.remindType == goalRemindSnapshot.remindType && Intrinsics.areEqual(this.data, goalRemindSnapshot.data);
    }

    public int hashCode() {
        return (((Integer.hashCode(this.sportType) * 31) + this.remindType.hashCode()) * 31) + this.data.hashCode();
    }

    @NotNull
    public String toString() {
        return "GoalRemindSnapshot(sportType=" + this.sportType + ", remindType=" + this.remindType + ", data=" + this.data + ")";
    }
}
