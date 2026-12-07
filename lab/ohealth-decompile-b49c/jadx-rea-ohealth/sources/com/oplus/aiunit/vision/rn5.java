package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Bitmap;
import androidx.media3.exoplayer.offline.DownloadService;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.health.video.depth.SingleVideoDepthCompositeView;
import com.heytap.health.video.model.DepthCompositionMode;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000 \t2\u00020\u0001:\u00017B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\nJ\u0017\u0010\u000e\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0013\u001a\u00020\u0010¢\u0006\u0004\b\u0013\u0010\u0012J\r\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0015\u0010\u0016J!\u0010\u001a\u001a\u00020\b2\b\u0010\u0017\u001a\u0004\u0018\u00010\f2\b\b\u0002\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001a\u0010\u001bJ!\u0010\u001c\u001a\u00020\b2\b\u0010\u0017\u001a\u0004\u0018\u00010\f2\b\b\u0002\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001c\u0010\u001bJ5\u0010!\u001a\u00020\b2\b\u0010\u001d\u001a\u0004\u0018\u00010\f2\b\u0010\u001e\u001a\u0004\u0018\u00010\f2\b\b\u0002\u0010\u001f\u001a\u00020\u00182\b\b\u0002\u0010 \u001a\u00020\u0018¢\u0006\u0004\b!\u0010\"J!\u0010#\u001a\u00020\b2\b\u0010\u0017\u001a\u0004\u0018\u00010\f2\b\b\u0002\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b#\u0010\u001bJ\r\u0010$\u001a\u00020\b¢\u0006\u0004\b$\u0010\nJ\r\u0010%\u001a\u00020\b¢\u0006\u0004\b%\u0010\nJ\u000f\u0010'\u001a\u0004\u0018\u00010&¢\u0006\u0004\b'\u0010(J\u000f\u0010*\u001a\u0004\u0018\u00010)¢\u0006\u0004\b*\u0010+J7\u00101\u001a\u00020\b2\b\u0010,\u001a\u0004\u0018\u00010\f2\b\u0010-\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010/\u001a\u0004\u0018\u00010.2\b\b\u0002\u00100\u001a\u00020\u0018¢\u0006\u0004\b1\u00102J\u000f\u00104\u001a\u0004\u0018\u000103¢\u0006\u0004\b4\u00105J\r\u00106\u001a\u00020\b¢\u0006\u0004\b6\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00108R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010:R$\u0010?\u001a\u00020\u00102\u0006\u0010;\u001a\u00020\u00108\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b<\u0010=\u001a\u0004\b>\u0010\u0012R$\u0010A\u001a\u00020\u00102\u0006\u0010;\u001a\u00020\u00108\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b%\u0010=\u001a\u0004\b@\u0010\u0012R\u0016\u0010C\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010BR\u0016\u0010D\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010BR\u0016\u0010E\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010BR\u0018\u0010G\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010FR\u0018\u0010H\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u0010FR\u0018\u0010I\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010FR\u0018\u0010J\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010FR\u0018\u0010K\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010FR\u001c\u0010O\u001a\n M*\u0004\u0018\u00010L0L8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u0010NR\u0016\u0010P\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010=¨\u0006Q"}, d2 = {"Lcom/oplus/aiunit/vision/rn5;", "", "Landroid/content/Context;", "context", "Lcom/oplus/aiunit/vision/tn5;", "host", "<init>", "(Landroid/content/Context;Lcom/oplus/aiunit/vision/tn5;)V", "", "o", "()V", "n", "Landroid/graphics/Bitmap;", "source", "f", "(Landroid/graphics/Bitmap;)Landroid/graphics/Bitmap;", "", "k", "()Z", CmcdData.STREAM_TYPE_LIVE, "Lcom/heytap/health/video/model/DepthCompositionMode;", CmcdData.STREAMING_FORMAT_HLS, "()Lcom/heytap/health/video/model/DepthCompositionMode;", "bitmap", "", "alpha", TtmlNode.TAG_P, "(Landroid/graphics/Bitmap;F)V", "r", "background", DownloadService.KEY_FOREGROUND, "backgroundAlpha", "foregroundAlpha", "v", "(Landroid/graphics/Bitmap;Landroid/graphics/Bitmap;FF)V", "q", "e", "d", "Lcom/oplus/aiunit/vision/qj5;", "g", "()Lcom/oplus/aiunit/vision/qj5;", "Lcom/oplus/aiunit/vision/sn5;", "j", "()Lcom/oplus/aiunit/vision/sn5;", "foregroundMask", "backgroundMask", "Lcom/oplus/aiunit/vision/p4h;", "ringPreviewParams", "maskOutsideVideoAlpha", CmcdData.STREAMING_FORMAT_SS, "(Landroid/graphics/Bitmap;Landroid/graphics/Bitmap;Lcom/oplus/aiunit/vision/p4h;F)V", "Lcom/oplus/aiunit/vision/cn5;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "()Lcom/oplus/aiunit/vision/cn5;", CmcdData.OBJECT_TYPE_MANIFEST, CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Landroid/content/Context;", "b", "Lcom/oplus/aiunit/vision/tn5;", "value", "c", "Z", "getStaticBackgroundActive", "staticBackgroundActive", "getStaticForegroundActive", "staticForegroundActive", UserInfo.SEX_FEMALE, "staticBackgroundAlpha", "staticForegroundAlpha", "staticPlateAlpha", "Landroid/graphics/Bitmap;", "staticBgExportCopy", "staticFgExportCopy", "staticPlateExportCopy", "slotFgExportCopy", "slotBgExportCopy", "Ljava/util/concurrent/ExecutorService;", "kotlin.jvm.PlatformType", "Ljava/util/concurrent/ExecutorService;", "staticImageDecodeExecutor", "released", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDepthStaticLayerController.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DepthStaticLayerController.kt\ncom/heytap/health/video/depth/staticlayer/DepthStaticLayerController\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,262:1\n1#2:263\n*E\n"})
/* loaded from: classes10.dex */
public final class rn5 {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Context context;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final tn5 host;

    /* renamed from: c, reason: from kotlin metadata */
    public boolean staticBackgroundActive;

    /* renamed from: d, reason: from kotlin metadata */
    public boolean staticForegroundActive;

    /* renamed from: e, reason: from kotlin metadata */
    public float staticBackgroundAlpha;

    /* renamed from: f, reason: from kotlin metadata */
    public float staticForegroundAlpha;

    /* renamed from: g, reason: from kotlin metadata */
    public float staticPlateAlpha;

    /* renamed from: h, reason: from kotlin metadata */
    @Nullable
    public Bitmap staticBgExportCopy;

    /* renamed from: i, reason: from kotlin metadata */
    @Nullable
    public Bitmap staticFgExportCopy;

    /* renamed from: j, reason: from kotlin metadata */
    @Nullable
    public Bitmap staticPlateExportCopy;

    /* renamed from: k, reason: from kotlin metadata */
    @Nullable
    public Bitmap slotFgExportCopy;

    /* renamed from: l, reason: from kotlin metadata */
    @Nullable
    public Bitmap slotBgExportCopy;

    /* renamed from: m, reason: from kotlin metadata */
    public final ExecutorService staticImageDecodeExecutor;

    /* renamed from: n, reason: from kotlin metadata */
    public volatile boolean released;

    public rn5(@NotNull Context context, @NotNull tn5 host) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(host, "host");
        this.context = context;
        this.host = host;
        this.staticBackgroundAlpha = 1.0f;
        this.staticForegroundAlpha = 1.0f;
        this.staticPlateAlpha = 1.0f;
        this.staticImageDecodeExecutor = Executors.newSingleThreadExecutor(new ThreadFactory() { // from class: com.oplus.aiunit.vision.on5
            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(Runnable runnable) {
                return rn5.w(runnable);
            }
        });
    }

    public static final Unit t(final rn5 rn5Var) {
        rn5Var.host.b().post(new Runnable() { // from class: com.oplus.aiunit.vision.qn5
            @Override // java.lang.Runnable
            public final void run() {
                rn5.u(this.i);
            }
        });
        return Unit.INSTANCE;
    }

    public static final void u(rn5 rn5Var) {
        rn5Var.host.a();
    }

    public static final Thread w(Runnable runnable) {
        Thread thread = new Thread(runnable, "depth-static-image-decode");
        thread.setDaemon(true);
        return thread;
    }

    public final void d() {
        this.released = true;
        this.staticImageDecodeExecutor.shutdownNow();
        this.staticBackgroundActive = false;
        this.staticForegroundActive = false;
        Bitmap bitmap = this.staticBgExportCopy;
        if (bitmap != null) {
            bitmap.recycle();
        }
        this.staticBgExportCopy = null;
        Bitmap bitmap2 = this.staticFgExportCopy;
        if (bitmap2 != null) {
            bitmap2.recycle();
        }
        this.staticFgExportCopy = null;
        Bitmap bitmap3 = this.staticPlateExportCopy;
        if (bitmap3 != null) {
            bitmap3.recycle();
        }
        this.staticPlateExportCopy = null;
        Bitmap bitmap4 = this.slotFgExportCopy;
        if (bitmap4 != null) {
            bitmap4.recycle();
        }
        this.slotFgExportCopy = null;
        Bitmap bitmap5 = this.slotBgExportCopy;
        if (bitmap5 != null) {
            bitmap5.recycle();
        }
        this.slotBgExportCopy = null;
        SingleVideoDepthCompositeView.z3(this.host.b(), null, null, null, 0.0f, 12, null);
        this.host.b().setUseStaticBgFgImages(false);
        this.host.b().B3(null, 1.0f);
        this.host.b().G3(null, 1.0f);
        this.host.b().D3(null, 1.0f);
    }

    public final void e() {
        this.staticBackgroundActive = false;
        this.staticForegroundActive = false;
        Bitmap bitmap = this.staticBgExportCopy;
        if (bitmap != null) {
            bitmap.recycle();
        }
        this.staticBgExportCopy = null;
        Bitmap bitmap2 = this.staticFgExportCopy;
        if (bitmap2 != null) {
            bitmap2.recycle();
        }
        this.staticFgExportCopy = null;
        Bitmap bitmap3 = this.staticPlateExportCopy;
        if (bitmap3 != null) {
            bitmap3.recycle();
        }
        this.staticPlateExportCopy = null;
        tho.d("DepthCompositePlayer", "BorderPreview clearDepthStaticLayerImages (clears plate)");
        this.host.b().B3(null, 1.0f);
        this.host.b().G3(null, 1.0f);
        this.host.b().D3(null, 1.0f);
        o();
        n();
    }

    public final Bitmap f(Bitmap source) {
        Bitmap.Config config;
        if (source.isRecycled()) {
            throw new IllegalStateException("Can't copy a recycled bitmap");
        }
        if (source.getConfig() == Bitmap.Config.HARDWARE || (config = source.getConfig()) == null) {
            config = Bitmap.Config.ARGB_8888;
        }
        Bitmap bitmapCopy = source.copy(config, false);
        return bitmapCopy == null ? source : bitmapCopy;
    }

    @Nullable
    public final DepthBackgroundExportSource g() {
        Bitmap bitmap = this.staticBgExportCopy;
        if (bitmap != null && k()) {
            return new DepthBackgroundExportSource(bitmap, this.staticBackgroundAlpha);
        }
        return null;
    }

    @NotNull
    public final DepthCompositionMode h() {
        return (this.staticBackgroundActive && this.staticForegroundActive) ? DepthCompositionMode.STATIC_BG_FG_IMAGES : DepthCompositionMode.SPLIT_VIDEO_PORTRAIT;
    }

    @Nullable
    public final DepthSlotMasks i() {
        Bitmap bitmap = this.slotBgExportCopy;
        if (bitmap == null) {
            return null;
        }
        Bitmap bitmapF = f(bitmap);
        Bitmap bitmap2 = this.slotFgExportCopy;
        return new DepthSlotMasks(bitmapF, bitmap2 != null ? f(bitmap2) : null);
    }

    @Nullable
    public final DepthStaticLayerExportSource j() {
        Bitmap bitmap;
        Bitmap bitmap2 = this.staticBgExportCopy;
        if (bitmap2 != null && (bitmap = this.staticFgExportCopy) != null && this.staticBackgroundActive && this.staticForegroundActive) {
            return new DepthStaticLayerExportSource(bitmap2, bitmap, this.staticBackgroundAlpha, this.staticForegroundAlpha);
        }
        return null;
    }

    public final boolean k() {
        if (!this.staticBackgroundActive || this.staticForegroundActive) {
            return false;
        }
        return (this.host.n() == null && this.host.d() == null) ? false : true;
    }

    public final boolean l() {
        return this.staticBackgroundActive && this.staticForegroundActive;
    }

    public final void m() {
        n();
    }

    public final void n() {
        this.host.b().setStaticBgPortraitVideoMode(k());
        if (l() || this.host.n() == null) {
            return;
        }
        this.host.m();
    }

    public final void o() {
        boolean z = false;
        boolean z2 = this.host.n() != null;
        if (this.staticBackgroundActive && this.staticForegroundActive && !z2) {
            z = true;
        }
        this.host.b().setUseStaticBgFgImages(z);
        if (z) {
            this.host.s();
        } else {
            if (this.host.c() == null || this.host.n() == null) {
                return;
            }
            this.host.m();
        }
    }

    public final void p(@Nullable Bitmap bitmap, float alpha) {
        this.staticBackgroundActive = bitmap != null;
        this.staticBackgroundAlpha = RangesKt.coerceIn(alpha, 0.0f, 1.0f);
        Bitmap bitmap2 = this.staticBgExportCopy;
        if (bitmap2 != null) {
            bitmap2.recycle();
        }
        Bitmap bitmapF = null;
        if (bitmap != null) {
            if (bitmap.isRecycled()) {
                bitmap = null;
            }
            if (bitmap != null) {
                bitmapF = f(bitmap);
            }
        }
        this.staticBgExportCopy = bitmapF;
        this.host.b().B3(this.staticBgExportCopy, alpha);
        o();
        n();
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void q(@Nullable Bitmap bitmap, float alpha) {
        Bitmap bitmapF;
        this.staticPlateAlpha = RangesKt.coerceIn(alpha, 0.0f, 1.0f);
        Bitmap bitmap2 = this.staticPlateExportCopy;
        if (bitmap2 != null) {
            bitmap2.recycle();
        }
        if (bitmap == null) {
            bitmapF = null;
        } else {
            Bitmap bitmap3 = !bitmap.isRecycled() ? bitmap : null;
            if (bitmap3 != null) {
                bitmapF = f(bitmap3);
            }
        }
        this.staticPlateExportCopy = bitmapF;
        Integer numValueOf = bitmap != null ? Integer.valueOf(bitmap.getWidth()) : null;
        Integer numValueOf2 = bitmap != null ? Integer.valueOf(bitmap.getHeight()) : null;
        tho.d("DepthCompositePlayer", "BorderPreview setDepthBackgroundPlateImage plate=" + numValueOf + "x" + numValueOf2 + " alpha=" + alpha + " staticBg=" + this.staticBackgroundActive + " staticFg=" + this.staticForegroundActive);
        this.host.b().D3(this.staticPlateExportCopy, alpha);
        this.host.a();
    }

    public final void r(@Nullable Bitmap bitmap, float alpha) {
        this.staticForegroundActive = bitmap != null;
        this.staticForegroundAlpha = RangesKt.coerceIn(alpha, 0.0f, 1.0f);
        Bitmap bitmap2 = this.staticFgExportCopy;
        if (bitmap2 != null) {
            bitmap2.recycle();
        }
        Bitmap bitmapF = null;
        if (bitmap != null) {
            if (bitmap.isRecycled()) {
                bitmap = null;
            }
            if (bitmap != null) {
                bitmapF = f(bitmap);
            }
        }
        this.staticFgExportCopy = bitmapF;
        this.host.b().G3(this.staticFgExportCopy, alpha);
        o();
        n();
    }

    public final void s(@Nullable Bitmap foregroundMask, @Nullable Bitmap backgroundMask, @Nullable RingPreviewParams ringPreviewParams, float maskOutsideVideoAlpha) {
        Bitmap bitmap = this.slotFgExportCopy;
        if (bitmap != null) {
            bitmap.recycle();
        }
        Bitmap bitmap2 = this.slotBgExportCopy;
        if (bitmap2 != null) {
            bitmap2.recycle();
        }
        this.slotFgExportCopy = foregroundMask != null ? f(foregroundMask) : null;
        this.slotBgExportCopy = backgroundMask != null ? f(backgroundMask) : null;
        this.host.b().y3(this.slotFgExportCopy, this.slotBgExportCopy, ringPreviewParams, maskOutsideVideoAlpha);
        this.host.b().G2();
        this.host.b().j(new Function0() { // from class: com.oplus.aiunit.vision.pn5
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return rn5.t(this.i);
            }
        });
    }

    public final void v(@Nullable Bitmap background, @Nullable Bitmap foreground, float backgroundAlpha, float foregroundAlpha) {
        p(background, backgroundAlpha);
        r(foreground, foregroundAlpha);
    }
}
