package com.heytap.health.settings.watch.sporthealthsettings2.spo2monitor;

import com.alibaba.fastjson.asm.Opcodes;
import com.heytap.accessory.utils.XmlReader;
import com.heytap.health.protocol.dm.DMProto$DMCmdId;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.settings.watch.sporthealthsettings2.spo2monitor.Spo2SettingViewModel", f = "Spo2SettingUI.kt", i = {0, 0, 0, 1, 1, 1, 2, 2, 2}, l = {142, Opcodes.IF_ICMPEQ, DMProto$DMCmdId.CMD_DEVICE_AOD_SETTING_CHANGED_SMALL_VALUE}, m = "changeSpo2", n = {"activity", XmlReader.VALUE_ENABLE, "interval", "activity", XmlReader.VALUE_ENABLE, "interval", "activity", XmlReader.VALUE_ENABLE, "interval"}, s = {"L$0", "Z$0", "Z$1", "L$0", "Z$0", "Z$1", "L$0", "Z$0", "Z$1"})
/* loaded from: classes11.dex */
public final class Spo2SettingViewModel$changeSpo2$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    boolean Z$0;
    boolean Z$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ Spo2SettingViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Spo2SettingViewModel$changeSpo2$1(Spo2SettingViewModel spo2SettingViewModel, Continuation<? super Spo2SettingViewModel$changeSpo2$1> continuation) {
        super(continuation);
        this.this$0 = spo2SettingViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.F0(null, false, false, this);
    }
}
