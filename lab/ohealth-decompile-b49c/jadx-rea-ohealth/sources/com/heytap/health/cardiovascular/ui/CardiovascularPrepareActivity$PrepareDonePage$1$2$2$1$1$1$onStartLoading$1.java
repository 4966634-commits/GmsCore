package com.heytap.health.cardiovascular.ui;

import android.content.res.Resources;
import androidx.compose.runtime.MutableState;
import com.coui.appcompat.couiswitch.COUISwitch;
import com.heytap.health.device_settings.setting.IDeviceSettingService;
import com.oplus.aiunit.vision.ci3;
import com.oplus.aiunit.vision.f2b;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.cardiovascular.ui.CardiovascularPrepareActivity$PrepareDonePage$1$2$2$1$1$1$onStartLoading$1", f = "CardiovascularPrepareActivity.kt", i = {}, l = {567}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes8.dex */
public final class CardiovascularPrepareActivity$PrepareDonePage$1$2$2$1$1$1$onStartLoading$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ CoroutineScope $coroutineScope;
    final /* synthetic */ MutableState<Boolean> $snoringEnable$delegate;
    final /* synthetic */ COUISwitch $this_apply;
    Object L$0;
    int label;
    final /* synthetic */ CardiovascularPrepareActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CardiovascularPrepareActivity$PrepareDonePage$1$2$2$1$1$1$onStartLoading$1(CardiovascularPrepareActivity cardiovascularPrepareActivity, COUISwitch cOUISwitch, MutableState<Boolean> mutableState, CoroutineScope coroutineScope, Continuation<? super CardiovascularPrepareActivity$PrepareDonePage$1$2$2$1$1$1$onStartLoading$1> continuation) {
        super(2, continuation);
        this.this$0 = cardiovascularPrepareActivity;
        this.$this_apply = cOUISwitch;
        this.$snoringEnable$delegate = mutableState;
        this.$coroutineScope = coroutineScope;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void invokeSuspend$lambda$0(CoroutineScope coroutineScope, COUISwitch cOUISwitch, CardiovascularPrepareActivity cardiovascularPrepareActivity, MutableState mutableState, Boolean bool) {
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, Dispatchers.getMain(), null, new CardiovascularPrepareActivity$PrepareDonePage$1$2$2$1$1$1$onStartLoading$1$1$1(bool, cOUISwitch, cardiovascularPrepareActivity, mutableState, null), 2, null);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CardiovascularPrepareActivity$PrepareDonePage$1$2$2$1$1$1$onStartLoading$1(this.this$0, this.$this_apply, this.$snoringEnable$delegate, this.$coroutineScope, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Resources.NotFoundException {
        MutableState<Boolean> mutableState;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            f2b.o(this.this$0.getTAG(), "startLoading() " + CardiovascularPrepareActivity.Ma(this.$snoringEnable$delegate) + ";");
            if (CardiovascularPrepareActivity.Ma(this.$snoringEnable$delegate)) {
                IDeviceSettingService deviceSettingService = this.this$0.getDeviceSettingService();
                String strMb = this.this$0.mb();
                Boolean boolBoxBoolean = Boxing.boxBoolean(false);
                final CoroutineScope coroutineScope = this.$coroutineScope;
                final COUISwitch cOUISwitch = this.$this_apply;
                final CardiovascularPrepareActivity cardiovascularPrepareActivity = this.this$0;
                final MutableState<Boolean> mutableState2 = this.$snoringEnable$delegate;
                deviceSettingService.O(strMb, boolBoxBoolean, new ci3() { // from class: com.heytap.health.cardiovascular.ui.a
                    @Override // com.oplus.aiunit.vision.ci3
                    public final void onResult(Object obj2) {
                        CardiovascularPrepareActivity$PrepareDonePage$1$2$2$1$1$1$onStartLoading$1.invokeSuspend$lambda$0(coroutineScope, cOUISwitch, cardiovascularPrepareActivity, mutableState2, (Boolean) obj2);
                    }
                });
                return Unit.INSTANCE;
            }
            MutableState<Boolean> mutableState3 = this.$snoringEnable$delegate;
            CardiovascularPrepareActivity cardiovascularPrepareActivity2 = this.this$0;
            this.L$0 = mutableState3;
            this.label = 1;
            Object objWb = cardiovascularPrepareActivity2.wb(this);
            if (objWb == coroutine_suspended) {
                return coroutine_suspended;
            }
            mutableState = mutableState3;
            obj = objWb;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            mutableState = (MutableState) this.L$0;
            ResultKt.throwOnFailure(obj);
        }
        CardiovascularPrepareActivity.Na(mutableState, ((Boolean) obj).booleanValue());
        this.$this_apply.H();
        this.$this_apply.setChecked(CardiovascularPrepareActivity.Ma(this.$snoringEnable$delegate));
        f2b.o(this.this$0.getTAG(), "startLoading() result=" + CardiovascularPrepareActivity.Ma(this.$snoringEnable$delegate) + ";");
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((CardiovascularPrepareActivity$PrepareDonePage$1$2$2$1$1$1$onStartLoading$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
