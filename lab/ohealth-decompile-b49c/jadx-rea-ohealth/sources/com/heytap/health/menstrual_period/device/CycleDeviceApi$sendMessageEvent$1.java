package com.heytap.health.menstrual_period.device;

import androidx.media3.exoplayer.upstream.CmcdConfiguration;
import com.heytap.accessory.pair.seeker.IDeviceEvent;
import com.heytap.health.protocol.fitness.FitnessProto$FitnessCmdId;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.menstrual_period.device.CycleDeviceApi", f = "CycleDeviceApi.kt", i = {0, 0, 0, 0}, l = {FitnessProto$FitnessCmdId.HRV_SKIP_TODAY_VALUE}, m = "sendMessageEvent", n = {"data", IDeviceEvent.FLAG_MAC, "messageEvent", CmcdConfiguration.KEY_CONTENT_ID}, s = {"L$0", "L$1", "L$2", "I$0"})
/* loaded from: classes10.dex */
public final class CycleDeviceApi$sendMessageEvent$1 extends ContinuationImpl {
    int I$0;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ CycleDeviceApi this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CycleDeviceApi$sendMessageEvent$1(CycleDeviceApi cycleDeviceApi, Continuation<? super CycleDeviceApi$sendMessageEvent$1> continuation) {
        super(continuation);
        this.this$0 = cycleDeviceApi;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.h0(0, null, this);
    }
}
