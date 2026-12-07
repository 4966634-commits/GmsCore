package com.heytap.health.watchface.business.creation.category.template.preview;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.parcelize.Parcelize;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Parcelize
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J1\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0006\u0010\u0013\u001a\u00020\u0003J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\u0016\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u0003R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006 "}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateGuideLine;", "Landroid/os/Parcelable;", "startX", "", "startY", "endX", "endY", "<init>", "(IIII)V", "getStartX", "()I", "getStartY", "getEndX", "getEndY", "component1", "component2", "component3", "component4", "copy", "describeContents", "equals", "", Vo2MaxRecord.MeasurementMethod.OTHER, "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final /* data */ class TemplateGuideLine implements Parcelable {
    public static final int $stable = 0;

    @NotNull
    public static final Parcelable.Creator<TemplateGuideLine> CREATOR = new a();
    private final int endX;
    private final int endY;
    private final int startX;
    private final int startY;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class a implements Parcelable.Creator<TemplateGuideLine> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final TemplateGuideLine createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new TemplateGuideLine(parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt());
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public final TemplateGuideLine[] newArray(int i) {
            return new TemplateGuideLine[i];
        }
    }

    public TemplateGuideLine(int i, int i2, int i3, int i4) {
        this.startX = i;
        this.startY = i2;
        this.endX = i3;
        this.endY = i4;
    }

    public static /* synthetic */ TemplateGuideLine copy$default(TemplateGuideLine templateGuideLine, int i, int i2, int i3, int i4, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            i = templateGuideLine.startX;
        }
        if ((i5 & 2) != 0) {
            i2 = templateGuideLine.startY;
        }
        if ((i5 & 4) != 0) {
            i3 = templateGuideLine.endX;
        }
        if ((i5 & 8) != 0) {
            i4 = templateGuideLine.endY;
        }
        return templateGuideLine.copy(i, i2, i3, i4);
    }

    /* renamed from: component1, reason: from getter */
    public final int getStartX() {
        return this.startX;
    }

    /* renamed from: component2, reason: from getter */
    public final int getStartY() {
        return this.startY;
    }

    /* renamed from: component3, reason: from getter */
    public final int getEndX() {
        return this.endX;
    }

    /* renamed from: component4, reason: from getter */
    public final int getEndY() {
        return this.endY;
    }

    @NotNull
    public final TemplateGuideLine copy(int startX, int startY, int endX, int endY) {
        return new TemplateGuideLine(startX, startY, endX, endY);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TemplateGuideLine)) {
            return false;
        }
        TemplateGuideLine templateGuideLine = (TemplateGuideLine) other;
        return this.startX == templateGuideLine.startX && this.startY == templateGuideLine.startY && this.endX == templateGuideLine.endX && this.endY == templateGuideLine.endY;
    }

    public final int getEndX() {
        return this.endX;
    }

    public final int getEndY() {
        return this.endY;
    }

    public final int getStartX() {
        return this.startX;
    }

    public final int getStartY() {
        return this.startY;
    }

    public int hashCode() {
        return (((((Integer.hashCode(this.startX) * 31) + Integer.hashCode(this.startY)) * 31) + Integer.hashCode(this.endX)) * 31) + Integer.hashCode(this.endY);
    }

    @NotNull
    public String toString() {
        return "TemplateGuideLine(startX=" + this.startX + ", startY=" + this.startY + ", endX=" + this.endX + ", endY=" + this.endY + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(this.startX);
        dest.writeInt(this.startY);
        dest.writeInt(this.endX);
        dest.writeInt(this.endY);
    }
}
