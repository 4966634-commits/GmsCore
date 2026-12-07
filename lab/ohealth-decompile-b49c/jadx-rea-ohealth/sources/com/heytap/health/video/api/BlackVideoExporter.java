package com.heytap.health.video.api;

import android.content.Context;
import android.net.Uri;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.video.internal.export.BlackVideoExportEngine;
import com.oplus.aiunit.vision.BlackVideoExportResult;
import java.io.File;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JZ\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2$\b\u0002\u0010\u000f\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r\u0012\u0006\u0012\u0004\u0018\u00010\u00010\fH\u0086@¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/heytap/health/video/api/BlackVideoExporter;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Landroid/net/Uri;", "sourceUri", "Ljava/io/File;", "outputFile", "", "targetFrameRate", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "", "onProgress", "Lcom/oplus/aiunit/vision/on1;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Landroid/content/Context;Landroid/net/Uri;Ljava/io/File;Ljava/lang/Integer;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class BlackVideoExporter {

    @NotNull
    public static final BlackVideoExporter a = new BlackVideoExporter();

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Object b(BlackVideoExporter blackVideoExporter, Context context, Uri uri, File file, Integer num, Function2 function2, Continuation continuation, int i, Object obj) {
        if ((i & 8) != 0) {
            num = null;
        }
        if ((i & 16) != 0) {
            function2 = new BlackVideoExporter$export$2(null);
        }
        return blackVideoExporter.a(context, uri, file, num, function2, continuation);
    }

    @Nullable
    public final Object a(@NotNull Context context, @NotNull Uri uri, @NotNull File file, @Nullable Integer num, @NotNull Function2<? super Integer, ? super Continuation<? super Unit>, ? extends Object> function2, @NotNull Continuation<? super BlackVideoExportResult> continuation) {
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        return new BlackVideoExportEngine(applicationContext).i(uri, file, num, function2, continuation);
    }
}
