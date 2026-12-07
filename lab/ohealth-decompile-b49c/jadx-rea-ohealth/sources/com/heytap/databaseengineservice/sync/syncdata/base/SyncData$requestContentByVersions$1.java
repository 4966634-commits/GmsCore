package com.heytap.databaseengineservice.sync.syncdata.base;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.databaseengineservice.sync.syncdata.base.SyncData", f = "SyncData.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2}, l = {243, 261, 263}, m = "requestContentByVersions", n = {"servicePullData", "saveData", "syncDoneVersion", "versions", "startTime", "endTime", "processedCount", "$this$forEach$iv", "element$iv", "version", "maxTimeLimit", "$i$f$forEach", "$i$a$-forEach-SyncData$requestContentByVersions$2", "servicePullData", "saveData", "syncDoneVersion", "versions", "startTime", "endTime", "processedCount", "$this$forEach$iv", "element$iv", "version", "realEndTime", "maxTimeLimit", "$i$f$forEach", "$i$a$-forEach-SyncData$requestContentByVersions$2", "hasMore", "servicePullData", "saveData", "syncDoneVersion", "versions", "startTime", "endTime", "processedCount", "$this$forEach$iv", "element$iv", "version", "realEndTime", "maxTimeLimit", "$i$f$forEach", "$i$a$-forEach-SyncData$requestContentByVersions$2", "hasMore"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$9", "L$10", "J$0", "I$0", "I$1", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$9", "L$10", "L$11", "J$0", "I$0", "I$1", "I$2", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$9", "L$10", "L$11", "J$0", "I$0", "I$1", "I$2"})
/* loaded from: classes8.dex */
public final class SyncData$requestContentByVersions$1 extends ContinuationImpl {
    int I$0;
    int I$1;
    int I$2;
    long J$0;
    Object L$0;
    Object L$1;
    Object L$10;
    Object L$11;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    Object L$7;
    Object L$8;
    Object L$9;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ SyncData<T> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SyncData$requestContentByVersions$1(SyncData<T> syncData, Continuation<? super SyncData$requestContentByVersions$1> continuation) {
        super(continuation);
        this.this$0 = syncData;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.O(null, null, null, this);
    }
}
