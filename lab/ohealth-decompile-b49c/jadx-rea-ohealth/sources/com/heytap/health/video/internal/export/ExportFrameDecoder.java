package com.heytap.health.video.internal.export;

import android.media.MediaCodec;
import android.media.MediaExtractor;
import android.media.MediaFormat;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.oplus.aiunit.vision.jb7;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlinx.coroutines.BuildersKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\b\u0010\tJ©\u0002\u0010(\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u00042\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00100\u00152\"\u0010\u001a\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00190\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00172\u0016\b\u0002\u0010\u001c\u001a\u0010\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u00152\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\b\b\u0002\u0010\u001f\u001a\u00020\u00072\u001c\u0010 \u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00152[\u0010'\u001aW\b\u0001\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\"\u0012\b\b#\u0012\u0004\b\b($\u0012\u0013\u0012\u00110\u0010¢\u0006\f\b\"\u0012\b\b#\u0012\u0004\b\b(%\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\"\u0012\b\b#\u0012\u0004\b\b(&\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u00010!H\u0086@¢\u0006\u0004\b(\u0010)¨\u0006*"}, d2 = {"Lcom/heytap/health/video/internal/export/ExportFrameDecoder;", "", "<init>", "()V", "", "exportedFrames", "missingFrames", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(II)Z", "", "logTag", "Landroid/media/MediaExtractor;", "extractor", "Landroid/media/MediaCodec;", "codec", "", "startUs", "endUs", "frameIntervalUs", "totalFrames", "Lkotlin/Function1;", "exportPtsForFrame", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "", "onProgress", "Landroid/media/MediaFormat;", "onOutputFormatChanged", "Lcom/oplus/aiunit/vision/jb7;", "runHandle", "renderOutputBufferToSurface", "onConsumeSurface", "Lkotlin/Function4;", "Lkotlin/ParameterName;", "name", "frameIndex", "exportPtsUs", "skipAwait", "onExportFrame", "b", "(Ljava/lang/String;Landroid/media/MediaExtractor;Landroid/media/MediaCodec;JJJILkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Lcom/oplus/aiunit/vision/jb7;ZLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function4;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class ExportFrameDecoder {

    @NotNull
    public static final ExportFrameDecoder a = new ExportFrameDecoder();

    public final boolean a(int exportedFrames, int missingFrames) {
        return missingFrames <= 0 || exportedFrames > 0;
    }

    @Nullable
    public final Object b(@NotNull String str, @NotNull MediaExtractor mediaExtractor, @NotNull MediaCodec mediaCodec, long j, long j2, long j3, int i, @NotNull Function1<? super Integer, Long> function1, @NotNull Function2<? super Integer, ? super Continuation<? super Unit>, ? extends Object> function2, @Nullable Function1<? super MediaFormat, Unit> function12, @Nullable jb7 jb7Var, boolean z, @NotNull Function1<? super Continuation<? super Boolean>, ? extends Object> function13, @NotNull Function4<? super Integer, ? super Long, ? super Boolean, ? super Continuation<? super Boolean>, ? extends Object> function4, @NotNull Continuation<? super Integer> continuation) {
        return BuildersKt.withContext(ExportGl.a.e(), new ExportFrameDecoder$decodeAndExportFrames$2(jb7Var, str, mediaCodec, mediaExtractor, j2, j, z, function13, i, function1, function4, function12, j3, function2, null), continuation);
    }
}
