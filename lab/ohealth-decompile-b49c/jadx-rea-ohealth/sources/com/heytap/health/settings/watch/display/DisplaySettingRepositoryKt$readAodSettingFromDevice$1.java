package com.heytap.health.settings.watch.display;

import com.heytap.accessory.pair.seeker.IDeviceEvent;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.settings.watch.display.DisplaySettingRepositoryKt", f = "DisplaySettingRepository.kt", i = {0, 0, 0}, l = {22}, m = "readAodSettingFromDevice", n = {IDeviceEvent.FLAG_MAC, "msgEvent", "$i$a$-runCatching-DisplaySettingRepositoryKt$readAodSettingFromDevice$2"}, s = {"L$0", "L$1", "I$0"})
/* loaded from: classes11.dex */
public final class DisplaySettingRepositoryKt$readAodSettingFromDevice$1 extends ContinuationImpl {
    int I$0;
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;

    public DisplaySettingRepositoryKt$readAodSettingFromDevice$1(Continuation<? super DisplaySettingRepositoryKt$readAodSettingFromDevice$1> continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return DisplaySettingRepositoryKt.c(null, this);
    }
}
