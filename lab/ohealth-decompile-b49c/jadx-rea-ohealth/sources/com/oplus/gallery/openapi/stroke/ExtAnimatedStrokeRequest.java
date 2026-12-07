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
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b0\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BÇ\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0005\u0012\b\b\u0002\u0010\f\u001a\u00020\u0005\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0014\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0016\u001a\u00020\u0017\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0019\u001a\u00020\u0005¢\u0006\u0004\b\u001a\u0010\u001bJ\t\u00103\u001a\u00020\u0003HÆ\u0003J\t\u00104\u001a\u00020\u0005HÆ\u0003J\u000f\u00105\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J\u000b\u00106\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00107\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u00108\u001a\u00020\u0005HÆ\u0003J\t\u00109\u001a\u00020\u0005HÆ\u0003J\u000b\u0010:\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010;\u001a\u00020\u0005HÆ\u0003J\t\u0010<\u001a\u00020\u0005HÆ\u0003J\t\u0010=\u001a\u00020\u0005HÆ\u0003J\u000b\u0010>\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010?\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010@\u001a\u00020\u0014HÆ\u0003J\t\u0010A\u001a\u00020\u0014HÆ\u0003J\t\u0010B\u001a\u00020\u0017HÆ\u0003J\t\u0010C\u001a\u00020\u0005HÆ\u0003J\t\u0010D\u001a\u00020\u0005HÆ\u0003JÍ\u0001\u0010E\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00052\b\b\u0002\u0010\f\u001a\u00020\u00052\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u00052\b\b\u0002\u0010\u000f\u001a\u00020\u00052\b\b\u0002\u0010\u0010\u001a\u00020\u00052\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0013\u001a\u00020\u00142\b\b\u0002\u0010\u0015\u001a\u00020\u00142\b\b\u0002\u0010\u0016\u001a\u00020\u00172\b\b\u0002\u0010\u0018\u001a\u00020\u00052\b\b\u0002\u0010\u0019\u001a\u00020\u0005HÆ\u0001J\u0006\u0010F\u001a\u00020\u0005J\u0013\u0010G\u001a\u00020H2\b\u0010I\u001a\u0004\u0018\u00010JHÖ\u0003J\t\u0010K\u001a\u00020\u0005HÖ\u0001J\t\u0010L\u001a\u00020\u0003HÖ\u0001J\u0016\u0010M\u001a\u00020N2\u0006\u0010O\u001a\u00020P2\u0006\u0010Q\u001a\u00020\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001dR\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u001dR\u0011\u0010\u000b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u001fR\u0011\u0010\f\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u001fR\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u001dR\u0011\u0010\u000e\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u001fR\u0011\u0010\u000f\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\u001fR\u0011\u0010\u0010\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b)\u0010\u001fR\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b*\u0010\u001dR\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b+\u0010\u001dR\u0011\u0010\u0013\u001a\u00020\u0014¢\u0006\b\n\u0000\u001a\u0004\b,\u0010-R\u0011\u0010\u0015\u001a\u00020\u0014¢\u0006\b\n\u0000\u001a\u0004\b.\u0010-R\u0011\u0010\u0016\u001a\u00020\u0017¢\u0006\b\n\u0000\u001a\u0004\b/\u00100R\u0011\u0010\u0018\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b1\u0010\u001fR\u0011\u0010\u0019\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b2\u0010\u001f¨\u0006R"}, d2 = {"Lcom/oplus/gallery/openapi/stroke/ExtAnimatedStrokeRequest;", "Landroid/os/Parcelable;", "requestId", "", "inputType", "", "subjects", "", "Lcom/oplus/gallery/openapi/stroke/ExtContourSubject;", "coverUri", "coverMaskUri", "sourceCoverWidth", "sourceCoverHeight", "sourceVideoUri", "sourceVideoWidth", "sourceVideoHeight", "videoFps", "videoMaskUri", "videoContoursUri", "contourScaleX", "", "contourScaleY", "strokeParams", "Lcom/oplus/gallery/openapi/stroke/ExtStrokeParams;", "animationDurationMs", "outputFps", "<init>", "(Ljava/lang/String;ILjava/util/List;Ljava/lang/String;Ljava/lang/String;IILjava/lang/String;IIILjava/lang/String;Ljava/lang/String;FFLcom/oplus/gallery/openapi/stroke/ExtStrokeParams;II)V", "getRequestId", "()Ljava/lang/String;", "getInputType", "()I", "getSubjects", "()Ljava/util/List;", "getCoverUri", "getCoverMaskUri", "getSourceCoverWidth", "getSourceCoverHeight", "getSourceVideoUri", "getSourceVideoWidth", "getSourceVideoHeight", "getVideoFps", "getVideoMaskUri", "getVideoContoursUri", "getContourScaleX", "()F", "getContourScaleY", "getStrokeParams", "()Lcom/oplus/gallery/openapi/stroke/ExtStrokeParams;", "getAnimationDurationMs", "getOutputFps", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "copy", "describeContents", "equals", "", Vo2MaxRecord.MeasurementMethod.OTHER, "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "libopenapi_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes7.dex */
public final /* data */ class ExtAnimatedStrokeRequest implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<ExtAnimatedStrokeRequest> CREATOR = new Creator();
    private final int animationDurationMs;
    private final float contourScaleX;
    private final float contourScaleY;

    @Nullable
    private final String coverMaskUri;

    @Nullable
    private final String coverUri;
    private final int inputType;
    private final int outputFps;

    @NotNull
    private final String requestId;
    private final int sourceCoverHeight;
    private final int sourceCoverWidth;
    private final int sourceVideoHeight;

    @Nullable
    private final String sourceVideoUri;
    private final int sourceVideoWidth;

    @NotNull
    private final ExtStrokeParams strokeParams;

    @NotNull
    private final List<ExtContourSubject> subjects;

    @Nullable
    private final String videoContoursUri;
    private final int videoFps;

    @Nullable
    private final String videoMaskUri;

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<ExtAnimatedStrokeRequest> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final ExtAnimatedStrokeRequest createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            int i = parcel.readInt();
            int i2 = parcel.readInt();
            ArrayList arrayList = new ArrayList(i2);
            for (int i3 = 0; i3 != i2; i3++) {
                arrayList.add(ExtContourSubject.CREATOR.createFromParcel(parcel));
            }
            return new ExtAnimatedStrokeRequest(string, i, arrayList, parcel.readString(), parcel.readString(), parcel.readInt(), parcel.readInt(), parcel.readString(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readString(), parcel.readString(), parcel.readFloat(), parcel.readFloat(), ExtStrokeParams.CREATOR.createFromParcel(parcel), parcel.readInt(), parcel.readInt());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final ExtAnimatedStrokeRequest[] newArray(int i) {
            return new ExtAnimatedStrokeRequest[i];
        }
    }

    public ExtAnimatedStrokeRequest(@NotNull String requestId, int i, @NotNull List<ExtContourSubject> subjects, @Nullable String str, @Nullable String str2, int i2, int i3, @Nullable String str3, int i4, int i5, int i6, @Nullable String str4, @Nullable String str5, float f, float f2, @NotNull ExtStrokeParams strokeParams, int i7, int i8) {
        Intrinsics.checkNotNullParameter(requestId, "requestId");
        Intrinsics.checkNotNullParameter(subjects, "subjects");
        Intrinsics.checkNotNullParameter(strokeParams, "strokeParams");
        this.requestId = requestId;
        this.inputType = i;
        this.subjects = subjects;
        this.coverUri = str;
        this.coverMaskUri = str2;
        this.sourceCoverWidth = i2;
        this.sourceCoverHeight = i3;
        this.sourceVideoUri = str3;
        this.sourceVideoWidth = i4;
        this.sourceVideoHeight = i5;
        this.videoFps = i6;
        this.videoMaskUri = str4;
        this.videoContoursUri = str5;
        this.contourScaleX = f;
        this.contourScaleY = f2;
        this.strokeParams = strokeParams;
        this.animationDurationMs = i7;
        this.outputFps = i8;
    }

    public static /* synthetic */ ExtAnimatedStrokeRequest copy$default(ExtAnimatedStrokeRequest extAnimatedStrokeRequest, String str, int i, List list, String str2, String str3, int i2, int i3, String str4, int i4, int i5, int i6, String str5, String str6, float f, float f2, ExtStrokeParams extStrokeParams, int i7, int i8, int i9, Object obj) {
        int i10;
        int i11;
        String str7 = (i9 & 1) != 0 ? extAnimatedStrokeRequest.requestId : str;
        int i12 = (i9 & 2) != 0 ? extAnimatedStrokeRequest.inputType : i;
        List list2 = (i9 & 4) != 0 ? extAnimatedStrokeRequest.subjects : list;
        String str8 = (i9 & 8) != 0 ? extAnimatedStrokeRequest.coverUri : str2;
        String str9 = (i9 & 16) != 0 ? extAnimatedStrokeRequest.coverMaskUri : str3;
        int i13 = (i9 & 32) != 0 ? extAnimatedStrokeRequest.sourceCoverWidth : i2;
        int i14 = (i9 & 64) != 0 ? extAnimatedStrokeRequest.sourceCoverHeight : i3;
        String str10 = (i9 & 128) != 0 ? extAnimatedStrokeRequest.sourceVideoUri : str4;
        int i15 = (i9 & 256) != 0 ? extAnimatedStrokeRequest.sourceVideoWidth : i4;
        int i16 = (i9 & 512) != 0 ? extAnimatedStrokeRequest.sourceVideoHeight : i5;
        int i17 = (i9 & 1024) != 0 ? extAnimatedStrokeRequest.videoFps : i6;
        String str11 = (i9 & 2048) != 0 ? extAnimatedStrokeRequest.videoMaskUri : str5;
        String str12 = (i9 & 4096) != 0 ? extAnimatedStrokeRequest.videoContoursUri : str6;
        float f3 = (i9 & 8192) != 0 ? extAnimatedStrokeRequest.contourScaleX : f;
        String str13 = str7;
        float f4 = (i9 & 16384) != 0 ? extAnimatedStrokeRequest.contourScaleY : f2;
        ExtStrokeParams extStrokeParams2 = (i9 & 32768) != 0 ? extAnimatedStrokeRequest.strokeParams : extStrokeParams;
        int i18 = (i9 & 65536) != 0 ? extAnimatedStrokeRequest.animationDurationMs : i7;
        if ((i9 & 131072) != 0) {
            i11 = i18;
            i10 = extAnimatedStrokeRequest.outputFps;
        } else {
            i10 = i8;
            i11 = i18;
        }
        return extAnimatedStrokeRequest.copy(str13, i12, list2, str8, str9, i13, i14, str10, i15, i16, i17, str11, str12, f3, f4, extStrokeParams2, i11, i10);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getRequestId() {
        return this.requestId;
    }

    /* renamed from: component10, reason: from getter */
    public final int getSourceVideoHeight() {
        return this.sourceVideoHeight;
    }

    /* renamed from: component11, reason: from getter */
    public final int getVideoFps() {
        return this.videoFps;
    }

    @Nullable
    /* renamed from: component12, reason: from getter */
    public final String getVideoMaskUri() {
        return this.videoMaskUri;
    }

    @Nullable
    /* renamed from: component13, reason: from getter */
    public final String getVideoContoursUri() {
        return this.videoContoursUri;
    }

    /* renamed from: component14, reason: from getter */
    public final float getContourScaleX() {
        return this.contourScaleX;
    }

    /* renamed from: component15, reason: from getter */
    public final float getContourScaleY() {
        return this.contourScaleY;
    }

    @NotNull
    /* renamed from: component16, reason: from getter */
    public final ExtStrokeParams getStrokeParams() {
        return this.strokeParams;
    }

    /* renamed from: component17, reason: from getter */
    public final int getAnimationDurationMs() {
        return this.animationDurationMs;
    }

    /* renamed from: component18, reason: from getter */
    public final int getOutputFps() {
        return this.outputFps;
    }

    /* renamed from: component2, reason: from getter */
    public final int getInputType() {
        return this.inputType;
    }

    @NotNull
    public final List<ExtContourSubject> component3() {
        return this.subjects;
    }

    @Nullable
    /* renamed from: component4, reason: from getter */
    public final String getCoverUri() {
        return this.coverUri;
    }

    @Nullable
    /* renamed from: component5, reason: from getter */
    public final String getCoverMaskUri() {
        return this.coverMaskUri;
    }

    /* renamed from: component6, reason: from getter */
    public final int getSourceCoverWidth() {
        return this.sourceCoverWidth;
    }

    /* renamed from: component7, reason: from getter */
    public final int getSourceCoverHeight() {
        return this.sourceCoverHeight;
    }

    @Nullable
    /* renamed from: component8, reason: from getter */
    public final String getSourceVideoUri() {
        return this.sourceVideoUri;
    }

    /* renamed from: component9, reason: from getter */
    public final int getSourceVideoWidth() {
        return this.sourceVideoWidth;
    }

    @NotNull
    public final ExtAnimatedStrokeRequest copy(@NotNull String requestId, int inputType, @NotNull List<ExtContourSubject> subjects, @Nullable String coverUri, @Nullable String coverMaskUri, int sourceCoverWidth, int sourceCoverHeight, @Nullable String sourceVideoUri, int sourceVideoWidth, int sourceVideoHeight, int videoFps, @Nullable String videoMaskUri, @Nullable String videoContoursUri, float contourScaleX, float contourScaleY, @NotNull ExtStrokeParams strokeParams, int animationDurationMs, int outputFps) {
        Intrinsics.checkNotNullParameter(requestId, "requestId");
        Intrinsics.checkNotNullParameter(subjects, "subjects");
        Intrinsics.checkNotNullParameter(strokeParams, "strokeParams");
        return new ExtAnimatedStrokeRequest(requestId, inputType, subjects, coverUri, coverMaskUri, sourceCoverWidth, sourceCoverHeight, sourceVideoUri, sourceVideoWidth, sourceVideoHeight, videoFps, videoMaskUri, videoContoursUri, contourScaleX, contourScaleY, strokeParams, animationDurationMs, outputFps);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ExtAnimatedStrokeRequest)) {
            return false;
        }
        ExtAnimatedStrokeRequest extAnimatedStrokeRequest = (ExtAnimatedStrokeRequest) other;
        return Intrinsics.areEqual(this.requestId, extAnimatedStrokeRequest.requestId) && this.inputType == extAnimatedStrokeRequest.inputType && Intrinsics.areEqual(this.subjects, extAnimatedStrokeRequest.subjects) && Intrinsics.areEqual(this.coverUri, extAnimatedStrokeRequest.coverUri) && Intrinsics.areEqual(this.coverMaskUri, extAnimatedStrokeRequest.coverMaskUri) && this.sourceCoverWidth == extAnimatedStrokeRequest.sourceCoverWidth && this.sourceCoverHeight == extAnimatedStrokeRequest.sourceCoverHeight && Intrinsics.areEqual(this.sourceVideoUri, extAnimatedStrokeRequest.sourceVideoUri) && this.sourceVideoWidth == extAnimatedStrokeRequest.sourceVideoWidth && this.sourceVideoHeight == extAnimatedStrokeRequest.sourceVideoHeight && this.videoFps == extAnimatedStrokeRequest.videoFps && Intrinsics.areEqual(this.videoMaskUri, extAnimatedStrokeRequest.videoMaskUri) && Intrinsics.areEqual(this.videoContoursUri, extAnimatedStrokeRequest.videoContoursUri) && Float.compare(this.contourScaleX, extAnimatedStrokeRequest.contourScaleX) == 0 && Float.compare(this.contourScaleY, extAnimatedStrokeRequest.contourScaleY) == 0 && Intrinsics.areEqual(this.strokeParams, extAnimatedStrokeRequest.strokeParams) && this.animationDurationMs == extAnimatedStrokeRequest.animationDurationMs && this.outputFps == extAnimatedStrokeRequest.outputFps;
    }

    public final int getAnimationDurationMs() {
        return this.animationDurationMs;
    }

    public final float getContourScaleX() {
        return this.contourScaleX;
    }

    public final float getContourScaleY() {
        return this.contourScaleY;
    }

    @Nullable
    public final String getCoverMaskUri() {
        return this.coverMaskUri;
    }

    @Nullable
    public final String getCoverUri() {
        return this.coverUri;
    }

    public final int getInputType() {
        return this.inputType;
    }

    public final int getOutputFps() {
        return this.outputFps;
    }

    @NotNull
    public final String getRequestId() {
        return this.requestId;
    }

    public final int getSourceCoverHeight() {
        return this.sourceCoverHeight;
    }

    public final int getSourceCoverWidth() {
        return this.sourceCoverWidth;
    }

    public final int getSourceVideoHeight() {
        return this.sourceVideoHeight;
    }

    @Nullable
    public final String getSourceVideoUri() {
        return this.sourceVideoUri;
    }

    public final int getSourceVideoWidth() {
        return this.sourceVideoWidth;
    }

    @NotNull
    public final ExtStrokeParams getStrokeParams() {
        return this.strokeParams;
    }

    @NotNull
    public final List<ExtContourSubject> getSubjects() {
        return this.subjects;
    }

    @Nullable
    public final String getVideoContoursUri() {
        return this.videoContoursUri;
    }

    public final int getVideoFps() {
        return this.videoFps;
    }

    @Nullable
    public final String getVideoMaskUri() {
        return this.videoMaskUri;
    }

    public int hashCode() {
        int iHashCode = ((((this.requestId.hashCode() * 31) + Integer.hashCode(this.inputType)) * 31) + this.subjects.hashCode()) * 31;
        String str = this.coverUri;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.coverMaskUri;
        int iHashCode3 = (((((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + Integer.hashCode(this.sourceCoverWidth)) * 31) + Integer.hashCode(this.sourceCoverHeight)) * 31;
        String str3 = this.sourceVideoUri;
        int iHashCode4 = (((((((iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31) + Integer.hashCode(this.sourceVideoWidth)) * 31) + Integer.hashCode(this.sourceVideoHeight)) * 31) + Integer.hashCode(this.videoFps)) * 31;
        String str4 = this.videoMaskUri;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.videoContoursUri;
        return ((((((((((iHashCode5 + (str5 != null ? str5.hashCode() : 0)) * 31) + Float.hashCode(this.contourScaleX)) * 31) + Float.hashCode(this.contourScaleY)) * 31) + this.strokeParams.hashCode()) * 31) + Integer.hashCode(this.animationDurationMs)) * 31) + Integer.hashCode(this.outputFps);
    }

    @NotNull
    public String toString() {
        return "ExtAnimatedStrokeRequest(requestId=" + this.requestId + ", inputType=" + this.inputType + ", subjects=" + this.subjects + ", coverUri=" + this.coverUri + ", coverMaskUri=" + this.coverMaskUri + ", sourceCoverWidth=" + this.sourceCoverWidth + ", sourceCoverHeight=" + this.sourceCoverHeight + ", sourceVideoUri=" + this.sourceVideoUri + ", sourceVideoWidth=" + this.sourceVideoWidth + ", sourceVideoHeight=" + this.sourceVideoHeight + ", videoFps=" + this.videoFps + ", videoMaskUri=" + this.videoMaskUri + ", videoContoursUri=" + this.videoContoursUri + ", contourScaleX=" + this.contourScaleX + ", contourScaleY=" + this.contourScaleY + ", strokeParams=" + this.strokeParams + ", animationDurationMs=" + this.animationDurationMs + ", outputFps=" + this.outputFps + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.requestId);
        dest.writeInt(this.inputType);
        List<ExtContourSubject> list = this.subjects;
        dest.writeInt(list.size());
        Iterator<ExtContourSubject> it = list.iterator();
        while (it.hasNext()) {
            it.next().writeToParcel(dest, flags);
        }
        dest.writeString(this.coverUri);
        dest.writeString(this.coverMaskUri);
        dest.writeInt(this.sourceCoverWidth);
        dest.writeInt(this.sourceCoverHeight);
        dest.writeString(this.sourceVideoUri);
        dest.writeInt(this.sourceVideoWidth);
        dest.writeInt(this.sourceVideoHeight);
        dest.writeInt(this.videoFps);
        dest.writeString(this.videoMaskUri);
        dest.writeString(this.videoContoursUri);
        dest.writeFloat(this.contourScaleX);
        dest.writeFloat(this.contourScaleY);
        this.strokeParams.writeToParcel(dest, flags);
        dest.writeInt(this.animationDurationMs);
        dest.writeInt(this.outputFps);
    }

    public /* synthetic */ ExtAnimatedStrokeRequest(String str, int i, List list, String str2, String str3, int i2, int i3, String str4, int i4, int i5, int i6, String str5, String str6, float f, float f2, ExtStrokeParams extStrokeParams, int i7, int i8, int i9, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i9 & 2) != 0 ? 1 : i, (i9 & 4) != 0 ? CollectionsKt.emptyList() : list, (i9 & 8) != 0 ? null : str2, (i9 & 16) != 0 ? null : str3, (i9 & 32) != 0 ? 0 : i2, (i9 & 64) != 0 ? 0 : i3, (i9 & 128) != 0 ? null : str4, (i9 & 256) != 0 ? 0 : i4, (i9 & 512) != 0 ? 0 : i5, (i9 & 1024) != 0 ? 0 : i6, (i9 & 2048) != 0 ? null : str5, (i9 & 4096) != 0 ? null : str6, (i9 & 8192) != 0 ? 1.0f : f, (i9 & 16384) != 0 ? 1.0f : f2, extStrokeParams, (65536 & i9) != 0 ? 0 : i7, (i9 & 131072) != 0 ? 30 : i8);
    }
}
