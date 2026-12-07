package com.oplus.gallery.openapi.stroke;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.health.connect.client.records.Vo2MaxRecord;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.parcelize.Parcelize;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Parcelize
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J;\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u0003HÆ\u0001J\u0006\u0010\u0018\u001a\u00020\u0003J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cHÖ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001J\u0016\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020\u0003R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\f¨\u0006%"}, d2 = {"Lcom/oplus/gallery/openapi/stroke/ExtStrokeParams;", "Landroid/os/Parcelable;", "color", "", "strokeWidth", "", "strokeOffset", "style", "capStyle", "<init>", "(IFFII)V", "getColor", "()I", "getStrokeWidth", "()F", "getStrokeOffset", "getStyle", "getCapStyle", "component1", "component2", "component3", "component4", "component5", "copy", "describeContents", "equals", "", Vo2MaxRecord.MeasurementMethod.OTHER, "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "libopenapi_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes7.dex */
public final /* data */ class ExtStrokeParams implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<ExtStrokeParams> CREATOR = new Creator();
    private final int capStyle;
    private final int color;
    private final float strokeOffset;
    private final float strokeWidth;
    private final int style;

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<ExtStrokeParams> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final ExtStrokeParams createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new ExtStrokeParams(parcel.readInt(), parcel.readFloat(), parcel.readFloat(), parcel.readInt(), parcel.readInt());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final ExtStrokeParams[] newArray(int i) {
            return new ExtStrokeParams[i];
        }
    }

    public ExtStrokeParams(int i, float f, float f2, int i2, int i3) {
        this.color = i;
        this.strokeWidth = f;
        this.strokeOffset = f2;
        this.style = i2;
        this.capStyle = i3;
    }

    public static /* synthetic */ ExtStrokeParams copy$default(ExtStrokeParams extStrokeParams, int i, float f, float f2, int i2, int i3, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i = extStrokeParams.color;
        }
        if ((i4 & 2) != 0) {
            f = extStrokeParams.strokeWidth;
        }
        if ((i4 & 4) != 0) {
            f2 = extStrokeParams.strokeOffset;
        }
        if ((i4 & 8) != 0) {
            i2 = extStrokeParams.style;
        }
        if ((i4 & 16) != 0) {
            i3 = extStrokeParams.capStyle;
        }
        int i5 = i3;
        float f3 = f2;
        return extStrokeParams.copy(i, f, f3, i2, i5);
    }

    /* renamed from: component1, reason: from getter */
    public final int getColor() {
        return this.color;
    }

    /* renamed from: component2, reason: from getter */
    public final float getStrokeWidth() {
        return this.strokeWidth;
    }

    /* renamed from: component3, reason: from getter */
    public final float getStrokeOffset() {
        return this.strokeOffset;
    }

    /* renamed from: component4, reason: from getter */
    public final int getStyle() {
        return this.style;
    }

    /* renamed from: component5, reason: from getter */
    public final int getCapStyle() {
        return this.capStyle;
    }

    @NotNull
    public final ExtStrokeParams copy(int color, float strokeWidth, float strokeOffset, int style, int capStyle) {
        return new ExtStrokeParams(color, strokeWidth, strokeOffset, style, capStyle);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ExtStrokeParams)) {
            return false;
        }
        ExtStrokeParams extStrokeParams = (ExtStrokeParams) other;
        return this.color == extStrokeParams.color && Float.compare(this.strokeWidth, extStrokeParams.strokeWidth) == 0 && Float.compare(this.strokeOffset, extStrokeParams.strokeOffset) == 0 && this.style == extStrokeParams.style && this.capStyle == extStrokeParams.capStyle;
    }

    public final int getCapStyle() {
        return this.capStyle;
    }

    public final int getColor() {
        return this.color;
    }

    public final float getStrokeOffset() {
        return this.strokeOffset;
    }

    public final float getStrokeWidth() {
        return this.strokeWidth;
    }

    public final int getStyle() {
        return this.style;
    }

    public int hashCode() {
        return (((((((Integer.hashCode(this.color) * 31) + Float.hashCode(this.strokeWidth)) * 31) + Float.hashCode(this.strokeOffset)) * 31) + Integer.hashCode(this.style)) * 31) + Integer.hashCode(this.capStyle);
    }

    @NotNull
    public String toString() {
        return "ExtStrokeParams(color=" + this.color + ", strokeWidth=" + this.strokeWidth + ", strokeOffset=" + this.strokeOffset + ", style=" + this.style + ", capStyle=" + this.capStyle + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(this.color);
        dest.writeFloat(this.strokeWidth);
        dest.writeFloat(this.strokeOffset);
        dest.writeInt(this.style);
        dest.writeInt(this.capStyle);
    }

    public /* synthetic */ ExtStrokeParams(int i, float f, float f2, int i2, int i3, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, f, (i4 & 4) != 0 ? 0.0f : f2, (i4 & 8) != 0 ? 1 : i2, (i4 & 16) != 0 ? 1 : i3);
    }
}
