package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.net.Uri;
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

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\t\u001a\u0018\u0016B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0007\u001a\u00020\u00048&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\u000b\u001a\u00020\b8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u0014\u0010\r\u001a\u00020\b8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\nR\u0014\u0010\u000f\u001a\u00020\b8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\nR\u0014\u0010\u0011\u001a\u00020\b8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\nR\u0014\u0010\u0013\u001a\u00020\b8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\nR\u0014\u0010\u0015\u001a\u00020\u00048&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0006R\u0014\u0010\u0017\u001a\u00020\u00048&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0006R\u0014\u0010\u0019\u001a\u00020\u00048&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0006R\u0014\u0010\u001b\u001a\u00020\u00048&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u0006R\u0014\u0010\u001f\u001a\u00020\u001c8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001e\u0082\u0001\u0004 !\"#¨\u0006$"}, d2 = {"Lcom/oplus/aiunit/vision/yin;", "", "<init>", "()V", "", "g", "()I", "layerZ", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()F", "alpha", CmcdData.STREAMING_FORMAT_HLS, "offsetXPx", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "offsetYPx", "k", "scale", "j", "rotationDeg", "e", "childWidthPx", "b", "childHeightPx", "c", "childLeftPx", "d", "childTopPx", "Lcom/heytap/health/video/api/DepthOverlayExportTrack;", "f", "()Lcom/heytap/health/video/api/DepthOverlayExportTrack;", "exportTrack", "Lcom/oplus/aiunit/vision/yin$a;", "Lcom/oplus/aiunit/vision/yin$b;", "Lcom/oplus/aiunit/vision/yin$c;", "Lcom/oplus/aiunit/vision/yin$d;", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public abstract class yin {

    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0016\b\u0086\b\u0018\u00002\u00020\u0001Bi\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0006\u0012\u0006\u0010\n\u001a\u00020\u0006\u0012\u0006\u0010\u000b\u001a\u00020\u0006\u0012\u0006\u0010\f\u001a\u00020\u0004\u0012\u0006\u0010\r\u001a\u00020\u0004\u0012\u0006\u0010\u000e\u001a\u00020\u0004\u0012\u0006\u0010\u000f\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u0088\u0001\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\u00062\b\b\u0002\u0010\n\u001a\u00020\u00062\b\b\u0002\u0010\u000b\u001a\u00020\u00062\b\b\u0002\u0010\f\u001a\u00020\u00042\b\b\u0002\u0010\r\u001a\u00020\u00042\b\b\u0002\u0010\u000e\u001a\u00020\u00042\b\b\u0002\u0010\u000f\u001a\u00020\u00042\b\b\u0002\u0010\u0011\u001a\u00020\u0010HÆ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u001a\u0010\u001e\u001a\u00020\u001d2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bHÖ\u0003¢\u0006\u0004\b\u001e\u0010\u001fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010\u001aR\u001a\u0010\u0007\u001a\u00020\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b \u0010)R\u001a\u0010\b\u001a\u00020\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b*\u0010(\u001a\u0004\b+\u0010)R\u001a\u0010\t\u001a\u00020\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b,\u0010(\u001a\u0004\b-\u0010)R\u001a\u0010\n\u001a\u00020\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b.\u0010(\u001a\u0004\b/\u0010)R\u001a\u0010\u000b\u001a\u00020\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b&\u0010(\u001a\u0004\b0\u0010)R\u001a\u0010\f\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b+\u0010%\u001a\u0004\b,\u0010\u001aR\u001a\u0010\r\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b-\u0010%\u001a\u0004\b$\u0010\u001aR\u001a\u0010\u000e\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b0\u0010%\u001a\u0004\b'\u0010\u001aR\u001a\u0010\u000f\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b/\u0010%\u001a\u0004\b*\u0010\u001aR\u001a\u0010\u0011\u001a\u00020\u00108\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0014\u00101\u001a\u0004\b.\u00102¨\u00063"}, d2 = {"Lcom/oplus/aiunit/vision/yin$a;", "Lcom/oplus/aiunit/vision/yin;", "Landroid/net/Uri;", "uri", "", "layerZ", "", "alpha", "offsetXPx", "offsetYPx", "scale", "rotationDeg", "childWidthPx", "childHeightPx", "childLeftPx", "childTopPx", "Lcom/heytap/health/video/api/DepthOverlayExportTrack;", "exportTrack", "<init>", "(Landroid/net/Uri;IFFFFFIIIILcom/heytap/health/video/api/DepthOverlayExportTrack;)V", CmcdData.STREAM_TYPE_LIVE, "(Landroid/net/Uri;IFFFFFIIIILcom/heytap/health/video/api/DepthOverlayExportTrack;)Lcom/oplus/aiunit/vision/yin$a;", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Landroid/net/Uri;", "n", "()Landroid/net/Uri;", "b", "I", "g", "c", UserInfo.SEX_FEMALE, "()F", "d", CmcdData.STREAMING_FORMAT_HLS, "e", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "f", "k", "j", "Lcom/heytap/health/video/api/DepthOverlayExportTrack;", "()Lcom/heytap/health/video/api/DepthOverlayExportTrack;", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.oplus.aiunit.vision.yin$a, reason: from toString */
    public static final /* data */ class Image extends yin {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final Uri uri;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final int layerZ;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final float alpha;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final float offsetXPx;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public final float offsetYPx;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        public final float scale;

        /* renamed from: g, reason: from kotlin metadata and from toString */
        public final float rotationDeg;

        /* renamed from: h, reason: from kotlin metadata and from toString */
        public final int childWidthPx;

        /* renamed from: i, reason: from kotlin metadata and from toString */
        public final int childHeightPx;

        /* renamed from: j, reason: from kotlin metadata and from toString */
        public final int childLeftPx;

        /* renamed from: k, reason: from kotlin metadata and from toString */
        public final int childTopPx;

        /* renamed from: l, reason: from kotlin metadata and from toString */
        @NotNull
        public final DepthOverlayExportTrack exportTrack;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Image(@NotNull Uri uri, int i, float f, float f2, float f3, float f4, float f5, int i2, int i3, int i4, int i5, @NotNull DepthOverlayExportTrack exportTrack) {
            super(null);
            Intrinsics.checkNotNullParameter(uri, "uri");
            Intrinsics.checkNotNullParameter(exportTrack, "exportTrack");
            this.uri = uri;
            this.layerZ = i;
            this.alpha = f;
            this.offsetXPx = f2;
            this.offsetYPx = f3;
            this.scale = f4;
            this.rotationDeg = f5;
            this.childWidthPx = i2;
            this.childHeightPx = i3;
            this.childLeftPx = i4;
            this.childTopPx = i5;
            this.exportTrack = exportTrack;
        }

        public static /* synthetic */ Image m(Image image, Uri uri, int i, float f, float f2, float f3, float f4, float f5, int i2, int i3, int i4, int i5, DepthOverlayExportTrack depthOverlayExportTrack, int i6, Object obj) {
            if ((i6 & 1) != 0) {
                uri = image.uri;
            }
            if ((i6 & 2) != 0) {
                i = image.layerZ;
            }
            if ((i6 & 4) != 0) {
                f = image.alpha;
            }
            if ((i6 & 8) != 0) {
                f2 = image.offsetXPx;
            }
            if ((i6 & 16) != 0) {
                f3 = image.offsetYPx;
            }
            if ((i6 & 32) != 0) {
                f4 = image.scale;
            }
            if ((i6 & 64) != 0) {
                f5 = image.rotationDeg;
            }
            if ((i6 & 128) != 0) {
                i2 = image.childWidthPx;
            }
            if ((i6 & 256) != 0) {
                i3 = image.childHeightPx;
            }
            if ((i6 & 512) != 0) {
                i4 = image.childLeftPx;
            }
            if ((i6 & 1024) != 0) {
                i5 = image.childTopPx;
            }
            if ((i6 & 2048) != 0) {
                depthOverlayExportTrack = image.exportTrack;
            }
            int i7 = i5;
            DepthOverlayExportTrack depthOverlayExportTrack2 = depthOverlayExportTrack;
            int i8 = i3;
            int i9 = i4;
            float f6 = f5;
            int i10 = i2;
            float f7 = f3;
            float f8 = f4;
            return image.l(uri, i, f, f2, f7, f8, f6, i10, i8, i9, i7, depthOverlayExportTrack2);
        }

        @Override // com.oplus.aiunit.vision.yin
        /* renamed from: a, reason: from getter */
        public float getAlpha() {
            return this.alpha;
        }

        @Override // com.oplus.aiunit.vision.yin
        /* renamed from: b, reason: from getter */
        public int getChildHeightPx() {
            return this.childHeightPx;
        }

        @Override // com.oplus.aiunit.vision.yin
        /* renamed from: c, reason: from getter */
        public int getChildLeftPx() {
            return this.childLeftPx;
        }

        @Override // com.oplus.aiunit.vision.yin
        /* renamed from: d, reason: from getter */
        public int getChildTopPx() {
            return this.childTopPx;
        }

        @Override // com.oplus.aiunit.vision.yin
        /* renamed from: e, reason: from getter */
        public int getChildWidthPx() {
            return this.childWidthPx;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Image)) {
                return false;
            }
            Image image = (Image) other;
            return Intrinsics.areEqual(this.uri, image.uri) && this.layerZ == image.layerZ && Float.compare(this.alpha, image.alpha) == 0 && Float.compare(this.offsetXPx, image.offsetXPx) == 0 && Float.compare(this.offsetYPx, image.offsetYPx) == 0 && Float.compare(this.scale, image.scale) == 0 && Float.compare(this.rotationDeg, image.rotationDeg) == 0 && this.childWidthPx == image.childWidthPx && this.childHeightPx == image.childHeightPx && this.childLeftPx == image.childLeftPx && this.childTopPx == image.childTopPx && this.exportTrack == image.exportTrack;
        }

        @Override // com.oplus.aiunit.vision.yin
        @NotNull
        /* renamed from: f, reason: from getter */
        public DepthOverlayExportTrack getExportTrack() {
            return this.exportTrack;
        }

        @Override // com.oplus.aiunit.vision.yin
        /* renamed from: g, reason: from getter */
        public int getLayerZ() {
            return this.layerZ;
        }

        @Override // com.oplus.aiunit.vision.yin
        /* renamed from: h, reason: from getter */
        public float getOffsetXPx() {
            return this.offsetXPx;
        }

        public int hashCode() {
            return (((((((((((((((((((((this.uri.hashCode() * 31) + Integer.hashCode(this.layerZ)) * 31) + Float.hashCode(this.alpha)) * 31) + Float.hashCode(this.offsetXPx)) * 31) + Float.hashCode(this.offsetYPx)) * 31) + Float.hashCode(this.scale)) * 31) + Float.hashCode(this.rotationDeg)) * 31) + Integer.hashCode(this.childWidthPx)) * 31) + Integer.hashCode(this.childHeightPx)) * 31) + Integer.hashCode(this.childLeftPx)) * 31) + Integer.hashCode(this.childTopPx)) * 31) + this.exportTrack.hashCode();
        }

        @Override // com.oplus.aiunit.vision.yin
        /* renamed from: i, reason: from getter */
        public float getOffsetYPx() {
            return this.offsetYPx;
        }

        @Override // com.oplus.aiunit.vision.yin
        /* renamed from: j, reason: from getter */
        public float getRotationDeg() {
            return this.rotationDeg;
        }

        @Override // com.oplus.aiunit.vision.yin
        /* renamed from: k, reason: from getter */
        public float getScale() {
            return this.scale;
        }

        @NotNull
        public final Image l(@NotNull Uri uri, int layerZ, float alpha, float offsetXPx, float offsetYPx, float scale, float rotationDeg, int childWidthPx, int childHeightPx, int childLeftPx, int childTopPx, @NotNull DepthOverlayExportTrack exportTrack) {
            Intrinsics.checkNotNullParameter(uri, "uri");
            Intrinsics.checkNotNullParameter(exportTrack, "exportTrack");
            return new Image(uri, layerZ, alpha, offsetXPx, offsetYPx, scale, rotationDeg, childWidthPx, childHeightPx, childLeftPx, childTopPx, exportTrack);
        }

        @NotNull
        /* renamed from: n, reason: from getter */
        public final Uri getUri() {
            return this.uri;
        }

        @NotNull
        public String toString() {
            return "Image(uri=" + this.uri + ", layerZ=" + this.layerZ + ", alpha=" + this.alpha + ", offsetXPx=" + this.offsetXPx + ", offsetYPx=" + this.offsetYPx + ", scale=" + this.scale + ", rotationDeg=" + this.rotationDeg + ", childWidthPx=" + this.childWidthPx + ", childHeightPx=" + this.childHeightPx + ", childLeftPx=" + this.childLeftPx + ", childTopPx=" + this.childTopPx + ", exportTrack=" + this.exportTrack + ")";
        }
    }

    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0016\b\u0086\b\u0018\u00002\u00020\u0001Bi\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0006\u0012\u0006\u0010\n\u001a\u00020\u0006\u0012\u0006\u0010\u000b\u001a\u00020\u0006\u0012\u0006\u0010\f\u001a\u00020\u0004\u0012\u0006\u0010\r\u001a\u00020\u0004\u0012\u0006\u0010\u000e\u001a\u00020\u0004\u0012\u0006\u0010\u000f\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u0088\u0001\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\u00062\b\b\u0002\u0010\n\u001a\u00020\u00062\b\b\u0002\u0010\u000b\u001a\u00020\u00062\b\b\u0002\u0010\f\u001a\u00020\u00042\b\b\u0002\u0010\r\u001a\u00020\u00042\b\b\u0002\u0010\u000e\u001a\u00020\u00042\b\b\u0002\u0010\u000f\u001a\u00020\u00042\b\b\u0002\u0010\u0011\u001a\u00020\u0010HÆ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u001a\u0010\u001e\u001a\u00020\u001d2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bHÖ\u0003¢\u0006\u0004\b\u001e\u0010\u001fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010\u001aR\u001a\u0010\u0007\u001a\u00020\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b \u0010)R\u001a\u0010\b\u001a\u00020\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b*\u0010(\u001a\u0004\b+\u0010)R\u001a\u0010\t\u001a\u00020\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b,\u0010(\u001a\u0004\b-\u0010)R\u001a\u0010\n\u001a\u00020\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b.\u0010(\u001a\u0004\b/\u0010)R\u001a\u0010\u000b\u001a\u00020\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b&\u0010(\u001a\u0004\b0\u0010)R\u001a\u0010\f\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b+\u0010%\u001a\u0004\b,\u0010\u001aR\u001a\u0010\r\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b-\u0010%\u001a\u0004\b$\u0010\u001aR\u001a\u0010\u000e\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b0\u0010%\u001a\u0004\b'\u0010\u001aR\u001a\u0010\u000f\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b/\u0010%\u001a\u0004\b*\u0010\u001aR\u001a\u0010\u0011\u001a\u00020\u00108\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0014\u00101\u001a\u0004\b.\u00102¨\u00063"}, d2 = {"Lcom/oplus/aiunit/vision/yin$b;", "Lcom/oplus/aiunit/vision/yin;", "Landroid/graphics/Bitmap;", "bitmap", "", "layerZ", "", "alpha", "offsetXPx", "offsetYPx", "scale", "rotationDeg", "childWidthPx", "childHeightPx", "childLeftPx", "childTopPx", "Lcom/heytap/health/video/api/DepthOverlayExportTrack;", "exportTrack", "<init>", "(Landroid/graphics/Bitmap;IFFFFFIIIILcom/heytap/health/video/api/DepthOverlayExportTrack;)V", CmcdData.STREAM_TYPE_LIVE, "(Landroid/graphics/Bitmap;IFFFFFIIIILcom/heytap/health/video/api/DepthOverlayExportTrack;)Lcom/oplus/aiunit/vision/yin$b;", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Landroid/graphics/Bitmap;", "n", "()Landroid/graphics/Bitmap;", "b", "I", "g", "c", UserInfo.SEX_FEMALE, "()F", "d", CmcdData.STREAMING_FORMAT_HLS, "e", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "f", "k", "j", "Lcom/heytap/health/video/api/DepthOverlayExportTrack;", "()Lcom/heytap/health/video/api/DepthOverlayExportTrack;", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.oplus.aiunit.vision.yin$b, reason: from toString */
    public static final /* data */ class Rasterized extends yin {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final Bitmap bitmap;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final int layerZ;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final float alpha;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final float offsetXPx;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public final float offsetYPx;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        public final float scale;

        /* renamed from: g, reason: from kotlin metadata and from toString */
        public final float rotationDeg;

        /* renamed from: h, reason: from kotlin metadata and from toString */
        public final int childWidthPx;

        /* renamed from: i, reason: from kotlin metadata and from toString */
        public final int childHeightPx;

        /* renamed from: j, reason: from kotlin metadata and from toString */
        public final int childLeftPx;

        /* renamed from: k, reason: from kotlin metadata and from toString */
        public final int childTopPx;

        /* renamed from: l, reason: from kotlin metadata and from toString */
        @NotNull
        public final DepthOverlayExportTrack exportTrack;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Rasterized(@NotNull Bitmap bitmap, int i, float f, float f2, float f3, float f4, float f5, int i2, int i3, int i4, int i5, @NotNull DepthOverlayExportTrack exportTrack) {
            super(null);
            Intrinsics.checkNotNullParameter(bitmap, "bitmap");
            Intrinsics.checkNotNullParameter(exportTrack, "exportTrack");
            this.bitmap = bitmap;
            this.layerZ = i;
            this.alpha = f;
            this.offsetXPx = f2;
            this.offsetYPx = f3;
            this.scale = f4;
            this.rotationDeg = f5;
            this.childWidthPx = i2;
            this.childHeightPx = i3;
            this.childLeftPx = i4;
            this.childTopPx = i5;
            this.exportTrack = exportTrack;
        }

        public static /* synthetic */ Rasterized m(Rasterized rasterized, Bitmap bitmap, int i, float f, float f2, float f3, float f4, float f5, int i2, int i3, int i4, int i5, DepthOverlayExportTrack depthOverlayExportTrack, int i6, Object obj) {
            if ((i6 & 1) != 0) {
                bitmap = rasterized.bitmap;
            }
            if ((i6 & 2) != 0) {
                i = rasterized.layerZ;
            }
            if ((i6 & 4) != 0) {
                f = rasterized.alpha;
            }
            if ((i6 & 8) != 0) {
                f2 = rasterized.offsetXPx;
            }
            if ((i6 & 16) != 0) {
                f3 = rasterized.offsetYPx;
            }
            if ((i6 & 32) != 0) {
                f4 = rasterized.scale;
            }
            if ((i6 & 64) != 0) {
                f5 = rasterized.rotationDeg;
            }
            if ((i6 & 128) != 0) {
                i2 = rasterized.childWidthPx;
            }
            if ((i6 & 256) != 0) {
                i3 = rasterized.childHeightPx;
            }
            if ((i6 & 512) != 0) {
                i4 = rasterized.childLeftPx;
            }
            if ((i6 & 1024) != 0) {
                i5 = rasterized.childTopPx;
            }
            if ((i6 & 2048) != 0) {
                depthOverlayExportTrack = rasterized.exportTrack;
            }
            int i7 = i5;
            DepthOverlayExportTrack depthOverlayExportTrack2 = depthOverlayExportTrack;
            int i8 = i3;
            int i9 = i4;
            float f6 = f5;
            int i10 = i2;
            float f7 = f3;
            float f8 = f4;
            return rasterized.l(bitmap, i, f, f2, f7, f8, f6, i10, i8, i9, i7, depthOverlayExportTrack2);
        }

        @Override // com.oplus.aiunit.vision.yin
        /* renamed from: a, reason: from getter */
        public float getAlpha() {
            return this.alpha;
        }

        @Override // com.oplus.aiunit.vision.yin
        /* renamed from: b, reason: from getter */
        public int getChildHeightPx() {
            return this.childHeightPx;
        }

        @Override // com.oplus.aiunit.vision.yin
        /* renamed from: c, reason: from getter */
        public int getChildLeftPx() {
            return this.childLeftPx;
        }

        @Override // com.oplus.aiunit.vision.yin
        /* renamed from: d, reason: from getter */
        public int getChildTopPx() {
            return this.childTopPx;
        }

        @Override // com.oplus.aiunit.vision.yin
        /* renamed from: e, reason: from getter */
        public int getChildWidthPx() {
            return this.childWidthPx;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Rasterized)) {
                return false;
            }
            Rasterized rasterized = (Rasterized) other;
            return Intrinsics.areEqual(this.bitmap, rasterized.bitmap) && this.layerZ == rasterized.layerZ && Float.compare(this.alpha, rasterized.alpha) == 0 && Float.compare(this.offsetXPx, rasterized.offsetXPx) == 0 && Float.compare(this.offsetYPx, rasterized.offsetYPx) == 0 && Float.compare(this.scale, rasterized.scale) == 0 && Float.compare(this.rotationDeg, rasterized.rotationDeg) == 0 && this.childWidthPx == rasterized.childWidthPx && this.childHeightPx == rasterized.childHeightPx && this.childLeftPx == rasterized.childLeftPx && this.childTopPx == rasterized.childTopPx && this.exportTrack == rasterized.exportTrack;
        }

        @Override // com.oplus.aiunit.vision.yin
        @NotNull
        /* renamed from: f, reason: from getter */
        public DepthOverlayExportTrack getExportTrack() {
            return this.exportTrack;
        }

        @Override // com.oplus.aiunit.vision.yin
        /* renamed from: g, reason: from getter */
        public int getLayerZ() {
            return this.layerZ;
        }

        @Override // com.oplus.aiunit.vision.yin
        /* renamed from: h, reason: from getter */
        public float getOffsetXPx() {
            return this.offsetXPx;
        }

        public int hashCode() {
            return (((((((((((((((((((((this.bitmap.hashCode() * 31) + Integer.hashCode(this.layerZ)) * 31) + Float.hashCode(this.alpha)) * 31) + Float.hashCode(this.offsetXPx)) * 31) + Float.hashCode(this.offsetYPx)) * 31) + Float.hashCode(this.scale)) * 31) + Float.hashCode(this.rotationDeg)) * 31) + Integer.hashCode(this.childWidthPx)) * 31) + Integer.hashCode(this.childHeightPx)) * 31) + Integer.hashCode(this.childLeftPx)) * 31) + Integer.hashCode(this.childTopPx)) * 31) + this.exportTrack.hashCode();
        }

        @Override // com.oplus.aiunit.vision.yin
        /* renamed from: i, reason: from getter */
        public float getOffsetYPx() {
            return this.offsetYPx;
        }

        @Override // com.oplus.aiunit.vision.yin
        /* renamed from: j, reason: from getter */
        public float getRotationDeg() {
            return this.rotationDeg;
        }

        @Override // com.oplus.aiunit.vision.yin
        /* renamed from: k, reason: from getter */
        public float getScale() {
            return this.scale;
        }

        @NotNull
        public final Rasterized l(@NotNull Bitmap bitmap, int layerZ, float alpha, float offsetXPx, float offsetYPx, float scale, float rotationDeg, int childWidthPx, int childHeightPx, int childLeftPx, int childTopPx, @NotNull DepthOverlayExportTrack exportTrack) {
            Intrinsics.checkNotNullParameter(bitmap, "bitmap");
            Intrinsics.checkNotNullParameter(exportTrack, "exportTrack");
            return new Rasterized(bitmap, layerZ, alpha, offsetXPx, offsetYPx, scale, rotationDeg, childWidthPx, childHeightPx, childLeftPx, childTopPx, exportTrack);
        }

        @NotNull
        /* renamed from: n, reason: from getter */
        public final Bitmap getBitmap() {
            return this.bitmap;
        }

        @NotNull
        public String toString() {
            return "Rasterized(bitmap=" + this.bitmap + ", layerZ=" + this.layerZ + ", alpha=" + this.alpha + ", offsetXPx=" + this.offsetXPx + ", offsetYPx=" + this.offsetYPx + ", scale=" + this.scale + ", rotationDeg=" + this.rotationDeg + ", childWidthPx=" + this.childWidthPx + ", childHeightPx=" + this.childHeightPx + ", childLeftPx=" + this.childLeftPx + ", childTopPx=" + this.childTopPx + ", exportTrack=" + this.exportTrack + ")";
        }
    }

    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001a\b\u0086\b\u0018\u00002\u00020\u0001B\u0081\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0004\u0012\u0006\u0010\n\u001a\u00020\u0006\u0012\u0006\u0010\u000b\u001a\u00020\u0006\u0012\u0006\u0010\f\u001a\u00020\u0006\u0012\u0006\u0010\r\u001a\u00020\u0006\u0012\u0006\u0010\u000e\u001a\u00020\u0006\u0012\u0006\u0010\u000f\u001a\u00020\u0004\u0012\u0006\u0010\u0010\u001a\u00020\u0004\u0012\u0006\u0010\u0011\u001a\u00020\u0004\u0012\u0006\u0010\u0012\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016J¦\u0001\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\u00042\b\b\u0002\u0010\n\u001a\u00020\u00062\b\b\u0002\u0010\u000b\u001a\u00020\u00062\b\b\u0002\u0010\f\u001a\u00020\u00062\b\b\u0002\u0010\r\u001a\u00020\u00062\b\b\u0002\u0010\u000e\u001a\u00020\u00062\b\b\u0002\u0010\u000f\u001a\u00020\u00042\b\b\u0002\u0010\u0010\u001a\u00020\u00042\b\b\u0002\u0010\u0011\u001a\u00020\u00042\b\b\u0002\u0010\u0012\u001a\u00020\u00042\b\b\u0002\u0010\u0014\u001a\u00020\u0013HÆ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u001a\u001a\u00020\u0019HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u001a\u0010!\u001a\u00020 2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eHÖ\u0003¢\u0006\u0004\b!\u0010\"R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010\u001dR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-R\u0017\u0010\b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b.\u0010+\u001a\u0004\b/\u0010-R\u001a\u0010\t\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b0\u0010(\u001a\u0004\b1\u0010\u001dR\u001a\u0010\n\u001a\u00020\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b2\u0010+\u001a\u0004\b#\u0010-R\u001a\u0010\u000b\u001a\u00020\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b1\u0010+\u001a\u0004\b3\u0010-R\u001a\u0010\f\u001a\u00020\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b3\u0010+\u001a\u0004\b4\u0010-R\u001a\u0010\r\u001a\u00020\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b4\u0010+\u001a\u0004\b5\u0010-R\u001a\u0010\u000e\u001a\u00020\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b6\u0010+\u001a\u0004\b6\u0010-R\u001a\u0010\u000f\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b5\u0010(\u001a\u0004\b0\u0010\u001dR\u001a\u0010\u0010\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0017\u0010(\u001a\u0004\b'\u0010\u001dR\u001a\u0010\u0011\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b7\u0010(\u001a\u0004\b*\u0010\u001dR\u001a\u0010\u0012\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b/\u0010(\u001a\u0004\b.\u0010\u001dR\u001a\u0010\u0014\u001a\u00020\u00138\u0016X\u0096\u0004¢\u0006\f\n\u0004\b,\u00108\u001a\u0004\b2\u00109¨\u0006:"}, d2 = {"Lcom/oplus/aiunit/vision/yin$c;", "Lcom/oplus/aiunit/vision/yin;", "Landroid/net/Uri;", "uri", "", "videoRotationDegrees", "", "maskThreshold", "maskSoftness", "layerZ", "alpha", "offsetXPx", "offsetYPx", "scale", "rotationDeg", "childWidthPx", "childHeightPx", "childLeftPx", "childTopPx", "Lcom/heytap/health/video/api/DepthOverlayExportTrack;", "exportTrack", "<init>", "(Landroid/net/Uri;IFFIFFFFFIIIILcom/heytap/health/video/api/DepthOverlayExportTrack;)V", CmcdData.STREAM_TYPE_LIVE, "(Landroid/net/Uri;IFFIFFFFFIIIILcom/heytap/health/video/api/DepthOverlayExportTrack;)Lcom/oplus/aiunit/vision/yin$c;", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Landroid/net/Uri;", TtmlNode.TAG_P, "()Landroid/net/Uri;", "b", "I", "q", "c", UserInfo.SEX_FEMALE, "o", "()F", "d", "n", "e", "g", "f", CmcdData.STREAMING_FORMAT_HLS, CmcdData.OBJECT_TYPE_INIT_SEGMENT, "k", "j", CmcdData.OBJECT_TYPE_MANIFEST, "Lcom/heytap/health/video/api/DepthOverlayExportTrack;", "()Lcom/heytap/health/video/api/DepthOverlayExportTrack;", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.oplus.aiunit.vision.yin$c, reason: from toString */
    public static final /* data */ class SplitPortraitVideo extends yin {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final Uri uri;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final int videoRotationDegrees;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final float maskThreshold;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final float maskSoftness;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public final int layerZ;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        public final float alpha;

        /* renamed from: g, reason: from kotlin metadata and from toString */
        public final float offsetXPx;

        /* renamed from: h, reason: from kotlin metadata and from toString */
        public final float offsetYPx;

        /* renamed from: i, reason: from kotlin metadata and from toString */
        public final float scale;

        /* renamed from: j, reason: from kotlin metadata and from toString */
        public final float rotationDeg;

        /* renamed from: k, reason: from kotlin metadata and from toString */
        public final int childWidthPx;

        /* renamed from: l, reason: from kotlin metadata and from toString */
        public final int childHeightPx;

        /* renamed from: m, reason: from kotlin metadata and from toString */
        public final int childLeftPx;

        /* renamed from: n, reason: from kotlin metadata and from toString */
        public final int childTopPx;

        /* renamed from: o, reason: from kotlin metadata and from toString */
        @NotNull
        public final DepthOverlayExportTrack exportTrack;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SplitPortraitVideo(@NotNull Uri uri, int i, float f, float f2, int i2, float f3, float f4, float f5, float f6, float f7, int i3, int i4, int i5, int i6, @NotNull DepthOverlayExportTrack exportTrack) {
            super(null);
            Intrinsics.checkNotNullParameter(uri, "uri");
            Intrinsics.checkNotNullParameter(exportTrack, "exportTrack");
            this.uri = uri;
            this.videoRotationDegrees = i;
            this.maskThreshold = f;
            this.maskSoftness = f2;
            this.layerZ = i2;
            this.alpha = f3;
            this.offsetXPx = f4;
            this.offsetYPx = f5;
            this.scale = f6;
            this.rotationDeg = f7;
            this.childWidthPx = i3;
            this.childHeightPx = i4;
            this.childLeftPx = i5;
            this.childTopPx = i6;
            this.exportTrack = exportTrack;
        }

        @Override // com.oplus.aiunit.vision.yin
        /* renamed from: a, reason: from getter */
        public float getAlpha() {
            return this.alpha;
        }

        @Override // com.oplus.aiunit.vision.yin
        /* renamed from: b, reason: from getter */
        public int getChildHeightPx() {
            return this.childHeightPx;
        }

        @Override // com.oplus.aiunit.vision.yin
        /* renamed from: c, reason: from getter */
        public int getChildLeftPx() {
            return this.childLeftPx;
        }

        @Override // com.oplus.aiunit.vision.yin
        /* renamed from: d, reason: from getter */
        public int getChildTopPx() {
            return this.childTopPx;
        }

        @Override // com.oplus.aiunit.vision.yin
        /* renamed from: e, reason: from getter */
        public int getChildWidthPx() {
            return this.childWidthPx;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SplitPortraitVideo)) {
                return false;
            }
            SplitPortraitVideo splitPortraitVideo = (SplitPortraitVideo) other;
            return Intrinsics.areEqual(this.uri, splitPortraitVideo.uri) && this.videoRotationDegrees == splitPortraitVideo.videoRotationDegrees && Float.compare(this.maskThreshold, splitPortraitVideo.maskThreshold) == 0 && Float.compare(this.maskSoftness, splitPortraitVideo.maskSoftness) == 0 && this.layerZ == splitPortraitVideo.layerZ && Float.compare(this.alpha, splitPortraitVideo.alpha) == 0 && Float.compare(this.offsetXPx, splitPortraitVideo.offsetXPx) == 0 && Float.compare(this.offsetYPx, splitPortraitVideo.offsetYPx) == 0 && Float.compare(this.scale, splitPortraitVideo.scale) == 0 && Float.compare(this.rotationDeg, splitPortraitVideo.rotationDeg) == 0 && this.childWidthPx == splitPortraitVideo.childWidthPx && this.childHeightPx == splitPortraitVideo.childHeightPx && this.childLeftPx == splitPortraitVideo.childLeftPx && this.childTopPx == splitPortraitVideo.childTopPx && this.exportTrack == splitPortraitVideo.exportTrack;
        }

        @Override // com.oplus.aiunit.vision.yin
        @NotNull
        /* renamed from: f, reason: from getter */
        public DepthOverlayExportTrack getExportTrack() {
            return this.exportTrack;
        }

        @Override // com.oplus.aiunit.vision.yin
        /* renamed from: g, reason: from getter */
        public int getLayerZ() {
            return this.layerZ;
        }

        @Override // com.oplus.aiunit.vision.yin
        /* renamed from: h, reason: from getter */
        public float getOffsetXPx() {
            return this.offsetXPx;
        }

        public int hashCode() {
            return (((((((((((((((((((((((((((this.uri.hashCode() * 31) + Integer.hashCode(this.videoRotationDegrees)) * 31) + Float.hashCode(this.maskThreshold)) * 31) + Float.hashCode(this.maskSoftness)) * 31) + Integer.hashCode(this.layerZ)) * 31) + Float.hashCode(this.alpha)) * 31) + Float.hashCode(this.offsetXPx)) * 31) + Float.hashCode(this.offsetYPx)) * 31) + Float.hashCode(this.scale)) * 31) + Float.hashCode(this.rotationDeg)) * 31) + Integer.hashCode(this.childWidthPx)) * 31) + Integer.hashCode(this.childHeightPx)) * 31) + Integer.hashCode(this.childLeftPx)) * 31) + Integer.hashCode(this.childTopPx)) * 31) + this.exportTrack.hashCode();
        }

        @Override // com.oplus.aiunit.vision.yin
        /* renamed from: i, reason: from getter */
        public float getOffsetYPx() {
            return this.offsetYPx;
        }

        @Override // com.oplus.aiunit.vision.yin
        /* renamed from: j, reason: from getter */
        public float getRotationDeg() {
            return this.rotationDeg;
        }

        @Override // com.oplus.aiunit.vision.yin
        /* renamed from: k, reason: from getter */
        public float getScale() {
            return this.scale;
        }

        @NotNull
        public final SplitPortraitVideo l(@NotNull Uri uri, int videoRotationDegrees, float maskThreshold, float maskSoftness, int layerZ, float alpha, float offsetXPx, float offsetYPx, float scale, float rotationDeg, int childWidthPx, int childHeightPx, int childLeftPx, int childTopPx, @NotNull DepthOverlayExportTrack exportTrack) {
            Intrinsics.checkNotNullParameter(uri, "uri");
            Intrinsics.checkNotNullParameter(exportTrack, "exportTrack");
            return new SplitPortraitVideo(uri, videoRotationDegrees, maskThreshold, maskSoftness, layerZ, alpha, offsetXPx, offsetYPx, scale, rotationDeg, childWidthPx, childHeightPx, childLeftPx, childTopPx, exportTrack);
        }

        /* renamed from: n, reason: from getter */
        public final float getMaskSoftness() {
            return this.maskSoftness;
        }

        /* renamed from: o, reason: from getter */
        public final float getMaskThreshold() {
            return this.maskThreshold;
        }

        @NotNull
        /* renamed from: p, reason: from getter */
        public final Uri getUri() {
            return this.uri;
        }

        /* renamed from: q, reason: from getter */
        public final int getVideoRotationDegrees() {
            return this.videoRotationDegrees;
        }

        @NotNull
        public String toString() {
            return "SplitPortraitVideo(uri=" + this.uri + ", videoRotationDegrees=" + this.videoRotationDegrees + ", maskThreshold=" + this.maskThreshold + ", maskSoftness=" + this.maskSoftness + ", layerZ=" + this.layerZ + ", alpha=" + this.alpha + ", offsetXPx=" + this.offsetXPx + ", offsetYPx=" + this.offsetYPx + ", scale=" + this.scale + ", rotationDeg=" + this.rotationDeg + ", childWidthPx=" + this.childWidthPx + ", childHeightPx=" + this.childHeightPx + ", childLeftPx=" + this.childLeftPx + ", childTopPx=" + this.childTopPx + ", exportTrack=" + this.exportTrack + ")";
        }
    }

    public /* synthetic */ yin(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    /* renamed from: a */
    public abstract float getAlpha();

    /* renamed from: b */
    public abstract int getChildHeightPx();

    /* renamed from: c */
    public abstract int getChildLeftPx();

    /* renamed from: d */
    public abstract int getChildTopPx();

    /* renamed from: e */
    public abstract int getChildWidthPx();

    @NotNull
    /* renamed from: f */
    public abstract DepthOverlayExportTrack getExportTrack();

    /* renamed from: g */
    public abstract int getLayerZ();

    /* renamed from: h */
    public abstract float getOffsetXPx();

    /* renamed from: i */
    public abstract float getOffsetYPx();

    /* renamed from: j */
    public abstract float getRotationDeg();

    /* renamed from: k */
    public abstract float getScale();

    public yin() {
    }

    @Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b.\b\u0086\b\u0018\u00002\u00020\u0001Bý\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\u0007\u0012\u0006\u0010\u000b\u001a\u00020\u0007\u0012\u0006\u0010\f\u001a\u00020\u0007\u0012\u0006\u0010\r\u001a\u00020\u0004\u0012\u0006\u0010\u000e\u001a\u00020\u0004\u0012\u0006\u0010\u000f\u001a\u00020\u0004\u0012\u0006\u0010\u0010\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0011\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0013\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0016\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u001a\u001a\u00020\u0019\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u001c\u001a\u00020\u0019\u0012\b\b\u0002\u0010\u001e\u001a\u00020\u001d\u0012\b\b\u0002\u0010\u001f\u001a\u00020\u0007\u0012\b\b\u0002\u0010 \u001a\u00020\u0007\u0012\b\b\u0002\u0010!\u001a\u00020\u0019\u0012\b\b\u0002\u0010\"\u001a\u00020\u0019\u0012\b\b\u0002\u0010#\u001a\u00020\u0019¢\u0006\u0004\b$\u0010%J\u009e\u0002\u0010&\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\u00072\b\b\u0002\u0010\u000b\u001a\u00020\u00072\b\b\u0002\u0010\f\u001a\u00020\u00072\b\b\u0002\u0010\r\u001a\u00020\u00042\b\b\u0002\u0010\u000e\u001a\u00020\u00042\b\b\u0002\u0010\u000f\u001a\u00020\u00042\b\b\u0002\u0010\u0010\u001a\u00020\u00042\b\b\u0002\u0010\u0012\u001a\u00020\u00112\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00162\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u001a\u001a\u00020\u00192\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u001c\u001a\u00020\u00192\b\b\u0002\u0010\u001e\u001a\u00020\u001d2\b\b\u0002\u0010\u001f\u001a\u00020\u00072\b\b\u0002\u0010 \u001a\u00020\u00072\b\b\u0002\u0010!\u001a\u00020\u00192\b\b\u0002\u0010\"\u001a\u00020\u00192\b\b\u0002\u0010#\u001a\u00020\u0019HÆ\u0001¢\u0006\u0004\b&\u0010'J\u0010\u0010)\u001a\u00020(HÖ\u0001¢\u0006\u0004\b)\u0010*J\u0010\u0010+\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b+\u0010,J\u001a\u0010/\u001a\u00020\u00192\b\u0010.\u001a\u0004\u0018\u00010-HÖ\u0003¢\u0006\u0004\b/\u00100R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b3\u00104R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b7\u0010,R\u001a\u0010\u0006\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b8\u00106\u001a\u0004\b9\u0010,R\u001a\u0010\b\u001a\u00020\u00078\u0016X\u0096\u0004¢\u0006\f\n\u0004\b:\u0010;\u001a\u0004\b1\u0010<R\u001a\u0010\t\u001a\u00020\u00078\u0016X\u0096\u0004¢\u0006\f\n\u0004\b=\u0010;\u001a\u0004\b>\u0010<R\u001a\u0010\n\u001a\u00020\u00078\u0016X\u0096\u0004¢\u0006\f\n\u0004\b?\u0010;\u001a\u0004\b@\u0010<R\u001a\u0010\u000b\u001a\u00020\u00078\u0016X\u0096\u0004¢\u0006\f\n\u0004\b9\u0010;\u001a\u0004\bA\u0010<R\u001a\u0010\f\u001a\u00020\u00078\u0016X\u0096\u0004¢\u0006\f\n\u0004\b>\u0010;\u001a\u0004\bB\u0010<R\u001a\u0010\r\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b@\u00106\u001a\u0004\b=\u0010,R\u001a\u0010\u000e\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\bB\u00106\u001a\u0004\b5\u0010,R\u001a\u0010\u000f\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\bA\u00106\u001a\u0004\b8\u0010,R\u001a\u0010\u0010\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b&\u00106\u001a\u0004\b:\u0010,R\u001a\u0010\u0012\u001a\u00020\u00118\u0016X\u0096\u0004¢\u0006\f\n\u0004\bC\u0010D\u001a\u0004\b?\u0010ER\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0006¢\u0006\f\n\u0004\bF\u0010G\u001a\u0004\bH\u0010IR\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00138\u0006¢\u0006\f\n\u0004\bJ\u0010G\u001a\u0004\bF\u0010IR\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u00168\u0006¢\u0006\f\n\u0004\bK\u0010L\u001a\u0004\bM\u0010NR\u0019\u0010\u0018\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bH\u00102\u001a\u0004\bO\u00104R\u0017\u0010\u001a\u001a\u00020\u00198\u0006¢\u0006\f\n\u0004\bP\u0010Q\u001a\u0004\bK\u0010RR\u0019\u0010\u001b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bS\u00102\u001a\u0004\bT\u00104R\u0017\u0010\u001c\u001a\u00020\u00198\u0006¢\u0006\f\n\u0004\bU\u0010Q\u001a\u0004\bV\u0010RR\u0017\u0010\u001e\u001a\u00020\u001d8\u0006¢\u0006\f\n\u0004\bV\u0010W\u001a\u0004\bX\u0010YR\u0017\u0010\u001f\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\bT\u0010;\u001a\u0004\bS\u0010<R\u0017\u0010 \u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\bX\u0010;\u001a\u0004\bP\u0010<R\u0017\u0010!\u001a\u00020\u00198\u0006¢\u0006\f\n\u0004\bZ\u0010Q\u001a\u0004\bJ\u0010RR\u0017\u0010\"\u001a\u00020\u00198\u0006¢\u0006\f\n\u0004\bO\u0010Q\u001a\u0004\bZ\u0010RR\u0017\u0010#\u001a\u00020\u00198\u0006¢\u0006\f\n\u0004\bM\u0010Q\u001a\u0004\bU\u0010R¨\u0006["}, d2 = {"Lcom/oplus/aiunit/vision/yin$d;", "Lcom/oplus/aiunit/vision/yin;", "Landroid/net/Uri;", "uri", "", "videoRotationDegrees", "layerZ", "", "alpha", "offsetXPx", "offsetYPx", "scale", "rotationDeg", "childWidthPx", "childHeightPx", "childLeftPx", "childTopPx", "Lcom/heytap/health/video/api/DepthOverlayExportTrack;", "exportTrack", "Landroid/graphics/Bitmap;", "foregroundSlotMask", "backgroundSlotMask", "Lcom/oplus/aiunit/vision/i9n;", "textureWindow", "portraitUri", "", "dofEnabled", "outlineFusedUri", "outlineEffectEnabled", "Lcom/oplus/aiunit/vision/dxd;", "outlineParams", "maskThreshold", "maskSoftness", "clampPanToMask", "portraitOnlySampling", "opaqueInsideSlotMask", "<init>", "(Landroid/net/Uri;IIFFFFFIIIILcom/heytap/health/video/api/DepthOverlayExportTrack;Landroid/graphics/Bitmap;Landroid/graphics/Bitmap;Lcom/oplus/aiunit/vision/i9n;Landroid/net/Uri;ZLandroid/net/Uri;ZLcom/oplus/aiunit/vision/dxd;FFZZZ)V", CmcdData.STREAM_TYPE_LIVE, "(Landroid/net/Uri;IIFFFFFIIIILcom/heytap/health/video/api/DepthOverlayExportTrack;Landroid/graphics/Bitmap;Landroid/graphics/Bitmap;Lcom/oplus/aiunit/vision/i9n;Landroid/net/Uri;ZLandroid/net/Uri;ZLcom/oplus/aiunit/vision/dxd;FFZZZ)Lcom/oplus/aiunit/vision/yin$d;", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", Vo2MaxRecord.MeasurementMethod.OTHER, "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Landroid/net/Uri;", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "()Landroid/net/Uri;", "b", "I", "B", "c", "g", "d", UserInfo.SEX_FEMALE, "()F", "e", CmcdData.STREAMING_FORMAT_HLS, "f", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "k", "j", CmcdData.OBJECT_TYPE_MANIFEST, "Lcom/heytap/health/video/api/DepthOverlayExportTrack;", "()Lcom/heytap/health/video/api/DepthOverlayExportTrack;", "n", "Landroid/graphics/Bitmap;", "q", "()Landroid/graphics/Bitmap;", "o", TtmlNode.TAG_P, "Lcom/oplus/aiunit/vision/i9n;", "z", "()Lcom/oplus/aiunit/vision/i9n;", "y", "r", "Z", "()Z", CmcdData.STREAMING_FORMAT_SS, "v", "t", "u", "Lcom/oplus/aiunit/vision/dxd;", "w", "()Lcom/oplus/aiunit/vision/dxd;", "x", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.oplus.aiunit.vision.yin$d, reason: from toString */
    public static final /* data */ class Video extends yin {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final Uri uri;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final int videoRotationDegrees;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final int layerZ;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final float alpha;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public final float offsetXPx;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        public final float offsetYPx;

        /* renamed from: g, reason: from kotlin metadata and from toString */
        public final float scale;

        /* renamed from: h, reason: from kotlin metadata and from toString */
        public final float rotationDeg;

        /* renamed from: i, reason: from kotlin metadata and from toString */
        public final int childWidthPx;

        /* renamed from: j, reason: from kotlin metadata and from toString */
        public final int childHeightPx;

        /* renamed from: k, reason: from kotlin metadata and from toString */
        public final int childLeftPx;

        /* renamed from: l, reason: from kotlin metadata and from toString */
        public final int childTopPx;

        /* renamed from: m, reason: from kotlin metadata and from toString */
        @NotNull
        public final DepthOverlayExportTrack exportTrack;

        /* renamed from: n, reason: from kotlin metadata and from toString */
        @Nullable
        public final Bitmap foregroundSlotMask;

        /* renamed from: o, reason: from kotlin metadata and from toString */
        @Nullable
        public final Bitmap backgroundSlotMask;

        /* renamed from: p, reason: from kotlin metadata and from toString */
        @Nullable
        public final TextureWindowState textureWindow;

        /* renamed from: q, reason: from kotlin metadata and from toString */
        @Nullable
        public final Uri portraitUri;

        /* renamed from: r, reason: from kotlin metadata and from toString */
        public final boolean dofEnabled;

        /* renamed from: s, reason: from kotlin metadata and from toString */
        @Nullable
        public final Uri outlineFusedUri;

        /* renamed from: t, reason: from kotlin metadata and from toString */
        public final boolean outlineEffectEnabled;

        /* renamed from: u, reason: from kotlin metadata and from toString */
        @NotNull
        public final OutlineMaskParams outlineParams;

        /* renamed from: v, reason: from kotlin metadata and from toString */
        public final float maskThreshold;

        /* renamed from: w, reason: from kotlin metadata and from toString */
        public final float maskSoftness;

        /* renamed from: x, reason: from kotlin metadata and from toString */
        public final boolean clampPanToMask;

        /* renamed from: y, reason: from kotlin metadata and from toString */
        public final boolean portraitOnlySampling;

        /* renamed from: z, reason: from kotlin metadata and from toString */
        public final boolean opaqueInsideSlotMask;

        /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
            java.lang.NullPointerException
            */
        public /* synthetic */ Video(android.net.Uri r30, int r31, int r32, float r33, float r34, float r35, float r36, float r37, int r38, int r39, int r40, int r41, com.heytap.health.video.api.DepthOverlayExportTrack r42, android.graphics.Bitmap r43, android.graphics.Bitmap r44, com.oplus.aiunit.vision.TextureWindowState r45, android.net.Uri r46, boolean r47, android.net.Uri r48, boolean r49, com.oplus.aiunit.vision.OutlineMaskParams r50, float r51, float r52, boolean r53, boolean r54, boolean r55, int r56, kotlin.jvm.internal.DefaultConstructorMarker r57) {
            /*
                Method dump skipped, instructions count: 231
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.yin.Video.<init>(android.net.Uri, int, int, float, float, float, float, float, int, int, int, int, com.heytap.health.video.api.DepthOverlayExportTrack, android.graphics.Bitmap, android.graphics.Bitmap, com.oplus.aiunit.vision.i9n, android.net.Uri, boolean, android.net.Uri, boolean, com.oplus.aiunit.vision.dxd, float, float, boolean, boolean, boolean, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
        }

        public static /* synthetic */ Video m(Video video, Uri uri, int i, int i2, float f, float f2, float f3, float f4, float f5, int i3, int i4, int i5, int i6, DepthOverlayExportTrack depthOverlayExportTrack, Bitmap bitmap, Bitmap bitmap2, TextureWindowState textureWindowState, Uri uri2, boolean z, Uri uri3, boolean z2, OutlineMaskParams outlineMaskParams, float f6, float f7, boolean z3, boolean z4, boolean z5, int i7, Object obj) {
            boolean z6;
            boolean z7;
            Uri uri4 = (i7 & 1) != 0 ? video.uri : uri;
            int i8 = (i7 & 2) != 0 ? video.videoRotationDegrees : i;
            int i9 = (i7 & 4) != 0 ? video.layerZ : i2;
            float f8 = (i7 & 8) != 0 ? video.alpha : f;
            float f9 = (i7 & 16) != 0 ? video.offsetXPx : f2;
            float f10 = (i7 & 32) != 0 ? video.offsetYPx : f3;
            float f11 = (i7 & 64) != 0 ? video.scale : f4;
            float f12 = (i7 & 128) != 0 ? video.rotationDeg : f5;
            int i10 = (i7 & 256) != 0 ? video.childWidthPx : i3;
            int i11 = (i7 & 512) != 0 ? video.childHeightPx : i4;
            int i12 = (i7 & 1024) != 0 ? video.childLeftPx : i5;
            int i13 = (i7 & 2048) != 0 ? video.childTopPx : i6;
            DepthOverlayExportTrack depthOverlayExportTrack2 = (i7 & 4096) != 0 ? video.exportTrack : depthOverlayExportTrack;
            Bitmap bitmap3 = (i7 & 8192) != 0 ? video.foregroundSlotMask : bitmap;
            Uri uri5 = uri4;
            Bitmap bitmap4 = (i7 & 16384) != 0 ? video.backgroundSlotMask : bitmap2;
            TextureWindowState textureWindowState2 = (i7 & 32768) != 0 ? video.textureWindow : textureWindowState;
            Uri uri6 = (i7 & 65536) != 0 ? video.portraitUri : uri2;
            boolean z8 = (i7 & 131072) != 0 ? video.dofEnabled : z;
            Uri uri7 = (i7 & 262144) != 0 ? video.outlineFusedUri : uri3;
            boolean z9 = (i7 & 524288) != 0 ? video.outlineEffectEnabled : z2;
            OutlineMaskParams outlineMaskParams2 = (i7 & 1048576) != 0 ? video.outlineParams : outlineMaskParams;
            float f13 = (i7 & 2097152) != 0 ? video.maskThreshold : f6;
            float f14 = (i7 & 4194304) != 0 ? video.maskSoftness : f7;
            boolean z10 = (i7 & 8388608) != 0 ? video.clampPanToMask : z3;
            boolean z11 = (i7 & 16777216) != 0 ? video.portraitOnlySampling : z4;
            if ((i7 & 33554432) != 0) {
                z7 = z11;
                z6 = video.opaqueInsideSlotMask;
            } else {
                z6 = z5;
                z7 = z11;
            }
            return video.l(uri5, i8, i9, f8, f9, f10, f11, f12, i10, i11, i12, i13, depthOverlayExportTrack2, bitmap3, bitmap4, textureWindowState2, uri6, z8, uri7, z9, outlineMaskParams2, f13, f14, z10, z7, z6);
        }

        @NotNull
        /* renamed from: A, reason: from getter */
        public final Uri getUri() {
            return this.uri;
        }

        /* renamed from: B, reason: from getter */
        public final int getVideoRotationDegrees() {
            return this.videoRotationDegrees;
        }

        @Override // com.oplus.aiunit.vision.yin
        /* renamed from: a, reason: from getter */
        public float getAlpha() {
            return this.alpha;
        }

        @Override // com.oplus.aiunit.vision.yin
        /* renamed from: b, reason: from getter */
        public int getChildHeightPx() {
            return this.childHeightPx;
        }

        @Override // com.oplus.aiunit.vision.yin
        /* renamed from: c, reason: from getter */
        public int getChildLeftPx() {
            return this.childLeftPx;
        }

        @Override // com.oplus.aiunit.vision.yin
        /* renamed from: d, reason: from getter */
        public int getChildTopPx() {
            return this.childTopPx;
        }

        @Override // com.oplus.aiunit.vision.yin
        /* renamed from: e, reason: from getter */
        public int getChildWidthPx() {
            return this.childWidthPx;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Video)) {
                return false;
            }
            Video video = (Video) other;
            return Intrinsics.areEqual(this.uri, video.uri) && this.videoRotationDegrees == video.videoRotationDegrees && this.layerZ == video.layerZ && Float.compare(this.alpha, video.alpha) == 0 && Float.compare(this.offsetXPx, video.offsetXPx) == 0 && Float.compare(this.offsetYPx, video.offsetYPx) == 0 && Float.compare(this.scale, video.scale) == 0 && Float.compare(this.rotationDeg, video.rotationDeg) == 0 && this.childWidthPx == video.childWidthPx && this.childHeightPx == video.childHeightPx && this.childLeftPx == video.childLeftPx && this.childTopPx == video.childTopPx && this.exportTrack == video.exportTrack && Intrinsics.areEqual(this.foregroundSlotMask, video.foregroundSlotMask) && Intrinsics.areEqual(this.backgroundSlotMask, video.backgroundSlotMask) && Intrinsics.areEqual(this.textureWindow, video.textureWindow) && Intrinsics.areEqual(this.portraitUri, video.portraitUri) && this.dofEnabled == video.dofEnabled && Intrinsics.areEqual(this.outlineFusedUri, video.outlineFusedUri) && this.outlineEffectEnabled == video.outlineEffectEnabled && Intrinsics.areEqual(this.outlineParams, video.outlineParams) && Float.compare(this.maskThreshold, video.maskThreshold) == 0 && Float.compare(this.maskSoftness, video.maskSoftness) == 0 && this.clampPanToMask == video.clampPanToMask && this.portraitOnlySampling == video.portraitOnlySampling && this.opaqueInsideSlotMask == video.opaqueInsideSlotMask;
        }

        @Override // com.oplus.aiunit.vision.yin
        @NotNull
        /* renamed from: f, reason: from getter */
        public DepthOverlayExportTrack getExportTrack() {
            return this.exportTrack;
        }

        @Override // com.oplus.aiunit.vision.yin
        /* renamed from: g, reason: from getter */
        public int getLayerZ() {
            return this.layerZ;
        }

        @Override // com.oplus.aiunit.vision.yin
        /* renamed from: h, reason: from getter */
        public float getOffsetXPx() {
            return this.offsetXPx;
        }

        public int hashCode() {
            int iHashCode = ((((((((((((((((((((((((this.uri.hashCode() * 31) + Integer.hashCode(this.videoRotationDegrees)) * 31) + Integer.hashCode(this.layerZ)) * 31) + Float.hashCode(this.alpha)) * 31) + Float.hashCode(this.offsetXPx)) * 31) + Float.hashCode(this.offsetYPx)) * 31) + Float.hashCode(this.scale)) * 31) + Float.hashCode(this.rotationDeg)) * 31) + Integer.hashCode(this.childWidthPx)) * 31) + Integer.hashCode(this.childHeightPx)) * 31) + Integer.hashCode(this.childLeftPx)) * 31) + Integer.hashCode(this.childTopPx)) * 31) + this.exportTrack.hashCode()) * 31;
            Bitmap bitmap = this.foregroundSlotMask;
            int iHashCode2 = (iHashCode + (bitmap == null ? 0 : bitmap.hashCode())) * 31;
            Bitmap bitmap2 = this.backgroundSlotMask;
            int iHashCode3 = (iHashCode2 + (bitmap2 == null ? 0 : bitmap2.hashCode())) * 31;
            TextureWindowState textureWindowState = this.textureWindow;
            int iHashCode4 = (iHashCode3 + (textureWindowState == null ? 0 : textureWindowState.hashCode())) * 31;
            Uri uri = this.portraitUri;
            int iHashCode5 = (((iHashCode4 + (uri == null ? 0 : uri.hashCode())) * 31) + Boolean.hashCode(this.dofEnabled)) * 31;
            Uri uri2 = this.outlineFusedUri;
            return ((((((((((((((iHashCode5 + (uri2 != null ? uri2.hashCode() : 0)) * 31) + Boolean.hashCode(this.outlineEffectEnabled)) * 31) + this.outlineParams.hashCode()) * 31) + Float.hashCode(this.maskThreshold)) * 31) + Float.hashCode(this.maskSoftness)) * 31) + Boolean.hashCode(this.clampPanToMask)) * 31) + Boolean.hashCode(this.portraitOnlySampling)) * 31) + Boolean.hashCode(this.opaqueInsideSlotMask);
        }

        @Override // com.oplus.aiunit.vision.yin
        /* renamed from: i, reason: from getter */
        public float getOffsetYPx() {
            return this.offsetYPx;
        }

        @Override // com.oplus.aiunit.vision.yin
        /* renamed from: j, reason: from getter */
        public float getRotationDeg() {
            return this.rotationDeg;
        }

        @Override // com.oplus.aiunit.vision.yin
        /* renamed from: k, reason: from getter */
        public float getScale() {
            return this.scale;
        }

        @NotNull
        public final Video l(@NotNull Uri uri, int videoRotationDegrees, int layerZ, float alpha, float offsetXPx, float offsetYPx, float scale, float rotationDeg, int childWidthPx, int childHeightPx, int childLeftPx, int childTopPx, @NotNull DepthOverlayExportTrack exportTrack, @Nullable Bitmap foregroundSlotMask, @Nullable Bitmap backgroundSlotMask, @Nullable TextureWindowState textureWindow, @Nullable Uri portraitUri, boolean dofEnabled, @Nullable Uri outlineFusedUri, boolean outlineEffectEnabled, @NotNull OutlineMaskParams outlineParams, float maskThreshold, float maskSoftness, boolean clampPanToMask, boolean portraitOnlySampling, boolean opaqueInsideSlotMask) {
            Intrinsics.checkNotNullParameter(uri, "uri");
            Intrinsics.checkNotNullParameter(exportTrack, "exportTrack");
            Intrinsics.checkNotNullParameter(outlineParams, "outlineParams");
            return new Video(uri, videoRotationDegrees, layerZ, alpha, offsetXPx, offsetYPx, scale, rotationDeg, childWidthPx, childHeightPx, childLeftPx, childTopPx, exportTrack, foregroundSlotMask, backgroundSlotMask, textureWindow, portraitUri, dofEnabled, outlineFusedUri, outlineEffectEnabled, outlineParams, maskThreshold, maskSoftness, clampPanToMask, portraitOnlySampling, opaqueInsideSlotMask);
        }

        @Nullable
        /* renamed from: n, reason: from getter */
        public final Bitmap getBackgroundSlotMask() {
            return this.backgroundSlotMask;
        }

        /* renamed from: o, reason: from getter */
        public final boolean getClampPanToMask() {
            return this.clampPanToMask;
        }

        /* renamed from: p, reason: from getter */
        public final boolean getDofEnabled() {
            return this.dofEnabled;
        }

        @Nullable
        /* renamed from: q, reason: from getter */
        public final Bitmap getForegroundSlotMask() {
            return this.foregroundSlotMask;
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
            return "Video(uri=" + this.uri + ", videoRotationDegrees=" + this.videoRotationDegrees + ", layerZ=" + this.layerZ + ", alpha=" + this.alpha + ", offsetXPx=" + this.offsetXPx + ", offsetYPx=" + this.offsetYPx + ", scale=" + this.scale + ", rotationDeg=" + this.rotationDeg + ", childWidthPx=" + this.childWidthPx + ", childHeightPx=" + this.childHeightPx + ", childLeftPx=" + this.childLeftPx + ", childTopPx=" + this.childTopPx + ", exportTrack=" + this.exportTrack + ", foregroundSlotMask=" + this.foregroundSlotMask + ", backgroundSlotMask=" + this.backgroundSlotMask + ", textureWindow=" + this.textureWindow + ", portraitUri=" + this.portraitUri + ", dofEnabled=" + this.dofEnabled + ", outlineFusedUri=" + this.outlineFusedUri + ", outlineEffectEnabled=" + this.outlineEffectEnabled + ", outlineParams=" + this.outlineParams + ", maskThreshold=" + this.maskThreshold + ", maskSoftness=" + this.maskSoftness + ", clampPanToMask=" + this.clampPanToMask + ", portraitOnlySampling=" + this.portraitOnlySampling + ", opaqueInsideSlotMask=" + this.opaqueInsideSlotMask + ")";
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
        public Video(@NotNull Uri uri, int i, int i2, float f, float f2, float f3, float f4, float f5, int i3, int i4, int i5, int i6, @NotNull DepthOverlayExportTrack exportTrack, @Nullable Bitmap bitmap, @Nullable Bitmap bitmap2, @Nullable TextureWindowState textureWindowState, @Nullable Uri uri2, boolean z, @Nullable Uri uri3, boolean z2, @NotNull OutlineMaskParams outlineParams, float f6, float f7, boolean z3, boolean z4, boolean z5) {
            super(null);
            Intrinsics.checkNotNullParameter(uri, "uri");
            Intrinsics.checkNotNullParameter(exportTrack, "exportTrack");
            Intrinsics.checkNotNullParameter(outlineParams, "outlineParams");
            this.uri = uri;
            this.videoRotationDegrees = i;
            this.layerZ = i2;
            this.alpha = f;
            this.offsetXPx = f2;
            this.offsetYPx = f3;
            this.scale = f4;
            this.rotationDeg = f5;
            this.childWidthPx = i3;
            this.childHeightPx = i4;
            this.childLeftPx = i5;
            this.childTopPx = i6;
            this.exportTrack = exportTrack;
            this.foregroundSlotMask = bitmap;
            this.backgroundSlotMask = bitmap2;
            this.textureWindow = textureWindowState;
            this.portraitUri = uri2;
            this.dofEnabled = z;
            this.outlineFusedUri = uri3;
            this.outlineEffectEnabled = z2;
            this.outlineParams = outlineParams;
            this.maskThreshold = f6;
            this.maskSoftness = f7;
            this.clampPanToMask = z3;
            this.portraitOnlySampling = z4;
            this.opaqueInsideSlotMask = z5;
        }
    }
}
