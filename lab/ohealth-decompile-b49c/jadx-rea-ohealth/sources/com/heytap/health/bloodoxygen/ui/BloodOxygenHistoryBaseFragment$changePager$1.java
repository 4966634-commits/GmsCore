package com.heytap.health.bloodoxygen.ui;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.google.security.cryptauth.lib.securegcm.SecureGcmProto;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.bloodoxygen.ui.BloodOxygenHistoryBaseFragment", f = "BloodOxygenHistoryBaseFragment.kt", i = {0, 0, 0, 0, 0}, l = {SecureGcmProto.GcmDeviceInfo.SUPPORTED_SOFTWARE_FEATURES_FIELD_NUMBER}, m = "changePager", n = {"isNextDate", "visibleStartValue", "preOffset", "nextOffset", TypedValues.CycleType.S_WAVE_OFFSET}, s = {"Z$0", "D$0", "I$0", "I$1", "I$2"})
/* loaded from: classes8.dex */
public final class BloodOxygenHistoryBaseFragment$changePager$1 extends ContinuationImpl {
    double D$0;
    int I$0;
    int I$1;
    int I$2;
    boolean Z$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ BloodOxygenHistoryBaseFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BloodOxygenHistoryBaseFragment$changePager$1(BloodOxygenHistoryBaseFragment bloodOxygenHistoryBaseFragment, Continuation<? super BloodOxygenHistoryBaseFragment$changePager$1> continuation) {
        super(continuation);
        this.this$0 = bloodOxygenHistoryBaseFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.I0(false, this);
    }
}
