package com.heytap.health.settings.watch.sporthealthsettings2;

import com.heytap.health.device_settings.health.SportHealthSetting;
import com.oplus.aiunit.vision.pp0;
import com.oplus.aiunit.vision.y5;
import java.util.concurrent.CountDownLatch;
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
@DebugMetadata(c = "com.heytap.health.settings.watch.sporthealthsettings2.SHSettingManager$loadAllSetting$1", f = "SHSettingManager.kt", i = {}, l = {123}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes11.dex */
public final class SHSettingManager$loadAllSetting$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ CountDownLatch $countDownLatch;
    final /* synthetic */ SportHealthSetting $item;
    final /* synthetic */ y5 $settingItem;
    int label;
    final /* synthetic */ SHSettingManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SHSettingManager$loadAllSetting$1(y5 y5Var, SHSettingManager sHSettingManager, SportHealthSetting sportHealthSetting, CountDownLatch countDownLatch, Continuation<? super SHSettingManager$loadAllSetting$1> continuation) {
        super(2, continuation);
        this.$settingItem = y5Var;
        this.this$0 = sHSettingManager;
        this.$item = sportHealthSetting;
        this.$countDownLatch = countDownLatch;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SHSettingManager$loadAllSetting$1(this.$settingItem, this.this$0, this.$item, this.$countDownLatch, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            pp0<Boolean> pp0VarF = this.$settingItem.f(this.this$0.deviceModel, this.this$0.dbRepository);
            this.label = 1;
            if (pp0VarF.a(this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        this.this$0.F(this.$item);
        if (this.$countDownLatch.getCount() > 0) {
            this.$countDownLatch.countDown();
        }
        if (((int) this.$countDownLatch.getCount()) == 0) {
            this.this$0.E(true);
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((SHSettingManager$loadAllSetting$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
