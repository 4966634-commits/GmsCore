package com.heytap.health.settings.watch.sporthealthsettings2.spo2monitor;

import com.heytap.accessory.utils.XmlReader;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.settings.watch.sporthealthsettings2.spo2monitor.SleepSpo2IntervalMonitorViewModel", f = "SleepSpo2IntervalMonitorUI.kt", i = {0, 1}, l = {95, 88}, m = "setSpo2Monitor", n = {XmlReader.VALUE_ENABLE, XmlReader.VALUE_ENABLE}, s = {"Z$0", "Z$0"})
/* loaded from: classes11.dex */
public final class SleepSpo2IntervalMonitorViewModel$setSpo2Monitor$1 extends ContinuationImpl {
    Object L$0;
    boolean Z$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ SleepSpo2IntervalMonitorViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SleepSpo2IntervalMonitorViewModel$setSpo2Monitor$1(SleepSpo2IntervalMonitorViewModel sleepSpo2IntervalMonitorViewModel, Continuation<? super SleepSpo2IntervalMonitorViewModel$setSpo2Monitor$1> continuation) {
        super(continuation);
        this.this$0 = sleepSpo2IntervalMonitorViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.G0(false, this);
    }
}
