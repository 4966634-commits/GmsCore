package com.heytap.sports.fatmax;

import com.heytap.databaseengineservice.db.table.datacollection.DataCollection;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.sports.fatmax.FatMaxRepository", f = "FatMaxRepository.kt", i = {0, 0, 0, 0, 0}, l = {218}, m = "queryDailyLatestFatMax", n = {"option", "startTime", "endTime", DataCollection.COUNT, "sortOrder"}, s = {"L$0", "J$0", "J$1", "I$0", "I$1"})
/* loaded from: classes7.dex */
public final class FatMaxRepository$queryDailyLatestFatMax$1 extends ContinuationImpl {
    int I$0;
    int I$1;
    long J$0;
    long J$1;
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ FatMaxRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FatMaxRepository$queryDailyLatestFatMax$1(FatMaxRepository fatMaxRepository, Continuation<? super FatMaxRepository$queryDailyLatestFatMax$1> continuation) {
        super(continuation);
        this.this$0 = fatMaxRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.f(0L, 0L, 0, 0, this);
    }
}
