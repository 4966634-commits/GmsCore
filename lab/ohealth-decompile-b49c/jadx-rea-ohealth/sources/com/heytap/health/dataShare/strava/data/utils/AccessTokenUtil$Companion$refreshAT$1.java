package com.heytap.health.dataShare.strava.data.utils;

import com.heytap.health.dataShare.strava.data.utils.AccessTokenUtil;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.dataShare.strava.data.utils.AccessTokenUtil$Companion", f = "AccessTokenUtil.kt", i = {0, 0, 0, 0, 0, 0, 0}, l = {79}, m = "refreshAT", n = {"rft", "accessToken", "at", "accessToken1", "clientId", "clientSecret", "clientIdNew"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "I$0"})
/* loaded from: classes10.dex */
public final class AccessTokenUtil$Companion$refreshAT$1 extends ContinuationImpl {
    int I$0;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ AccessTokenUtil.Companion this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AccessTokenUtil$Companion$refreshAT$1(AccessTokenUtil.Companion companion, Continuation<? super AccessTokenUtil$Companion$refreshAT$1> continuation) {
        super(continuation);
        this.this$0 = companion;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.refreshAT(null, null, null, this);
    }
}
