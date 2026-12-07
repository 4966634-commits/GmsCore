package com.heytap.health.settings.watch.sporthealthsettings2.ui;

import com.heytap.accessory.utils.XmlReader;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.settings.watch.sporthealthsettings2.ui.HeartRateSettingViewModel", f = "HeartRateSettingUI.kt", i = {0, 0}, l = {135}, m = "switchHeartRateDetectWithDialog", n = {XmlReader.VALUE_ENABLE, "type"}, s = {"Z$0", "I$0"})
/* loaded from: classes11.dex */
public final class HeartRateSettingViewModel$switchHeartRateDetectWithDialog$1 extends ContinuationImpl {
    int I$0;
    boolean Z$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ HeartRateSettingViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HeartRateSettingViewModel$switchHeartRateDetectWithDialog$1(HeartRateSettingViewModel heartRateSettingViewModel, Continuation<? super HeartRateSettingViewModel$switchHeartRateDetectWithDialog$1> continuation) {
        super(continuation);
        this.this$0 = heartRateSettingViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.K0(false, 0, this);
    }
}
