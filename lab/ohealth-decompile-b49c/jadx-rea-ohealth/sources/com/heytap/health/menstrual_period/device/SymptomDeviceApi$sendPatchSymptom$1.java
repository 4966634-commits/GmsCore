package com.heytap.health.menstrual_period.device;

import com.heytap.accessory.pair.seeker.IDeviceEvent;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.menstrual_period.device.SymptomDeviceApi", f = "SymptomDeviceApi.kt", i = {0, 0, 0, 0, 0, 0}, l = {207}, m = "sendPatchSymptom", n = {IDeviceEvent.FLAG_MAC, "symptomPatchList", "sendList", "messageEvent", "thisSyncTime", "isLast"}, s = {"L$0", "L$1", "L$2", "L$3", "J$0", "Z$0"})
/* loaded from: classes10.dex */
public final class SymptomDeviceApi$sendPatchSymptom$1 extends ContinuationImpl {
    long J$0;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    boolean Z$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ SymptomDeviceApi this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SymptomDeviceApi$sendPatchSymptom$1(SymptomDeviceApi symptomDeviceApi, Continuation<? super SymptomDeviceApi$sendPatchSymptom$1> continuation) {
        super(continuation);
        this.this$0 = symptomDeviceApi;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.D(null, null, 0L, false, this);
    }
}
