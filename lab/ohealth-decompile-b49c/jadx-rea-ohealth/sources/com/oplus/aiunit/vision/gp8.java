package com.oplus.aiunit.vision;

import android.content.Context;
import android.media.MediaExtractor;
import android.media.MediaFormat;
import android.net.Uri;
import android.view.Display;
import android.view.WindowManager;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengine.model.UserInfo;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0007\bÀ\u0002\u0018\u00002\u00020\u0001:\u0001+B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\u000bJ\u001d\u0010\u000e\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u0004¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u0006¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\u0006¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0018\u001a\u00020\t2\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u001f\u0010\u001c\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001c\u0010\u001dJ3\u0010\"\u001a\u00020!2\u0006\u0010\u001f\u001a\u00020\u001e2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u0010\u001a\u00020\u00062\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\"\u0010#J%\u0010$\u001a\u00020!2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b$\u0010%J\u0017\u0010'\u001a\u00020&2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b'\u0010(J\u0017\u0010)\u001a\u00020&2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b)\u0010(J\u0017\u0010+\u001a\u00020\u001e2\u0006\u0010*\u001a\u00020&H\u0002¢\u0006\u0004\b+\u0010,¨\u0006-"}, d2 = {"Lcom/oplus/aiunit/vision/gp8;", "", "<init>", "()V", "Landroid/media/MediaFormat;", "format", "Lcom/oplus/aiunit/vision/gp8$a;", "c", "(Landroid/media/MediaFormat;)Lcom/oplus/aiunit/vision/gp8$a;", "", "e", "(Landroid/media/MediaFormat;)F", TtmlNode.RUBY_CONTAINER, "decoderFormat", "d", "(Lcom/oplus/aiunit/vision/gp8$a;Landroid/media/MediaFormat;)Lcom/oplus/aiunit/vision/gp8$a;", "info", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Lcom/oplus/aiunit/vision/gp8$a;)Lcom/oplus/aiunit/vision/gp8$a;", "", CmcdData.STREAMING_FORMAT_HLS, "(Lcom/oplus/aiunit/vision/gp8$a;)Z", "Landroid/content/Context;", "context", "b", "(Landroid/content/Context;)F", "Landroid/net/Uri;", "uri", "j", "(Landroid/content/Context;Landroid/net/Uri;)Lcom/oplus/aiunit/vision/gp8$a;", "", "tag", "displayPeakNits", "", "f", "(Ljava/lang/String;Landroid/net/Uri;Lcom/oplus/aiunit/vision/gp8$a;Ljava/lang/Float;)V", "g", "(Landroid/content/Context;Ljava/lang/String;Landroid/net/Uri;)V", "", "k", "(Landroid/media/MediaFormat;)I", CmcdData.STREAM_TYPE_LIVE, "value", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(I)Ljava/lang/String;", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHdrColorMetadata.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HdrColorMetadata.kt\ncom/heytap/health/video/internal/render/HdrColorMetadata\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,211:1\n1#2:212\n*E\n"})
/* loaded from: classes10.dex */
public final class gp8 {

