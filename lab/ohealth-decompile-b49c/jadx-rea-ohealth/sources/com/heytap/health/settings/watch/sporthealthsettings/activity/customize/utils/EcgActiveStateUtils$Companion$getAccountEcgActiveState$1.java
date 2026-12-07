package com.heytap.health.settings.watch.sporthealthsettings.activity.customize.utils;

import com.heytap.health.device_settings.setting.EcgActiveStateBean;
import com.heytap.health.settings.watch.sporthealthsettings.activity.customize.utils.EcgActiveStateUtils;
import com.oplus.aiunit.vision.ci3;
import com.oplus.aiunit.vision.f2b;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.settings.watch.sporthealthsettings.activity.customize.utils.EcgActiveStateUtils$Companion$getAccountEcgActiveState$1", f = "EcgActiveStateUtils.kt", i = {}, l = {151}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes11.dex */
public final class EcgActiveStateUtils$Companion$getAccountEcgActiveState$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ ci3<EcgActiveStateBean> $resultCallback;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EcgActiveStateUtils$Companion$getAccountEcgActiveState$1(ci3<EcgActiveStateBean> ci3Var, Continuation<? super EcgActiveStateUtils$Companion$getAccountEcgActiveState$1> continuation) {
        super(2, continuation);
        this.$resultCallback = ci3Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new EcgActiveStateUtils$Companion$getAccountEcgActiveState$1(this.$resultCallback, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            EcgActiveStateUtils.Companion companion = EcgActiveStateUtils.INSTANCE;
            this.label = 1;
            obj = companion.p(this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        EcgActiveStateBean ecgActiveStateBean = (EcgActiveStateBean) obj;
        if (ecgActiveStateBean != null && ecgActiveStateBean.isActive) {
            EcgActiveStateUtils.INSTANCE.B(ecgActiveStateBean);
        }
        f2b.o(EcgActiveStateUtils.INSTANCE.w(), "getAccountEcgActiveState() from Cloud = " + ecgActiveStateBean);
        this.$resultCallback.onResult(ecgActiveStateBean);
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((EcgActiveStateUtils$Companion$getAccountEcgActiveState$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
