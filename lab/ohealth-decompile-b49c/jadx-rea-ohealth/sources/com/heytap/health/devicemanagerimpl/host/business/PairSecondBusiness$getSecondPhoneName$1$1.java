package com.heytap.health.devicemanagerimpl.host.business;

import com.heytap.health.devicemanager.processor.bean.UserDeviceInfo;
import com.heytap.health.devicemanager.util.DeviceUtilsKt;
import com.heytap.wearable.devicemanager.bean.second.PairSecond;
import com.oplus.aiunit.vision.b46;
import com.oplus.aiunit.vision.d5c;
import com.oplus.aiunit.vision.gp4;
import com.oplus.aiunit.vision.o1e;
import com.oplus.aiunit.vision.uv5;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.devicemanagerimpl.host.business.PairSecondBusiness$getSecondPhoneName$1$1", f = "PairSecondBusiness.kt", i = {0, 0, 0}, l = {262}, m = "invokeSuspend", n = {"$this$launch", "$this$invokeSuspend_u24lambda_u240", "$i$a$-runCatching-PairSecondBusiness$getSecondPhoneName$1$1$1"}, s = {"L$0", "L$1", "I$0"})
/* loaded from: classes10.dex */
public final class PairSecondBusiness$getSecondPhoneName$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ UserDeviceInfo $deviceInfo;
    final /* synthetic */ String $mac;
    final /* synthetic */ uv5 $this_applyInfo;
    int I$0;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PairSecondBusiness$getSecondPhoneName$1$1(uv5 uv5Var, UserDeviceInfo userDeviceInfo, String str, Continuation<? super PairSecondBusiness$getSecondPhoneName$1$1> continuation) {
        super(2, continuation);
        this.$this_applyInfo = uv5Var;
        this.$deviceInfo = userDeviceInfo;
        this.$mac = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        PairSecondBusiness$getSecondPhoneName$1$1 pairSecondBusiness$getSecondPhoneName$1$1 = new PairSecondBusiness$getSecondPhoneName$1$1(this.$this_applyInfo, this.$deviceInfo, this.$mac, continuation);
        pairSecondBusiness$getSecondPhoneName$1$1.L$0 = obj;
        return pairSecondBusiness$getSecondPhoneName$1$1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objM4889constructorimpl;
        Object objE;
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        Object obj2 = "";
        try {
        } catch (Throwable th) {
            Result.Companion companion = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            if (this.$this_applyInfo.n9()) {
                if (this.$deviceInfo.isBindSecondary() && !this.$deviceInfo.isSecondary()) {
                    b46 b46Var = b46.a;
                    String mac = this.$deviceInfo.getMac();
                    Intrinsics.checkNotNullExpressionValue(mac, "getMac(...)");
                    if (b46Var.a(mac).length() <= 0) {
                        String str = this.$mac;
                        Result.Companion companion2 = Result.INSTANCE;
                        MessageEvent messageEventQ = d5c.Q();
                        Intrinsics.checkNotNullExpressionValue(messageEventQ, "getPhoneName(...)");
                        PairSecondBusiness$getSecondPhoneName$1$1$1$phoneName$1 pairSecondBusiness$getSecondPhoneName$1$1$1$phoneName$1 = PairSecondBusiness$getSecondPhoneName$1$1$1$phoneName$1.INSTANCE;
                        this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                        this.L$1 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                        this.I$0 = 0;
                        this.label = 1;
                        objE = DeviceUtilsKt.e(str, messageEventQ, pairSecondBusiness$getSecondPhoneName$1$1$1$phoneName$1, null, 0L, 0, this, 56, null);
                        if (objE == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                }
                return Unit.INSTANCE;
            }
            return Unit.INSTANCE;
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        objE = obj;
        PairSecond.PhoneName phoneName = (PairSecond.PhoneName) objE;
        gp4.a(PairSecondBusiness.m.getTAG(), "getPhoneName:" + o1e.c(phoneName));
        String secondaryName = phoneName.getSecondaryName();
        if (secondaryName == null) {
            secondaryName = "";
        }
        objM4889constructorimpl = Result.m4889constructorimpl(secondaryName);
        Throwable thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
        if (thM4892exceptionOrNullimpl == null) {
            obj2 = objM4889constructorimpl;
        } else {
            gp4.b(PairSecondBusiness.m.getTAG(), "getPhoneName fail " + thM4892exceptionOrNullimpl.getMessage());
        }
        b46.a.b(this.$mac, (String) obj2);
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((PairSecondBusiness$getSecondPhoneName$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
