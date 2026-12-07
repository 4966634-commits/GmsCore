package com.heytap.health.settings.watch.sporthealthsettings2.ui;

import androidx.media3.extractor.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.settings.watch.sporthealthsettings2.ui.HeartRateSettingViewModel", f = "HeartRateSettingUI.kt", i = {0, 0, 0, 0, 1, 1, 1, 1, 1, 2, 2, 2, 3, 3, 3, 4, 4, 4, 4}, l = {98, 105, 108, 111, 118}, m = "autoDetectSwitch", n = {"activity", TtmlNode.TEXT_EMPHASIS_MARK_OPEN, "type", "descRes", "activity", TtmlNode.TEXT_EMPHASIS_MARK_OPEN, "type", "descRes", "dialogConfirm", "activity", TtmlNode.TEXT_EMPHASIS_MARK_OPEN, "type", "activity", TtmlNode.TEXT_EMPHASIS_MARK_OPEN, "type", "activity", TtmlNode.TEXT_EMPHASIS_MARK_OPEN, "type", "dialogConfirm"}, s = {"L$0", "Z$0", "I$0", "I$1", "L$0", "Z$0", "I$0", "I$1", "Z$1", "L$0", "Z$0", "I$0", "L$0", "Z$0", "I$0", "L$0", "Z$0", "I$0", "Z$1"})
/* loaded from: classes11.dex */
public final class HeartRateSettingViewModel$autoDetectSwitch$1 extends ContinuationImpl {
    int I$0;
    int I$1;
    Object L$0;
    boolean Z$0;
    boolean Z$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ HeartRateSettingViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HeartRateSettingViewModel$autoDetectSwitch$1(HeartRateSettingViewModel heartRateSettingViewModel, Continuation<? super HeartRateSettingViewModel$autoDetectSwitch$1> continuation) {
        super(continuation);
        this.this$0 = heartRateSettingViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.G0(false, 0, null, this);
    }
}
