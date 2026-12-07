package com.heytap.health.cardiovascular.util;

import androidx.media3.extractor.ts.TsExtractor;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.cardiovascular.util.CardiovascularUtil", f = "CardiovascularUtil.kt", i = {0, 0, 0, 1, 1, 1, 1, 2, 2, 2, 2, 3, 3, 3, 3, 4, 4, 4, 4}, l = {TsExtractor.TS_STREAM_TYPE_DTS_HD, 146, 146, 150, 150}, m = "isPrepare", n = {"curMac", "device", "isPrepare", "curMac", "device", "isPrepare", "isDeviceDisablePwv", "curMac", "device", "isPrepare", "isDeviceDisablePwv", "curMac", "device", "isPrepare", "isDeviceDisablePwv", "curMac", "device", "isPrepare", "isDeviceDisablePwv"}, s = {"L$0", "L$1", "I$0", "L$0", "L$1", "I$0", "Z$0", "L$0", "L$1", "I$0", "Z$0", "L$0", "L$1", "I$0", "Z$0", "L$0", "L$1", "I$0", "Z$0"})
/* loaded from: classes8.dex */
public final class CardiovascularUtil$isPrepare$1 extends ContinuationImpl {
    int I$0;
    Object L$0;
    Object L$1;
    boolean Z$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ CardiovascularUtil this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CardiovascularUtil$isPrepare$1(CardiovascularUtil cardiovascularUtil, Continuation<? super CardiovascularUtil$isPrepare$1> continuation) {
        super(continuation);
        this.this$0 = cardiovascularUtil;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.g(this);
    }
}
