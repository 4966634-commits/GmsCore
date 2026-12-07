package com.heytap.databaseengineservice.sync.syncdata.base;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.databaseengineservice.sync.syncdata.base.SyncData", f = "SyncData.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1}, l = {200, 201}, m = "requestContentByVersion", n = {"servicePullData", "saveData", "syncDoneVersion", "processedCount", "$this$forEach$iv", "element$iv", "version", "$i$f$forEach", "$i$a$-forEach-SyncData$requestContentByVersion$2", "servicePullData", "saveData", "syncDoneVersion", "processedCount", "$this$forEach$iv", "element$iv", "version", "$i$f$forEach", "$i$a$-forEach-SyncData$requestContentByVersion$2"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$6", "L$7", "I$0", "I$1", "L$0", "L$1", "L$2", "L$3", "L$4", "L$6", "L$7", "I$0", "I$1"})
/* loaded from: classes8.dex */
public final class SyncData$requestContentByVersion$1 extends ContinuationImpl {
    int I$0;
    int I$1;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    Object L$7;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ SyncData<T> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SyncData$requestContentByVersion$1(SyncData<T> syncData, Continuation<? super SyncData$requestContentByVersion$1> continuation) {
        super(continuation);
        this.this$0 = syncData;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.N(null, null, null, this);
    }
}
