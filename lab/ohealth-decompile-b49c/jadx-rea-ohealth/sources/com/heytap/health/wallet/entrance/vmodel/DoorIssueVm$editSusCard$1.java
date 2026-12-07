package com.heytap.health.wallet.entrance.vmodel;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.wallet.entrance.vmodel.DoorIssueVm", f = "DoorIssueVm.kt", i = {0, 0}, l = {184}, m = "editSusCard", n = {"uid", "cardName"}, s = {"L$0", "L$1"})
/* loaded from: classes10.dex */
public final class DoorIssueVm$editSusCard$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ DoorIssueVm this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DoorIssueVm$editSusCard$1(DoorIssueVm doorIssueVm, Continuation<? super DoorIssueVm$editSusCard$1> continuation) {
        super(continuation);
        this.this$0 = doorIssueVm;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.x(null, null, this);
    }
}
