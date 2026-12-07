package com.heytap.sports.record.stat.model;

import com.heytap.databaseengineservice.db.table.datacollection.DataCollection;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.sports.record.stat.model.SportStatRepository", f = "SportStatRepository.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0}, l = {51}, m = "findSportStatistic", n = {"readConfigMap", "dataReadType", "option", "sportType", "startTime", "endTime", "groupBy", DataCollection.COUNT, "readValidCountData", "sortOrder"}, s = {"L$0", "L$1", "L$2", "I$0", "J$0", "J$1", "I$1", "I$2", "Z$0", "I$3"})
/* loaded from: classes7.dex */
public final class SportStatRepository$findSportStatistic$1 extends ContinuationImpl {
    int I$0;
    int I$1;
    int I$2;
    int I$3;
    long J$0;
    long J$1;
    Object L$0;
    Object L$1;
    Object L$2;
    boolean Z$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ SportStatRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SportStatRepository$findSportStatistic$1(SportStatRepository sportStatRepository, Continuation<? super SportStatRepository$findSportStatistic$1> continuation) {
        super(continuation);
        this.this$0 = sportStatRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.c(0, 0L, 0L, null, 0, null, 0, false, 0, this);
    }
}
