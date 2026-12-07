package com.heytap.health.settings.watch.sporthealthsettings2.ui.wellbeing;

import androidx.lifecycle.MutableLiveData;
import com.heytap.health.device_settings.health.SportHealthSetting;
import com.heytap.health.settings.watch.sporthealthsettings.bean.DeviceSettings;
import com.heytap.sporthealth.blib.helper.ExpandKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.settings.watch.sporthealthsettings2.ui.wellbeing.WellbeingGoalSettingViewModel$changeEarlySleepTime$1", f = "WellbeingGoalSettingViewModel.kt", i = {}, l = {27, 24}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes11.dex */
public final class WellbeingGoalSettingViewModel$changeEarlySleepTime$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ int $hour;
    final /* synthetic */ int $minute;
    Object L$0;
    int label;
    final /* synthetic */ WellbeingGoalSettingViewModel this$0;

    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/heytap/health/settings/watch/sporthealthsettings/bean/DeviceSettings;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.heytap.health.settings.watch.sporthealthsettings2.ui.wellbeing.WellbeingGoalSettingViewModel$changeEarlySleepTime$1$1", f = "WellbeingGoalSettingViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.heytap.health.settings.watch.sporthealthsettings2.ui.wellbeing.WellbeingGoalSettingViewModel$changeEarlySleepTime$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function1<Continuation<? super DeviceSettings>, Object> {
        int label;
        final /* synthetic */ WellbeingGoalSettingViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(WellbeingGoalSettingViewModel wellbeingGoalSettingViewModel, Continuation<? super AnonymousClass1> continuation) {
            super(1, continuation);
            this.this$0 = wellbeingGoalSettingViewModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return this.this$0.p0().v();
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super DeviceSettings> continuation) {
            return ((AnonymousClass1) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WellbeingGoalSettingViewModel$changeEarlySleepTime$1(WellbeingGoalSettingViewModel wellbeingGoalSettingViewModel, int i, int i2, Continuation<? super WellbeingGoalSettingViewModel$changeEarlySleepTime$1> continuation) {
        super(2, continuation);
        this.this$0 = wellbeingGoalSettingViewModel;
        this.$hour = i;
        this.$minute = i2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new WellbeingGoalSettingViewModel$changeEarlySleepTime$1(this.this$0, this.$hour, this.$minute, continuation);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0055, code lost:
    
        if (r1.B0((java.lang.Integer) r8, r3, r7) == r0) goto L15;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        WellbeingGoalSettingViewModel wellbeingGoalSettingViewModel;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            wellbeingGoalSettingViewModel = this.this$0;
            MutableLiveData<Integer> mutableLiveDataP = wellbeingGoalSettingViewModel.p0().p(SportHealthSetting.NAP_REGULAREARLYBEDTIME, (this.$hour * 60) + this.$minute);
            this.L$0 = wellbeingGoalSettingViewModel;
            this.label = 1;
            obj = ExpandKt.a(mutableLiveDataP, this);
            if (obj != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i != 1) {
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return Unit.INSTANCE;
        }
        wellbeingGoalSettingViewModel = (WellbeingGoalSettingViewModel) this.L$0;
        ResultKt.throwOnFailure(obj);
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, null);
        this.L$0 = null;
        this.label = 2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((WellbeingGoalSettingViewModel$changeEarlySleepTime$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
