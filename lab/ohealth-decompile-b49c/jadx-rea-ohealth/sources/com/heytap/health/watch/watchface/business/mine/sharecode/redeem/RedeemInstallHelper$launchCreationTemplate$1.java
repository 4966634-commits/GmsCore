package com.heytap.health.watch.watchface.business.mine.sharecode.redeem;

import androidx.appcompat.app.AppCompatActivity;
import com.heytap.health.watch.watchface.proto.Proto;
import com.heytap.health.watchface.business.creation.category.template.TemplateResLaunchHelper;
import com.oplus.aiunit.vision.hnp;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.watch.watchface.business.mine.sharecode.redeem.RedeemInstallHelper$launchCreationTemplate$1", f = "RedeemInstallHelper.kt", i = {}, l = {78}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class RedeemInstallHelper$launchCreationTemplate$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ AppCompatActivity $activity;
    final /* synthetic */ boolean $autoApply;
    final /* synthetic */ Proto.DeviceInfo $deviceInfo;
    final /* synthetic */ Function1<Boolean, Unit> $onComplete;
    final /* synthetic */ TemplateResLaunchHelper.LaunchPlan $plan;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public RedeemInstallHelper$launchCreationTemplate$1(AppCompatActivity appCompatActivity, Proto.DeviceInfo deviceInfo, TemplateResLaunchHelper.LaunchPlan launchPlan, boolean z, Function1<? super Boolean, Unit> function1, Continuation<? super RedeemInstallHelper$launchCreationTemplate$1> continuation) {
        super(2, continuation);
        this.$activity = appCompatActivity;
        this.$deviceInfo = deviceInfo;
        this.$plan = launchPlan;
        this.$autoApply = z;
        this.$onComplete = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new RedeemInstallHelper$launchCreationTemplate$1(this.$activity, this.$deviceInfo, this.$plan, this.$autoApply, this.$onComplete, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        RedeemInstallHelper$launchCreationTemplate$1 redeemInstallHelper$launchCreationTemplate$1;
        Object objE;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            TemplateResLaunchHelper templateResLaunchHelper = TemplateResLaunchHelper.a;
            AppCompatActivity appCompatActivity = this.$activity;
            Proto.DeviceInfo deviceInfo = this.$deviceInfo;
            TemplateResLaunchHelper.LaunchPlan launchPlan = this.$plan;
            boolean z = this.$autoApply;
            this.label = 1;
            redeemInstallHelper$launchCreationTemplate$1 = this;
            objE = templateResLaunchHelper.e(appCompatActivity, deviceInfo, launchPlan, z, redeemInstallHelper$launchCreationTemplate$1);
            if (objE == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            objE = ((Result) obj).getValue();
            redeemInstallHelper$launchCreationTemplate$1 = this;
        }
        Function1<Boolean, Unit> function1 = redeemInstallHelper$launchCreationTemplate$1.$onComplete;
        Throwable thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objE);
        if (thM4892exceptionOrNullimpl == null) {
            function1.invoke(Boxing.boxBoolean(true));
        } else {
            hnp.b("RedeemInstallHelper", "launchCreationTemplate failed: " + thM4892exceptionOrNullimpl.getMessage());
            function1.invoke(Boxing.boxBoolean(false));
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((RedeemInstallHelper$launchCreationTemplate$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
