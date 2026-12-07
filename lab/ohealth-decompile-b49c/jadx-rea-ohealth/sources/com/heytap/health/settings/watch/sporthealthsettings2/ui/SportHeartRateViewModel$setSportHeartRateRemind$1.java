package com.heytap.health.settings.watch.sporthealthsettings2.ui;

import com.heytap.accessory.utils.XmlReader;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.settings.watch.sporthealthsettings2.ui.SportHeartRateViewModel", f = "SportHeartRateUI.kt", i = {0, 0, 1, 1, 1}, l = {98, 99}, m = "setSportHeartRateRemind", n = {XmlReader.VALUE_ENABLE, "value", "resultCode", XmlReader.VALUE_ENABLE, "value"}, s = {"Z$0", "I$0", "L$0", "Z$0", "I$0"})
/* loaded from: classes11.dex */
public final class SportHeartRateViewModel$setSportHeartRateRemind$1 extends ContinuationImpl {
    int I$0;
    Object L$0;
    boolean Z$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ SportHeartRateViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SportHeartRateViewModel$setSportHeartRateRemind$1(SportHeartRateViewModel sportHeartRateViewModel, Continuation<? super SportHeartRateViewModel$setSportHeartRateRemind$1> continuation) {
        super(continuation);
        this.this$0 = sportHeartRateViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.E0(false, 0, this);
    }
}
