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
@DebugMetadata(c = "com.heytap.health.settings.watch.sporthealthsettings2.snoringriskassessment.SnoringRiskViewModel", f = "SnoringRiskUI.kt", i = {0, 1}, l = {192, FitnessProto$FitnessCmdId.CMD_MCU_AUTO_PAUSE_SPORT_VALUE}, m = "setAutoStop", n = {XmlReader.VALUE_ENABLE, XmlReader.VALUE_ENABLE}, s = {"Z$0", "Z$0"})
/* loaded from: classes11.dex */
public final class SnoringRiskViewModel$setAutoStop$1 extends ContinuationImpl {
    Object L$0;
    boolean Z$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ SnoringRiskViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SnoringRiskViewModel$setAutoStop$1(SnoringRiskViewModel snoringRiskViewModel, Continuation<? super SnoringRiskViewModel$setAutoStop$1> continuation) {
        super(continuation);
        this.this$0 = snoringRiskViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.L0(false, this);
    }
}
