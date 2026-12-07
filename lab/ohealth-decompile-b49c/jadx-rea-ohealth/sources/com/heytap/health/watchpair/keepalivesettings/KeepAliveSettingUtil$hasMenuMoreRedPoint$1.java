package com.heytap.health.watchpair.keepalivesettings;

import com.heytap.accessory.pair.seeker.IDeviceEvent;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.watchpair.keepalivesettings.KeepAliveSettingUtil", f = "KeepAliveSettingUtil.kt", i = {0, 0}, l = {201}, m = "hasMenuMoreRedPoint", n = {IDeviceEvent.FLAG_MAC, "entry"}, s = {"L$0", "L$2"})
/* loaded from: classes2.dex */
public final class KeepAliveSettingUtil$hasMenuMoreRedPoint$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    /* synthetic */ Object result;

    public KeepAliveSettingUtil$hasMenuMoreRedPoint$1(Continuation<? super KeepAliveSettingUtil$hasMenuMoreRedPoint$1> continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return KeepAliveSettingUtil.J(null, this);
    }
}
