package com.heytap.health.video.internal.export;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.video.model.ExportImageFormat;
import com.oplus.aiunit.vision.ExportPresentationShape;
import com.oplus.aiunit.vision.NormalSequenceExportResult;
import com.oplus.aiunit.vision.TextureWindowState;
import com.oplus.aiunit.vision.jb7;
import com.oplus.aiunit.vision.sa7;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0092\u0001\u0010\"\u001a\u00020!2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0011\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\r2\b\u0010\u0013\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\r2\u0006\u0010\u001c\u001a\u00020\u001b2\"\u0010 \u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\r\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001f0\u001e\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u001dH\u0086@¢\u0006\u0004\b\"\u0010#R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010'R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u0014\u0010.\u001a\u00020+8\u0002X\u0082D¢\u0006\u0006\n\u0004\b,\u0010-¨\u0006/"}, d2 = {"Lcom/heytap/health/video/internal/export/NormalPngExporter;", "", "Landroid/content/Context;", "context", "Landroid/graphics/Bitmap;", "slotForegroundMask", "slotBackgroundMask", "Lcom/oplus/aiunit/vision/jb7;", "exportRun", "<init>", "(Landroid/content/Context;Landroid/graphics/Bitmap;Landroid/graphics/Bitmap;Lcom/oplus/aiunit/vision/jb7;)V", "Landroid/net/Uri;", "videoUri", "", "targetFps", "", "startMs", "endMs", "exportWidth", "exportHeight", "Lcom/oplus/aiunit/vision/i9n;", "textureWindowState", "Lcom/oplus/aiunit/vision/bb7;", "presentationShape", "Lcom/heytap/health/video/model/ExportImageFormat;", "imageFormat", "maxImageBytes", "Lcom/oplus/aiunit/vision/sa7$b$a;", "outputSpec", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "", "onProgress", "Lcom/oplus/aiunit/vision/gwc;", "f", "(Landroid/net/Uri;IJLjava/lang/Long;Ljava/lang/Integer;Ljava/lang/Integer;Lcom/oplus/aiunit/vision/i9n;Lcom/oplus/aiunit/vision/bb7;Lcom/heytap/health/video/model/ExportImageFormat;ILcom/oplus/aiunit/vision/sa7$b$a;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Landroid/content/Context;", "b", "Landroid/graphics/Bitmap;", "c", "d", "Lcom/oplus/aiunit/vision/jb7;", "", "e", "Ljava/lang/String;", "tag", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class NormalPngExporter {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Context context;

    /* renamed from: b, reason: from kotlin metadata */
    @Nullable
    public final Bitmap slotForegroundMask;

    /* renamed from: c, reason: from kotlin metadata */
    @Nullable
    public final Bitmap slotBackgroundMask;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final jb7 exportRun;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final String tag;

    public NormalPngExporter(@NotNull Context context, @Nullable Bitmap bitmap, @Nullable Bitmap bitmap2, @NotNull jb7 exportRun) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(exportRun, "exportRun");
        this.context = context;
        this.slotForegroundMask = bitmap;
        this.slotBackgroundMask = bitmap2;
        this.exportRun = exportRun;
        this.tag = "NormalPngExporter";
    }

    @Nullable
    public final Object f(@NotNull Uri uri, int i, long j, @Nullable Long l, @Nullable Integer num, @Nullable Integer num2, @NotNull TextureWindowState textureWindowState, @NotNull ExportPresentationShape exportPresentationShape, @NotNull ExportImageFormat exportImageFormat, int i2, @NotNull sa7.b.a aVar, @NotNull Function2<? super Integer, ? super Continuation<? super Unit>, ? extends Object> function2, @NotNull Continuation<? super NormalSequenceExportResult> continuation) {
        return ExportGl.a.i(new NormalPngExporter$export$2(this, i, j, l, num, num2, aVar, uri, textureWindowState, exportPresentationShape, function2, exportImageFormat, i2, null), continuation);
    }
}
