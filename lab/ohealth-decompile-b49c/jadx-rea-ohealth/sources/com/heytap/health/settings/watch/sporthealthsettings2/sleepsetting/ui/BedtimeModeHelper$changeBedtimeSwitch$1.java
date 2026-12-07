package com.heytap.health.settings.watch.sporthealthsettings2.sleepsetting.ui;

import androidx.core.app.NotificationCompat;
import androidx.media3.exoplayer.upstream.CmcdConfiguration;
import com.heytap.accessory.utils.XmlReader;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.settings.watch.sporthealthsettings2.sleepsetting.ui.BedtimeModeHelper", f = "BedtimeModeHelper.kt", i = {0, 0, 0}, l = {99}, m = "changeBedtimeSwitch", n = {NotificationCompat.CATEGORY_MESSAGE, CmcdConfiguration.KEY_CONTENT_ID, XmlReader.VALUE_ENABLE}, s = {"L$0", "I$0", "Z$0"})
/* loaded from: classes11.dex */
public final class BedtimeModeHelper$changeBedtimeSwitch$1 extends ContinuationImpl {
    int I$0;
    Object L$0;
    boolean Z$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ BedtimeModeHelper this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BedtimeModeHelper$changeBedtimeSwitch$1(BedtimeModeHelper bedtimeModeHelper, Continuation<? super BedtimeModeHelper$changeBedtimeSwitch$1> continuation) {
        super(continuation);
        this.this$0 = bedtimeModeHelper;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.b(0, false, this);
    }
}
