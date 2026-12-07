package com.heytap.health.settings.watch.sporthealthsettings.activity.customize.utils;

import com.heytap.health.device_settings.setting.EcgActiveStateBean;
import com.heytap.health.settings.watch.sporthealthsettings.activity.customize.utils.EcgActiveStateUtils;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.t84;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.settings.watch.sporthealthsettings.activity.customize.utils.EcgActiveStateUtils$Companion$syncDeviceEcgActiveState$1", f = "EcgActiveStateUtils.kt", i = {0}, l = {108}, m = "invokeSuspend", n = {"accountSpEcgActiveState"}, s = {"L$0"})
/* loaded from: classes11.dex */
public final class EcgActiveStateUtils$Companion$syncDeviceEcgActiveState$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    Object L$0;
    int label;

    public EcgActiveStateUtils$Companion$syncDeviceEcgActiveState$1(Continuation<? super EcgActiveStateUtils$Companion$syncDeviceEcgActiveState$1> continuation) {
        super(2, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$0(EcgActiveStateBean ecgActiveStateBean) {
        EcgActiveStateUtils.Companion companion = EcgActiveStateUtils.INSTANCE;
        companion.B(ecgActiveStateBean);
        companion.D(0L);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$1(boolean z) {
        f2b.o(EcgActiveStateUtils.INSTANCE.w(), "syncDeviceEcgActiveState() use sp data, send to device");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$2(EcgActiveStateBean ecgActiveStateBean) {
        EcgActiveStateUtils.Companion companion = EcgActiveStateUtils.INSTANCE;
        f2b.o(companion.w(), "syncDeviceEcgActiveState() cloud data no register state, sync");
        companion.y(ecgActiveStateBean, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$3(boolean z) {
        f2b.o(EcgActiveStateUtils.INSTANCE.w(), "syncDeviceEcgActiveState() use cloud data, send to device");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$4(boolean z) {
        f2b.o(EcgActiveStateUtils.INSTANCE.w(), "syncDeviceEcgActiveState() sp and cloud both no active, send to device false");
        return Unit.INSTANCE;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new EcgActiveStateUtils$Companion$syncDeviceEcgActiveState$1(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            EcgActiveStateUtils.Companion companion = EcgActiveStateUtils.INSTANCE;
            final EcgActiveStateBean ecgActiveStateBeanQ = companion.q();
            if (ecgActiveStateBeanQ != null && ecgActiveStateBeanQ.isActive) {
                companion.j(ecgActiveStateBeanQ, new Function0() { // from class: com.heytap.health.settings.watch.sporthealthsettings.activity.customize.utils.a
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return EcgActiveStateUtils$Companion$syncDeviceEcgActiveState$1.invokeSuspend$lambda$0(ecgActiveStateBeanQ);
                    }
                });
                companion.z(ecgActiveStateBeanQ, new Function1() { // from class: com.heytap.health.settings.watch.sporthealthsettings.activity.customize.utils.b
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return EcgActiveStateUtils$Companion$syncDeviceEcgActiveState$1.invokeSuspend$lambda$1(((Boolean) obj2).booleanValue());
                    }
                });
                companion.y(ecgActiveStateBeanQ, true);
                return Unit.INSTANCE;
            }
            this.L$0 = SpillingKt.nullOutSpilledVariable(ecgActiveStateBeanQ);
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
        final EcgActiveStateBean ecgActiveStateBean = (EcgActiveStateBean) obj;
        if (ecgActiveStateBean == null || !ecgActiveStateBean.isActive) {
            EcgActiveStateUtils.INSTANCE.z(new EcgActiveStateBean(false, 0L, t84.INSTANCE.a(), 0), new Function1() { // from class: com.heytap.health.settings.watch.sporthealthsettings.activity.customize.utils.e
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return EcgActiveStateUtils$Companion$syncDeviceEcgActiveState$1.invokeSuspend$lambda$4(((Boolean) obj2).booleanValue());
                }
            });
        } else {
            EcgActiveStateUtils.Companion companion2 = EcgActiveStateUtils.INSTANCE;
            companion2.j(ecgActiveStateBean, new Function0() { // from class: com.heytap.health.settings.watch.sporthealthsettings.activity.customize.utils.c
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return EcgActiveStateUtils$Companion$syncDeviceEcgActiveState$1.invokeSuspend$lambda$2(ecgActiveStateBean);
                }
            });
            companion2.B(ecgActiveStateBean);
            companion2.z(ecgActiveStateBean, new Function1() { // from class: com.heytap.health.settings.watch.sporthealthsettings.activity.customize.utils.d
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return EcgActiveStateUtils$Companion$syncDeviceEcgActiveState$1.invokeSuspend$lambda$3(((Boolean) obj2).booleanValue());
                }
            });
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((EcgActiveStateUtils$Companion$syncDeviceEcgActiveState$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
