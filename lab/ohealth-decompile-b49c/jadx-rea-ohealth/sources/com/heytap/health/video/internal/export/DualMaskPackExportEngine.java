package com.heytap.health.video.internal.export;

import android.content.Context;
import android.net.Uri;
import androidx.media3.exoplayer.upstream.CmcdData;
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

@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0088\u0001\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00112$\b\u0002\u0010\u0016\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0013H\u0086@¢\u0006\u0004\b\u0018\u0010\u0019J\u008c\u0001\u0010\u001e\u001a\u00020\u00172\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000f2\"\u0010\u0016\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00132\b\u0010\f\u001a\u0004\u0018\u00010\u00062\b\u0010\r\u001a\u0004\u0018\u00010\u00062\b\u0010\u000e\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001a2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0082@¢\u0006\u0004\b\u001e\u0010\u001fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u0014\u0010%\u001a\u00020\"8\u0002X\u0082D¢\u0006\u0006\n\u0004\b#\u0010$¨\u0006&"}, d2 = {"Lcom/heytap/health/video/internal/export/DualMaskPackExportEngine;", "", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/net/Uri;", "sourceUri", "Ljava/io/File;", "outputFile", "Lcom/oplus/aiunit/vision/s98;", "mode", "mattingMaskUri", "outlineMaskUri", "dualChannelMaskUri", "", "targetFps", "Lcom/oplus/aiunit/vision/bm6;", "previewGlHost", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "", "onProgress", "Lcom/oplus/aiunit/vision/yl6;", "d", "(Landroid/net/Uri;Ljava/io/File;Lcom/oplus/aiunit/vision/s98;Landroid/net/Uri;Landroid/net/Uri;Landroid/net/Uri;ILcom/oplus/aiunit/vision/bm6;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "mattingEnabled", "outlineEnabled", "copyRgMode", "e", "(Landroid/net/Uri;Ljava/io/File;ILkotlin/jvm/functions/Function2;Landroid/net/Uri;Landroid/net/Uri;Landroid/net/Uri;ZZZLcom/oplus/aiunit/vision/bm6;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Landroid/content/Context;", "", "b", "Ljava/lang/String;", "tag", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class DualMaskPackExportEngine {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Context context;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final String tag;

    public DualMaskPackExportEngine(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        this.tag = "DualMaskPackExportEngine";
    }

    @Nullable
    public final Object d(@NotNull Uri uri, @NotNull File file, @NotNull s98 s98Var, @Nullable Uri uri2, @Nullable Uri uri3, @Nullable Uri uri4, int i, @Nullable bm6 bm6Var, @NotNull Function2<? super Integer, ? super Continuation<? super Unit>, ? extends Object> function2, @NotNull Continuation<? super DualMaskPackExportResult> continuation) {
        return ExportGl.a.i(new DualMaskPackExportEngine$exportFusion$3(s98Var, uri2, this, uri, file, i, function2, bm6Var, uri3, uri4, null), continuation);
    }

    public final Object e(Uri uri, File file, int i, Function2<? super Integer, ? super Continuation<? super Unit>, ? extends Object> function2, Uri uri2, Uri uri3, Uri uri4, boolean z, boolean z2, boolean z3, bm6 bm6Var, Continuation<? super DualMaskPackExportResult> continuation) {
        return ExportGl.a.i(new DualMaskPackExportEngine$runExport$2(z, uri2, z2, uri3, z3, uri4, i, this, bm6Var, uri, file, function2, null), continuation);
    }
}
