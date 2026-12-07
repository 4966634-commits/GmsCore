package com.heytap.health.settings.watch.sporthealthsettings2.sleepsetting.ui;

import com.heytap.health.protocol.dm.DMProto$DMCmdId;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.settings.watch.sporthealthsettings2.sleepsetting.ui.SleepAndRemindSettingViewModel", f = "SleepAndRemindViewModel.kt", i = {0, 0, 0, 0, 1, 1, 1, 1, 2, 2, 2, 2}, l = {DMProto$DMCmdId.CID_DM_PULL_UP_DEVICE_APP_SMALL_VALUE, 142, 143}, m = "createSleepSettingData", n = {"bean", "data", "isSupportBedtimeMode", "isDeviceConnect", "bean", "data", "isSupportBedtimeMode", "isDeviceConnect", "bean", "data", "isSupportBedtimeMode", "isDeviceConnect"}, s = {"L$0", "L$1", "Z$0", "Z$1", "L$0", "L$1", "Z$0", "Z$1", "L$0", "L$1", "Z$0", "Z$1"})
/* loaded from: classes11.dex */
public final class SleepAndRemindSettingViewModel$createSleepSettingData$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    boolean Z$0;
    boolean Z$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ SleepAndRemindSettingViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SleepAndRemindSettingViewModel$createSleepSettingData$1(SleepAndRemindSettingViewModel sleepAndRemindSettingViewModel, Continuation<? super SleepAndRemindSettingViewModel$createSleepSettingData$1> continuation) {
        super(continuation);
        this.this$0 = sleepAndRemindSettingViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.S0(null, this);
    }
}
