package com.heytap.health.settings.watch.sporthealthsettings2.snoringriskassessment;

import com.heytap.accessory.utils.XmlReader;
import com.heytap.health.protocol.fitness.FitnessProto$FitnessCmdId;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.settings.watch.sporthealthsettings2.snoringriskassessment.SnoringRiskViewModel", f = "SnoringRiskUI.kt", i = {0, 0, 1, 1, 1, 2, 2, 2}, l = {165, FitnessProto$FitnessCmdId.CMD_MCU_SPO2_ALL_DAY_MONITOR_VALUE, FitnessProto$FitnessCmdId.CMD_MCU_SPO2_ALL_DAY_MONITOR_VALUE}, m = "setSnoringRiskAssessment", n = {"activity", XmlReader.VALUE_ENABLE, "activity", "resultCode", XmlReader.VALUE_ENABLE, "activity", "resultCode", XmlReader.VALUE_ENABLE}, s = {"L$0", "Z$0", "L$0", "L$1", "Z$0", "L$0", "L$1", "Z$0"})
/* loaded from: classes11.dex */
public final class SnoringRiskViewModel$setSnoringRiskAssessment$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    boolean Z$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ SnoringRiskViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SnoringRiskViewModel$setSnoringRiskAssessment$1(SnoringRiskViewModel snoringRiskViewModel, Continuation<? super SnoringRiskViewModel$setSnoringRiskAssessment$1> continuation) {
        super(continuation);
        this.this$0 = snoringRiskViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.P0(null, false, this);
    }
}
