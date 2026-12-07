package com.heytap.health.settings.watch.sporthealthsettings2.ui;

import com.heytap.accessory.utils.XmlReader;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.settings.watch.sporthealthsettings2.ui.AFibSettingViewModel", f = "AFibSettingUI.kt", i = {0, 1, 1}, l = {101, 102}, m = "setAfib", n = {XmlReader.VALUE_ENABLE, "resultCode", XmlReader.VALUE_ENABLE}, s = {"Z$0", "L$0", "Z$0"})
/* loaded from: classes11.dex */
public final class AFibSettingViewModel$setAfib$1 extends ContinuationImpl {
    Object L$0;
    boolean Z$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ AFibSettingViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AFibSettingViewModel$setAfib$1(AFibSettingViewModel aFibSettingViewModel, Continuation<? super AFibSettingViewModel$setAfib$1> continuation) {
        super(continuation);
        this.this$0 = aFibSettingViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.E0(false, this);
    }
}
