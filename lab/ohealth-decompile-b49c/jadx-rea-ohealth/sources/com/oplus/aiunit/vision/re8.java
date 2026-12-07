package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import androidx.constraintlayout.motion.widget.Key;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.video.api.ThumbnailDataSource;
import com.heytap.health.video.internal.export.NormalSdrThumbnailExtractor;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0011\b\u0000\u0018\u0000 :2\u00020\u0001:\u0001\u000bB\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ1\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0016\u0010\u0017J/\u0010\u001b\u001a\u00020\u00152\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0019\u001a\u00020\u000f2\u0006\u0010\u001a\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001d\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u001d\u0010\fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u001eR\u001c\u0010!\u001a\n \u001f*\u0004\u0018\u00010\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010 R\u0014\u0010%\u001a\u00020\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u0014\u0010)\u001a\u00020&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u0018\u0010,\u001a\u0004\u0018\u00010*8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010+R\u0018\u0010.\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010-R\u0016\u00100\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010/R\u0016\u00102\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u0010/R\u0016\u00104\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u0010\u001eR\u0018\u00106\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u0010-R\u0018\u00109\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u00108¨\u0006;"}, d2 = {"Lcom/oplus/aiunit/vision/re8;", "Lcom/heytap/health/video/api/ThumbnailDataSource;", "Landroid/content/Context;", "context", "", "precise", "<init>", "(Landroid/content/Context;Z)V", "Landroid/net/Uri;", "uri", "Lcom/oplus/aiunit/vision/vho;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Landroid/net/Uri;)Lcom/oplus/aiunit/vision/vho;", "", "timeUs", "", "targetWidth", "targetHeight", "Landroid/graphics/Bitmap;", "b", "(Landroid/net/Uri;JII)Landroid/graphics/Bitmap;", "", "e", "()V", "outW", "outH", Key.ROTATION, "f", "(Landroid/net/Uri;III)V", "g", "Z", "kotlin.jvm.PlatformType", "Landroid/content/Context;", "appContext", "Lcom/oplus/aiunit/vision/kac;", "c", "Lcom/oplus/aiunit/vision/kac;", "mmrFallback", "Lcom/heytap/health/video/internal/export/r;", "d", "Lcom/heytap/health/video/internal/export/r;", "sessionOpener", "Lcom/heytap/health/video/internal/export/NormalSdrThumbnailExtractor;", "Lcom/heytap/health/video/internal/export/NormalSdrThumbnailExtractor;", "session", "Landroid/net/Uri;", "sessionUri", "I", "sessionOutW", CmcdData.STREAMING_FORMAT_HLS, "sessionOutH", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "glFrameMissLogged", "j", "cachedMetaUri", "k", "Lcom/oplus/aiunit/vision/vho;", "cachedMeta", CmcdData.STREAM_TYPE_LIVE, "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class re8 implements ThumbnailDataSource {

    /* renamed from: a, reason: from kotlin metadata */
    public final boolean precise;

    /* renamed from: b, reason: from kotlin metadata */
    public final Context appContext;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final kac mmrFallback;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final com.heytap.health.video.internal.export.r sessionOpener;

    /* renamed from: e, reason: from kotlin metadata */
    @Nullable
    public NormalSdrThumbnailExtractor session;

    /* renamed from: f, reason: from kotlin metadata */
    @Nullable
    public Uri sessionUri;

    /* renamed from: g, reason: from kotlin metadata */
    public int sessionOutW;

    /* renamed from: h, reason: from kotlin metadata */
    public int sessionOutH;

    /* renamed from: i, reason: from kotlin metadata */
    public boolean glFrameMissLogged;

    /* renamed from: j, reason: from kotlin metadata */
    @Nullable
    public Uri cachedMetaUri;

    /* renamed from: k, reason: from kotlin metadata */
    @Nullable
    public VideoMetadata cachedMeta;

    public re8(@NotNull Context context, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.precise = z;
        Context appContext = context.getApplicationContext();
        this.appContext = appContext;
        Intrinsics.checkNotNullExpressionValue(appContext, "appContext");
        this.mmrFallback = new kac(appContext, false, 2, null);
        Intrinsics.checkNotNullExpressionValue(appContext, "appContext");
        this.sessionOpener = new com.heytap.health.video.internal.export.r(appContext);
    }

    @Override // com.heytap.health.video.api.ThumbnailDataSource
    @NotNull
    public VideoMetadata a(@NotNull Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        return g(uri);
    }

    @Override // com.heytap.health.video.api.ThumbnailDataSource
    @Nullable
    public Bitmap b(@NotNull Uri uri, long timeUs, int targetWidth, int targetHeight) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        VideoMetadata videoMetadataG = g(uri);
        Pair<Integer, Integer> pairB = kcn.a.b(targetWidth, targetHeight, videoMetadataG.getDisplayWidth(), videoMetadataG.getDisplayHeight());
        int iIntValue = pairB.component1().intValue();
        int iIntValue2 = pairB.component2().intValue();
        f(uri, iIntValue, iIntValue2, videoMetadataG.getRotationDegrees());
        NormalSdrThumbnailExtractor normalSdrThumbnailExtractor = this.session;
        Bitmap bitmapS = normalSdrThumbnailExtractor != null ? normalSdrThumbnailExtractor.S(timeUs) : null;
        if (bitmapS == null && normalSdrThumbnailExtractor != null && !this.glFrameMissLogged) {
            this.glFrameMissLogged = true;
            tho.e("GlSdrThumbnailDataSource", "getVideoFrames: GL HDR→SDR failed, fallback to retriever");
        }
        if (bitmapS != null) {
            return bitmapS;
        }
        ncn ncnVar = ncn.a;
        Context appContext = this.appContext;
        Intrinsics.checkNotNullExpressionValue(appContext, "appContext");
        if (!ncnVar.a(appContext, uri)) {
            return this.mmrFallback.b(uri, timeUs, iIntValue, iIntValue2);
        }
        tho.e("GlSdrThumbnailDataSource", "HDR thumb GL miss at " + (timeUs / 1000) + "ms, skip MMR (untreated HDR looks dark)");
        return null;
    }

    @Override // com.heytap.health.video.api.ThumbnailDataSource
    @Nullable
    public Object c(@NotNull Uri uri, @NotNull long[] jArr, int i, int i2, boolean z, @NotNull Function3<? super Integer, ? super Bitmap, ? super Continuation<? super Boolean>, ? extends Object> function3, @NotNull Continuation<? super Unit> continuation) {
        return super.c(uri, jArr, i, i2, z, function3, continuation);
    }

    public final void e() {
        NormalSdrThumbnailExtractor normalSdrThumbnailExtractor = this.session;
        if (normalSdrThumbnailExtractor != null) {
            normalSdrThumbnailExtractor.close();
        }
        this.session = null;
        this.sessionUri = null;
        this.glFrameMissLogged = false;
    }

    public final void f(Uri uri, int outW, int outH, int rotation) {
        if (Intrinsics.areEqual(this.sessionUri, uri) && this.sessionOutW == outW && this.sessionOutH == outH && this.session != null) {
            return;
        }
        NormalSdrThumbnailExtractor normalSdrThumbnailExtractor = this.session;
        if (normalSdrThumbnailExtractor != null) {
            normalSdrThumbnailExtractor.close();
        }
        gp8 gp8Var = gp8.a;
        Context appContext = this.appContext;
        Intrinsics.checkNotNullExpressionValue(appContext, "appContext");
        gp8Var.g(appContext, "GlSdrThumbnailDataSource", uri);
        this.session = this.sessionOpener.a(uri, outW, outH, rotation, this.precise);
        this.sessionUri = uri;
        this.sessionOutW = outW;
        this.sessionOutH = outH;
        this.glFrameMissLogged = false;
    }

    public final VideoMetadata g(Uri uri) {
        VideoMetadata videoMetadata;
        if (Intrinsics.areEqual(this.cachedMetaUri, uri) && (videoMetadata = this.cachedMeta) != null) {
            Intrinsics.checkNotNull(videoMetadata);
            return videoMetadata;
        }
        VideoMetadata videoMetadataA = this.mmrFallback.a(uri);
        this.cachedMetaUri = uri;
        this.cachedMeta = videoMetadataA;
        return videoMetadataA;
    }
}
