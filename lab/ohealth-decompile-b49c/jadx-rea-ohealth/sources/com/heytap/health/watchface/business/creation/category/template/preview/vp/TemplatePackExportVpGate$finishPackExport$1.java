package com.heytap.health.watchface.business.creation.category.template.preview.vp;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.preview.vp.TemplatePackExportVpGate", f = "TemplatePackExportVpGate.kt", i = {0, 0, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2}, l = {286, 300, 322}, m = "finishPackExport", n = {"vpWasReleased", "selectedForResume", "pausedPos", "positionsToResume", "vpWasReleased", "selectedForResume", "pausedPos", "positionsToResume", "resumeOrder", "vpWasReleased", "selectedForResume", "position"}, s = {"Z$0", "I$0", "L$0", "L$1", "Z$0", "I$0", "L$0", "L$1", "L$2", "Z$0", "I$0", "I$1"})
/* loaded from: classes2.dex */
public final class TemplatePackExportVpGate$finishPackExport$1 extends ContinuationImpl {
    int I$0;
    int I$1;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    boolean Z$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ TemplatePackExportVpGate this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TemplatePackExportVpGate$finishPackExport$1(TemplatePackExportVpGate templatePackExportVpGate, Continuation<? super TemplatePackExportVpGate$finishPackExport$1> continuation) {
        super(continuation);
        this.this$0 = templatePackExportVpGate;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.u(this);
    }
}
