package com.heytap.health.watchface.business.creation.category.template.preview.vp;

import com.heytap.health.protocol.fitness.FitnessProto$FitnessCmdId;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.preview.vp.TemplatePackExportVpGate", f = "TemplatePackExportVpGate.kt", i = {0, 0, 0, 0, 0}, l = {FitnessProto$FitnessCmdId.CMD_SLEEP_RR_INTERVAL_DATA_DETAIL_VALUE}, m = "awaitExportContextForSlot", n = {"deferred", "waiters", "slotIndex", "timeoutMs", "timeout"}, s = {"L$0", "L$1", "I$0", "J$0", "J$1"})
/* loaded from: classes2.dex */
public final class TemplatePackExportVpGate$awaitExportContextForSlot$1 extends ContinuationImpl {
    int I$0;
    long J$0;
    long J$1;
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ TemplatePackExportVpGate this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TemplatePackExportVpGate$awaitExportContextForSlot$1(TemplatePackExportVpGate templatePackExportVpGate, Continuation<? super TemplatePackExportVpGate$awaitExportContextForSlot$1> continuation) {
        super(continuation);
        this.this$0 = templatePackExportVpGate;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.g(0, 0L, this);
    }
}
