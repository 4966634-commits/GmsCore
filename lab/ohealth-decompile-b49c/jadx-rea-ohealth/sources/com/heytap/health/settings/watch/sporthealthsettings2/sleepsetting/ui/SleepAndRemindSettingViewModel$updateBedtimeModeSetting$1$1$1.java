package com.heytap.health.settings.watch.sporthealthsettings2.sleepsetting.ui;

import com.oplus.aiunit.vision.SleepSettingDataForUI;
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
@DebugMetadata(c = "com.heytap.health.settings.watch.sporthealthsettings2.sleepsetting.ui.SleepAndRemindSettingViewModel$updateBedtimeModeSetting$1$1$1", f = "SleepAndRemindViewModel.kt", i = {1, 2, 2}, l = {458, 459, 460}, m = "invokeSuspend", n = {"modeEnable", "modeEnable", "recognizeEnable"}, s = {"Z$0", "Z$0", "Z$1"})
/* loaded from: classes11.dex */
public final class SleepAndRemindSettingViewModel$updateBedtimeModeSetting$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    boolean Z$0;
    boolean Z$1;
    int label;
    final /* synthetic */ SleepAndRemindSettingViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SleepAndRemindSettingViewModel$updateBedtimeModeSetting$1$1$1(SleepAndRemindSettingViewModel sleepAndRemindSettingViewModel, Continuation<? super SleepAndRemindSettingViewModel$updateBedtimeModeSetting$1$1$1> continuation) {
        super(2, continuation);
        this.this$0 = sleepAndRemindSettingViewModel;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SleepSettingDataForUI invokeSuspend$lambda$1(boolean z, boolean z2, boolean z3, SleepSettingDataForUI sleepSettingDataForUI) {
        sleepSettingDataForUI.B(z);
        sleepSettingDataForUI.x(z2);
        sleepSettingDataForUI.v(z3);
        return sleepSettingDataForUI;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SleepAndRemindSettingViewModel$updateBedtimeModeSetting$1$1$1(this.this$0, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0070  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        final boolean z;
        Object objF;
        final boolean z2;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            BedtimeModeHelper bedtimeModeHelper = this.this$0.bedtimeModeHelper;
            this.label = 1;
            obj = bedtimeModeHelper.e(this);
            if (obj != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                z2 = this.Z$1;
                z = this.Z$0;
                ResultKt.throwOnFailure(obj);
                final boolean zBooleanValue = ((Boolean) obj).booleanValue();
                this.this$0.Z(new Function1() { // from class: com.heytap.health.settings.watch.sporthealthsettings2.sleepsetting.ui.a
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return SleepAndRemindSettingViewModel$updateBedtimeModeSetting$1$1$1.invokeSuspend$lambda$1(z, z2, zBooleanValue, (SleepSettingDataForUI) obj2);
                    }
                });
                return Unit.INSTANCE;
            }
            z = this.Z$0;
            ResultKt.throwOnFailure(obj);
            boolean zBooleanValue2 = ((Boolean) obj).booleanValue();
            BedtimeModeHelper bedtimeModeHelper2 = this.this$0.bedtimeModeHelper;
            this.Z$0 = z;
            this.Z$1 = zBooleanValue2;
            this.label = 3;
            objF = bedtimeModeHelper2.f(this);
            if (objF != coroutine_suspended) {
                z2 = zBooleanValue2;
                obj = objF;
                final boolean zBooleanValue3 = ((Boolean) obj).booleanValue();
                this.this$0.Z(new Function1() { // from class: com.heytap.health.settings.watch.sporthealthsettings2.sleepsetting.ui.a
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return SleepAndRemindSettingViewModel$updateBedtimeModeSetting$1$1$1.invokeSuspend$lambda$1(z, z2, zBooleanValue3, (SleepSettingDataForUI) obj2);
                    }
                });
                return Unit.INSTANCE;
            }
            return coroutine_suspended;
        }
        ResultKt.throwOnFailure(obj);
        boolean zBooleanValue4 = ((Boolean) obj).booleanValue();
        BedtimeModeHelper bedtimeModeHelper3 = this.this$0.bedtimeModeHelper;
        this.Z$0 = zBooleanValue4;
        this.label = 2;
        Object objD = bedtimeModeHelper3.d(this);
        if (objD != coroutine_suspended) {
            z = zBooleanValue4;
            obj = objD;
            boolean zBooleanValue22 = ((Boolean) obj).booleanValue();
            BedtimeModeHelper bedtimeModeHelper22 = this.this$0.bedtimeModeHelper;
            this.Z$0 = z;
            this.Z$1 = zBooleanValue22;
            this.label = 3;
            objF = bedtimeModeHelper22.f(this);
            if (objF != coroutine_suspended) {
            }
        }
        return coroutine_suspended;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((SleepAndRemindSettingViewModel$updateBedtimeModeSetting$1$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
