package com.heytap.health.video.internal.export;

import androidx.media3.extractor.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.video.internal.export.SplitDepthPngExporter$export$2", f = "SplitDepthPngExporter.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0}, l = {310}, m = "invokeSuspend$renderAndWriteExportFrame", n = {"$portraitTopOverlayCompositor", "session", "localPipeline", "$mainContentExportTrack", "writePool", "bgDir", "portraitDir", "bgFormat", "portraitFormat", "pngSizeLock", "fileNameStem", TtmlNode.TAG_LAYOUT, "$depthEffectEnabled", "$slotMaskExportEnabled", "$staticBgPortraitVideoHybrid", "$outlineEffectEnabled", "$maxImageBytes", "frameIndex", "exportPtsUs"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "Z$0", "Z$1", "Z$2", "Z$3", "I$0", "I$1", "J$0"})
/* loaded from: classes10.dex */
public final class SplitDepthPngExporter$export$2$renderAndWriteExportFrame$1 extends ContinuationImpl {
    int I$0;
    int I$1;
    long J$0;
    Object L$0;
    Object L$1;
    Object L$10;
    Object L$11;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    Object L$7;
    Object L$8;
    Object L$9;
    boolean Z$0;
    boolean Z$1;
    boolean Z$2;
    boolean Z$3;
    int label;
    /* synthetic */ Object result;

    public SplitDepthPngExporter$export$2$renderAndWriteExportFrame$1(Continuation<? super SplitDepthPngExporter$export$2$renderAndWriteExportFrame$1> continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return SplitDepthPngExporter$export$2.invokeSuspend$renderAndWriteExportFrame(false, false, false, null, null, null, false, null, null, null, null, null, null, 0, null, 0, 0L, null, this);
    }
}
