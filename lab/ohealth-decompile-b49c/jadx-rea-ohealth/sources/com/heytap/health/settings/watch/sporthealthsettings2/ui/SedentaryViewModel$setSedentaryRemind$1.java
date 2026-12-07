package com.heytap.health.settings.watch.sporthealthsettings2.ui;

import com.heytap.accessory.utils.XmlReader;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.settings.watch.sporthealthsettings2.ui.SedentaryViewModel", f = "SedentaryUI.kt", i = {0, 0, 0, 1, 1, 1, 1}, l = {67, 68}, m = "setSedentaryRemind", n = {"map", XmlReader.VALUE_ENABLE, "isDisableInLunchBreak", "map", "resultCode", XmlReader.VALUE_ENABLE, "isDisableInLunchBreak"}, s = {"L$0", "Z$0", "Z$1", "L$0", "L$1", "Z$0", "Z$1"})
/* loaded from: classes11.dex */
public final class SedentaryViewModel$setSedentaryRemind$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    boolean Z$0;
    boolean Z$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ SedentaryViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SedentaryViewModel$setSedentaryRemind$1(SedentaryViewModel sedentaryViewModel, Continuation<? super SedentaryViewModel$setSedentaryRemind$1> continuation) {
        super(continuation);
        this.this$0 = sedentaryViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.E0(false, false, this);
    }
}
