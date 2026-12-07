package com.heytap.health.insight.net;

import androidx.annotation.Keep;
import androidx.health.connect.client.records.Vo2MaxRecord;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Keep
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\u0011\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bHÆ\u0003J9\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bHÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0019\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u001f"}, d2 = {"Lcom/heytap/health/insight/net/Entry;", "", "color", "", "x", "", "y", "ys", "", "Lcom/heytap/health/insight/net/StackValues;", "<init>", "(JFFLjava/util/List;)V", "getColor", "()J", "getX", "()F", "getY", "getYs", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "copy", "equals", "", Vo2MaxRecord.MeasurementMethod.OTHER, "hashCode", "", "toString", "", "health_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final /* data */ class Entry {
    private final long color;
    private final float x;
    private final float y;

    @Nullable
    private final List<StackValues> ys;

    public Entry(long j, float f, float f2, @Nullable List<StackValues> list) {
        this.color = j;
        this.x = f;
        this.y = f2;
        this.ys = list;
    }

    public static /* synthetic */ Entry copy$default(Entry entry, long j, float f, float f2, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            j = entry.color;
        }
        long j2 = j;
        if ((i & 2) != 0) {
            f = entry.x;
        }
        float f3 = f;
        if ((i & 4) != 0) {
            f2 = entry.y;
        }
        float f4 = f2;
        if ((i & 8) != 0) {
            list = entry.ys;
        }
        return entry.copy(j2, f3, f4, list);
    }

    /* renamed from: component1, reason: from getter */
    public final long getColor() {
        return this.color;
    }

    /* renamed from: component2, reason: from getter */
    public final float getX() {
        return this.x;
    }

    /* renamed from: component3, reason: from getter */
    public final float getY() {
        return this.y;
    }

    @Nullable
    public final List<StackValues> component4() {
        return this.ys;
    }

    @NotNull
    public final Entry copy(long color, float x, float y, @Nullable List<StackValues> ys) {
        return new Entry(color, x, y, ys);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Entry)) {
            return false;
        }
        Entry entry = (Entry) other;
        return this.color == entry.color && Float.compare(this.x, entry.x) == 0 && Float.compare(this.y, entry.y) == 0 && Intrinsics.areEqual(this.ys, entry.ys);
    }

    public final long getColor() {
        return this.color;
    }

    public final float getX() {
        return this.x;
    }

    public final float getY() {
        return this.y;
    }

    @Nullable
    public final List<StackValues> getYs() {
        return this.ys;
    }

    public int hashCode() {
        int iHashCode = ((((Long.hashCode(this.color) * 31) + Float.hashCode(this.x)) * 31) + Float.hashCode(this.y)) * 31;
        List<StackValues> list = this.ys;
        return iHashCode + (list == null ? 0 : list.hashCode());
    }

    @NotNull
    public String toString() {
        return "Entry(color=" + this.color + ", x=" + this.x + ", y=" + this.y + ", ys=" + this.ys + ")";
    }
}
