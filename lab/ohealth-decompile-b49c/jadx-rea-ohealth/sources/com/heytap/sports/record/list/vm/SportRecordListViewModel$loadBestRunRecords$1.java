package com.heytap.sports.record.list.vm;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.sports.record.list.vm.SportRecordListViewModel", f = "SportRecordListViewModel.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0}, l = {241}, m = "loadBestRunRecords", n = {"requestTypeList", "$this$map$iv", "$this$mapTo$iv$iv", "destination$iv$iv", "item$iv$iv", "it", "$i$f$map", "$i$f$mapTo", "$i$a$-map-SportRecordListViewModel$loadBestRunRecords$2"}, s = {"L$0", "L$1", "L$2", "L$3", "L$5", "L$6", "I$0", "I$1", "I$2"})
/* loaded from: classes7.dex */
public final class SportRecordListViewModel$loadBestRunRecords$1 extends ContinuationImpl {
    int I$0;
    int I$1;
    int I$2;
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
    final /* synthetic */ SportRecordListViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SportRecordListViewModel$loadBestRunRecords$1(SportRecordListViewModel sportRecordListViewModel, Continuation<? super SportRecordListViewModel$loadBestRunRecords$1> continuation) {
        super(continuation);
        this.this$0 = sportRecordListViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.F(this);
    }
}
