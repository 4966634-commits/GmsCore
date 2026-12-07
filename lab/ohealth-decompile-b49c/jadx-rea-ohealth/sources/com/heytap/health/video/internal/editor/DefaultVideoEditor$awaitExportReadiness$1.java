package com.heytap.health.video.internal.editor;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.video.internal.editor.DefaultVideoEditor", f = "DefaultVideoEditor.kt", i = {0, 0, 1, 1}, l = {374, 382}, m = "awaitExportReadiness", n = {"timeoutMs", "safeTimeoutMs", "timeoutMs", "safeTimeoutMs"}, s = {"J$0", "J$1", "J$0", "J$1"})
/* loaded from: classes10.dex */
public final class DefaultVideoEditor$awaitExportReadiness$1 extends ContinuationImpl {
    long J$0;
    long J$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ DefaultVideoEditor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DefaultVideoEditor$awaitExportReadiness$1(DefaultVideoEditor defaultVideoEditor, Continuation<? super DefaultVideoEditor$awaitExportReadiness$1> continuation) {
        super(continuation);
        this.this$0 = defaultVideoEditor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.Y(0L, this);
    }
}
