package com.heytap.health.settings.me.google.transfer;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.settings.me.google.transfer.WearosTransferGuideActivity", f = "WearosTransferGuideActivity.kt", i = {}, l = {153}, m = "startTransfer", n = {}, s = {})
/* loaded from: classes11.dex */
public final class WearosTransferGuideActivity$startTransfer$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ WearosTransferGuideActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WearosTransferGuideActivity$startTransfer$1(WearosTransferGuideActivity wearosTransferGuideActivity, Continuation<? super WearosTransferGuideActivity$startTransfer$1> continuation) {
        super(continuation);
        this.this$0 = wearosTransferGuideActivity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.Ua(this);
    }
}
