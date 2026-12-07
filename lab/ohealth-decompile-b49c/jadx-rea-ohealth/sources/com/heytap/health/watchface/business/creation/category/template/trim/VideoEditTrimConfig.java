package com.heytap.health.watchface.business.creation.category.template.trim;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.parcelize.Parcelize;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Parcelize
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0016\n\u0002\u0010\u0000\n\u0002\b\u001d\b\u0087\b\u0018\u0000 L2\u00020\u0001:\u0001MB\u007f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\u0006\u0012\b\b\u0002\u0010\n\u001a\u00020\u0006\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b\u0012\b\b\u0002\u0010\r\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u000f¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0015\u001a\u00020\u0006¢\u0006\u0004\b\u0015\u0010\u0016J\u001d\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u0006¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001eJ\u0012\u0010\u001f\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010!\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b!\u0010\u0016J\u0010\u0010\"\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\"\u0010\u0016J\u0010\u0010#\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b#\u0010\u0016J\u0010\u0010$\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b$\u0010\u0016J\u0010\u0010%\u001a\u00020\u000bHÆ\u0003¢\u0006\u0004\b%\u0010&J\u0010\u0010'\u001a\u00020\u000bHÆ\u0003¢\u0006\u0004\b'\u0010&J\u0010\u0010(\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b(\u0010\u0016J\u0010\u0010)\u001a\u00020\u000fHÆ\u0003¢\u0006\u0004\b)\u0010*J\u0010\u0010+\u001a\u00020\u000fHÆ\u0003¢\u0006\u0004\b+\u0010*J\u0010\u0010,\u001a\u00020\u000fHÆ\u0003¢\u0006\u0004\b,\u0010*J\u008a\u0001\u0010-\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\u00062\b\b\u0002\u0010\n\u001a\u00020\u00062\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\r\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\u00062\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0011\u001a\u00020\u000f2\b\b\u0002\u0010\u0012\u001a\u00020\u000fHÆ\u0001¢\u0006\u0004\b-\u0010.J\u0010\u0010/\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b/\u0010 J\u0010\u00100\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b0\u0010\u0016J\u001a\u00103\u001a\u00020\u000f2\b\u00102\u001a\u0004\u0018\u000101HÖ\u0003¢\u0006\u0004\b3\u00104R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u00105\u001a\u0004\b6\u0010\u001eR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u00107\u001a\u0004\b8\u0010 R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u00109\u001a\u0004\b:\u0010\u0016R\u0017\u0010\b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\b\u00109\u001a\u0004\b;\u0010\u0016R\u0017\u0010\t\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\t\u00109\u001a\u0004\b<\u0010\u0016R\u0017\u0010\n\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\n\u00109\u001a\u0004\b=\u0010\u0016R\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010>\u001a\u0004\b?\u0010&R\u0017\u0010\r\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\r\u0010>\u001a\u0004\b@\u0010&R\u0017\u0010\u000e\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u000e\u00109\u001a\u0004\bA\u0010\u0016R\u0017\u0010\u0010\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b\u0010\u0010B\u001a\u0004\bC\u0010*R\u0017\u0010\u0011\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b\u0011\u0010B\u001a\u0004\bD\u0010*R\u0017\u0010\u0012\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b\u0012\u0010B\u001a\u0004\bE\u0010*R\u0011\u0010G\u001a\u00020\u000f8F¢\u0006\u0006\u001a\u0004\bF\u0010*R\u0011\u0010I\u001a\u00020\u000f8F¢\u0006\u0006\u001a\u0004\bH\u0010*R\u0011\u0010K\u001a\u00020\u000f8F¢\u0006\u0006\u001a\u0004\bJ\u0010*¨\u0006N"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/trim/VideoEditTrimConfig;", "Landroid/os/Parcelable;", "Landroid/net/Uri;", "sourceUri", "", "exportFilePath", "", "exportWidthPx", "exportHeightPx", "cropWidthPx", "cropHeightPx", "", "maxTrimMs", "minTrimMs", "exportFps", "", "rejectGif", "packSourceProfile", "scaleTo720p", "<init>", "(Landroid/net/Uri;Ljava/lang/String;IIIIJJIZZZ)V", "describeContents", "()I", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "component1", "()Landroid/net/Uri;", "component2", "()Ljava/lang/String;", "component3", "component4", "component5", "component6", "component7", "()J", "component8", "component9", "component10", "()Z", "component11", "component12", "copy", "(Landroid/net/Uri;Ljava/lang/String;IIIIJJIZZZ)Lcom/heytap/health/watchface/business/creation/category/template/trim/VideoEditTrimConfig;", "toString", "hashCode", "", Vo2MaxRecord.MeasurementMethod.OTHER, "equals", "(Ljava/lang/Object;)Z", "Landroid/net/Uri;", "getSourceUri", "Ljava/lang/String;", "getExportFilePath", "I", "getExportWidthPx", "getExportHeightPx", "getCropWidthPx", "getCropHeightPx", "J", "getMaxTrimMs", "getMinTrimMs", "getExportFps", "Z", "getRejectGif", "getPackSourceProfile", "getScaleTo720p", "getRequiresResultUri", "requiresResultUri", "getHasCrop", "hasCrop", "getHasExportResolution", "hasExportResolution", "Companion", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final /* data */ class VideoEditTrimConfig implements Parcelable {
    public static final int DEFAULT_EXPORT_FPS = 24;
    public static final long DEFAULT_MAX_TRIM_MS = 5000;
    public static final long DEFAULT_MIN_TRIM_MS = 1000;
    private final int cropHeightPx;
    private final int cropWidthPx;

    @Nullable
    private final String exportFilePath;
    private final int exportFps;
    private final int exportHeightPx;
    private final int exportWidthPx;
    private final long maxTrimMs;
    private final long minTrimMs;
    private final boolean packSourceProfile;
    private final boolean rejectGif;
    private final boolean scaleTo720p;

    @NotNull
    private final Uri sourceUri;
    public static final int $stable = 8;

    @NotNull
    public static final Parcelable.Creator<VideoEditTrimConfig> CREATOR = new b();

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class b implements Parcelable.Creator<VideoEditTrimConfig> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final VideoEditTrimConfig createFromParcel(Parcel parcel) {
            boolean z;
            boolean z2;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            Uri uri = (Uri) parcel.readParcelable(VideoEditTrimConfig.class.getClassLoader());
            String string = parcel.readString();
            int i = parcel.readInt();
            int i2 = parcel.readInt();
            int i3 = parcel.readInt();
            int i4 = parcel.readInt();
            long j = parcel.readLong();
            long j2 = parcel.readLong();
            int i5 = parcel.readInt();
            boolean z3 = false;
            boolean z4 = true;
            if (parcel.readInt() != 0) {
                z = false;
                z3 = true;
            } else {
                z = false;
            }
            if (parcel.readInt() != 0) {
                z2 = true;
            } else {
                z2 = true;
                z4 = z;
            }
            if (parcel.readInt() == 0) {
                z2 = z;
            }
            return new VideoEditTrimConfig(uri, string, i, i2, i3, i4, j, j2, i5, z3, z4, z2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public final VideoEditTrimConfig[] newArray(int i) {
            return new VideoEditTrimConfig[i];
        }
    }

    public VideoEditTrimConfig(@NotNull Uri sourceUri, @Nullable String str, int i, int i2, int i3, int i4, long j, long j2, int i5, boolean z, boolean z2, boolean z3) {
        Intrinsics.checkNotNullParameter(sourceUri, "sourceUri");
        this.sourceUri = sourceUri;
        this.exportFilePath = str;
        this.exportWidthPx = i;
        this.exportHeightPx = i2;
        this.cropWidthPx = i3;
        this.cropHeightPx = i4;
        this.maxTrimMs = j;
        this.minTrimMs = j2;
        this.exportFps = i5;
        this.rejectGif = z;
        this.packSourceProfile = z2;
        this.scaleTo720p = z3;
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final Uri getSourceUri() {
        return this.sourceUri;
    }

    /* renamed from: component10, reason: from getter */
    public final boolean getRejectGif() {
        return this.rejectGif;
    }

    /* renamed from: component11, reason: from getter */
    public final boolean getPackSourceProfile() {
        return this.packSourceProfile;
    }

    /* renamed from: component12, reason: from getter */
    public final boolean getScaleTo720p() {
        return this.scaleTo720p;
    }

    @Nullable
    /* renamed from: component2, reason: from getter */
    public final String getExportFilePath() {
        return this.exportFilePath;
    }

    /* renamed from: component3, reason: from getter */
    public final int getExportWidthPx() {
        return this.exportWidthPx;
    }

    /* renamed from: component4, reason: from getter */
    public final int getExportHeightPx() {
        return this.exportHeightPx;
    }

    /* renamed from: component5, reason: from getter */
    public final int getCropWidthPx() {
        return this.cropWidthPx;
    }

    /* renamed from: component6, reason: from getter */
    public final int getCropHeightPx() {
        return this.cropHeightPx;
    }

    /* renamed from: component7, reason: from getter */
    public final long getMaxTrimMs() {
        return this.maxTrimMs;
    }

    /* renamed from: component8, reason: from getter */
    public final long getMinTrimMs() {
        return this.minTrimMs;
    }

    /* renamed from: component9, reason: from getter */
    public final int getExportFps() {
        return this.exportFps;
    }

    @NotNull
    public final VideoEditTrimConfig copy(@NotNull Uri sourceUri, @Nullable String exportFilePath, int exportWidthPx, int exportHeightPx, int cropWidthPx, int cropHeightPx, long maxTrimMs, long minTrimMs, int exportFps, boolean rejectGif, boolean packSourceProfile, boolean scaleTo720p) {
        Intrinsics.checkNotNullParameter(sourceUri, "sourceUri");
        return new VideoEditTrimConfig(sourceUri, exportFilePath, exportWidthPx, exportHeightPx, cropWidthPx, cropHeightPx, maxTrimMs, minTrimMs, exportFps, rejectGif, packSourceProfile, scaleTo720p);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VideoEditTrimConfig)) {
            return false;
        }
        VideoEditTrimConfig videoEditTrimConfig = (VideoEditTrimConfig) other;
        return Intrinsics.areEqual(this.sourceUri, videoEditTrimConfig.sourceUri) && Intrinsics.areEqual(this.exportFilePath, videoEditTrimConfig.exportFilePath) && this.exportWidthPx == videoEditTrimConfig.exportWidthPx && this.exportHeightPx == videoEditTrimConfig.exportHeightPx && this.cropWidthPx == videoEditTrimConfig.cropWidthPx && this.cropHeightPx == videoEditTrimConfig.cropHeightPx && this.maxTrimMs == videoEditTrimConfig.maxTrimMs && this.minTrimMs == videoEditTrimConfig.minTrimMs && this.exportFps == videoEditTrimConfig.exportFps && this.rejectGif == videoEditTrimConfig.rejectGif && this.packSourceProfile == videoEditTrimConfig.packSourceProfile && this.scaleTo720p == videoEditTrimConfig.scaleTo720p;
    }

    public final int getCropHeightPx() {
        return this.cropHeightPx;
    }

    public final int getCropWidthPx() {
        return this.cropWidthPx;
    }

    @Nullable
    public final String getExportFilePath() {
        return this.exportFilePath;
    }

    public final int getExportFps() {
        return this.exportFps;
    }

    public final int getExportHeightPx() {
        return this.exportHeightPx;
    }

    public final int getExportWidthPx() {
        return this.exportWidthPx;
    }

    public final boolean getHasCrop() {
        return this.cropWidthPx > 0 && this.cropHeightPx > 0;
    }

    public final boolean getHasExportResolution() {
        return this.exportWidthPx > 0 && this.exportHeightPx > 0;
    }

    public final long getMaxTrimMs() {
        return this.maxTrimMs;
    }

    public final long getMinTrimMs() {
        return this.minTrimMs;
    }

    public final boolean getPackSourceProfile() {
        return this.packSourceProfile;
    }

    public final boolean getRejectGif() {
        return this.rejectGif;
    }

    public final boolean getRequiresResultUri() {
        String str = this.exportFilePath;
        return !(str == null || StringsKt.isBlank(str));
    }

    public final boolean getScaleTo720p() {
        return this.scaleTo720p;
    }

    @NotNull
    public final Uri getSourceUri() {
        return this.sourceUri;
    }

    public int hashCode() {
        int iHashCode = this.sourceUri.hashCode() * 31;
        String str = this.exportFilePath;
        return ((((((((((((((((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Integer.hashCode(this.exportWidthPx)) * 31) + Integer.hashCode(this.exportHeightPx)) * 31) + Integer.hashCode(this.cropWidthPx)) * 31) + Integer.hashCode(this.cropHeightPx)) * 31) + Long.hashCode(this.maxTrimMs)) * 31) + Long.hashCode(this.minTrimMs)) * 31) + Integer.hashCode(this.exportFps)) * 31) + Boolean.hashCode(this.rejectGif)) * 31) + Boolean.hashCode(this.packSourceProfile)) * 31) + Boolean.hashCode(this.scaleTo720p);
    }

    @NotNull
    public String toString() {
        return "VideoEditTrimConfig(sourceUri=" + this.sourceUri + ", exportFilePath=" + this.exportFilePath + ", exportWidthPx=" + this.exportWidthPx + ", exportHeightPx=" + this.exportHeightPx + ", cropWidthPx=" + this.cropWidthPx + ", cropHeightPx=" + this.cropHeightPx + ", maxTrimMs=" + this.maxTrimMs + ", minTrimMs=" + this.minTrimMs + ", exportFps=" + this.exportFps + ", rejectGif=" + this.rejectGif + ", packSourceProfile=" + this.packSourceProfile + ", scaleTo720p=" + this.scaleTo720p + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeParcelable(this.sourceUri, flags);
        dest.writeString(this.exportFilePath);
        dest.writeInt(this.exportWidthPx);
        dest.writeInt(this.exportHeightPx);
        dest.writeInt(this.cropWidthPx);
        dest.writeInt(this.cropHeightPx);
        dest.writeLong(this.maxTrimMs);
        dest.writeLong(this.minTrimMs);
        dest.writeInt(this.exportFps);
        dest.writeInt(this.rejectGif ? 1 : 0);
        dest.writeInt(this.packSourceProfile ? 1 : 0);
        dest.writeInt(this.scaleTo720p ? 1 : 0);
    }

    public /* synthetic */ VideoEditTrimConfig(Uri uri, String str, int i, int i2, int i3, int i4, long j, long j2, int i5, boolean z, boolean z2, boolean z3, int i6, DefaultConstructorMarker defaultConstructorMarker) {
        this(uri, (i6 & 2) != 0 ? null : str, (i6 & 4) != 0 ? 0 : i, (i6 & 8) != 0 ? 0 : i2, (i6 & 16) != 0 ? 0 : i3, (i6 & 32) != 0 ? 0 : i4, (i6 & 64) != 0 ? 5000L : j, (i6 & 128) != 0 ? 1000L : j2, (i6 & 256) != 0 ? 24 : i5, (i6 & 512) != 0 ? false : z, (i6 & 1024) != 0 ? false : z2, (i6 & 2048) != 0 ? false : z3);
    }
}
