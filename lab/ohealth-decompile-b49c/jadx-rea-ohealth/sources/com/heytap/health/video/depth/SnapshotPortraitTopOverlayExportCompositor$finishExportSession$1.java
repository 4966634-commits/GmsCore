package com.heytap.health.video.depth;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.video.depth.SnapshotPortraitTopOverlayExportCompositor", f = "SnapshotPortraitTopOverlayExportCompositor.kt", i = {}, l = {73}, m = "finishExportSession", n = {}, s = {})
/* loaded from: classes10.dex */
public final class SnapshotPortraitTopOverlayExportCompositor$finishExportSession$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ SnapshotPortraitTopOverlayExportCompositor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SnapshotPortraitTopOverlayExportCompositor$finishExportSession$1(SnapshotPortraitTopOverlayExportCompositor snapshotPortraitTopOverlayExportCompositor, Continuation<? super SnapshotPortraitTopOverlayExportCompositor$finishExportSession$1> continuation) {
        super(continuation);
        this.this$0 = snapshotPortraitTopOverlayExportCompositor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.i(this);
    }
}
