package com.heytap.health.watchface.business.creation.category.template.preview.vp;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.preview.vp.TemplatePackExportVpGate", f = "TemplatePackExportVpGate.kt", i = {0, 0, 0, 1, 1, 1, 2, 2, 2, 3, 3, 3}, l = {442, 463, 467, 470}, m = "resumeVpAfterPackExport", n = {"holder", "position", "awaitRender", "holder", "position", "awaitRender", "holder", "position", "awaitRender", "holder", "position", "awaitRender"}, s = {"L$0", "I$0", "Z$0", "L$0", "I$0", "Z$0", "L$0", "I$0", "Z$0", "L$0", "I$0", "Z$0"})
/* loaded from: classes2.dex */
public final class TemplatePackExportVpGate$resumeVpAfterPackExport$1 extends ContinuationImpl {
    int I$0;
    Object L$0;
    boolean Z$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ TemplatePackExportVpGate this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TemplatePackExportVpGate$resumeVpAfterPackExport$1(TemplatePackExportVpGate templatePackExportVpGate, Continuation<? super TemplatePackExportVpGate$resumeVpAfterPackExport$1> continuation) {
        super(continuation);
        this.this$0 = templatePackExportVpGate;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.C(0, false, this);
    }
}
