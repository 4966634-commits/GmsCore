package com.heytap.health.settings.watch.sporthealthsettings2.ui;

import com.heytap.health.protocol.fitness.FitnessProto$FitnessCmdId;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.settings.watch.sporthealthsettings2.ui.SHSettingMainVm", f = "SHSettingMainVm.kt", i = {0, 0, 1, 1}, l = {137, FitnessProto$FitnessCmdId.CMD_MENSTRUAL_SYMPTOM_SELECTED_SEND_VALUE}, m = "changeSwitch", n = {"settingItem", "newStatus", "settingItem", "newStatus"}, s = {"L$0", "Z$0", "L$0", "Z$0"})
/* loaded from: classes11.dex */
public final class SHSettingMainVm$changeSwitch$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    boolean Z$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ SHSettingMainVm this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SHSettingMainVm$changeSwitch$1(SHSettingMainVm sHSettingMainVm, Continuation<? super SHSettingMainVm$changeSwitch$1> continuation) {
        super(continuation);
        this.this$0 = sHSettingMainVm;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.N0(null, false, this);
    }
}
