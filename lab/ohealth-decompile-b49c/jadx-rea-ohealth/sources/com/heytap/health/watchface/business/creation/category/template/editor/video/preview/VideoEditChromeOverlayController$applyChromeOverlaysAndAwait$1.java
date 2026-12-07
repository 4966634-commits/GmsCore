package com.heytap.health.watchface.business.creation.category.template.editor.video.preview;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.editor.video.preview.VideoEditChromeOverlayController", f = "VideoEditChromeOverlayController.kt", i = {}, l = {66, 67}, m = "applyChromeOverlaysAndAwait", n = {}, s = {})
/* loaded from: classes2.dex */
public final class VideoEditChromeOverlayController$applyChromeOverlaysAndAwait$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ VideoEditChromeOverlayController this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoEditChromeOverlayController$applyChromeOverlaysAndAwait$1(VideoEditChromeOverlayController videoEditChromeOverlayController, Continuation<? super VideoEditChromeOverlayController$applyChromeOverlaysAndAwait$1> continuation) {
        super(continuation);
        this.this$0 = videoEditChromeOverlayController;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.j(this);
    }
}
