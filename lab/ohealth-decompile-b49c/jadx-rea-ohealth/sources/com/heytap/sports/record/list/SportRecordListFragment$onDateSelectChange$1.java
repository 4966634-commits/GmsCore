package com.heytap.sports.record.list;

import com.heytap.databaseengine.model.TrackMetadataStat;
import com.heytap.sports.record.list.vm.SportRecordListViewModel;
import com.heytap.sportwatch.proto.ScreenMirrorSportProto;
import com.oplus.aiunit.vision.eek;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.s35;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.sports.record.list.SportRecordListFragment$onDateSelectChange$1", f = "SportRecordListFragment.kt", i = {}, l = {ScreenMirrorSportProto.DataType.DETAIL_AVG_STROKES_PER_MINUTE_VALUE}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes7.dex */
public final class SportRecordListFragment$onDateSelectChange$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ LocalDate $date;
    int label;
    final /* synthetic */ SportRecordListFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SportRecordListFragment$onDateSelectChange$1(SportRecordListFragment sportRecordListFragment, LocalDate localDate, Continuation<? super SportRecordListFragment$onDateSelectChange$1> continuation) {
        super(2, continuation);
        this.this$0 = sportRecordListFragment;
        this.$date = localDate;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SportRecordListFragment$onDateSelectChange$1(this.this$0, this.$date, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        TrackMetadataStat trackMetadataStat;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            SportRecordListViewModel sportRecordListViewModelM2 = this.this$0.m2();
            int i2 = this.this$0.mSportMode;
            LocalDateTime localDateTimeAtStartOfDay = this.$date.atStartOfDay();
            Intrinsics.checkNotNullExpressionValue(localDateTimeAtStartOfDay, "atStartOfDay(...)");
            long jA = s35.a(localDateTimeAtStartOfDay);
            this.label = 1;
            obj = sportRecordListViewModelM2.H(i2, jA, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        List list = (List) obj;
        f2b.c("SportRecordListFragment", "loadLargeData() size=" + (list != null ? Boxing.boxInt(list.size()) : null));
        if (list != null && (trackMetadataStat = (TrackMetadataStat) CollectionsKt.last(list)) != null) {
            f2b.c("SportRecordListFragment", "loadLargeData() lastData=" + LocalDateTime.ofInstant(Instant.ofEpochMilli(trackMetadataStat.getStartTimestamp()), ZoneId.systemDefault()));
        }
        if (list == null || list.isEmpty()) {
            this.this$0.O2(eek.c.a);
        } else {
            this.this$0.O2(new eek.d(list, true));
        }
        if (!this.this$0.E2(this.$date)) {
            this.this$0.G2();
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((SportRecordListFragment$onDateSelectChange$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
