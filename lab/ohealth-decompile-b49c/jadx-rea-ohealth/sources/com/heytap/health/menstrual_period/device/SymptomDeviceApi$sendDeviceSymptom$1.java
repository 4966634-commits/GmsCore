package com.heytap.health.menstrual_period.device;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.accessory.pair.seeker.IDeviceEvent;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.menstrual_period.device.SymptomDeviceApi", f = "SymptomDeviceApi.kt", i = {0, 0, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2}, l = {121, 127, 177}, m = "sendDeviceSymptom", n = {IDeviceEvent.FLAG_MAC, "lastSyncTime", IDeviceEvent.FLAG_MAC, "symptomRequestRange", "lastSyncTime", IDeviceEvent.FLAG_MAC, "symptomRequestRange", "deviceSymptomList", "allSymptomData", "symptomDataBytes", "macAddress", "lastSentDataStr", "lastSyncTime", "defaultCycleDays", "defaultPeriodDays", "sendTime", "thisSyncTime", "fail", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "subFrom", "subTo"}, s = {"L$0", "J$0", "L$0", "L$1", "J$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "J$0", "I$0", "I$1", "I$2", "J$1", "I$3", "I$4", "I$5", "I$6"})
/* loaded from: classes10.dex */
public final class SymptomDeviceApi$sendDeviceSymptom$1 extends ContinuationImpl {
    int I$0;
    int I$1;
    int I$2;
    int I$3;
    int I$4;
    int I$5;
    int I$6;
    long J$0;
    long J$1;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ SymptomDeviceApi this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SymptomDeviceApi$sendDeviceSymptom$1(SymptomDeviceApi symptomDeviceApi, Continuation<? super SymptomDeviceApi$sendDeviceSymptom$1> continuation) {
        super(continuation);
        this.this$0 = symptomDeviceApi;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.C(null, 0L, this);
    }
}
