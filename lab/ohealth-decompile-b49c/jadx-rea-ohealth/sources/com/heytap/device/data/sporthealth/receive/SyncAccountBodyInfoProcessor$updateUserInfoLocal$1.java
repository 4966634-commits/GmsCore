package com.heytap.device.data.sporthealth.receive;

import com.heytap.databaseengineservice.db.table.DBTableConstants;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.device.data.sporthealth.receive.SyncAccountBodyInfoProcessor", f = "SyncAccountBodyInfoProcessor.kt", i = {0, 0, 0, 0, 0, 0, 0}, l = {100}, m = "updateUserInfoLocal", n = {"deviceData", "weight", DBTableConstants.DBFamilyMemberInfoTable.HEIGHT, DBTableConstants.DBFamilyMemberInfoTable.BIRTHDAY, DBTableConstants.DBFamilyMemberInfoTable.SEX, "ssoid", "modifiedTime"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "J$0"})
/* loaded from: classes8.dex */
public final class SyncAccountBodyInfoProcessor$updateUserInfoLocal$1 extends ContinuationImpl {
    long J$0;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ SyncAccountBodyInfoProcessor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SyncAccountBodyInfoProcessor$updateUserInfoLocal$1(SyncAccountBodyInfoProcessor syncAccountBodyInfoProcessor, Continuation<? super SyncAccountBodyInfoProcessor$updateUserInfoLocal$1> continuation) {
        super(continuation);
        this.this$0 = syncAccountBodyInfoProcessor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.d(null, this);
    }
}
