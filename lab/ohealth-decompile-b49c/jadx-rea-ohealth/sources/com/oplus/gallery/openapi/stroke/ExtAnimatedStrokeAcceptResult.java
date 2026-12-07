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
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0005HÆ\u0003J+\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0006\u0010\u0012\u001a\u00020\u0003J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0005HÖ\u0001J\u0016\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u0003R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u001e"}, d2 = {"Lcom/oplus/gallery/openapi/stroke/ExtAnimatedStrokeAcceptResult;", "Landroid/os/Parcelable;", "errorCode", "", "errorMsg", "", "taskId", "<init>", "(ILjava/lang/String;Ljava/lang/String;)V", "getErrorCode", "()I", "getErrorMsg", "()Ljava/lang/String;", "getTaskId", "component1", "component2", "component3", "copy", "describeContents", "equals", "", Vo2MaxRecord.MeasurementMethod.OTHER, "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "libopenapi_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes7.dex */
public final /* data */ class ExtAnimatedStrokeAcceptResult implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<ExtAnimatedStrokeAcceptResult> CREATOR = new Creator();
    private final int errorCode;

    @Nullable
    private final String errorMsg;

    @Nullable
    private final String taskId;

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<ExtAnimatedStrokeAcceptResult> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final ExtAnimatedStrokeAcceptResult createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new ExtAnimatedStrokeAcceptResult(parcel.readInt(), parcel.readString(), parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final ExtAnimatedStrokeAcceptResult[] newArray(int i) {
            return new ExtAnimatedStrokeAcceptResult[i];
        }
    }

    public ExtAnimatedStrokeAcceptResult() {
        this(0, null, null, 7, null);
    }

    public static /* synthetic */ ExtAnimatedStrokeAcceptResult copy$default(ExtAnimatedStrokeAcceptResult extAnimatedStrokeAcceptResult, int i, String str, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = extAnimatedStrokeAcceptResult.errorCode;
        }
        if ((i2 & 2) != 0) {
            str = extAnimatedStrokeAcceptResult.errorMsg;
        }
        if ((i2 & 4) != 0) {
            str2 = extAnimatedStrokeAcceptResult.taskId;
        }
        return extAnimatedStrokeAcceptResult.copy(i, str, str2);
    }

    /* renamed from: component1, reason: from getter */
    public final int getErrorCode() {
        return this.errorCode;
    }

    @Nullable
    /* renamed from: component2, reason: from getter */
    public final String getErrorMsg() {
        return this.errorMsg;
    }

    @Nullable
    /* renamed from: component3, reason: from getter */
    public final String getTaskId() {
        return this.taskId;
    }

    @NotNull
    public final ExtAnimatedStrokeAcceptResult copy(int errorCode, @Nullable String errorMsg, @Nullable String taskId) {
        return new ExtAnimatedStrokeAcceptResult(errorCode, errorMsg, taskId);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ExtAnimatedStrokeAcceptResult)) {
            return false;
        }
        ExtAnimatedStrokeAcceptResult extAnimatedStrokeAcceptResult = (ExtAnimatedStrokeAcceptResult) other;
        return this.errorCode == extAnimatedStrokeAcceptResult.errorCode && Intrinsics.areEqual(this.errorMsg, extAnimatedStrokeAcceptResult.errorMsg) && Intrinsics.areEqual(this.taskId, extAnimatedStrokeAcceptResult.taskId);
    }

    public final int getErrorCode() {
        return this.errorCode;
    }

    @Nullable
    public final String getErrorMsg() {
        return this.errorMsg;
    }

    @Nullable
    public final String getTaskId() {
        return this.taskId;
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.errorCode) * 31;
        String str = this.errorMsg;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.taskId;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ExtAnimatedStrokeAcceptResult(errorCode=" + this.errorCode + ", errorMsg=" + this.errorMsg + ", taskId=" + this.taskId + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(this.errorCode);
        dest.writeString(this.errorMsg);
        dest.writeString(this.taskId);
    }

    public ExtAnimatedStrokeAcceptResult(int i, @Nullable String str, @Nullable String str2) {
        this.errorCode = i;
        this.errorMsg = str;
        this.taskId = str2;
    }

    public /* synthetic */ ExtAnimatedStrokeAcceptResult(int i, String str, String str2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 0 : i, (i2 & 2) != 0 ? null : str, (i2 & 4) != 0 ? null : str2);
    }
}
