package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.view.View;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.offline.DownloadService;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.video.api.DepthOverlayExportTrack;
import com.heytap.health.video.model.DepthCompositionMode;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000²\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J7\u0010\f\u001a\u00020\u000b2\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\bH&¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u000bH&¢\u0006\u0004\b\u000e\u0010\u000fJ#\u0010\u0012\u001a\u00020\u000b2\b\u0010\u0010\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0011\u001a\u00020\bH&¢\u0006\u0004\b\u0012\u0010\u0013J\u0011\u0010\u0015\u001a\u0004\u0018\u00010\u0014H&¢\u0006\u0004\b\u0015\u0010\u0016J\u0011\u0010\u0018\u001a\u0004\u0018\u00010\u0017H&¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u001aH&¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u001aH&¢\u0006\u0004\b\u001d\u0010\u001cJ9\u0010#\u001a\u00020\u000b2\b\u0010\u001e\u001a\u0004\u0018\u00010\u00052\b\u0010\u001f\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010!\u001a\u0004\u0018\u00010 2\b\b\u0002\u0010\"\u001a\u00020\bH&¢\u0006\u0004\b#\u0010$J\u0011\u0010&\u001a\u0004\u0018\u00010%H&¢\u0006\u0004\b&\u0010'J\u001b\u0010)\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0(H&¢\u0006\u0004\b)\u0010*J\u000f\u0010+\u001a\u00020\u001aH&¢\u0006\u0004\b+\u0010\u001cJ\u000f\u0010,\u001a\u00020\u001aH&¢\u0006\u0004\b,\u0010\u001cJ\u000f\u0010-\u001a\u00020\u001aH&¢\u0006\u0004\b-\u0010\u001cJ\u000f\u0010/\u001a\u00020.H&¢\u0006\u0004\b/\u00100J\u0018\u00104\u001a\u0002032\u0006\u00102\u001a\u000201H¦@¢\u0006\u0004\b4\u00105J\u0011\u00107\u001a\u0004\u0018\u000106H&¢\u0006\u0004\b7\u00108J\u000f\u00109\u001a\u00020\u001aH&¢\u0006\u0004\b9\u0010\u001cJ\u0011\u0010:\u001a\u0004\u0018\u000106H&¢\u0006\u0004\b:\u00108J\u0017\u0010<\u001a\u00020\u000b2\u0006\u0010;\u001a\u00020\u001aH&¢\u0006\u0004\b<\u0010=J\u000f\u0010>\u001a\u00020\u001aH&¢\u0006\u0004\b>\u0010\u001cJ\u0017\u0010?\u001a\u00020\u000b2\u0006\u0010;\u001a\u00020\u001aH&¢\u0006\u0004\b?\u0010=J\u000f\u0010@\u001a\u00020\u001aH&¢\u0006\u0004\b@\u0010\u001cJ\u0017\u0010C\u001a\u00020\u000b2\u0006\u0010B\u001a\u00020AH&¢\u0006\u0004\bC\u0010DJ\u000f\u0010E\u001a\u00020AH&¢\u0006\u0004\bE\u0010FJ\u0017\u0010G\u001a\u00020\u000b2\u0006\u0010;\u001a\u00020\u001aH&¢\u0006\u0004\bG\u0010=JA\u0010O\u001a\u00020\u000b2\u0006\u0010I\u001a\u00020H2\b\b\u0002\u0010K\u001a\u00020J2\b\b\u0002\u0010\u0011\u001a\u00020\b2\b\b\u0002\u0010L\u001a\u00020\u001a2\n\b\u0002\u0010N\u001a\u0004\u0018\u00010MH&¢\u0006\u0004\bO\u0010PJA\u0010R\u001a\u00020Q2\u0006\u0010I\u001a\u00020H2\b\b\u0002\u0010K\u001a\u00020J2\b\b\u0002\u0010\u0011\u001a\u00020\b2\b\b\u0002\u0010L\u001a\u00020\u001a2\n\b\u0002\u0010N\u001a\u0004\u0018\u00010MH&¢\u0006\u0004\bR\u0010SJ\u0017\u0010U\u001a\u00020\u001a2\u0006\u0010T\u001a\u00020QH&¢\u0006\u0004\bU\u0010VJG\u0010W\u001a\u00020\u001a2\u0006\u0010T\u001a\u00020Q2\n\b\u0002\u0010K\u001a\u0004\u0018\u00010J2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010L\u001a\u0004\u0018\u00010\u001a2\n\b\u0002\u0010N\u001a\u0004\u0018\u00010MH&¢\u0006\u0004\bW\u0010XJ\u000f\u0010Y\u001a\u00020\u000bH&¢\u0006\u0004\bY\u0010\u000fJ\u0019\u0010Z\u001a\u0004\u0018\u00010H2\u0006\u0010T\u001a\u00020QH\u0016¢\u0006\u0004\bZ\u0010[J%\u0010_\u001a\u00020\u000b2\u0006\u0010\\\u001a\u00020H2\f\u0010^\u001a\b\u0012\u0004\u0012\u00020\u000b0]H&¢\u0006\u0004\b_\u0010`J\u0017\u0010a\u001a\u00020\u001a2\u0006\u0010I\u001a\u00020HH&¢\u0006\u0004\ba\u0010bJ\u0017\u0010c\u001a\u00020\u000b2\u0006\u0010;\u001a\u00020\u001aH&¢\u0006\u0004\bc\u0010=J'\u0010h\u001a\u00020Q2\u0006\u0010e\u001a\u00020d2\u0006\u00102\u001a\u00020f2\u0006\u0010g\u001a\u00020JH&¢\u0006\u0004\bh\u0010i¨\u0006jÀ\u0006\u0003"}, d2 = {"Lcom/oplus/aiunit/vision/zgo;", "", "Lcom/heytap/health/video/model/DepthCompositionMode;", "f", "()Lcom/heytap/health/video/model/DepthCompositionMode;", "Landroid/graphics/Bitmap;", "background", DownloadService.KEY_FOREGROUND, "", "backgroundAlpha", "foregroundAlpha", "", "c0", "(Landroid/graphics/Bitmap;Landroid/graphics/Bitmap;FF)V", "v", "()V", "bitmap", "alpha", "K", "(Landroid/graphics/Bitmap;F)V", "Lcom/oplus/aiunit/vision/sn5;", "x0", "()Lcom/oplus/aiunit/vision/sn5;", "Lcom/oplus/aiunit/vision/qj5;", "M", "()Lcom/oplus/aiunit/vision/qj5;", "", "D0", "()Z", "C", "foregroundMask", "backgroundMask", "Lcom/oplus/aiunit/vision/p4h;", "ringPreviewParams", "maskOutsideVideoAlpha", "E0", "(Landroid/graphics/Bitmap;Landroid/graphics/Bitmap;Lcom/oplus/aiunit/vision/p4h;F)V", "Lcom/oplus/aiunit/vision/cn5;", "I0", "()Lcom/oplus/aiunit/vision/cn5;", "Lkotlin/Pair;", "l0", "()Lkotlin/Pair;", "N", "H0", "u", "Lcom/oplus/aiunit/vision/dxd;", "J0", "()Lcom/oplus/aiunit/vision/dxd;", "Lcom/oplus/aiunit/vision/r98;", "spec", "Lcom/oplus/aiunit/vision/q98;", "e", "(Lcom/oplus/aiunit/vision/r98;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroid/net/Uri;", "A0", "()Landroid/net/Uri;", CmcdData.STREAMING_FORMAT_HLS, "w", "enabled", CmcdData.STREAM_TYPE_LIVE, "(Z)V", "x", "i0", "C0", "", "colorHex", "H", "(Ljava/lang/String;)V", "G0", "()Ljava/lang/String;", "v0", "Landroid/view/View;", "view", "", "layerZ", "includeInExport", "Lcom/heytap/health/video/api/DepthOverlayExportTrack;", "exportTrack", "I", "(Landroid/view/View;IFZLcom/heytap/health/video/api/DepthOverlayExportTrack;)V", "", "k0", "(Landroid/view/View;IFZLcom/heytap/health/video/api/DepthOverlayExportTrack;)J", "overlayId", "z", "(J)Z", "z0", "(JLjava/lang/Integer;Ljava/lang/Float;Ljava/lang/Boolean;Lcom/heytap/health/video/api/DepthOverlayExportTrack;)Z", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "J", "(J)Landroid/view/View;", "overlayRoot", "Lkotlin/Function0;", "rebind", "s0", "(Landroid/view/View;Lkotlin/jvm/functions/Function0;)V", "K0", "(Landroid/view/View;)Z", "r", "Landroid/content/Context;", "context", "Lcom/oplus/aiunit/vision/dzd;", "previewHostWidthPx", "f0", "(Landroid/content/Context;Lcom/oplus/aiunit/vision/dzd;I)J", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public interface zgo {
    static /* synthetic */ void G(zgo zgoVar, Bitmap bitmap, float f, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setDepthBackgroundPlateImage");
        }
        if ((i & 2) != 0) {
            f = 1.0f;
        }
        zgoVar.K(bitmap, f);
    }

    static /* synthetic */ void d0(zgo zgoVar, Bitmap bitmap, Bitmap bitmap2, float f, float f2, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setDepthStaticLayerImages");
        }
        if ((i & 4) != 0) {
            f = 1.0f;
        }
        if ((i & 8) != 0) {
            f2 = 1.0f;
        }
        zgoVar.c0(bitmap, bitmap2, f, f2);
    }

    static /* synthetic */ boolean u0(zgo zgoVar, long j, Integer num, Float f, Boolean bool, DepthOverlayExportTrack depthOverlayExportTrack, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: updateOverlayView");
        }
        if ((i & 2) != 0) {
            num = null;
        }
        if ((i & 4) != 0) {
            f = null;
        }
        if ((i & 8) != 0) {
            bool = null;
        }
        if ((i & 16) != 0) {
            depthOverlayExportTrack = null;
        }
        return zgoVar.z0(j, num, f, bool, depthOverlayExportTrack);
    }

    void A();

    @Nullable
    Uri A0();

    boolean C();

    boolean C0();

    boolean D0();

    void E0(@Nullable Bitmap foregroundMask, @Nullable Bitmap backgroundMask, @Nullable RingPreviewParams ringPreviewParams, float maskOutsideVideoAlpha);

    @NotNull
    String G0();

    void H(@NotNull String colorHex);

    boolean H0();

    void I(@NotNull View view, int layerZ, float alpha, boolean includeInExport, @Nullable DepthOverlayExportTrack exportTrack);

    @Nullable
    DepthSlotMasks I0();

    @Nullable
    default View J(long overlayId) {
        return null;
    }

    @NotNull
    OutlineMaskParams J0();

    void K(@Nullable Bitmap bitmap, float alpha);

    boolean K0(@NotNull View view);

    @Nullable
    DepthBackgroundExportSource M();

    boolean N();

    void c0(@Nullable Bitmap background, @Nullable Bitmap foreground, float backgroundAlpha, float foregroundAlpha);

    @Nullable
    Object e(@NotNull FusedStageApplySpec fusedStageApplySpec, @NotNull Continuation<? super q98> continuation);

    @NotNull
    DepthCompositionMode f();

    long f0(@NotNull Context context, @NotNull dzd spec, int previewHostWidthPx);

    boolean h();

    void i0(boolean enabled);

    long k0(@NotNull View view, int layerZ, float alpha, boolean includeInExport, @Nullable DepthOverlayExportTrack exportTrack);

    void l(boolean enabled);

    @NotNull
    Pair<Float, Float> l0();

    void r(boolean enabled);

    void s0(@NotNull View overlayRoot, @NotNull Function0<Unit> rebind);

    boolean u();

    void v();

    void v0(boolean enabled);

    @Nullable
    Uri w();

    boolean x();

    @Nullable
    DepthStaticLayerExportSource x0();

    boolean z(long overlayId);

    boolean z0(long overlayId, @Nullable Integer layerZ, @Nullable Float alpha, @Nullable Boolean includeInExport, @Nullable DepthOverlayExportTrack exportTrack);
}
