package com.heytap.health.watchface.business.creation.category.template.editor.video.preview;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.editor.video.preview.VideoEditChromeOverlayController", f = "VideoEditChromeOverlayController.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0}, l = {201}, m = "resolveTimeIntoChrome", n = {"time", "controller", "rectW", "rectH", "key", "existing", "tpl", "isMulti", "hostW", "hostH"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "Z$0", "I$0", "I$1"})
/* loaded from: classes2.dex */
public final class VideoEditChromeOverlayController$resolveTimeIntoChrome$1 extends ContinuationImpl {
    int I$0;
    int I$1;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    boolean Z$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ VideoEditChromeOverlayController this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoEditChromeOverlayController$resolveTimeIntoChrome$1(VideoEditChromeOverlayController videoEditChromeOverlayController, Continuation<? super VideoEditChromeOverlayController$resolveTimeIntoChrome$1> continuation) {
        super(continuation);
        this.this$0 = videoEditChromeOverlayController;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.q(null, false, this);
    }
}
