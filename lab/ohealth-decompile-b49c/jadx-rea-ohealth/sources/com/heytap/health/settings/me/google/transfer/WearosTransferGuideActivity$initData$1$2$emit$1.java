package com.heytap.health.settings.me.google.transfer;

import com.heytap.health.protocol.fitness.FitnessProto$FitnessCmdId;
import com.heytap.health.settings.me.google.transfer.WearosTransferGuideActivity$initData$1;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.settings.me.google.transfer.WearosTransferGuideActivity$initData$1$2", f = "WearosTransferGuideActivity.kt", i = {0}, l = {FitnessProto$FitnessCmdId.CMD_MCU_SETTINGS_COMMON_DATA_VALUE}, m = "emit", n = {"it"}, s = {"L$0"})
/* loaded from: classes11.dex */
public final class WearosTransferGuideActivity$initData$1$2$emit$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ WearosTransferGuideActivity$initData$1.AnonymousClass2<T> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public WearosTransferGuideActivity$initData$1$2$emit$1(WearosTransferGuideActivity$initData$1.AnonymousClass2<? super T> anonymousClass2, Continuation<? super WearosTransferGuideActivity$initData$1$2$emit$1> continuation) {
        super(continuation);
        this.this$0 = anonymousClass2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.emit(null, this);
    }
}
