package com.heytap.health.settings.watch.sporthealthsettings2.ui;

import com.alibaba.fastjson.asm.Opcodes;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.settings.watch.sporthealthsettings2.ui.SHSettingBaseViewModel", f = "SHSettingBaseViewModel.kt", i = {0, 0, 0}, l = {Opcodes.IF_ICMPEQ}, m = "updateResultOrNot$suspendImpl", n = {"$this", "resultCode", "data"}, s = {"L$0", "L$1", "L$2"})
/* loaded from: classes11.dex */
public final class SHSettingBaseViewModel$updateResultOrNot$1<D> extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ SHSettingBaseViewModel<D> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SHSettingBaseViewModel$updateResultOrNot$1(SHSettingBaseViewModel<D> sHSettingBaseViewModel, Continuation<? super SHSettingBaseViewModel$updateResultOrNot$1> continuation) {
        super(continuation);
        this.this$0 = sHSettingBaseViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return SHSettingBaseViewModel.D0(this.this$0, null, null, this);
    }
}
