package com.heytap.health.settings.watch.sporthealthsettings2.sleepsetting.ui;

import androidx.media3.exoplayer.upstream.CmcdConfiguration;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.settings.watch.sporthealthsettings2.sleepsetting.ui.BedtimeModeHelper", f = "BedtimeModeHelper.kt", i = {0, 0}, l = {110}, m = "readSettingFromWatch", n = {"msgReadData", CmcdConfiguration.KEY_CONTENT_ID}, s = {"L$0", "I$0"})
/* loaded from: classes11.dex */
public final class BedtimeModeHelper$readSettingFromWatch$1 extends ContinuationImpl {
    int I$0;
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ BedtimeModeHelper this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BedtimeModeHelper$readSettingFromWatch$1(BedtimeModeHelper bedtimeModeHelper, Continuation<? super BedtimeModeHelper$readSettingFromWatch$1> continuation) {
        super(continuation);
        this.this$0 = bedtimeModeHelper;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.g(0, this);
    }
}
