package com.heytap.health.settings.watch.sporthealthsettings2.spo2monitor;

import com.oplus.aiunit.vision.hxj;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lcom/oplus/aiunit/vision/hxj;", "<anonymous>", "()Lcom/oplus/aiunit/vision/hxj;"}, k = 3, mv = {2, 2, 0})
@DebugMetadata(c = "com.heytap.health.settings.watch.sporthealthsettings2.spo2monitor.Spo2SettingViewModel$changeSpo2$2", f = "Spo2SettingUI.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes11.dex */
public final class Spo2SettingViewModel$changeSpo2$2 extends SuspendLambda implements Function1<Continuation<? super hxj>, Object> {
    int label;
    final /* synthetic */ Spo2SettingViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Spo2SettingViewModel$changeSpo2$2(Spo2SettingViewModel spo2SettingViewModel, Continuation<? super Spo2SettingViewModel$changeSpo2$2> continuation) {
        super(1, continuation);
        this.this$0 = spo2SettingViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new Spo2SettingViewModel$changeSpo2$2(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        return this.this$0.p0().v().getSpo2();
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super hxj> continuation) {
        return ((Spo2SettingViewModel$changeSpo2$2) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
