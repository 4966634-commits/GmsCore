package com.heytap.health.video.api;

import android.content.Context;
import android.net.Uri;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.video.internal.export.DualMaskPackExportEngine;
import com.oplus.aiunit.vision.DualMaskPackExportResult;
import com.oplus.aiunit.vision.bm6;
import com.oplus.aiunit.vision.s98;
import java.io.File;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0090\u0001\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00112$\b\u0002\u0010\u0016\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0013H\u0086@¢\u0006\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Lcom/heytap/health/video/api/DualMaskVideoFusion;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Landroid/net/Uri;", "sourceUri", "Ljava/io/File;", "outputFile", "Lcom/oplus/aiunit/vision/s98;", "mode", "mattingMaskUri", "outlineMaskUri", "dualChannelMaskUri", "", "targetFps", "Lcom/oplus/aiunit/vision/bm6;", "previewGlHost", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "", "onProgress", "Lcom/oplus/aiunit/vision/yl6;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Landroid/content/Context;Landroid/net/Uri;Ljava/io/File;Lcom/oplus/aiunit/vision/s98;Landroid/net/Uri;Landroid/net/Uri;Landroid/net/Uri;ILcom/oplus/aiunit/vision/bm6;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class DualMaskVideoFusion {

    @NotNull
    public static final DualMaskVideoFusion a = new DualMaskVideoFusion();

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Object b(DualMaskVideoFusion dualMaskVideoFusion, Context context, Uri uri, File file, s98 s98Var, Uri uri2, Uri uri3, Uri uri4, int i, bm6 bm6Var, Function2 function2, Continuation continuation, int i2, Object obj) {
        if ((i2 & 16) != 0) {
            uri2 = null;
        }
        if ((i2 & 32) != 0) {
            uri3 = null;
        }
        if ((i2 & 64) != 0) {
            uri4 = null;
        }
        if ((i2 & 128) != 0) {
            i = 28;
        }
        if ((i2 & 256) != 0) {
            bm6Var = null;
        }
        if ((i2 & 512) != 0) {
            function2 = new DualMaskVideoFusion$export$2(null);
        }
        return dualMaskVideoFusion.a(context, uri, file, s98Var, uri2, uri3, uri4, i, bm6Var, function2, continuation);
    }

    @Nullable
    public final Object a(@NotNull Context context, @NotNull Uri uri, @NotNull File file, @NotNull s98 s98Var, @Nullable Uri uri2, @Nullable Uri uri3, @Nullable Uri uri4, int i, @Nullable bm6 bm6Var, @NotNull Function2<? super Integer, ? super Continuation<? super Unit>, ? extends Object> function2, @NotNull Continuation<? super DualMaskPackExportResult> continuation) {
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        return new DualMaskPackExportEngine(applicationContext).d(uri, file, s98Var, uri2, uri3, uri4, i, bm6Var, function2, continuation);
    }
}
