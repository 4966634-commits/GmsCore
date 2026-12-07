package com.heytap.sports.record.list;

import com.heytap.sportwatch.proto.ScreenMirrorSportProto;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.sports.record.list.SportRecordListFragment", f = "SportRecordListFragment.kt", i = {0, 0, 0}, l = {ScreenMirrorSportProto.OPPO_SPORT_TYPE.DIVING_VALUE}, m = "mixMoreData", n = {"originData", "moreData", "newData"}, s = {"L$0", "L$1", "L$2"})
/* loaded from: classes7.dex */
public final class SportRecordListFragment$mixMoreData$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ SportRecordListFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SportRecordListFragment$mixMoreData$1(SportRecordListFragment sportRecordListFragment, Continuation<? super SportRecordListFragment$mixMoreData$1> continuation) {
        super(continuation);
        this.this$0 = sportRecordListFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.J2(null, null, this);
    }
}
