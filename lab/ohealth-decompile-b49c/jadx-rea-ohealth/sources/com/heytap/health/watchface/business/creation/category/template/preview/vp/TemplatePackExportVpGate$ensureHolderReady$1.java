package com.heytap.health.watchface.business.creation.category.template.preview.vp;

import com.heytap.sportwatch.proto.ScreenMirrorSportProto;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.preview.vp.TemplatePackExportVpGate", f = "TemplatePackExportVpGate.kt", i = {0, 0, 1, 1, 2, 2}, l = {528, ScreenMirrorSportProto.DataType.DETAIL_MAX_POWER_VALUE, 541}, m = "ensureHolderReady", n = {"holder", "position", "holder", "position", "holder", "position"}, s = {"L$0", "I$0", "L$0", "I$0", "L$0", "I$0"})
/* loaded from: classes2.dex */
public final class TemplatePackExportVpGate$ensureHolderReady$1 extends ContinuationImpl {
    int I$0;
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ TemplatePackExportVpGate this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TemplatePackExportVpGate$ensureHolderReady$1(TemplatePackExportVpGate templatePackExportVpGate, Continuation<? super TemplatePackExportVpGate$ensureHolderReady$1> continuation) {
        super(continuation);
        this.this$0 = templatePackExportVpGate;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.r(0, this);
    }
}
