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
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b \n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001Bi\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\f\u001a\u00020\u0003¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0003HÆ\u0003Jk\u0010#\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u0003HÆ\u0001J\u0006\u0010$\u001a\u00020\u0003J\u0013\u0010%\u001a\u00020&2\b\u0010'\u001a\u0004\u0018\u00010(HÖ\u0003J\t\u0010)\u001a\u00020\u0003HÖ\u0001J\t\u0010*\u001a\u00020\u0005HÖ\u0001J\u0016\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020.2\u0006\u0010/\u001a\u00020\u0003R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0012R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0012R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0012R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0012R\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0010R\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0010¨\u00060"}, d2 = {"Lcom/oplus/gallery/openapi/stroke/ExtAnimatedStrokeResult;", "Landroid/os/Parcelable;", "errorCode", "", "errorMsg", "", "requestId", "taskId", "outputCoverImageUri", "outputVideoUri", "outputVideoMaskUri", "animationDurationMs", "frameCount", "<init>", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;II)V", "getErrorCode", "()I", "getErrorMsg", "()Ljava/lang/String;", "getRequestId", "getTaskId", "getOutputCoverImageUri", "getOutputVideoUri", "getOutputVideoMaskUri", "getAnimationDurationMs", "getFrameCount", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "describeContents", "equals", "", Vo2MaxRecord.MeasurementMethod.OTHER, "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "libopenapi_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes7.dex */
public final /* data */ class ExtAnimatedStrokeResult implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<ExtAnimatedStrokeResult> CREATOR = new Creator();
    private final int animationDurationMs;
    private final int errorCode;

    @Nullable
    private final String errorMsg;
    private final int frameCount;

    @Nullable
    private final String outputCoverImageUri;

    @Nullable
    private final String outputVideoMaskUri;

    @Nullable
    private final String outputVideoUri;

    @NotNull
    private final String requestId;

    @NotNull
    private final String taskId;

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<ExtAnimatedStrokeResult> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final ExtAnimatedStrokeResult createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new ExtAnimatedStrokeResult(parcel.readInt(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt(), parcel.readInt());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final ExtAnimatedStrokeResult[] newArray(int i) {
            return new ExtAnimatedStrokeResult[i];
        }
    }

    public ExtAnimatedStrokeResult() {
        this(0, null, null, null, null, null, null, 0, 0, 511, null);
    }

    public static /* synthetic */ ExtAnimatedStrokeResult copy$default(ExtAnimatedStrokeResult extAnimatedStrokeResult, int i, String str, String str2, String str3, String str4, String str5, String str6, int i2, int i3, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i = extAnimatedStrokeResult.errorCode;
        }
        if ((i4 & 2) != 0) {
            str = extAnimatedStrokeResult.errorMsg;
        }
        if ((i4 & 4) != 0) {
            str2 = extAnimatedStrokeResult.requestId;
        }
        if ((i4 & 8) != 0) {
            str3 = extAnimatedStrokeResult.taskId;
        }
        if ((i4 & 16) != 0) {
            str4 = extAnimatedStrokeResult.outputCoverImageUri;
        }
        if ((i4 & 32) != 0) {
            str5 = extAnimatedStrokeResult.outputVideoUri;
        }
        if ((i4 & 64) != 0) {
            str6 = extAnimatedStrokeResult.outputVideoMaskUri;
        }
        if ((i4 & 128) != 0) {
            i2 = extAnimatedStrokeResult.animationDurationMs;
        }
        if ((i4 & 256) != 0) {
            i3 = extAnimatedStrokeResult.frameCount;
        }
        int i5 = i2;
        int i6 = i3;
        String str7 = str5;
        String str8 = str6;
        String str9 = str4;
        String str10 = str2;
        return extAnimatedStrokeResult.copy(i, str, str10, str3, str9, str7, str8, i5, i6);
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

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final String getRequestId() {
        return this.requestId;
    }

    @NotNull
    /* renamed from: component4, reason: from getter */
    public final String getTaskId() {
        return this.taskId;
    }

    @Nullable
    /* renamed from: component5, reason: from getter */
    public final String getOutputCoverImageUri() {
        return this.outputCoverImageUri;
    }

    @Nullable
    /* renamed from: component6, reason: from getter */
    public final String getOutputVideoUri() {
        return this.outputVideoUri;
    }

    @Nullable
    /* renamed from: component7, reason: from getter */
    public final String getOutputVideoMaskUri() {
        return this.outputVideoMaskUri;
    }

    /* renamed from: component8, reason: from getter */
    public final int getAnimationDurationMs() {
        return this.animationDurationMs;
    }

    /* renamed from: component9, reason: from getter */
    public final int getFrameCount() {
        return this.frameCount;
    }

    @NotNull
    public final ExtAnimatedStrokeResult copy(int errorCode, @Nullable String errorMsg, @NotNull String requestId, @NotNull String taskId, @Nullable String outputCoverImageUri, @Nullable String outputVideoUri, @Nullable String outputVideoMaskUri, int animationDurationMs, int frameCount) {
        Intrinsics.checkNotNullParameter(requestId, "requestId");
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        return new ExtAnimatedStrokeResult(errorCode, errorMsg, requestId, taskId, outputCoverImageUri, outputVideoUri, outputVideoMaskUri, animationDurationMs, frameCount);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ExtAnimatedStrokeResult)) {
            return false;
        }
        ExtAnimatedStrokeResult extAnimatedStrokeResult = (ExtAnimatedStrokeResult) other;
        return this.errorCode == extAnimatedStrokeResult.errorCode && Intrinsics.areEqual(this.errorMsg, extAnimatedStrokeResult.errorMsg) && Intrinsics.areEqual(this.requestId, extAnimatedStrokeResult.requestId) && Intrinsics.areEqual(this.taskId, extAnimatedStrokeResult.taskId) && Intrinsics.areEqual(this.outputCoverImageUri, extAnimatedStrokeResult.outputCoverImageUri) && Intrinsics.areEqual(this.outputVideoUri, extAnimatedStrokeResult.outputVideoUri) && Intrinsics.areEqual(this.outputVideoMaskUri, extAnimatedStrokeResult.outputVideoMaskUri) && this.animationDurationMs == extAnimatedStrokeResult.animationDurationMs && this.frameCount == extAnimatedStrokeResult.frameCount;
    }

    public final int getAnimationDurationMs() {
        return this.animationDurationMs;
    }

    public final int getErrorCode() {
        return this.errorCode;
    }

    @Nullable
    public final String getErrorMsg() {
        return this.errorMsg;
    }

    public final int getFrameCount() {
        return this.frameCount;
    }

    @Nullable
    public final String getOutputCoverImageUri() {
        return this.outputCoverImageUri;
    }

    @Nullable
    public final String getOutputVideoMaskUri() {
        return this.outputVideoMaskUri;
    }

    @Nullable
    public final String getOutputVideoUri() {
        return this.outputVideoUri;
    }

    @NotNull
    public final String getRequestId() {
        return this.requestId;
    }

    @NotNull
    public final String getTaskId() {
        return this.taskId;
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.errorCode) * 31;
        String str = this.errorMsg;
        int iHashCode2 = (((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.requestId.hashCode()) * 31) + this.taskId.hashCode()) * 31;
        String str2 = this.outputCoverImageUri;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.outputVideoUri;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.outputVideoMaskUri;
        return ((((iHashCode4 + (str4 != null ? str4.hashCode() : 0)) * 31) + Integer.hashCode(this.animationDurationMs)) * 31) + Integer.hashCode(this.frameCount);
    }

    @NotNull
    public String toString() {
        return "ExtAnimatedStrokeResult(errorCode=" + this.errorCode + ", errorMsg=" + this.errorMsg + ", requestId=" + this.requestId + ", taskId=" + this.taskId + ", outputCoverImageUri=" + this.outputCoverImageUri + ", outputVideoUri=" + this.outputVideoUri + ", outputVideoMaskUri=" + this.outputVideoMaskUri + ", animationDurationMs=" + this.animationDurationMs + ", frameCount=" + this.frameCount + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(this.errorCode);
        dest.writeString(this.errorMsg);
        dest.writeString(this.requestId);
        dest.writeString(this.taskId);
        dest.writeString(this.outputCoverImageUri);
        dest.writeString(this.outputVideoUri);
        dest.writeString(this.outputVideoMaskUri);
        dest.writeInt(this.animationDurationMs);
        dest.writeInt(this.frameCount);
    }

    public ExtAnimatedStrokeResult(int i, @Nullable String str, @NotNull String requestId, @NotNull String taskId, @Nullable String str2, @Nullable String str3, @Nullable String str4, int i2, int i3) {
        Intrinsics.checkNotNullParameter(requestId, "requestId");
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        this.errorCode = i;
        this.errorMsg = str;
        this.requestId = requestId;
        this.taskId = taskId;
        this.outputCoverImageUri = str2;
        this.outputVideoUri = str3;
        this.outputVideoMaskUri = str4;
        this.animationDurationMs = i2;
        this.frameCount = i3;
    }

    public /* synthetic */ ExtAnimatedStrokeResult(int i, String str, String str2, String str3, String str4, String str5, String str6, int i2, int i3, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this((i4 & 1) != 0 ? 0 : i, (i4 & 2) != 0 ? null : str, (i4 & 4) != 0 ? "" : str2, (i4 & 8) != 0 ? "" : str3, (i4 & 16) != 0 ? null : str4, (i4 & 32) != 0 ? null : str5, (i4 & 64) != 0 ? null : str6, (i4 & 128) != 0 ? 0 : i2, (i4 & 256) != 0 ? 0 : i3);
    }
}
