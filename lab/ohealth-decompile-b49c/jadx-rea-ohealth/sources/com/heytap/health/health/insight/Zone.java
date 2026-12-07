package com.heytap.health.health.insight;

import androidx.annotation.Keep;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.health.connect.client.records.Vo2MaxRecord;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Keep
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0007\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u0019"}, d2 = {"Lcom/heytap/health/health/insight/Zone;", "", "color", "", TypedValues.TransitionType.S_FROM, "", TypedValues.TransitionType.S_TO, "<init>", "(JFF)V", "getColor", "()J", "getFrom", "()F", "getTo", "component1", "component2", "component3", "copy", "equals", "", Vo2MaxRecord.MeasurementMethod.OTHER, "hashCode", "", "toString", "", "health_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final /* data */ class Zone {
    private final long color;
    private final float from;
    private final float to;

    public Zone(long j, float f, float f2) {
        this.color = j;
        this.from = f;
        this.to = f2;
    }

    public static /* synthetic */ Zone copy$default(Zone zone, long j, float f, float f2, int i, Object obj) {
        if ((i & 1) != 0) {
            j = zone.color;
        }
        if ((i & 2) != 0) {
            f = zone.from;
        }
        if ((i & 4) != 0) {
            f2 = zone.to;
        }
        return zone.copy(j, f, f2);
    }

    /* renamed from: component1, reason: from getter */
    public final long getColor() {
        return this.color;
    }

    /* renamed from: component2, reason: from getter */
    public final float getFrom() {
        return this.from;
    }

    /* renamed from: component3, reason: from getter */
    public final float getTo() {
        return this.to;
    }

    @NotNull
    public final Zone copy(long color, float from, float to) {
        return new Zone(color, from, to);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Zone)) {
            return false;
        }
        Zone zone = (Zone) other;
        return this.color == zone.color && Float.compare(this.from, zone.from) == 0 && Float.compare(this.to, zone.to) == 0;
    }

    public final long getColor() {
        return this.color;
    }

    public final float getFrom() {
        return this.from;
    }

    public final float getTo() {
        return this.to;
    }

    public int hashCode() {
        return (((Long.hashCode(this.color) * 31) + Float.hashCode(this.from)) * 31) + Float.hashCode(this.to);
    }

    @NotNull
    public String toString() {
        return "Zone(color=" + this.color + ", from=" + this.from + ", to=" + this.to + ")";
    }
}
