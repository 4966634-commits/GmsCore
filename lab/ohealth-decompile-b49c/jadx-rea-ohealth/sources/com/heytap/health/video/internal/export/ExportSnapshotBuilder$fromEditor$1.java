package com.heytap.health.video.internal.export;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.video.internal.export.ExportSnapshotBuilder", f = "ExportEditorSnapshot.kt", i = {0, 0, 0}, l = {70}, m = "fromEditor", n = {"editor", "forceStaticSingleFrame", "readyTimeoutMs"}, s = {"L$0", "Z$0", "J$0"})
/* loaded from: classes10.dex */
public final class ExportSnapshotBuilder$fromEditor$1 extends ContinuationImpl {
    long J$0;
    Object L$0;
    boolean Z$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ ExportSnapshotBuilder this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ExportSnapshotBuilder$fromEditor$1(ExportSnapshotBuilder exportSnapshotBuilder, Continuation<? super ExportSnapshotBuilder$fromEditor$1> continuation) {
        super(continuation);
        this.this$0 = exportSnapshotBuilder;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.c(null, false, 0L, this);
    }
}
