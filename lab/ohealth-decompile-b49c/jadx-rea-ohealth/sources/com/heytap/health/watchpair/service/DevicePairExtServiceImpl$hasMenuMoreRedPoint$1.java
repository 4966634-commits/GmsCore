package com.heytap.health.watchpair.service;

import com.heytap.health.watchpair.keepalivesettings.KeepAliveSettingUtil;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.watchpair.service.DevicePairExtServiceImpl$hasMenuMoreRedPoint$1", f = "DevicePairExtServiceImpl.kt", i = {}, l = {22}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class DevicePairExtServiceImpl$hasMenuMoreRedPoint$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
    final /* synthetic */ String $mac;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DevicePairExtServiceImpl$hasMenuMoreRedPoint$1(String str, Continuation<? super DevicePairExtServiceImpl$hasMenuMoreRedPoint$1> continuation) {
        super(2, continuation);
        this.$mac = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DevicePairExtServiceImpl$hasMenuMoreRedPoint$1(this.$mac, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return obj;
        }
        ResultKt.throwOnFailure(obj);
        String str = this.$mac;
        this.label = 1;
        Object objJ = KeepAliveSettingUtil.J(str, this);
        return objJ == coroutine_suspended ? coroutine_suspended : objJ;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
        return ((DevicePairExtServiceImpl$hasMenuMoreRedPoint$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
