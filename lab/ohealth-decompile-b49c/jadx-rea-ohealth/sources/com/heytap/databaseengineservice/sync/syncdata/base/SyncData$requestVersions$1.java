package com.heytap.databaseengineservice.sync.syncdata.base;

import com.alibaba.fastjson.asm.Opcodes;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.databaseengineservice.sync.syncdata.base.SyncData", f = "SyncData.kt", i = {0, 0, 0, 0, 0, 0}, l = {Opcodes.IFLE}, m = "requestVersions", n = {"queryVersionList", "maxVersion", "resReq", "modifiedTimeVersions", "version", "hasMore"}, s = {"L$0", "L$1", "L$2", "L$3", "J$0", "I$0"})
/* loaded from: classes8.dex */
public final class SyncData$requestVersions$1 extends ContinuationImpl {
    int I$0;
    long J$0;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ SyncData<T> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SyncData$requestVersions$1(SyncData<T> syncData, Continuation<? super SyncData$requestVersions$1> continuation) {
        super(continuation);
        this.this$0 = syncData;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.P(0L, null, this);
    }
}
