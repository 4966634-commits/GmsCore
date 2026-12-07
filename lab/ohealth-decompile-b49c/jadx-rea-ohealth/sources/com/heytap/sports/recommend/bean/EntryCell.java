package com.heytap.sports.recommend.bean;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.parcelize.Parcelize;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Parcelize
@Keep
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0006\u0010\r\u001a\u00020\u000eJ\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u000eHÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001J\u0016\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u000eR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u001a"}, d2 = {"Lcom/heytap/sports/recommend/bean/EntryCell;", "Landroid/os/Parcelable;", "langCode", "", "entryStr", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getLangCode", "()Ljava/lang/String;", "getEntryStr", "component1", "component2", "copy", "describeContents", "", "equals", "", Vo2MaxRecord.MeasurementMethod.OTHER, "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "recommend_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final /* data */ class EntryCell implements Parcelable {

    @NotNull
    private final String entryStr;

    @NotNull
    private final String langCode;

    @NotNull
    public static final Parcelable.Creator<EntryCell> CREATOR = new a();
    public static final int $stable = 8;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class a implements Parcelable.Creator<EntryCell> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final EntryCell createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new EntryCell(parcel.readString(), parcel.readString());
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public final EntryCell[] newArray(int i) {
            return new EntryCell[i];
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public EntryCell() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ EntryCell copy$default(EntryCell entryCell, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = entryCell.langCode;
        }
        if ((i & 2) != 0) {
            str2 = entryCell.entryStr;
        }
        return entryCell.copy(str, str2);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getLangCode() {
        return this.langCode;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getEntryStr() {
        return this.entryStr;
    }

    @NotNull
    public final EntryCell copy(@NotNull String langCode, @NotNull String entryStr) {
        Intrinsics.checkNotNullParameter(langCode, "langCode");
        Intrinsics.checkNotNullParameter(entryStr, "entryStr");
        return new EntryCell(langCode, entryStr);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EntryCell)) {
            return false;
        }
        EntryCell entryCell = (EntryCell) other;
        return Intrinsics.areEqual(this.langCode, entryCell.langCode) && Intrinsics.areEqual(this.entryStr, entryCell.entryStr);
    }

    @NotNull
    public final String getEntryStr() {
        return this.entryStr;
    }

    @NotNull
    public final String getLangCode() {
        return this.langCode;
    }

    public int hashCode() {
        return (this.langCode.hashCode() * 31) + this.entryStr.hashCode();
    }

    @NotNull
    public String toString() {
        return "EntryCell(langCode=" + this.langCode + ", entryStr=" + this.entryStr + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.langCode);
        dest.writeString(this.entryStr);
    }

    public EntryCell(@NotNull String langCode, @NotNull String entryStr) {
        Intrinsics.checkNotNullParameter(langCode, "langCode");
        Intrinsics.checkNotNullParameter(entryStr, "entryStr");
        this.langCode = langCode;
        this.entryStr = entryStr;
    }

    public /* synthetic */ EntryCell(String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "" : str2);
    }
}
