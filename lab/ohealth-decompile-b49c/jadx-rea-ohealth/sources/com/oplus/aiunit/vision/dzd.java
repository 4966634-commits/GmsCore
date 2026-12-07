package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.net.Uri;
import android.view.View;
import androidx.exifinterface.media.ExifInterface;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.health.video.api.DepthOverlayExportTrack;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0006\u0005\f\r\u000e\u000f\tB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0007\u001a\u00020\u00048&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\u000b\u001a\u00020\b8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\n\u0082\u0001\u0005\u0010\u0011\u0012\u0013\u0014¨\u0006\u0015"}, d2 = {"Lcom/oplus/aiunit/vision/dzd;", "", "<init>", "()V", "", "b", "()Z", "includeInExport", "Lcom/heytap/health/video/api/DepthOverlayExportTrack;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()Lcom/heytap/health/video/api/DepthOverlayExportTrack;", "exportTrack", "e", "d", "c", "f", "Lcom/oplus/aiunit/vision/dzd$a;", "Lcom/oplus/aiunit/vision/dzd$b;", "Lcom/oplus/aiunit/vision/dzd$c;", "Lcom/oplus/aiunit/vision/dzd$d;", "Lcom/oplus/aiunit/vision/dzd$f;", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public abstract class dzd {

    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bHÖ\u0003¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u0012\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0016\u001a\u00020\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0007R\u001a\u0010\u001b\u001a\u00020\u00178\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0018\u0010\u001aR\u001a\u0010\u001e\u001a\u00020\n8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u001c\u001a\u0004\b\u0013\u0010\u001dR\u001a\u0010\"\u001a\u00020\u001f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0010\u0010 \u001a\u0004\b\u000e\u0010!¨\u0006#"}, d2 = {"Lcom/oplus/aiunit/vision/dzd$d;", "Lcom/oplus/aiunit/vision/dzd;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", "Landroid/net/Uri;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Landroid/net/Uri;", "e", "()Landroid/net/Uri;", "uri", "b", "I", "d", "layerZ", "", "c", UserInfo.SEX_FEMALE, "()F", "alpha", "Z", "()Z", "includeInExport", "Lcom/heytap/health/video/api/DepthOverlayExportTrack;", "Lcom/heytap/health/video/api/DepthOverlayExportTrack;", "()Lcom/heytap/health/video/api/DepthOverlayExportTrack;", "exportTrack", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.oplus.aiunit.vision.dzd$d, reason: from toString */
    public static final /* data */ class PlainVideo extends dzd {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final Uri uri;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final int layerZ;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final float alpha;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final boolean includeInExport;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        @NotNull
        public final DepthOverlayExportTrack exportTrack;

        @Override // com.oplus.aiunit.vision.dzd
        @NotNull
        /* renamed from: a, reason: from getter */
        public DepthOverlayExportTrack getExportTrack() {
            return this.exportTrack;
        }

        @Override // com.oplus.aiunit.vision.dzd
        /* renamed from: b, reason: from getter */
        public boolean getIncludeInExport() {
            return this.includeInExport;
        }

        /* renamed from: c, reason: from getter */
        public float getAlpha() {
            return this.alpha;
        }

        /* renamed from: d, reason: from getter */
        public int getLayerZ() {
            return this.layerZ;
        }

        @NotNull
        /* renamed from: e, reason: from getter */
        public final Uri getUri() {
            return this.uri;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PlainVideo)) {
                return false;
            }
            PlainVideo plainVideo = (PlainVideo) other;
            return Intrinsics.areEqual(this.uri, plainVideo.uri) && this.layerZ == plainVideo.layerZ && Float.compare(this.alpha, plainVideo.alpha) == 0 && this.includeInExport == plainVideo.includeInExport && this.exportTrack == plainVideo.exportTrack;
        }

        public int hashCode() {
            return (((((((this.uri.hashCode() * 31) + Integer.hashCode(this.layerZ)) * 31) + Float.hashCode(this.alpha)) * 31) + Boolean.hashCode(this.includeInExport)) * 31) + this.exportTrack.hashCode();
        }

        @NotNull
        public String toString() {
            return "PlainVideo(uri=" + this.uri + ", layerZ=" + this.layerZ + ", alpha=" + this.alpha + ", includeInExport=" + this.includeInExport + ", exportTrack=" + this.exportTrack + ")";
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\rR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0013\u001a\u0004\b\u0015\u0010\rR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0013\u001a\u0004\b\u0016\u0010\rR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0013\u001a\u0004\b\u0012\u0010\r¨\u0006\u0017"}, d2 = {"Lcom/oplus/aiunit/vision/dzd$e;", "", "", "leftPx", "topPx", "widthPx", "heightPx", "<init>", "(IIII)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "I", "b", "c", "d", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.oplus.aiunit.vision.dzd$e, reason: from toString */
    public static final /* data */ class RectLayout {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final int leftPx;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final int topPx;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final int widthPx;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final int heightPx;

        public RectLayout(int i, int i2, int i3, int i4) {
            this.leftPx = i;
            this.topPx = i2;
            this.widthPx = i3;
            this.heightPx = i4;
        }

        /* renamed from: a, reason: from getter */
        public final int getHeightPx() {
            return this.heightPx;
        }

        /* renamed from: b, reason: from getter */
        public final int getLeftPx() {
            return this.leftPx;
        }

        /* renamed from: c, reason: from getter */
        public final int getTopPx() {
            return this.topPx;
        }

        /* renamed from: d, reason: from getter */
        public final int getWidthPx() {
            return this.widthPx;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof RectLayout)) {
                return false;
            }
            RectLayout rectLayout = (RectLayout) other;
            return this.leftPx == rectLayout.leftPx && this.topPx == rectLayout.topPx && this.widthPx == rectLayout.widthPx && this.heightPx == rectLayout.heightPx;
        }

        public int hashCode() {
            return (((((Integer.hashCode(this.leftPx) * 31) + Integer.hashCode(this.topPx)) * 31) + Integer.hashCode(this.widthPx)) * 31) + Integer.hashCode(this.heightPx);
        }

        @NotNull
        public String toString() {
            return "RectLayout(leftPx=" + this.leftPx + ", topPx=" + this.topPx + ", widthPx=" + this.widthPx + ", heightPx=" + this.heightPx + ")";
        }
    }

    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bHÖ\u0003¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u0012\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0018\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u001b\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0015\u001a\u0004\b\u001a\u0010\u0017R\u001a\u0010\u001e\u001a\u00020\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001c\u0010\u0007R\u001a\u0010\u001f\u001a\u00020\u00138\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u0015\u001a\u0004\b\u0019\u0010\u0017R\u001a\u0010\"\u001a\u00020\n8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0016\u0010 \u001a\u0004\b\u0014\u0010!R\u001a\u0010&\u001a\u00020#8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0010\u0010$\u001a\u0004\b\u000e\u0010%¨\u0006'"}, d2 = {"Lcom/oplus/aiunit/vision/dzd$f;", "Lcom/oplus/aiunit/vision/dzd;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", "Landroid/net/Uri;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Landroid/net/Uri;", "g", "()Landroid/net/Uri;", "uri", "", "b", UserInfo.SEX_FEMALE, "f", "()F", "maskThreshold", "c", "e", "maskSoftness", "d", "I", "layerZ", "alpha", "Z", "()Z", "includeInExport", "Lcom/heytap/health/video/api/DepthOverlayExportTrack;", "Lcom/heytap/health/video/api/DepthOverlayExportTrack;", "()Lcom/heytap/health/video/api/DepthOverlayExportTrack;", "exportTrack", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.oplus.aiunit.vision.dzd$f, reason: from toString */
    public static final /* data */ class SplitPortraitVideo extends dzd {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final Uri uri;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final float maskThreshold;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final float maskSoftness;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final int layerZ;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public final float alpha;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        public final boolean includeInExport;

        /* renamed from: g, reason: from kotlin metadata and from toString */
        @NotNull
        public final DepthOverlayExportTrack exportTrack;

        @Override // com.oplus.aiunit.vision.dzd
        @NotNull
        /* renamed from: a, reason: from getter */
        public DepthOverlayExportTrack getExportTrack() {
            return this.exportTrack;
        }

        @Override // com.oplus.aiunit.vision.dzd
        /* renamed from: b, reason: from getter */
        public boolean getIncludeInExport() {
            return this.includeInExport;
        }

        /* renamed from: c, reason: from getter */
        public float getAlpha() {
            return this.alpha;
        }

        /* renamed from: d, reason: from getter */
        public int getLayerZ() {
            return this.layerZ;
        }

        /* renamed from: e, reason: from getter */
        public final float getMaskSoftness() {
            return this.maskSoftness;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SplitPortraitVideo)) {
                return false;
            }
            SplitPortraitVideo splitPortraitVideo = (SplitPortraitVideo) other;
            return Intrinsics.areEqual(this.uri, splitPortraitVideo.uri) && Float.compare(this.maskThreshold, splitPortraitVideo.maskThreshold) == 0 && Float.compare(this.maskSoftness, splitPortraitVideo.maskSoftness) == 0 && this.layerZ == splitPortraitVideo.layerZ && Float.compare(this.alpha, splitPortraitVideo.alpha) == 0 && this.includeInExport == splitPortraitVideo.includeInExport && this.exportTrack == splitPortraitVideo.exportTrack;
        }

        /* renamed from: f, reason: from getter */
        public final float getMaskThreshold() {
            return this.maskThreshold;
        }

        @NotNull
        /* renamed from: g, reason: from getter */
        public final Uri getUri() {
            return this.uri;
        }

        public int hashCode() {
            return (((((((((((this.uri.hashCode() * 31) + Float.hashCode(this.maskThreshold)) * 31) + Float.hashCode(this.maskSoftness)) * 31) + Integer.hashCode(this.layerZ)) * 31) + Float.hashCode(this.alpha)) * 31) + Boolean.hashCode(this.includeInExport)) * 31) + this.exportTrack.hashCode();
        }

        @NotNull
        public String toString() {
            return "SplitPortraitVideo(uri=" + this.uri + ", maskThreshold=" + this.maskThreshold + ", maskSoftness=" + this.maskSoftness + ", layerZ=" + this.layerZ + ", alpha=" + this.alpha + ", includeInExport=" + this.includeInExport + ", exportTrack=" + this.exportTrack + ")";
        }
    }

    public /* synthetic */ dzd(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    @NotNull
    /* renamed from: a */
    public abstract DepthOverlayExportTrack getExportTrack();

    /* renamed from: b */
    public abstract boolean getIncludeInExport();

    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u0013\b\u0086\b\u0018\u00002\u00020\u0001BA\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\n\u001a\u00020\b\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\b2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u0013R\u001a\u0010\u0007\u001a\u00020\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b\u001f\u0010!R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u001e\u0010\"\u001a\u0004\b#\u0010$R\u001a\u0010\n\u001a\u00020\b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b#\u0010\"\u001a\u0004\b\u001c\u0010$R\u001a\u0010\f\u001a\u00020\u000b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001a\u0010%\u001a\u0004\b\u0018\u0010&¨\u0006'"}, d2 = {"Lcom/oplus/aiunit/vision/dzd$a;", "Lcom/oplus/aiunit/vision/dzd;", "Landroid/view/View;", "view", "", "layerZ", "", "alpha", "", "replaceAll", "includeInExport", "Lcom/heytap/health/video/api/DepthOverlayExportTrack;", "exportTrack", "<init>", "(Landroid/view/View;IFZZLcom/heytap/health/video/api/DepthOverlayExportTrack;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", Vo2MaxRecord.MeasurementMethod.OTHER, "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Landroid/view/View;", "f", "()Landroid/view/View;", "b", "I", "d", "c", UserInfo.SEX_FEMALE, "()F", "Z", "e", "()Z", "Lcom/heytap/health/video/api/DepthOverlayExportTrack;", "()Lcom/heytap/health/video/api/DepthOverlayExportTrack;", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.oplus.aiunit.vision.dzd$a, reason: from toString */
    public static final /* data */ class CustomView extends dzd {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final View view;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final int layerZ;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final float alpha;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final boolean replaceAll;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public final boolean includeInExport;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        @NotNull
        public final DepthOverlayExportTrack exportTrack;

        public /* synthetic */ CustomView(View view, int i, float f, boolean z, boolean z2, DepthOverlayExportTrack depthOverlayExportTrack, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(view, (i2 & 2) != 0 ? 0 : i, (i2 & 4) != 0 ? 1.0f : f, (i2 & 8) != 0 ? false : z, (i2 & 16) != 0 ? true : z2, (i2 & 32) != 0 ? DepthOverlayExportTrack.FOREGROUND : depthOverlayExportTrack);
        }

        @Override // com.oplus.aiunit.vision.dzd
        @NotNull
        /* renamed from: a, reason: from getter */
        public DepthOverlayExportTrack getExportTrack() {
            return this.exportTrack;
        }

        @Override // com.oplus.aiunit.vision.dzd
        /* renamed from: b, reason: from getter */
        public boolean getIncludeInExport() {
            return this.includeInExport;
        }

        /* renamed from: c, reason: from getter */
        public float getAlpha() {
            return this.alpha;
        }

        /* renamed from: d, reason: from getter */
        public int getLayerZ() {
            return this.layerZ;
        }

        /* renamed from: e, reason: from getter */
        public final boolean getReplaceAll() {
            return this.replaceAll;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CustomView)) {
                return false;
            }
            CustomView customView = (CustomView) other;
            return Intrinsics.areEqual(this.view, customView.view) && this.layerZ == customView.layerZ && Float.compare(this.alpha, customView.alpha) == 0 && this.replaceAll == customView.replaceAll && this.includeInExport == customView.includeInExport && this.exportTrack == customView.exportTrack;
        }

        @NotNull
        /* renamed from: f, reason: from getter */
        public final View getView() {
            return this.view;
        }

        public int hashCode() {
            return (((((((((this.view.hashCode() * 31) + Integer.hashCode(this.layerZ)) * 31) + Float.hashCode(this.alpha)) * 31) + Boolean.hashCode(this.replaceAll)) * 31) + Boolean.hashCode(this.includeInExport)) * 31) + this.exportTrack.hashCode();
        }

        @NotNull
        public String toString() {
            return "CustomView(view=" + this.view + ", layerZ=" + this.layerZ + ", alpha=" + this.alpha + ", replaceAll=" + this.replaceAll + ", includeInExport=" + this.includeInExport + ", exportTrack=" + this.exportTrack + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public CustomView(@NotNull View view, int i, float f, boolean z, boolean z2, @NotNull DepthOverlayExportTrack exportTrack) {
            super(null);
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(exportTrack, "exportTrack");
            this.view = view;
            this.layerZ = i;
            this.alpha = f;
            this.replaceAll = z;
            this.includeInExport = z2;
            this.exportTrack = exportTrack;
        }
    }

    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u0015\b\u0086\b\u0018\u00002\u00020\u0001BC\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0017\u001a\u00020\b2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010\u0014R\u001a\u0010\u0007\u001a\u00020\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b \u0010\"R\u001a\u0010\t\u001a\u00020\b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001f\u0010#\u001a\u0004\b\u001d\u0010$R\u001a\u0010\u000b\u001a\u00020\n8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b\u0019\u0010'R\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b\u001b\u0010(\u001a\u0004\b%\u0010)¨\u0006*"}, d2 = {"Lcom/oplus/aiunit/vision/dzd$b;", "Lcom/oplus/aiunit/vision/dzd;", "Landroid/net/Uri;", "uri", "", "layerZ", "", "alpha", "", "includeInExport", "Lcom/heytap/health/video/api/DepthOverlayExportTrack;", "exportTrack", "Lcom/oplus/aiunit/vision/dzd$e;", TtmlNode.TAG_LAYOUT, "<init>", "(Landroid/net/Uri;IFZLcom/heytap/health/video/api/DepthOverlayExportTrack;Lcom/oplus/aiunit/vision/dzd$e;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", Vo2MaxRecord.MeasurementMethod.OTHER, "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Landroid/net/Uri;", "f", "()Landroid/net/Uri;", "b", "I", "d", "c", UserInfo.SEX_FEMALE, "()F", "Z", "()Z", "e", "Lcom/heytap/health/video/api/DepthOverlayExportTrack;", "()Lcom/heytap/health/video/api/DepthOverlayExportTrack;", "Lcom/oplus/aiunit/vision/dzd$e;", "()Lcom/oplus/aiunit/vision/dzd$e;", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.oplus.aiunit.vision.dzd$b, reason: from toString */
    public static final /* data */ class Image extends dzd {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final Uri uri;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final int layerZ;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final float alpha;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final boolean includeInExport;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        @NotNull
        public final DepthOverlayExportTrack exportTrack;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        @Nullable
        public final RectLayout layout;

        public /* synthetic */ Image(Uri uri, int i, float f, boolean z, DepthOverlayExportTrack depthOverlayExportTrack, RectLayout rectLayout, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(uri, (i2 & 2) != 0 ? 11 : i, (i2 & 4) != 0 ? 1.0f : f, (i2 & 8) != 0 ? true : z, (i2 & 16) != 0 ? DepthOverlayExportTrack.FOREGROUND : depthOverlayExportTrack, (i2 & 32) != 0 ? null : rectLayout);
        }

        @Override // com.oplus.aiunit.vision.dzd
        @NotNull
        /* renamed from: a, reason: from getter */
        public DepthOverlayExportTrack getExportTrack() {
            return this.exportTrack;
        }

        @Override // com.oplus.aiunit.vision.dzd
        /* renamed from: b, reason: from getter */
        public boolean getIncludeInExport() {
            return this.includeInExport;
        }

        /* renamed from: c, reason: from getter */
        public float getAlpha() {
            return this.alpha;
        }

        /* renamed from: d, reason: from getter */
        public int getLayerZ() {
            return this.layerZ;
        }

        @Nullable
        /* renamed from: e, reason: from getter */
        public final RectLayout getLayout() {
            return this.layout;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Image)) {
                return false;
            }
            Image image = (Image) other;
            return Intrinsics.areEqual(this.uri, image.uri) && this.layerZ == image.layerZ && Float.compare(this.alpha, image.alpha) == 0 && this.includeInExport == image.includeInExport && this.exportTrack == image.exportTrack && Intrinsics.areEqual(this.layout, image.layout);
        }

        @NotNull
        /* renamed from: f, reason: from getter */
        public final Uri getUri() {
            return this.uri;
        }

        public int hashCode() {
            int iHashCode = ((((((((this.uri.hashCode() * 31) + Integer.hashCode(this.layerZ)) * 31) + Float.hashCode(this.alpha)) * 31) + Boolean.hashCode(this.includeInExport)) * 31) + this.exportTrack.hashCode()) * 31;
            RectLayout rectLayout = this.layout;
            return iHashCode + (rectLayout == null ? 0 : rectLayout.hashCode());
        }

        @NotNull
        public String toString() {
            return "Image(uri=" + this.uri + ", layerZ=" + this.layerZ + ", alpha=" + this.alpha + ", includeInExport=" + this.includeInExport + ", exportTrack=" + this.exportTrack + ", layout=" + this.layout + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Image(@NotNull Uri uri, int i, float f, boolean z, @NotNull DepthOverlayExportTrack exportTrack, @Nullable RectLayout rectLayout) {
            super(null);
            Intrinsics.checkNotNullParameter(uri, "uri");
            Intrinsics.checkNotNullParameter(exportTrack, "exportTrack");
            this.uri = uri;
            this.layerZ = i;
            this.alpha = f;
            this.includeInExport = z;
            this.exportTrack = exportTrack;
            this.layout = rectLayout;
        }
    }

    public dzd() {
    }

    @Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b/\b\u0086\b\u0018\u00002\u00020\u0001B\u0087\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b\u0012\b\b\u0002\u0010\r\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u000f\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0013\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0013\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u0017\u0012\b\b\u0002\u0010\u0019\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u001a\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u001b\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u001c\u001a\u00020\u0013\u0012\b\b\u0002\u0010\u001d\u001a\u00020\u0013\u0012\b\b\u0002\u0010\u001e\u001a\u00020\u0013\u0012\b\b\u0002\u0010\u001f\u001a\u00020\u000f\u0012\b\b\u0002\u0010 \u001a\u00020\u000b\u0012\b\b\u0002\u0010!\u001a\u00020\u0013\u0012\b\b\u0002\u0010#\u001a\u00020\"¢\u0006\u0004\b$\u0010%J\u0094\u0002\u0010&\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\r\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\u000b2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0011\u001a\u00020\u000f2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0014\u001a\u00020\u00132\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0016\u001a\u00020\u00132\b\b\u0002\u0010\u0018\u001a\u00020\u00172\b\b\u0002\u0010\u0019\u001a\u00020\u000b2\b\b\u0002\u0010\u001a\u001a\u00020\u000b2\b\b\u0002\u0010\u001b\u001a\u00020\u000b2\b\b\u0002\u0010\u001c\u001a\u00020\u00132\b\b\u0002\u0010\u001d\u001a\u00020\u00132\b\b\u0002\u0010\u001e\u001a\u00020\u00132\b\b\u0002\u0010\u001f\u001a\u00020\u000f2\b\b\u0002\u0010 \u001a\u00020\u000b2\b\b\u0002\u0010!\u001a\u00020\u00132\b\b\u0002\u0010#\u001a\u00020\"HÆ\u0001¢\u0006\u0004\b&\u0010'J\u0010\u0010)\u001a\u00020(HÖ\u0001¢\u0006\u0004\b)\u0010*J\u0010\u0010+\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b+\u0010,J\u001a\u0010/\u001a\u00020\u00132\b\u0010.\u001a\u0004\u0018\u00010-HÖ\u0003¢\u0006\u0004\b/\u00100R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b3\u00104R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b7\u00108R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b&\u00109\u001a\u0004\b:\u0010;R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b<\u00109\u001a\u0004\b=\u0010;R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b>\u0010?\u001a\u0004\b@\u0010AR\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b=\u0010B\u001a\u0004\bC\u0010DR\u0017\u0010\r\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\bE\u0010B\u001a\u0004\bF\u0010DR\u0017\u0010\u000e\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\bC\u0010B\u001a\u0004\bG\u0010DR\u0017\u0010\u0010\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\bF\u0010H\u001a\u0004\bI\u0010,R\u0017\u0010\u0011\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\bG\u0010H\u001a\u0004\bJ\u0010,R\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bJ\u00102\u001a\u0004\bK\u00104R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\bI\u0010L\u001a\u0004\bM\u0010NR\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bM\u00102\u001a\u0004\bO\u00104R\u0017\u0010\u0016\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b:\u0010L\u001a\u0004\bP\u0010NR\u0017\u0010\u0018\u001a\u00020\u00178\u0006¢\u0006\f\n\u0004\bQ\u0010R\u001a\u0004\bS\u0010TR\u0017\u0010\u0019\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b7\u0010B\u001a\u0004\bU\u0010DR\u0017\u0010\u001a\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\bV\u0010B\u001a\u0004\bW\u0010DR\u0017\u0010\u001b\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\bW\u0010B\u001a\u0004\bV\u0010DR\u0017\u0010\u001c\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\bU\u0010L\u001a\u0004\bX\u0010NR\u0017\u0010\u001d\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\bX\u0010L\u001a\u0004\bE\u0010NR\u0017\u0010\u001e\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\bP\u0010L\u001a\u0004\bY\u0010NR\u001a\u0010\u001f\u001a\u00020\u000f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bO\u0010H\u001a\u0004\bQ\u0010,R\u001a\u0010 \u001a\u00020\u000b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bS\u0010B\u001a\u0004\b>\u0010DR\u001a\u0010!\u001a\u00020\u00138\u0016X\u0096\u0004¢\u0006\f\n\u0004\bY\u0010L\u001a\u0004\b5\u0010NR\u001a\u0010#\u001a\u00020\"8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bK\u0010Z\u001a\u0004\b1\u0010[¨\u0006\\"}, d2 = {"Lcom/oplus/aiunit/vision/dzd$c;", "Lcom/oplus/aiunit/vision/dzd;", "Landroid/net/Uri;", "uri", "Lcom/oplus/aiunit/vision/dzd$e;", TtmlNode.TAG_LAYOUT, "Landroid/graphics/Bitmap;", "foregroundSlotMask", "backgroundSlotMask", "Lcom/oplus/aiunit/vision/i9n;", "textureWindow", "", "contentScale", "contentTranslateX", "contentTranslateY", "", "contentViewWidth", "contentViewHeight", "portraitUri", "", "dofEnabled", "outlineFusedUri", "outlineEffectEnabled", "Lcom/oplus/aiunit/vision/dxd;", "outlineParams", "maskThreshold", "maskSoftness", "maskOutsideVideoAlpha", "opaqueInsideSlotMask", "clampPanToMask", "portraitOnlySampling", "layerZ", "alpha", "includeInExport", "Lcom/heytap/health/video/api/DepthOverlayExportTrack;", "exportTrack", "<init>", "(Landroid/net/Uri;Lcom/oplus/aiunit/vision/dzd$e;Landroid/graphics/Bitmap;Landroid/graphics/Bitmap;Lcom/oplus/aiunit/vision/i9n;FFFIILandroid/net/Uri;ZLandroid/net/Uri;ZLcom/oplus/aiunit/vision/dxd;FFFZZZIFZLcom/heytap/health/video/api/DepthOverlayExportTrack;)V", "c", "(Landroid/net/Uri;Lcom/oplus/aiunit/vision/dzd$e;Landroid/graphics/Bitmap;Landroid/graphics/Bitmap;Lcom/oplus/aiunit/vision/i9n;FFFIILandroid/net/Uri;ZLandroid/net/Uri;ZLcom/oplus/aiunit/vision/dxd;FFFZZZIFZLcom/heytap/health/video/api/DepthOverlayExportTrack;)Lcom/oplus/aiunit/vision/dzd$c;", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", Vo2MaxRecord.MeasurementMethod.OTHER, "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Landroid/net/Uri;", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "()Landroid/net/Uri;", "b", "Lcom/oplus/aiunit/vision/dzd$e;", TtmlNode.TAG_P, "()Lcom/oplus/aiunit/vision/dzd$e;", "Landroid/graphics/Bitmap;", "n", "()Landroid/graphics/Bitmap;", "d", "f", "e", "Lcom/oplus/aiunit/vision/i9n;", "z", "()Lcom/oplus/aiunit/vision/i9n;", UserInfo.SEX_FEMALE, CmcdData.STREAMING_FORMAT_HLS, "()F", "g", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "j", "I", CmcdData.STREAM_TYPE_LIVE, "k", "y", "Z", CmcdData.OBJECT_TYPE_MANIFEST, "()Z", "v", "u", "o", "Lcom/oplus/aiunit/vision/dxd;", "w", "()Lcom/oplus/aiunit/vision/dxd;", CmcdData.STREAMING_FORMAT_SS, "q", "r", "t", "x", "Lcom/heytap/health/video/api/DepthOverlayExportTrack;", "()Lcom/heytap/health/video/api/DepthOverlayExportTrack;", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.oplus.aiunit.vision.dzd$c, reason: from toString */
    public static final /* data */ class MaskedSlotVideo extends dzd {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final Uri uri;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final RectLayout layout;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @Nullable
        public final Bitmap foregroundSlotMask;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @Nullable
        public final Bitmap backgroundSlotMask;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        @Nullable
        public final TextureWindowState textureWindow;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        public final float contentScale;

        /* renamed from: g, reason: from kotlin metadata and from toString */
        public final float contentTranslateX;

        /* renamed from: h, reason: from kotlin metadata and from toString */
        public final float contentTranslateY;

        /* renamed from: i, reason: from kotlin metadata and from toString */
        public final int contentViewWidth;

        /* renamed from: j, reason: from kotlin metadata and from toString */
        public final int contentViewHeight;

        /* renamed from: k, reason: from kotlin metadata and from toString */
        @Nullable
        public final Uri portraitUri;

        /* renamed from: l, reason: from kotlin metadata and from toString */
        public final boolean dofEnabled;

        /* renamed from: m, reason: from kotlin metadata and from toString */
        @Nullable
        public final Uri outlineFusedUri;

        /* renamed from: n, reason: from kotlin metadata and from toString */
        public final boolean outlineEffectEnabled;

        /* renamed from: o, reason: from kotlin metadata and from toString */
        @NotNull
        public final OutlineMaskParams outlineParams;

        /* renamed from: p, reason: from kotlin metadata and from toString */
        public final float maskThreshold;

        /* renamed from: q, reason: from kotlin metadata and from toString */
        public final float maskSoftness;

        /* renamed from: r, reason: from kotlin metadata and from toString */
        public final float maskOutsideVideoAlpha;

        /* renamed from: s, reason: from kotlin metadata and from toString */
        public final boolean opaqueInsideSlotMask;

        /* renamed from: t, reason: from kotlin metadata and from toString */
        public final boolean clampPanToMask;

        /* renamed from: u, reason: from kotlin metadata and from toString */
        public final boolean portraitOnlySampling;

        /* renamed from: v, reason: from kotlin metadata and from toString */
        public final int layerZ;

        /* renamed from: w, reason: from kotlin metadata and from toString */
        public final float alpha;

        /* renamed from: x, reason: from kotlin metadata and from toString */
        public final boolean includeInExport;

        /* renamed from: y, reason: from kotlin metadata and from toString */
        @NotNull
        public final DepthOverlayExportTrack exportTrack;

        public /* synthetic */ MaskedSlotVideo(Uri uri, RectLayout rectLayout, Bitmap bitmap, Bitmap bitmap2, TextureWindowState textureWindowState, float f, float f2, float f3, int i, int i2, Uri uri2, boolean z, Uri uri3, boolean z2, OutlineMaskParams outlineMaskParams, float f4, float f5, float f6, boolean z3, boolean z4, boolean z5, int i3, float f7, boolean z6, DepthOverlayExportTrack depthOverlayExportTrack, int i4, DefaultConstructorMarker defaultConstructorMarker) {
            this(uri, rectLayout, (i4 & 4) != 0 ? null : bitmap, (i4 & 8) != 0 ? null : bitmap2, (i4 & 16) != 0 ? null : textureWindowState, (i4 & 32) != 0 ? 1.0f : f, (i4 & 64) != 0 ? 0.0f : f2, (i4 & 128) != 0 ? 0.0f : f3, (i4 & 256) != 0 ? 0 : i, (i4 & 512) != 0 ? 0 : i2, (i4 & 1024) != 0 ? null : uri2, (i4 & 2048) != 0 ? false : z, (i4 & 4096) != 0 ? null : uri3, (i4 & 8192) != 0 ? false : z2, (i4 & 16384) != 0 ? new OutlineMaskParams(0, 0.0f, 0.0f, 0.0f, 15, null) : outlineMaskParams, (32768 & i4) != 0 ? 0.5f : f4, (65536 & i4) != 0 ? 0.08f : f5, (131072 & i4) != 0 ? 0.0f : f6, (262144 & i4) != 0 ? false : z3, (524288 & i4) != 0 ? true : z4, (1048576 & i4) != 0 ? false : z5, (2097152 & i4) != 0 ? 11 : i3, (4194304 & i4) != 0 ? 1.0f : f7, (8388608 & i4) != 0 ? false : z6, (i4 & 16777216) != 0 ? DepthOverlayExportTrack.PREVIEW_ONLY : depthOverlayExportTrack);
        }

        public static /* synthetic */ MaskedSlotVideo d(MaskedSlotVideo maskedSlotVideo, Uri uri, RectLayout rectLayout, Bitmap bitmap, Bitmap bitmap2, TextureWindowState textureWindowState, float f, float f2, float f3, int i, int i2, Uri uri2, boolean z, Uri uri3, boolean z2, OutlineMaskParams outlineMaskParams, float f4, float f5, float f6, boolean z3, boolean z4, boolean z5, int i3, float f7, boolean z6, DepthOverlayExportTrack depthOverlayExportTrack, int i4, Object obj) {
            DepthOverlayExportTrack depthOverlayExportTrack2;
            boolean z7;
            Uri uri4 = (i4 & 1) != 0 ? maskedSlotVideo.uri : uri;
            RectLayout rectLayout2 = (i4 & 2) != 0 ? maskedSlotVideo.layout : rectLayout;
            Bitmap bitmap3 = (i4 & 4) != 0 ? maskedSlotVideo.foregroundSlotMask : bitmap;
            Bitmap bitmap4 = (i4 & 8) != 0 ? maskedSlotVideo.backgroundSlotMask : bitmap2;
            TextureWindowState textureWindowState2 = (i4 & 16) != 0 ? maskedSlotVideo.textureWindow : textureWindowState;
            float f8 = (i4 & 32) != 0 ? maskedSlotVideo.contentScale : f;
            float f9 = (i4 & 64) != 0 ? maskedSlotVideo.contentTranslateX : f2;
            float f10 = (i4 & 128) != 0 ? maskedSlotVideo.contentTranslateY : f3;
            int i5 = (i4 & 256) != 0 ? maskedSlotVideo.contentViewWidth : i;
            int i6 = (i4 & 512) != 0 ? maskedSlotVideo.contentViewHeight : i2;
            Uri uri5 = (i4 & 1024) != 0 ? maskedSlotVideo.portraitUri : uri2;
            boolean z8 = (i4 & 2048) != 0 ? maskedSlotVideo.dofEnabled : z;
            Uri uri6 = (i4 & 4096) != 0 ? maskedSlotVideo.outlineFusedUri : uri3;
            boolean z9 = (i4 & 8192) != 0 ? maskedSlotVideo.outlineEffectEnabled : z2;
            Uri uri7 = uri4;
            OutlineMaskParams outlineMaskParams2 = (i4 & 16384) != 0 ? maskedSlotVideo.outlineParams : outlineMaskParams;
            float f11 = (i4 & 32768) != 0 ? maskedSlotVideo.maskThreshold : f4;
            float f12 = (i4 & 65536) != 0 ? maskedSlotVideo.maskSoftness : f5;
            float f13 = (i4 & 131072) != 0 ? maskedSlotVideo.maskOutsideVideoAlpha : f6;
            boolean z10 = (i4 & 262144) != 0 ? maskedSlotVideo.opaqueInsideSlotMask : z3;
            boolean z11 = (i4 & 524288) != 0 ? maskedSlotVideo.clampPanToMask : z4;
            boolean z12 = (i4 & 1048576) != 0 ? maskedSlotVideo.portraitOnlySampling : z5;
            int i7 = (i4 & 2097152) != 0 ? maskedSlotVideo.layerZ : i3;
            float f14 = (i4 & 4194304) != 0 ? maskedSlotVideo.alpha : f7;
            boolean z13 = (i4 & 8388608) != 0 ? maskedSlotVideo.includeInExport : z6;
            if ((i4 & 16777216) != 0) {
                z7 = z13;
                depthOverlayExportTrack2 = maskedSlotVideo.exportTrack;
            } else {
                depthOverlayExportTrack2 = depthOverlayExportTrack;
                z7 = z13;
            }
            return maskedSlotVideo.c(uri7, rectLayout2, bitmap3, bitmap4, textureWindowState2, f8, f9, f10, i5, i6, uri5, z8, uri6, z9, outlineMaskParams2, f11, f12, f13, z10, z11, z12, i7, f14, z7, depthOverlayExportTrack2);
        }

        @NotNull
        /* renamed from: A, reason: from getter */
        public final Uri getUri() {
            return this.uri;
        }

        @Override // com.oplus.aiunit.vision.dzd
        @NotNull
        /* renamed from: a, reason: from getter */
        public DepthOverlayExportTrack getExportTrack() {
            return this.exportTrack;
        }

        @Override // com.oplus.aiunit.vision.dzd
        /* renamed from: b, reason: from getter */
        public boolean getIncludeInExport() {
            return this.includeInExport;
        }

        @NotNull
        public final MaskedSlotVideo c(@NotNull Uri uri, @NotNull RectLayout layout, @Nullable Bitmap foregroundSlotMask, @Nullable Bitmap backgroundSlotMask, @Nullable TextureWindowState textureWindow, float contentScale, float contentTranslateX, float contentTranslateY, int contentViewWidth, int contentViewHeight, @Nullable Uri portraitUri, boolean dofEnabled, @Nullable Uri outlineFusedUri, boolean outlineEffectEnabled, @NotNull OutlineMaskParams outlineParams, float maskThreshold, float maskSoftness, float maskOutsideVideoAlpha, boolean opaqueInsideSlotMask, boolean clampPanToMask, boolean portraitOnlySampling, int layerZ, float alpha, boolean includeInExport, @NotNull DepthOverlayExportTrack exportTrack) {
            Intrinsics.checkNotNullParameter(uri, "uri");
            Intrinsics.checkNotNullParameter(layout, "layout");
            Intrinsics.checkNotNullParameter(outlineParams, "outlineParams");
            Intrinsics.checkNotNullParameter(exportTrack, "exportTrack");
            return new MaskedSlotVideo(uri, layout, foregroundSlotMask, backgroundSlotMask, textureWindow, contentScale, contentTranslateX, contentTranslateY, contentViewWidth, contentViewHeight, portraitUri, dofEnabled, outlineFusedUri, outlineEffectEnabled, outlineParams, maskThreshold, maskSoftness, maskOutsideVideoAlpha, opaqueInsideSlotMask, clampPanToMask, portraitOnlySampling, layerZ, alpha, includeInExport, exportTrack);
        }

        /* renamed from: e, reason: from getter */
        public float getAlpha() {
            return this.alpha;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof MaskedSlotVideo)) {
                return false;
            }
            MaskedSlotVideo maskedSlotVideo = (MaskedSlotVideo) other;
            return Intrinsics.areEqual(this.uri, maskedSlotVideo.uri) && Intrinsics.areEqual(this.layout, maskedSlotVideo.layout) && Intrinsics.areEqual(this.foregroundSlotMask, maskedSlotVideo.foregroundSlotMask) && Intrinsics.areEqual(this.backgroundSlotMask, maskedSlotVideo.backgroundSlotMask) && Intrinsics.areEqual(this.textureWindow, maskedSlotVideo.textureWindow) && Float.compare(this.contentScale, maskedSlotVideo.contentScale) == 0 && Float.compare(this.contentTranslateX, maskedSlotVideo.contentTranslateX) == 0 && Float.compare(this.contentTranslateY, maskedSlotVideo.contentTranslateY) == 0 && this.contentViewWidth == maskedSlotVideo.contentViewWidth && this.contentViewHeight == maskedSlotVideo.contentViewHeight && Intrinsics.areEqual(this.portraitUri, maskedSlotVideo.portraitUri) && this.dofEnabled == maskedSlotVideo.dofEnabled && Intrinsics.areEqual(this.outlineFusedUri, maskedSlotVideo.outlineFusedUri) && this.outlineEffectEnabled == maskedSlotVideo.outlineEffectEnabled && Intrinsics.areEqual(this.outlineParams, maskedSlotVideo.outlineParams) && Float.compare(this.maskThreshold, maskedSlotVideo.maskThreshold) == 0 && Float.compare(this.maskSoftness, maskedSlotVideo.maskSoftness) == 0 && Float.compare(this.maskOutsideVideoAlpha, maskedSlotVideo.maskOutsideVideoAlpha) == 0 && this.opaqueInsideSlotMask == maskedSlotVideo.opaqueInsideSlotMask && this.clampPanToMask == maskedSlotVideo.clampPanToMask && this.portraitOnlySampling == maskedSlotVideo.portraitOnlySampling && this.layerZ == maskedSlotVideo.layerZ && Float.compare(this.alpha, maskedSlotVideo.alpha) == 0 && this.includeInExport == maskedSlotVideo.includeInExport && this.exportTrack == maskedSlotVideo.exportTrack;
        }

        @Nullable
        /* renamed from: f, reason: from getter */
        public final Bitmap getBackgroundSlotMask() {
            return this.backgroundSlotMask;
        }

        /* renamed from: g, reason: from getter */
        public final boolean getClampPanToMask() {
            return this.clampPanToMask;
        }

        /* renamed from: h, reason: from getter */
        public final float getContentScale() {
            return this.contentScale;
        }

        public int hashCode() {
            int iHashCode = ((this.uri.hashCode() * 31) + this.layout.hashCode()) * 31;
            Bitmap bitmap = this.foregroundSlotMask;
            int iHashCode2 = (iHashCode + (bitmap == null ? 0 : bitmap.hashCode())) * 31;
            Bitmap bitmap2 = this.backgroundSlotMask;
            int iHashCode3 = (iHashCode2 + (bitmap2 == null ? 0 : bitmap2.hashCode())) * 31;
            TextureWindowState textureWindowState = this.textureWindow;
            int iHashCode4 = (((((((((((iHashCode3 + (textureWindowState == null ? 0 : textureWindowState.hashCode())) * 31) + Float.hashCode(this.contentScale)) * 31) + Float.hashCode(this.contentTranslateX)) * 31) + Float.hashCode(this.contentTranslateY)) * 31) + Integer.hashCode(this.contentViewWidth)) * 31) + Integer.hashCode(this.contentViewHeight)) * 31;
            Uri uri = this.portraitUri;
            int iHashCode5 = (((iHashCode4 + (uri == null ? 0 : uri.hashCode())) * 31) + Boolean.hashCode(this.dofEnabled)) * 31;
            Uri uri2 = this.outlineFusedUri;
            return ((((((((((((((((((((((((iHashCode5 + (uri2 != null ? uri2.hashCode() : 0)) * 31) + Boolean.hashCode(this.outlineEffectEnabled)) * 31) + this.outlineParams.hashCode()) * 31) + Float.hashCode(this.maskThreshold)) * 31) + Float.hashCode(this.maskSoftness)) * 31) + Float.hashCode(this.maskOutsideVideoAlpha)) * 31) + Boolean.hashCode(this.opaqueInsideSlotMask)) * 31) + Boolean.hashCode(this.clampPanToMask)) * 31) + Boolean.hashCode(this.portraitOnlySampling)) * 31) + Integer.hashCode(this.layerZ)) * 31) + Float.hashCode(this.alpha)) * 31) + Boolean.hashCode(this.includeInExport)) * 31) + this.exportTrack.hashCode();
        }

        /* renamed from: i, reason: from getter */
        public final float getContentTranslateX() {
            return this.contentTranslateX;
        }

        /* renamed from: j, reason: from getter */
        public final float getContentTranslateY() {
            return this.contentTranslateY;
        }

        /* renamed from: k, reason: from getter */
        public final int getContentViewHeight() {
            return this.contentViewHeight;
        }

        /* renamed from: l, reason: from getter */
        public final int getContentViewWidth() {
            return this.contentViewWidth;
        }

        /* renamed from: m, reason: from getter */
        public final boolean getDofEnabled() {
            return this.dofEnabled;
        }

        @Nullable
        /* renamed from: n, reason: from getter */
        public final Bitmap getForegroundSlotMask() {
            return this.foregroundSlotMask;
        }

        /* renamed from: o, reason: from getter */
        public int getLayerZ() {
            return this.layerZ;
        }

        @NotNull
        /* renamed from: p, reason: from getter */
        public final RectLayout getLayout() {
            return this.layout;
        }

        /* renamed from: q, reason: from getter */
        public final float getMaskOutsideVideoAlpha() {
            return this.maskOutsideVideoAlpha;
        }

        /* renamed from: r, reason: from getter */
        public final float getMaskSoftness() {
            return this.maskSoftness;
        }

        /* renamed from: s, reason: from getter */
        public final float getMaskThreshold() {
            return this.maskThreshold;
        }

        /* renamed from: t, reason: from getter */
        public final boolean getOpaqueInsideSlotMask() {
            return this.opaqueInsideSlotMask;
        }

        @NotNull
        public String toString() {
            return "MaskedSlotVideo(uri=" + this.uri + ", layout=" + this.layout + ", foregroundSlotMask=" + this.foregroundSlotMask + ", backgroundSlotMask=" + this.backgroundSlotMask + ", textureWindow=" + this.textureWindow + ", contentScale=" + this.contentScale + ", contentTranslateX=" + this.contentTranslateX + ", contentTranslateY=" + this.contentTranslateY + ", contentViewWidth=" + this.contentViewWidth + ", contentViewHeight=" + this.contentViewHeight + ", portraitUri=" + this.portraitUri + ", dofEnabled=" + this.dofEnabled + ", outlineFusedUri=" + this.outlineFusedUri + ", outlineEffectEnabled=" + this.outlineEffectEnabled + ", outlineParams=" + this.outlineParams + ", maskThreshold=" + this.maskThreshold + ", maskSoftness=" + this.maskSoftness + ", maskOutsideVideoAlpha=" + this.maskOutsideVideoAlpha + ", opaqueInsideSlotMask=" + this.opaqueInsideSlotMask + ", clampPanToMask=" + this.clampPanToMask + ", portraitOnlySampling=" + this.portraitOnlySampling + ", layerZ=" + this.layerZ + ", alpha=" + this.alpha + ", includeInExport=" + this.includeInExport + ", exportTrack=" + this.exportTrack + ")";
        }

        /* renamed from: u, reason: from getter */
        public final boolean getOutlineEffectEnabled() {
            return this.outlineEffectEnabled;
        }

        @Nullable
        /* renamed from: v, reason: from getter */
        public final Uri getOutlineFusedUri() {
            return this.outlineFusedUri;
        }

        @NotNull
        /* renamed from: w, reason: from getter */
        public final OutlineMaskParams getOutlineParams() {
            return this.outlineParams;
        }

        /* renamed from: x, reason: from getter */
        public final boolean getPortraitOnlySampling() {
            return this.portraitOnlySampling;
        }

        @Nullable
        /* renamed from: y, reason: from getter */
        public final Uri getPortraitUri() {
            return this.portraitUri;
        }

        @Nullable
        /* renamed from: z, reason: from getter */
        public final TextureWindowState getTextureWindow() {
            return this.textureWindow;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MaskedSlotVideo(@NotNull Uri uri, @NotNull RectLayout layout, @Nullable Bitmap bitmap, @Nullable Bitmap bitmap2, @Nullable TextureWindowState textureWindowState, float f, float f2, float f3, int i, int i2, @Nullable Uri uri2, boolean z, @Nullable Uri uri3, boolean z2, @NotNull OutlineMaskParams outlineParams, float f4, float f5, float f6, boolean z3, boolean z4, boolean z5, int i3, float f7, boolean z6, @NotNull DepthOverlayExportTrack exportTrack) {
            super(null);
            Intrinsics.checkNotNullParameter(uri, "uri");
            Intrinsics.checkNotNullParameter(layout, "layout");
            Intrinsics.checkNotNullParameter(outlineParams, "outlineParams");
            Intrinsics.checkNotNullParameter(exportTrack, "exportTrack");
            this.uri = uri;
            this.layout = layout;
            this.foregroundSlotMask = bitmap;
            this.backgroundSlotMask = bitmap2;
            this.textureWindow = textureWindowState;
            this.contentScale = f;
            this.contentTranslateX = f2;
            this.contentTranslateY = f3;
            this.contentViewWidth = i;
            this.contentViewHeight = i2;
            this.portraitUri = uri2;
            this.dofEnabled = z;
            this.outlineFusedUri = uri3;
            this.outlineEffectEnabled = z2;
            this.outlineParams = outlineParams;
            this.maskThreshold = f4;
            this.maskSoftness = f5;
            this.maskOutsideVideoAlpha = f6;
            this.opaqueInsideSlotMask = z3;
            this.clampPanToMask = z4;
            this.portraitOnlySampling = z5;
            this.layerZ = i3;
            this.alpha = f7;
            this.includeInExport = z6;
            this.exportTrack = exportTrack;
        }
    }
}
