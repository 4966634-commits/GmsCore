package com.heytap.health.watch.notification.impl.fluid;

import android.graphics.Bitmap;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.health.connect.client.records.Vo2MaxRecord;
import com.heytap.databaseengineservice.db.table.phycialmental.DBPhysicalMentalAchievement;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.parcelize.Parcelize;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Parcelize
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0013\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0019\u001a\u00020\bHÆ\u0003J1\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0006\u0010\u001b\u001a\u00020\u001cJ\u0013\u0010\u001d\u001a\u00020\b2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fHÖ\u0003J\t\u0010 \u001a\u00020\u001cHÖ\u0001J\t\u0010!\u001a\u00020\u0003HÖ\u0001J\u0016\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020\u001cR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\f\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006'"}, d2 = {"Lcom/heytap/health/watch/notification/impl/fluid/ImageBean;", "Landroid/os/Parcelable;", "md5", "", DBPhysicalMentalAchievement.LEVEL, "bitmap", "Landroid/graphics/Bitmap;", "square", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Landroid/graphics/Bitmap;Z)V", "getMd5", "()Ljava/lang/String;", "getLevel", "setLevel", "(Ljava/lang/String;)V", "getBitmap", "()Landroid/graphics/Bitmap;", "setBitmap", "(Landroid/graphics/Bitmap;)V", "getSquare", "()Z", "component1", "component2", "component3", "component4", "copy", "describeContents", "", "equals", Vo2MaxRecord.MeasurementMethod.OTHER, "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "device_notification_impl2_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final /* data */ class ImageBean implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<ImageBean> CREATOR = new a();

    @NotNull
    private Bitmap bitmap;

    @NotNull
    private String level;

    @NotNull
    private final String md5;
    private final boolean square;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class a implements Parcelable.Creator<ImageBean> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final ImageBean createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new ImageBean(parcel.readString(), parcel.readString(), (Bitmap) parcel.readParcelable(ImageBean.class.getClassLoader()), parcel.readInt() != 0);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public final ImageBean[] newArray(int i) {
            return new ImageBean[i];
        }
    }

    public ImageBean(@NotNull String md5, @NotNull String level, @NotNull Bitmap bitmap, boolean z) {
        Intrinsics.checkNotNullParameter(md5, "md5");
        Intrinsics.checkNotNullParameter(level, "level");
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        this.md5 = md5;
        this.level = level;
        this.bitmap = bitmap;
        this.square = z;
    }

    public static /* synthetic */ ImageBean copy$default(ImageBean imageBean, String str, String str2, Bitmap bitmap, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            str = imageBean.md5;
        }
        if ((i & 2) != 0) {
            str2 = imageBean.level;
        }
        if ((i & 4) != 0) {
            bitmap = imageBean.bitmap;
        }
        if ((i & 8) != 0) {
            z = imageBean.square;
        }
        return imageBean.copy(str, str2, bitmap, z);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getMd5() {
        return this.md5;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getLevel() {
        return this.level;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final Bitmap getBitmap() {
        return this.bitmap;
    }

    /* renamed from: component4, reason: from getter */
    public final boolean getSquare() {
        return this.square;
    }

    @NotNull
    public final ImageBean copy(@NotNull String md5, @NotNull String level, @NotNull Bitmap bitmap, boolean square) {
        Intrinsics.checkNotNullParameter(md5, "md5");
        Intrinsics.checkNotNullParameter(level, "level");
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        return new ImageBean(md5, level, bitmap, square);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ImageBean)) {
            return false;
        }
        ImageBean imageBean = (ImageBean) other;
        return Intrinsics.areEqual(this.md5, imageBean.md5) && Intrinsics.areEqual(this.level, imageBean.level) && Intrinsics.areEqual(this.bitmap, imageBean.bitmap) && this.square == imageBean.square;
    }

    @NotNull
    public final Bitmap getBitmap() {
        return this.bitmap;
    }

    @NotNull
    public final String getLevel() {
        return this.level;
    }

    @NotNull
    public final String getMd5() {
        return this.md5;
    }

    public final boolean getSquare() {
        return this.square;
    }

    public int hashCode() {
        return (((((this.md5.hashCode() * 31) + this.level.hashCode()) * 31) + this.bitmap.hashCode()) * 31) + Boolean.hashCode(this.square);
    }

    public final void setBitmap(@NotNull Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(bitmap, "<set-?>");
        this.bitmap = bitmap;
    }

    public final void setLevel(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.level = str;
    }

    @NotNull
    public String toString() {
        return "ImageBean(md5=" + this.md5 + ", level=" + this.level + ", bitmap=" + this.bitmap + ", square=" + this.square + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.md5);
        dest.writeString(this.level);
        dest.writeParcelable(this.bitmap, flags);
        dest.writeInt(this.square ? 1 : 0);
    }

    public /* synthetic */ ImageBean(String str, String str2, Bitmap bitmap, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, bitmap, (i & 8) != 0 ? false : z);
    }
}
