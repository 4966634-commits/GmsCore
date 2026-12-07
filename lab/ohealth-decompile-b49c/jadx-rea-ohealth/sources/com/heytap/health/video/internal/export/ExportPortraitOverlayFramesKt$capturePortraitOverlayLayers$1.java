package com.heytap.health.video.internal.export;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.video.internal.export.ExportPortraitOverlayFramesKt", f = "ExportPortraitOverlayFrames.kt", i = {0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2}, l = {24, 32, 37}, m = "capturePortraitOverlayLayers", n = {"$this$capturePortraitOverlayLayers", "exportWidth", "exportHeight", "presentationTimeUs", "depthEffectEnabled", "includeBackgroundTrack", "$this$capturePortraitOverlayLayers", "exportWidth", "exportHeight", "presentationTimeUs", "depthEffectEnabled", "includeBackgroundTrack", "$this$capturePortraitOverlayLayers", "exportWidth", "exportHeight", "presentationTimeUs", "depthEffectEnabled", "includeBackgroundTrack"}, s = {"L$0", "I$0", "I$1", "J$0", "Z$0", "Z$1", "L$0", "I$0", "I$1", "J$0", "Z$0", "Z$1", "L$0", "I$0", "I$1", "J$0", "Z$0", "Z$1"})
/* loaded from: classes10.dex */
public final class ExportPortraitOverlayFramesKt$capturePortraitOverlayLayers$1 extends ContinuationImpl {
    int I$0;
    int I$1;
    long J$0;
    Object L$0;
    Object L$1;
    Object L$2;
    boolean Z$0;
    boolean Z$1;
    int label;
    /* synthetic */ Object result;

    public ExportPortraitOverlayFramesKt$capturePortraitOverlayLayers$1(Continuation<? super ExportPortraitOverlayFramesKt$capturePortraitOverlayLayers$1> continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return ExportPortraitOverlayFramesKt.a(null, 0, 0, 0L, false, false, this);
    }
}
