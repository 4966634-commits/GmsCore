package com.heytap.health.watchpair.parentalcontrol;

import com.heytap.accessory.utils.XmlReader;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.watchpair.parentalcontrol.ParentalControlViewModel", f = "ParentalControlViewModel.kt", i = {0, 0}, l = {62}, m = "updateParentalControlEnableStatus", n = {XmlReader.VALUE_ENABLE, "$i$a$-runCatching-ParentalControlViewModel$updateParentalControlEnableStatus$2"}, s = {"Z$0", "I$0"})
/* loaded from: classes2.dex */
public final class ParentalControlViewModel$updateParentalControlEnableStatus$1 extends ContinuationImpl {
    int I$0;
    boolean Z$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ ParentalControlViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ParentalControlViewModel$updateParentalControlEnableStatus$1(ParentalControlViewModel parentalControlViewModel, Continuation<? super ParentalControlViewModel$updateParentalControlEnableStatus$1> continuation) {
        super(continuation);
        this.this$0 = parentalControlViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.u(false, this);
    }
}