    @NotNull
    public static final gp8 a = new gp8();

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0016\b\u0086\b\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\u0002\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ`\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00022\b\b\u0002\u0010\t\u001a\u00020\u00022\b\b\u0002\u0010\n\u001a\u00020\u00022\b\b\u0002\u0010\f\u001a\u00020\u000bHÆ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0017\u001a\u00020\u000b2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0019\u001a\u0004\b\u001a\u0010\u0015R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0019\u001a\u0004\b\u001c\u0010\u0015R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u0019\u001a\u0004\b\u001d\u0010\u0015R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0019\u001a\u0004\b!\u0010\u0015R\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\"\u0010\u0019\u001a\u0004\b#\u0010\u0015R\u0017\u0010\n\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u0019\u001a\u0004\b\"\u0010\u0015R\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b!\u0010$\u001a\u0004\b%\u0010&¨\u0006'"}, d2 = {"Lcom/oplus/aiunit/vision/gp8$a;", "", "", "colorStandard", "colorTransfer", "colorRange", "", "hdrPeakNits", "maxContentLightLevel", "maxFrameAverageLightLevel", "effectiveTransfer", "", "needsToneMap", "<init>", "(IIIFIIIZ)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(IIIFIIIZ)Lcom/oplus/aiunit/vision/gp8$a;", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "equals", "(Ljava/lang/Object;)Z", "I", "d", "b", "e", "c", UserInfo.SEX_FEMALE, "g", "()F", CmcdData.STREAMING_FORMAT_HLS, "f", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Z", "j", "()Z", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.oplus.aiunit.vision.gp8$a, reason: from toString */
    public static final /* data */ class VideoColorInfo {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final int colorStandard;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final int colorTransfer;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final int colorRange;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final float hdrPeakNits;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public final int maxContentLightLevel;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        public final int maxFrameAverageLightLevel;

        /* renamed from: g, reason: from kotlin metadata and from toString */
        public final int effectiveTransfer;

        /* renamed from: h, reason: from kotlin metadata and from toString */
        public final boolean needsToneMap;

        public VideoColorInfo(int i, int i2, int i3, float f, int i4, int i5, int i6, boolean z) {
            this.colorStandard = i;
            this.colorTransfer = i2;
            this.colorRange = i3;
            this.hdrPeakNits = f;
            this.maxContentLightLevel = i4;
            this.maxFrameAverageLightLevel = i5;
            this.effectiveTransfer = i6;
            this.needsToneMap = z;
        }

        public static /* synthetic */ VideoColorInfo b(VideoColorInfo videoColorInfo, int i, int i2, int i3, float f, int i4, int i5, int i6, boolean z, int i7, Object obj) {
            if ((i7 & 1) != 0) {
                i = videoColorInfo.colorStandard;
            }
            if ((i7 & 2) != 0) {
                i2 = videoColorInfo.colorTransfer;
            }
            if ((i7 & 4) != 0) {
                i3 = videoColorInfo.colorRange;
            }
            if ((i7 & 8) != 0) {
                f = videoColorInfo.hdrPeakNits;
            }
            if ((i7 & 16) != 0) {
                i4 = videoColorInfo.maxContentLightLevel;
            }
            if ((i7 & 32) != 0) {
                i5 = videoColorInfo.maxFrameAverageLightLevel;
            }
            if ((i7 & 64) != 0) {
                i6 = videoColorInfo.effectiveTransfer;
            }
            if ((i7 & 128) != 0) {
                z = videoColorInfo.needsToneMap;
            }
            int i8 = i6;
            boolean z2 = z;
            int i9 = i4;
            int i10 = i5;
            return videoColorInfo.a(i, i2, i3, f, i9, i10, i8, z2);
        }

        @NotNull
        public final VideoColorInfo a(int colorStandard, int colorTransfer, int colorRange, float hdrPeakNits, int maxContentLightLevel, int maxFrameAverageLightLevel, int effectiveTransfer, boolean needsToneMap) {
            return new VideoColorInfo(colorStandard, colorTransfer, colorRange, hdrPeakNits, maxContentLightLevel, maxFrameAverageLightLevel, effectiveTransfer, needsToneMap);
        }

        /* renamed from: c, reason: from getter */
        public final int getColorRange() {
            return this.colorRange;
        }

        /* renamed from: d, reason: from getter */
        public final int getColorStandard() {
            return this.colorStandard;
        }

        /* renamed from: e, reason: from getter */
        public final int getColorTransfer() {
            return this.colorTransfer;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof VideoColorInfo)) {
                return false;
            }
            VideoColorInfo videoColorInfo = (VideoColorInfo) other;
            return this.colorStandard == videoColorInfo.colorStandard && this.colorTransfer == videoColorInfo.colorTransfer && this.colorRange == videoColorInfo.colorRange && Float.compare(this.hdrPeakNits, videoColorInfo.hdrPeakNits) == 0 && this.maxContentLightLevel == videoColorInfo.maxContentLightLevel && this.maxFrameAverageLightLevel == videoColorInfo.maxFrameAverageLightLevel && this.effectiveTransfer == videoColorInfo.effectiveTransfer && this.needsToneMap == videoColorInfo.needsToneMap;
        }

        /* renamed from: f, reason: from getter */
        public final int getEffectiveTransfer() {
            return this.effectiveTransfer;
        }

        /* renamed from: g, reason: from getter */
        public final float getHdrPeakNits() {
            return this.hdrPeakNits;
        }

        /* renamed from: h, reason: from getter */
        public final int getMaxContentLightLevel() {
            return this.maxContentLightLevel;
        }

        public int hashCode() {
            return (((((((((((((Integer.hashCode(this.colorStandard) * 31) + Integer.hashCode(this.colorTransfer)) * 31) + Integer.hashCode(this.colorRange)) * 31) + Float.hashCode(this.hdrPeakNits)) * 31) + Integer.hashCode(this.maxContentLightLevel)) * 31) + Integer.hashCode(this.maxFrameAverageLightLevel)) * 31) + Integer.hashCode(this.effectiveTransfer)) * 31) + Boolean.hashCode(this.needsToneMap);
        }

        /* renamed from: i, reason: from getter */
        public final int getMaxFrameAverageLightLevel() {
            return this.maxFrameAverageLightLevel;
        }

        /* renamed from: j, reason: from getter */
        public final boolean getNeedsToneMap() {
            return this.needsToneMap;
        }

        @NotNull
        public String toString() {
            return "VideoColorInfo(colorStandard=" + this.colorStandard + ", colorTransfer=" + this.colorTransfer + ", colorRange=" + this.colorRange + ", hdrPeakNits=" + this.hdrPeakNits + ", maxContentLightLevel=" + this.maxContentLightLevel + ", maxFrameAverageLightLevel=" + this.maxFrameAverageLightLevel + ", effectiveTransfer=" + this.effectiveTransfer + ", needsToneMap=" + this.needsToneMap + ")";
        }
    }

    public final String a(int value) {
        return value != 1 ? value != 2 ? "UNKNOWN" : "LIMITED" : "FULL";
    }

    public final float b(@NotNull Context context) {
        Display.HdrCapabilities hdrCapabilities;
        Intrinsics.checkNotNullParameter(context, "context");
        WindowManager windowManager = (WindowManager) context.getSystemService(WindowManager.class);
        Display defaultDisplay = windowManager != null ? windowManager.getDefaultDisplay() : null;
        float desiredMaxLuminance = (defaultDisplay == null || (hdrCapabilities = defaultDisplay.getHdrCapabilities()) == null) ? 0.0f : hdrCapabilities.getDesiredMaxLuminance();
        if (desiredMaxLuminance > 1.0f) {
            return desiredMaxLuminance;
        }
        return 1000.0f;
    }

    @NotNull
    public final VideoColorInfo c(@NotNull MediaFormat format) {
        Intrinsics.checkNotNullParameter(format, "format");
        mb7 mb7Var = mb7.a;
        int iF = mb7Var.f(format);
        int iG = mb7Var.g(format);
        return new VideoColorInfo(iF, iG, format.containsKey("color-range") ? format.getInteger("color-range") : 2, e(format), k(format), l(format), j97.a.i(iF, iG), iF == 6 && (iG == 6 || iG == 7));
    }

    @NotNull
    public final VideoColorInfo d(@NotNull VideoColorInfo container, @NotNull MediaFormat decoderFormat) {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(decoderFormat, "decoderFormat");
        boolean z = decoderFormat.containsKey("color-standard") || decoderFormat.containsKey("color-transfer");
        VideoColorInfo videoColorInfoC = c(decoderFormat);
        if (z) {
            container = VideoColorInfo.b(videoColorInfoC, 0, 0, 0, Math.max(container.getHdrPeakNits(), videoColorInfoC.getHdrPeakNits()), Math.max(container.getMaxContentLightLevel(), videoColorInfoC.getMaxContentLightLevel()), Math.max(container.getMaxFrameAverageLightLevel(), videoColorInfoC.getMaxFrameAverageLightLevel()), 0, false, 199, null);
        }
        return i(container);
    }

    public final float e(@NotNull MediaFormat format) {
        Intrinsics.checkNotNullParameter(format, "format");
        int iMax = Math.max(k(format), l(format));
        if (iMax > 0) {
            return iMax;
        }
        mb7.a.g(format);
        return 1000.0f;
    }

    public final void f(@NotNull String tag, @Nullable Uri uri, @NotNull VideoColorInfo info, @Nullable Float displayPeakNits) {
        String str;
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(info, "info");
        String str2 = null;
        if (displayPeakNits != null) {
            str = " displayPeakNits=" + displayPeakNits.floatValue();
        } else {
            str = null;
        }
        if (str == null) {
            str = "";
        }
        if (uri != null) {
            str2 = " uri=" + uri;
        }
        String str3 = str2 != null ? str2 : "";
        j97 j97Var = j97.a;
        tho.d(tag, "video HDR/SDR color" + str3 + ": standard=" + j97Var.a(info.getColorStandard()) + "(" + info.getColorStandard() + ") transfer=" + j97Var.b(info.getColorTransfer()) + "(" + info.getColorTransfer() + ") range=" + a(info.getColorRange()) + "(" + info.getColorRange() + ") effectiveTransfer=" + j97Var.b(info.getEffectiveTransfer()) + "(" + info.getEffectiveTransfer() + ") maxCLL=" + info.getMaxContentLightLevel() + " maxFALL=" + info.getMaxFrameAverageLightLevel() + " hdrPeakNits=" + info.getHdrPeakNits() + " needsToneMap=" + info.getNeedsToneMap() + str);
    }

    public final void g(@NotNull Context context, @NotNull String tag, @NotNull Uri uri) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(uri, "uri");
        VideoColorInfo videoColorInfoJ = j(context, uri);
        if (videoColorInfoJ != null) {
            f(tag, uri, videoColorInfoJ, Float.valueOf(b(context)));
            return;
        }
        tho.e(tag, "video color probe failed uri=" + uri);
    }

    public final boolean h(@NotNull VideoColorInfo info) {
        Intrinsics.checkNotNullParameter(info, "info");
        if (info.getColorStandard() == 6) {
            return info.getColorTransfer() == 6 || info.getColorTransfer() == 7;
        }
        return false;
    }

    @NotNull
    public final VideoColorInfo i(@NotNull VideoColorInfo info) {
        Intrinsics.checkNotNullParameter(info, "info");
        return (info.getColorStandard() == 6 && (info.getColorTransfer() == 6 || info.getColorTransfer() == 7)) ? VideoColorInfo.b(info, 0, 0, 0, 0.0f, 0, 0, j97.a.i(info.getColorStandard(), info.getColorTransfer()), true, 63, null) : VideoColorInfo.b(info, 0, 3, 0, 0.0f, 0, 0, 3, false, 61, null);
    }

    @Nullable
    public final VideoColorInfo j(@NotNull Context context, @NotNull Uri uri) {
        int iB;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        MediaExtractor mediaExtractor = new MediaExtractor();
        VideoColorInfo videoColorInfoC = null;
        try {
            try {
                mediaExtractor.setDataSource(context, uri, (Map<String, String>) null);
                iB = mb7.a.B(mediaExtractor);
            } catch (Exception unused) {
                Result.Companion companion = Result.INSTANCE;
                mediaExtractor.release();
                Result.m4889constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                try {
                    Result.Companion companion2 = Result.INSTANCE;
                    mediaExtractor.release();
                    Result.m4889constructorimpl(Unit.INSTANCE);
                } catch (Throwable th2) {
                    Result.Companion companion3 = Result.INSTANCE;
                    Result.m4889constructorimpl(ResultKt.createFailure(th2));
                }
                throw th;
            }
        } catch (Throwable th3) {
            Result.Companion companion4 = Result.INSTANCE;
            Result.m4889constructorimpl(ResultKt.createFailure(th3));
        }
        if (iB >= 0) {
            MediaFormat trackFormat = mediaExtractor.getTrackFormat(iB);
            Intrinsics.checkNotNullExpressionValue(trackFormat, "getTrackFormat(...)");
            videoColorInfoC = c(trackFormat);
            Result.Companion companion5 = Result.INSTANCE;
            mediaExtractor.release();
            Result.m4889constructorimpl(Unit.INSTANCE);
            return videoColorInfoC;
        }
        try {
            Result.Companion companion6 = Result.INSTANCE;
            mediaExtractor.release();
            Result.m4889constructorimpl(Unit.INSTANCE);
            return null;
        } catch (Throwable th4) {
            Result.Companion companion7 = Result.INSTANCE;
            Result.m4889constructorimpl(ResultKt.createFailure(th4));
            return null;
        }
    }

    public final int k(MediaFormat format) {
        if (format.containsKey("max-content-light-level")) {
            return format.getInteger("max-content-light-level");
        }
        return 0;
    }

    public final int l(MediaFormat format) {
        if (format.containsKey("max-frame-average-light-level")) {
            return format.getInteger("max-frame-average-light-level");
        }
        return 0;
    }
}
