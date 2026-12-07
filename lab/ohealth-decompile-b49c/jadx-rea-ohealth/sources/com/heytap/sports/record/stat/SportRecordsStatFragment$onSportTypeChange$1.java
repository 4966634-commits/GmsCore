package com.heytap.sports.record.stat;

import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.sports.record.stat.vm.SportStatisticsViewModel;
import java.time.LocalDate;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function4;

@Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\n"}, d2 = {"<anonymous>", "", "Ljava/time/LocalDate;", "mode", "", TtmlNode.START, "", TtmlNode.END}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.sports.record.stat.SportRecordsStatFragment$onSportTypeChange$1", f = "SportRecordsStatFragment.kt", i = {0, 0, 0}, l = {207}, m = "invokeSuspend", n = {"mode", TtmlNode.START, TtmlNode.END}, s = {"I$0", "J$0", "J$1"})
/* loaded from: classes7.dex */
public final class SportRecordsStatFragment$onSportTypeChange$1 extends SuspendLambda implements Function4<Integer, Long, Long, Continuation<? super Set<? extends LocalDate>>, Object> {
    /* synthetic */ int I$0;
    /* synthetic */ long J$0;
    /* synthetic */ long J$1;
    int label;
    final /* synthetic */ SportRecordsStatFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SportRecordsStatFragment$onSportTypeChange$1(SportRecordsStatFragment sportRecordsStatFragment, Continuation<? super SportRecordsStatFragment$onSportTypeChange$1> continuation) {
        super(4, continuation);
        this.this$0 = sportRecordsStatFragment;
    }

    public final Object invoke(int i, long j, long j2, Continuation<? super Set<LocalDate>> continuation) {
        SportRecordsStatFragment$onSportTypeChange$1 sportRecordsStatFragment$onSportTypeChange$1 = new SportRecordsStatFragment$onSportTypeChange$1(this.this$0, continuation);
        sportRecordsStatFragment$onSportTypeChange$1.I$0 = i;
        sportRecordsStatFragment$onSportTypeChange$1.J$0 = j;
        sportRecordsStatFragment$onSportTypeChange$1.J$1 = j2;
        return sportRecordsStatFragment$onSportTypeChange$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        int i = this.I$0;
        long j = this.J$0;
        long j2 = this.J$1;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 != 0) {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return obj;
        }
        ResultKt.throwOnFailure(obj);
        SportStatisticsViewModel sportStatisticsViewModelJ1 = this.this$0.j1();
        Pair<Long, Long> pair = TuplesKt.to(Boxing.boxLong(j), Boxing.boxLong(j2));
        this.I$0 = i;
        this.J$0 = j;
        this.J$1 = j2;
        this.label = 1;
        Object objD = sportStatisticsViewModelJ1.D(i, pair, this);
        return objD == coroutine_suspended ? coroutine_suspended : objD;
    }

    @Override // kotlin.jvm.functions.Function4
    public /* bridge */ /* synthetic */ Object invoke(Integer num, Long l, Long l2, Continuation<? super Set<? extends LocalDate>> continuation) {
        return invoke(num.intValue(), l.longValue(), l2.longValue(), (Continuation<? super Set<LocalDate>>) continuation);
    }
}
