package com.google.android.libraries.wear.companion.notification.parser;

import androidx.health.connect.client.records.Vo2MaxRecord;
import com.google.android.libraries.wear.common.annotations.PublicApi;
import kotlin.Metadata;

@PublicApi
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/google/android/libraries/wear/companion/notification/parser/Point;", "", "position", "", "id", "color", "<init>", "(III)V", "getPosition", "()I", "getId", "getColor", "component1", "component2", "component3", "copy", "equals", "", Vo2MaxRecord.MeasurementMethod.OTHER, "hashCode", "toString", "", "java.com.google.android.libraries.wear.companion.notification.parser_parser"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class Point {

    /* renamed from: zza, reason: from toString */
    private final int position;

    /* renamed from: zzb, reason: from toString */
    private final int id;

    /* renamed from: zzc, reason: from toString */
    private final int color;

    public Point(int i, int i2, int i3) {
        this.position = i;
        this.id = i2;
        this.color = i3;
    }

    public static /* synthetic */ Point copy$default(Point point, int i, int i2, int i3, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i = point.position;
        }
        if ((i4 & 2) != 0) {
            i2 = point.id;
        }
        if ((i4 & 4) != 0) {
            i3 = point.color;
        }
        return point.copy(i, i2, i3);
    }

    /* renamed from: component1, reason: from getter */
    public final int getPosition() {
        return this.position;
    }

    /* renamed from: component2, reason: from getter */
    public final int getId() {
        return this.id;
    }

    /* renamed from: component3, reason: from getter */
    public final int getColor() {
        return this.color;
    }

    public final Point copy(int position, int id, int color) {
        return new Point(position, id, color);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Point)) {
            return false;
        }
        Point point = (Point) other;
        return this.position == point.position && this.id == point.id && this.color == point.color;
    }

    public final int getColor() {
        return this.color;
    }

    public final int getId() {
        return this.id;
    }

    public final int getPosition() {
        return this.position;
    }

    public int hashCode() {
        return (((Integer.hashCode(this.position) * 31) + Integer.hashCode(this.id)) * 31) + Integer.hashCode(this.color);
    }

    public String toString() {
        int i = this.position;
        int length = String.valueOf(i).length();
        int i2 = this.id;
        int length2 = String.valueOf(i2).length();
        int i3 = this.color;
        StringBuilder sb = new StringBuilder(length + 20 + length2 + 8 + String.valueOf(i3).length() + 1);
        sb.append("Point(position=");
        sb.append(i);
        sb.append(", id=");
        sb.append(i2);
        sb.append(", color=");
        sb.append(i3);
        sb.append(")");
        return sb.toString();
    }
}
