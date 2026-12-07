package com.heytap.health.watchface.business.creation.category.template.trim;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateSlotMediaType;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.parcelize.Parcelize;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Parcelize
@Keep
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0015\u001a\u00020\bHÆ\u0003J1\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0006\u0010\u0017\u001a\u00020\u0018J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cHÖ\u0003J\t\u0010\u001d\u001a\u00020\u0018HÖ\u0001J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001J\u0016\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\u0018R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006$"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/trim/TemplateVideoTrimResult;", "Landroid/os/Parcelable;", "widgetId", "", "videoUri", "Landroid/net/Uri;", "coverUri", "mediaType", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateSlotMediaType;", "<init>", "(Ljava/lang/String;Landroid/net/Uri;Landroid/net/Uri;Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateSlotMediaType;)V", "getWidgetId", "()Ljava/lang/String;", "getVideoUri", "()Landroid/net/Uri;", "getCoverUri", "getMediaType", "()Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateSlotMediaType;", "component1", "component2", "component3", "component4", "copy", "describeContents", "", "equals", "", Vo2MaxRecord.MeasurementMethod.OTHER, "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final /* data */ class TemplateVideoTrimResult implements Parcelable {
    public static final int $stable = 8;

    @NotNull
    public static final Parcelable.Creator<TemplateVideoTrimResult> CREATOR = new a();

    @NotNull
    private final Uri coverUri;

    @NotNull
    private final TemplateSlotMediaType mediaType;

    @NotNull
    private final Uri videoUri;

    @NotNull
    private final String widgetId;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class a implements Parcelable.Creator<TemplateVideoTrimResult> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final TemplateVideoTrimResult createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new TemplateVideoTrimResult(parcel.readString(), (Uri) parcel.readParcelable(TemplateVideoTrimResult.class.getClassLoader()), (Uri) parcel.readParcelable(TemplateVideoTrimResult.class.getClassLoader()), TemplateSlotMediaType.valueOf(parcel.readString()));
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public final TemplateVideoTrimResult[] newArray(int i) {
            return new TemplateVideoTrimResult[i];
        }
    }

    public TemplateVideoTrimResult(@NotNull String widgetId, @NotNull Uri videoUri, @NotNull Uri coverUri, @NotNull TemplateSlotMediaType mediaType) {
        Intrinsics.checkNotNullParameter(widgetId, "widgetId");
        Intrinsics.checkNotNullParameter(videoUri, "videoUri");
        Intrinsics.checkNotNullParameter(coverUri, "coverUri");
        Intrinsics.checkNotNullParameter(mediaType, "mediaType");
        this.widgetId = widgetId;
        this.videoUri = videoUri;
        this.coverUri = coverUri;
        this.mediaType = mediaType;
    }

    public static /* synthetic */ TemplateVideoTrimResult copy$default(TemplateVideoTrimResult templateVideoTrimResult, String str, Uri uri, Uri uri2, TemplateSlotMediaType templateSlotMediaType, int i, Object obj) {
        if ((i & 1) != 0) {
            str = templateVideoTrimResult.widgetId;
        }
        if ((i & 2) != 0) {
            uri = templateVideoTrimResult.videoUri;
        }
        if ((i & 4) != 0) {
            uri2 = templateVideoTrimResult.coverUri;
        }
        if ((i & 8) != 0) {
            templateSlotMediaType = templateVideoTrimResult.mediaType;
        }
        return templateVideoTrimResult.copy(str, uri, uri2, templateSlotMediaType);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getWidgetId() {
        return this.widgetId;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final Uri getVideoUri() {
        return this.videoUri;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final Uri getCoverUri() {
        return this.coverUri;
    }

    @NotNull
    /* renamed from: component4, reason: from getter */
    public final TemplateSlotMediaType getMediaType() {
        return this.mediaType;
    }

    @NotNull
    public final TemplateVideoTrimResult copy(@NotNull String widgetId, @NotNull Uri videoUri, @NotNull Uri coverUri, @NotNull TemplateSlotMediaType mediaType) {
        Intrinsics.checkNotNullParameter(widgetId, "widgetId");
        Intrinsics.checkNotNullParameter(videoUri, "videoUri");
        Intrinsics.checkNotNullParameter(coverUri, "coverUri");
        Intrinsics.checkNotNullParameter(mediaType, "mediaType");
        return new TemplateVideoTrimResult(widgetId, videoUri, coverUri, mediaType);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TemplateVideoTrimResult)) {
            return false;
        }
        TemplateVideoTrimResult templateVideoTrimResult = (TemplateVideoTrimResult) other;
        return Intrinsics.areEqual(this.widgetId, templateVideoTrimResult.widgetId) && Intrinsics.areEqual(this.videoUri, templateVideoTrimResult.videoUri) && Intrinsics.areEqual(this.coverUri, templateVideoTrimResult.coverUri) && this.mediaType == templateVideoTrimResult.mediaType;
    }

    @NotNull
    public final Uri getCoverUri() {
        return this.coverUri;
    }

    @NotNull
    public final TemplateSlotMediaType getMediaType() {
        return this.mediaType;
    }

    @NotNull
    public final Uri getVideoUri() {
        return this.videoUri;
    }

    @NotNull
    public final String getWidgetId() {
        return this.widgetId;
    }

    public int hashCode() {
        return (((((this.widgetId.hashCode() * 31) + this.videoUri.hashCode()) * 31) + this.coverUri.hashCode()) * 31) + this.mediaType.hashCode();
    }

    @NotNull
    public String toString() {
        return "TemplateVideoTrimResult(widgetId=" + this.widgetId + ", videoUri=" + this.videoUri + ", coverUri=" + this.coverUri + ", mediaType=" + this.mediaType + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.widgetId);
        dest.writeParcelable(this.videoUri, flags);
        dest.writeParcelable(this.coverUri, flags);
        dest.writeString(this.mediaType.name());
    }
}
