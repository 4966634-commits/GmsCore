package com.heytap.health.settings.watch.sporthealthsettings2.ui;

import androidx.media3.extractor.ts.TsExtractor;
import com.heytap.accessory.utils.XmlReader;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.settings.watch.sporthealthsettings2.ui.QuietHRSettingViewModel", f = "QuietHRSettingUI.kt", i = {0, 0, 0, 0, 1, 1, 1, 1, 1}, l = {TsExtractor.TS_STREAM_TYPE_DTS, 139}, m = "setQuietRateRemind", n = {"dataMap", "heartRateType", XmlReader.VALUE_ENABLE, "value", "dataMap", "resultCode", "heartRateType", XmlReader.VALUE_ENABLE, "value"}, s = {"L$0", "I$0", "Z$0", "I$1", "L$0", "L$1", "I$0", "Z$0", "I$1"})
/* loaded from: classes11.dex */
public final class QuietHRSettingViewModel$setQuietRateRemind$1 extends ContinuationImpl {
    int I$0;
    int I$1;
    Object L$0;
    Object L$1;
    boolean Z$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ QuietHRSettingViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public QuietHRSettingViewModel$setQuietRateRemind$1(QuietHRSettingViewModel quietHRSettingViewModel, Continuation<? super QuietHRSettingViewModel$setQuietRateRemind$1> continuation) {
        super(continuation);
        this.this$0 = quietHRSettingViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.G0(0, false, 0, this);
    }
}
