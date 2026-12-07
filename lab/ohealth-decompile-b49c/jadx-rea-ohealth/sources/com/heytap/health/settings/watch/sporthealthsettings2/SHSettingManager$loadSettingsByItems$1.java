package com.heytap.health.settings.watch.sporthealthsettings2;

import com.heytap.health.device_settings.health.SportHealthSetting;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.khh;
import com.oplus.aiunit.vision.pp0;
import com.oplus.aiunit.vision.y5;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.settings.watch.sporthealthsettings2.SHSettingManager$loadSettingsByItems$1", f = "SHSettingManager.kt", i = {0, 0}, l = {165}, m = "invokeSuspend", n = {"item", "settingItem"}, s = {"L$1", "L$2"})
/* loaded from: classes11.dex */
public final class SHSettingManager$loadSettingsByItems$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ List<SportHealthSetting> $notifyItems;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ SHSettingManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public SHSettingManager$loadSettingsByItems$1(List<? extends SportHealthSetting> list, SHSettingManager sHSettingManager, Continuation<? super SHSettingManager$loadSettingsByItems$1> continuation) {
        super(2, continuation);
        this.$notifyItems = list;
        this.this$0 = sHSettingManager;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SHSettingManager$loadSettingsByItems$1(this.$notifyItems, this.this$0, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0033  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:14:0x0068 -> B:16:0x006b). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Iterator<SportHealthSetting> it;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            it = this.$notifyItems.iterator();
            while (it.hasNext()) {
            }
            this.this$0.E(false);
            return Unit.INSTANCE;
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        SportHealthSetting next = (SportHealthSetting) this.L$1;
        it = (Iterator) this.L$0;
        ResultKt.throwOnFailure(obj);
        this.this$0.F(next);
        while (it.hasNext()) {
            next = it.next();
            y5 y5VarA = khh.INSTANCE.a(next, this.this$0.deviceSettings);
            if (y5VarA != null) {
                pp0<Boolean> pp0VarF = y5VarA.f(this.this$0.deviceModel, this.this$0.dbRepository);
                this.L$0 = it;
                this.L$1 = next;
                this.L$2 = SpillingKt.nullOutSpilledVariable(y5VarA);
                this.label = 1;
                if (pp0VarF.a(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                this.this$0.F(next);
                while (it.hasNext()) {
                }
            } else {
                f2b.o("SHS-SHSettingManager", "Read preference name=" + next.name() + " is null");
            }
        }
        this.this$0.E(false);
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((SHSettingManager$loadSettingsByItems$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
