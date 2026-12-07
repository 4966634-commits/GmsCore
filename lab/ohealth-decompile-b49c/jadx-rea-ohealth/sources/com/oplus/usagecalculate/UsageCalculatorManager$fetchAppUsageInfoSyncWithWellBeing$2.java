package com.oplus.usagecalculate;

import com.heytap.health.watch.commonnotification.NTFCmdId;
import com.oplus.aiunit.vision.t4o;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
@DebugMetadata(c = "com.oplus.usagecalculate.UsageCalculatorManager", f = "UsageCalculatorManager.kt", i = {}, l = {NTFCmdId.CID_NTF_SYNC_NEED_ALL_ICON_VALUE, NTFCmdId.CID_NTF_SYNC_NEED_ICON_VALUE}, m = "fetchAppUsageInfoSyncWithWellBeing", n = {}, s = {})
/* loaded from: classes12.dex */
final class UsageCalculatorManager$fetchAppUsageInfoSyncWithWellBeing$2 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ t4o this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UsageCalculatorManager$fetchAppUsageInfoSyncWithWellBeing$2(t4o t4oVar, Continuation<? super UsageCalculatorManager$fetchAppUsageInfoSyncWithWellBeing$2> continuation) {
        super(continuation);
        this.this$0 = t4oVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.g(0L, 0L, false, this);
    }
}
