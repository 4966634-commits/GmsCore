package com.heytap.health.settings.watch.sporthealthsettings2.autorecognizesport;

import com.heytap.accessory.utils.XmlReader;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.settings.watch.sporthealthsettings2.autorecognizesport.AutoRecognizeSportViewModel", f = "AutoRecognizeSportUI.kt", i = {0, 0}, l = {224}, m = "changeState", n = {"sportType", XmlReader.VALUE_ENABLE}, s = {"L$0", "Z$0"})
/* loaded from: classes11.dex */
public final class AutoRecognizeSportViewModel$changeState$1 extends ContinuationImpl {
    Object L$0;
    boolean Z$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ AutoRecognizeSportViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AutoRecognizeSportViewModel$changeState$1(AutoRecognizeSportViewModel autoRecognizeSportViewModel, Continuation<? super AutoRecognizeSportViewModel$changeState$1> continuation) {
        super(continuation);
        this.this$0 = autoRecognizeSportViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.H0(null, false, this);
    }
}
