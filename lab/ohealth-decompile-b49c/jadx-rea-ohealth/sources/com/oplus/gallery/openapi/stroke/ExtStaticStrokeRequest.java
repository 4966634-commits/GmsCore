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
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\u0006\u0010\u000b\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0006HÆ\u0003J\u000f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\n0\tHÆ\u0003J\t\u0010\u001e\u001a\u00020\fHÆ\u0003JK\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\b\b\u0002\u0010\u000b\u001a\u00020\fHÆ\u0001J\u0006\u0010 \u001a\u00020\u0006J\u0013\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010$HÖ\u0003J\t\u0010%\u001a\u00020\u0006HÖ\u0001J\t\u0010&\u001a\u00020\u0003HÖ\u0001J\u0016\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018¨\u0006,"}, d2 = {"Lcom/oplus/gallery/openapi/stroke/ExtStaticStrokeRequest;", "Landroid/os/Parcelable;", "requestId", "", "mattedImageUri", "sourceImageWidth", "", "sourceImageHeight", "subjects", "", "Lcom/oplus/gallery/openapi/stroke/ExtContourSubject;", "strokeParams", "Lcom/oplus/gallery/openapi/stroke/ExtStrokeParams;", "<init>", "(Ljava/lang/String;Ljava/lang/String;IILjava/util/List;Lcom/oplus/gallery/openapi/stroke/ExtStrokeParams;)V", "getRequestId", "()Ljava/lang/String;", "getMattedImageUri", "getSourceImageWidth", "()I", "getSourceImageHeight", "getSubjects", "()Ljava/util/List;", "getStrokeParams", "()Lcom/oplus/gallery/openapi/stroke/ExtStrokeParams;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "describeContents", "equals", "", Vo2MaxRecord.MeasurementMethod.OTHER, "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "libopenapi_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes7.dex */
public final /* data */ class ExtStaticStrokeRequest implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<ExtStaticStrokeRequest> CREATOR = new Creator();

    @NotNull
    private final String mattedImageUri;

    @NotNull
    private final String requestId;
    private final int sourceImageHeight;
    private final int sourceImageWidth;

    @NotNull
    private final ExtStrokeParams strokeParams;

    @NotNull
    private final List<ExtContourSubject> subjects;

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<ExtStaticStrokeRequest> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final ExtStaticStrokeRequest createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            String string2 = parcel.readString();
            int i = parcel.readInt();
            int i2 = parcel.readInt();
            int i3 = parcel.readInt();
            ArrayList arrayList = new ArrayList(i3);
            for (int i4 = 0; i4 != i3; i4++) {
                arrayList.add(ExtContourSubject.CREATOR.createFromParcel(parcel));
            }
            return new ExtStaticStrokeRequest(string, string2, i, i2, arrayList, ExtStrokeParams.CREATOR.createFromParcel(parcel));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final ExtStaticStrokeRequest[] newArray(int i) {
            return new ExtStaticStrokeRequest[i];
        }
    }

    public ExtStaticStrokeRequest(@NotNull String requestId, @NotNull String mattedImageUri, int i, int i2, @NotNull List<ExtContourSubject> subjects, @NotNull ExtStrokeParams strokeParams) {
        Intrinsics.checkNotNullParameter(requestId, "requestId");
        Intrinsics.checkNotNullParameter(mattedImageUri, "mattedImageUri");
        Intrinsics.checkNotNullParameter(subjects, "subjects");
        Intrinsics.checkNotNullParameter(strokeParams, "strokeParams");
        this.requestId = requestId;
        this.mattedImageUri = mattedImageUri;
        this.sourceImageWidth = i;
        this.sourceImageHeight = i2;
        this.subjects = subjects;
        this.strokeParams = strokeParams;
    }

    public static /* synthetic */ ExtStaticStrokeRequest copy$default(ExtStaticStrokeRequest extStaticStrokeRequest, String str, String str2, int i, int i2, List list, ExtStrokeParams extStrokeParams, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = extStaticStrokeRequest.requestId;
        }
        if ((i3 & 2) != 0) {
            str2 = extStaticStrokeRequest.mattedImageUri;
        }
        if ((i3 & 4) != 0) {
            i = extStaticStrokeRequest.sourceImageWidth;
        }
        if ((i3 & 8) != 0) {
            i2 = extStaticStrokeRequest.sourceImageHeight;
        }
        if ((i3 & 16) != 0) {
            list = extStaticStrokeRequest.subjects;
        }
        if ((i3 & 32) != 0) {
            extStrokeParams = extStaticStrokeRequest.strokeParams;
        }
        List list2 = list;
        ExtStrokeParams extStrokeParams2 = extStrokeParams;
        return extStaticStrokeRequest.copy(str, str2, i, i2, list2, extStrokeParams2);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getRequestId() {
        return this.requestId;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getMattedImageUri() {
        return this.mattedImageUri;
    }

    /* renamed from: component3, reason: from getter */
    public final int getSourceImageWidth() {
        return this.sourceImageWidth;
    }

    /* renamed from: component4, reason: from getter */
    public final int getSourceImageHeight() {
        return this.sourceImageHeight;
    }

    @NotNull
    public final List<ExtContourSubject> component5() {
        return this.subjects;
    }

    @NotNull
    /* renamed from: component6, reason: from getter */
    public final ExtStrokeParams getStrokeParams() {
        return this.strokeParams;
    }

    @NotNull
    public final ExtStaticStrokeRequest copy(@NotNull String requestId, @NotNull String mattedImageUri, int sourceImageWidth, int sourceImageHeight, @NotNull List<ExtContourSubject> subjects, @NotNull ExtStrokeParams strokeParams) {
        Intrinsics.checkNotNullParameter(requestId, "requestId");
        Intrinsics.checkNotNullParameter(mattedImageUri, "mattedImageUri");
        Intrinsics.checkNotNullParameter(subjects, "subjects");
        Intrinsics.checkNotNullParameter(strokeParams, "strokeParams");
        return new ExtStaticStrokeRequest(requestId, mattedImageUri, sourceImageWidth, sourceImageHeight, subjects, strokeParams);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ExtStaticStrokeRequest)) {
            return false;
        }
        ExtStaticStrokeRequest extStaticStrokeRequest = (ExtStaticStrokeRequest) other;
        return Intrinsics.areEqual(this.requestId, extStaticStrokeRequest.requestId) && Intrinsics.areEqual(this.mattedImageUri, extStaticStrokeRequest.mattedImageUri) && this.sourceImageWidth == extStaticStrokeRequest.sourceImageWidth && this.sourceImageHeight == extStaticStrokeRequest.sourceImageHeight && Intrinsics.areEqual(this.subjects, extStaticStrokeRequest.subjects) && Intrinsics.areEqual(this.strokeParams, extStaticStrokeRequest.strokeParams);
    }

    @NotNull
    public final String getMattedImageUri() {
        return this.mattedImageUri;
    }

    @NotNull
    public final String getRequestId() {
        return this.requestId;
    }

    public final int getSourceImageHeight() {
        return this.sourceImageHeight;
    }

    public final int getSourceImageWidth() {
        return this.sourceImageWidth;
    }

    @NotNull
    public final ExtStrokeParams getStrokeParams() {
        return this.strokeParams;
    }

    @NotNull
    public final List<ExtContourSubject> getSubjects() {
        return this.subjects;
    }

    public int hashCode() {
        return (((((((((this.requestId.hashCode() * 31) + this.mattedImageUri.hashCode()) * 31) + Integer.hashCode(this.sourceImageWidth)) * 31) + Integer.hashCode(this.sourceImageHeight)) * 31) + this.subjects.hashCode()) * 31) + this.strokeParams.hashCode();
    }

    @NotNull
    public String toString() {
        return "ExtStaticStrokeRequest(requestId=" + this.requestId + ", mattedImageUri=" + this.mattedImageUri + ", sourceImageWidth=" + this.sourceImageWidth + ", sourceImageHeight=" + this.sourceImageHeight + ", subjects=" + this.subjects + ", strokeParams=" + this.strokeParams + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.requestId);
        dest.writeString(this.mattedImageUri);
        dest.writeInt(this.sourceImageWidth);
        dest.writeInt(this.sourceImageHeight);
        List<ExtContourSubject> list = this.subjects;
        dest.writeInt(list.size());
        Iterator<ExtContourSubject> it = list.iterator();
        while (it.hasNext()) {
            it.next().writeToParcel(dest, flags);
        }
        this.strokeParams.writeToParcel(dest, flags);
    }

    public /* synthetic */ ExtStaticStrokeRequest(String str, String str2, int i, int i2, List list, ExtStrokeParams extStrokeParams, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, i, i2, (i3 & 16) != 0 ? CollectionsKt.emptyList() : list, extStrokeParams);
    }
}
