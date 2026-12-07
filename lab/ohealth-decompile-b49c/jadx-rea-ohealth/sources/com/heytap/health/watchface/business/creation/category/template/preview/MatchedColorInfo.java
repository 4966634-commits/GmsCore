package com.heytap.health.watchface.business.creation.category.template.preview;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.parcelize.Parcelize;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Parcelize
@Keep
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\f\u001a\u00020\u00002\b\u0010\r\u001a\u0004\u0018\u00010\u0003J\u0010\u0010\u000e\u001a\u00020\u00002\b\u0010\u000f\u001a\u0004\u0018\u00010\u0003J\u0010\u0010\u0010\u001a\u00020\u00002\b\u0010\r\u001a\u0004\u0018\u00010\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J-\u0010\u0014\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0006\u0010\u0015\u001a\u00020\u0016J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aHÖ\u0003J\t\u0010\u001b\u001a\u00020\u0016HÖ\u0001J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001J\u0016\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\u0016R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\""}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/preview/MatchedColorInfo;", "Landroid/os/Parcelable;", "time", "", "color", "primaryColor", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getTime", "()Ljava/lang/String;", "getColor", "getPrimaryColor", "withBgFallback", "bg", "withColors", "hex", "withPrimaryBgFallback", "component1", "component2", "component3", "copy", "describeContents", "", "equals", "", Vo2MaxRecord.MeasurementMethod.OTHER, "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTemplateImageItem.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TemplateImageItem.kt\ncom/heytap/health/watchface/business/creation/category/template/preview/MatchedColorInfo\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,447:1\n1#2:448\n*E\n"})
/* loaded from: classes2.dex */
public final /* data */ class MatchedColorInfo implements Parcelable {
    public static final int $stable = 0;

    @NotNull
    public static final Parcelable.Creator<MatchedColorInfo> CREATOR = new a();

    @Nullable
    private final String color;

    @Nullable
    private final String primaryColor;

    @Nullable
    private final String time;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class a implements Parcelable.Creator<MatchedColorInfo> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final MatchedColorInfo createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new MatchedColorInfo(parcel.readString(), parcel.readString(), parcel.readString());
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public final MatchedColorInfo[] newArray(int i) {
            return new MatchedColorInfo[i];
        }
    }

    public MatchedColorInfo() {
        this(null, null, null, 7, null);
    }

    public static /* synthetic */ MatchedColorInfo copy$default(MatchedColorInfo matchedColorInfo, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = matchedColorInfo.time;
        }
        if ((i & 2) != 0) {
            str2 = matchedColorInfo.color;
        }
        if ((i & 4) != 0) {
            str3 = matchedColorInfo.primaryColor;
        }
        return matchedColorInfo.copy(str, str2, str3);
    }

    @Nullable
    /* renamed from: component1, reason: from getter */
    public final String getTime() {
        return this.time;
    }

    @Nullable
    /* renamed from: component2, reason: from getter */
    public final String getColor() {
        return this.color;
    }

    @Nullable
    /* renamed from: component3, reason: from getter */
    public final String getPrimaryColor() {
        return this.primaryColor;
    }

    @NotNull
    public final MatchedColorInfo copy(@Nullable String time, @Nullable String color, @Nullable String primaryColor) {
        return new MatchedColorInfo(time, color, primaryColor);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MatchedColorInfo)) {
            return false;
        }
        MatchedColorInfo matchedColorInfo = (MatchedColorInfo) other;
        return Intrinsics.areEqual(this.time, matchedColorInfo.time) && Intrinsics.areEqual(this.color, matchedColorInfo.color) && Intrinsics.areEqual(this.primaryColor, matchedColorInfo.primaryColor);
    }

    @Nullable
    public final String getColor() {
        return this.color;
    }

    @Nullable
    public final String getPrimaryColor() {
        return this.primaryColor;
    }

    @Nullable
    public final String getTime() {
        return this.time;
    }

    public int hashCode() {
        String str = this.time;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.color;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.primaryColor;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "MatchedColorInfo(time=" + this.time + ", color=" + this.color + ", primaryColor=" + this.primaryColor + ")";
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0025  */
    @NotNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final MatchedColorInfo withBgFallback(@Nullable String bg) {
        if (bg == null || StringsKt.isBlank(bg)) {
            bg = null;
        }
        String str = this.time;
        if (str == null || StringsKt.isBlank(str)) {
            str = null;
        }
        String str2 = this.color;
        if (str2 == null) {
            str2 = bg;
        } else {
            if (StringsKt.isBlank(str2)) {
                str2 = null;
            }
            if (str2 == null) {
            }
        }
        String str3 = this.primaryColor;
        if (str3 != null) {
            String str4 = StringsKt.isBlank(str3) ? null : str3;
            if (str4 != null) {
                bg = str4;
            }
        }
        return new MatchedColorInfo(str, str2, bg);
    }

    @NotNull
    public final MatchedColorInfo withColors(@Nullable String hex) {
        return copy$default(this, null, hex, hex, 1, null);
    }

    @NotNull
    public final MatchedColorInfo withPrimaryBgFallback(@Nullable String bg) {
        if (bg == null || StringsKt.isBlank(bg)) {
            bg = null;
        }
        String str = this.time;
        if (str == null || StringsKt.isBlank(str)) {
            str = null;
        }
        String str2 = this.color;
        if (str2 == null || StringsKt.isBlank(str2)) {
            str2 = null;
        }
        String str3 = this.primaryColor;
        if (str3 != null) {
            String str4 = StringsKt.isBlank(str3) ? null : str3;
            if (str4 != null) {
                bg = str4;
            }
        }
        return new MatchedColorInfo(str, str2, bg);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.time);
        dest.writeString(this.color);
        dest.writeString(this.primaryColor);
    }

    public MatchedColorInfo(@Nullable String str, @Nullable String str2, @Nullable String str3) {
        this.time = str;
        this.color = str2;
        this.primaryColor = str3;
    }

    public /* synthetic */ MatchedColorInfo(String str, String str2, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3);
    }
}
