package com.oplus.gallery.openapi.stroke;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.health.connect.client.records.Vo2MaxRecord;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.parcelize.Parcelize;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Parcelize
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BA\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\t0\bHÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003JK\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b2\b\b\u0002\u0010\n\u001a\u00020\u0003HÆ\u0001J\u0006\u0010\u001c\u001a\u00020\u0003J\u0013\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010 HÖ\u0003J\t\u0010!\u001a\u00020\u0003HÖ\u0001J\t\u0010\"\u001a\u00020#HÖ\u0001J\u0016\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020\u0003R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eR\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000e¨\u0006)"}, d2 = {"Lcom/oplus/gallery/openapi/stroke/ExtContourSubject;", "Landroid/os/Parcelable;", "itemRectLeft", "", "itemRectTop", "itemRectRight", "itemRectBottom", "contourPointList", "", "Lcom/oplus/gallery/openapi/stroke/ExtContourPoint;", "pathId", "<init>", "(IIIILjava/util/List;I)V", "getItemRectLeft", "()I", "getItemRectTop", "getItemRectRight", "getItemRectBottom", "getContourPointList", "()Ljava/util/List;", "getPathId", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "describeContents", "equals", "", Vo2MaxRecord.MeasurementMethod.OTHER, "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "libopenapi_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes7.dex */
public final /* data */ class ExtContourSubject implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<ExtContourSubject> CREATOR = new Creator();

    @NotNull
    private final List<ExtContourPoint> contourPointList;
    private final int itemRectBottom;
    private final int itemRectLeft;
    private final int itemRectRight;
    private final int itemRectTop;
    private final int pathId;

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<ExtContourSubject> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final ExtContourSubject createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            int i = parcel.readInt();
            int i2 = parcel.readInt();
            int i3 = parcel.readInt();
            int i4 = parcel.readInt();
            int i5 = parcel.readInt();
            ArrayList arrayList = new ArrayList(i5);
            for (int i6 = 0; i6 != i5; i6++) {
                arrayList.add(ExtContourPoint.CREATOR.createFromParcel(parcel));
            }
            return new ExtContourSubject(i, i2, i3, i4, arrayList, parcel.readInt());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final ExtContourSubject[] newArray(int i) {
            return new ExtContourSubject[i];
        }
    }

    public ExtContourSubject(int i, int i2, int i3, int i4, @NotNull List<ExtContourPoint> contourPointList, int i5) {
        Intrinsics.checkNotNullParameter(contourPointList, "contourPointList");
        this.itemRectLeft = i;
        this.itemRectTop = i2;
        this.itemRectRight = i3;
        this.itemRectBottom = i4;
        this.contourPointList = contourPointList;
        this.pathId = i5;
    }

    public static /* synthetic */ ExtContourSubject copy$default(ExtContourSubject extContourSubject, int i, int i2, int i3, int i4, List list, int i5, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            i = extContourSubject.itemRectLeft;
        }
        if ((i6 & 2) != 0) {
            i2 = extContourSubject.itemRectTop;
        }
        if ((i6 & 4) != 0) {
            i3 = extContourSubject.itemRectRight;
        }
        if ((i6 & 8) != 0) {
            i4 = extContourSubject.itemRectBottom;
        }
        if ((i6 & 16) != 0) {
            list = extContourSubject.contourPointList;
        }
        if ((i6 & 32) != 0) {
            i5 = extContourSubject.pathId;
        }
        List list2 = list;
        int i7 = i5;
        return extContourSubject.copy(i, i2, i3, i4, list2, i7);
    }

    /* renamed from: component1, reason: from getter */
    public final int getItemRectLeft() {
        return this.itemRectLeft;
    }

    /* renamed from: component2, reason: from getter */
    public final int getItemRectTop() {
        return this.itemRectTop;
    }

    /* renamed from: component3, reason: from getter */
    public final int getItemRectRight() {
        return this.itemRectRight;
    }

    /* renamed from: component4, reason: from getter */
    public final int getItemRectBottom() {
        return this.itemRectBottom;
    }

    @NotNull
    public final List<ExtContourPoint> component5() {
        return this.contourPointList;
    }

    /* renamed from: component6, reason: from getter */
    public final int getPathId() {
        return this.pathId;
    }

    @NotNull
    public final ExtContourSubject copy(int itemRectLeft, int itemRectTop, int itemRectRight, int itemRectBottom, @NotNull List<ExtContourPoint> contourPointList, int pathId) {
        Intrinsics.checkNotNullParameter(contourPointList, "contourPointList");
        return new ExtContourSubject(itemRectLeft, itemRectTop, itemRectRight, itemRectBottom, contourPointList, pathId);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ExtContourSubject)) {
            return false;
        }
        ExtContourSubject extContourSubject = (ExtContourSubject) other;
        return this.itemRectLeft == extContourSubject.itemRectLeft && this.itemRectTop == extContourSubject.itemRectTop && this.itemRectRight == extContourSubject.itemRectRight && this.itemRectBottom == extContourSubject.itemRectBottom && Intrinsics.areEqual(this.contourPointList, extContourSubject.contourPointList) && this.pathId == extContourSubject.pathId;
    }

    @NotNull
    public final List<ExtContourPoint> getContourPointList() {
        return this.contourPointList;
    }

    public final int getItemRectBottom() {
        return this.itemRectBottom;
    }

    public final int getItemRectLeft() {
        return this.itemRectLeft;
    }

    public final int getItemRectRight() {
        return this.itemRectRight;
    }

    public final int getItemRectTop() {
        return this.itemRectTop;
    }

    public final int getPathId() {
        return this.pathId;
    }

    public int hashCode() {
        return (((((((((Integer.hashCode(this.itemRectLeft) * 31) + Integer.hashCode(this.itemRectTop)) * 31) + Integer.hashCode(this.itemRectRight)) * 31) + Integer.hashCode(this.itemRectBottom)) * 31) + this.contourPointList.hashCode()) * 31) + Integer.hashCode(this.pathId);
    }

    @NotNull
    public String toString() {
        return "ExtContourSubject(itemRectLeft=" + this.itemRectLeft + ", itemRectTop=" + this.itemRectTop + ", itemRectRight=" + this.itemRectRight + ", itemRectBottom=" + this.itemRectBottom + ", contourPointList=" + this.contourPointList + ", pathId=" + this.pathId + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(this.itemRectLeft);
        dest.writeInt(this.itemRectTop);
        dest.writeInt(this.itemRectRight);
        dest.writeInt(this.itemRectBottom);
        List<ExtContourPoint> list = this.contourPointList;
        dest.writeInt(list.size());
        Iterator<ExtContourPoint> it = list.iterator();
        while (it.hasNext()) {
            it.next().writeToParcel(dest, flags);
        }
        dest.writeInt(this.pathId);
    }

    public /* synthetic */ ExtContourSubject(int i, int i2, int i3, int i4, List list, int i5, int i6, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, i2, i3, i4, (i6 & 16) != 0 ? CollectionsKt.emptyList() : list, (i6 & 32) != 0 ? 0 : i5);
    }
}
