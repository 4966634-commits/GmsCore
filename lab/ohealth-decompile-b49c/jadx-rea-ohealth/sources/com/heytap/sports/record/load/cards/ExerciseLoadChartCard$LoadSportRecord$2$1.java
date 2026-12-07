package com.heytap.sports.record.load.cards;

import androidx.lifecycle.LifecycleOwnerKt;
import com.heytap.sports.record.load.ExerciseLoadViewModel;
import com.heytap.sports.record.load.cards.ExerciseLoadChartCard;
import com.heytap.sportwatch.proto.ScreenMirrorSportProto;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.fw8;
import com.oplus.aiunit.vision.z45;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Locale;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Job;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.sports.record.load.cards.ExerciseLoadChartCard$LoadSportRecord$2$1", f = "ExerciseLoadChartCard.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes7.dex */
public final class ExerciseLoadChartCard$LoadSportRecord$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ ExerciseLoadChartCard.MarkerData $markerData;
    int label;
    final /* synthetic */ ExerciseLoadChartCard this$0;

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.heytap.sports.record.load.cards.ExerciseLoadChartCard$LoadSportRecord$2$1$2", f = "ExerciseLoadChartCard.kt", i = {0, 0, 1, 1}, l = {800, ScreenMirrorSportProto.OPPO_SPORT_TYPE.MOTORBOAT_VALUE}, m = "invokeSuspend", n = {"dateFormat", "dateTime", "dateFormat", "dateTime"}, s = {"L$0", "L$1", "L$0", "L$1"})
    /* renamed from: com.heytap.sports.record.load.cards.ExerciseLoadChartCard$LoadSportRecord$2$1$2, reason: invalid class name */
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ ExerciseLoadChartCard.MarkerData $markerData;
        Object L$0;
        Object L$1;
        int label;
        final /* synthetic */ ExerciseLoadChartCard this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(ExerciseLoadChartCard exerciseLoadChartCard, ExerciseLoadChartCard.MarkerData markerData, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.this$0 = exerciseLoadChartCard;
            this.$markerData = markerData;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.this$0, this.$markerData, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:17:0x0108, code lost:
        
            if (r4.P(r5, r7, r11) == r0) goto L18;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            LocalDateTime localDateTimeAtStartOfDay;
            DateTimeFormatter dateTimeFormatter;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                f2b.o("ExerciseLoadChartCard", this.this$0.getPage() + " loadSportRecords delay: " + this.$markerData.getDate());
                DateTimeFormatter dateTimeFormatterOfPattern = DateTimeFormatter.ofPattern("yyyyMMdd", Locale.CHINA);
                try {
                    LocalDate localDate = LocalDate.parse(String.valueOf(this.$markerData.getDate()), dateTimeFormatterOfPattern);
                    Intrinsics.checkNotNull(localDate);
                    localDateTimeAtStartOfDay = z45.t(z45.x(localDate)).atStartOfDay();
                    f2b.o("ExerciseLoadChartCard", this.this$0.getPage() + " loadSportRecords add job: " + this.$markerData.getDate());
                    this.L$0 = SpillingKt.nullOutSpilledVariable(dateTimeFormatterOfPattern);
                    this.L$1 = localDateTimeAtStartOfDay;
                    this.label = 1;
                    if (DelayKt.delay(500L, this) != coroutine_suspended) {
                        dateTimeFormatter = dateTimeFormatterOfPattern;
                    }
                    return coroutine_suspended;
                } catch (Exception unused) {
                    return Unit.INSTANCE;
                }
            }
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            }
            localDateTimeAtStartOfDay = (LocalDateTime) this.L$1;
            dateTimeFormatter = (DateTimeFormatter) this.L$0;
            ResultKt.throwOnFailure(obj);
            f2b.o("ExerciseLoadChartCard", this.this$0.getPage() + " loadSportRecords: " + this.$markerData.getDate());
            ExerciseLoadViewModel exerciseLoadViewModelW = this.this$0.w();
            Intrinsics.checkNotNull(localDateTimeAtStartOfDay);
            long jY = z45.y(localDateTimeAtStartOfDay);
            LocalDateTime localDateTimePlusDays = localDateTimeAtStartOfDay.plusDays(1L);
            Intrinsics.checkNotNullExpressionValue(localDateTimePlusDays, "plusDays(...)");
            long jY2 = z45.y(localDateTimePlusDays) - 1;
            this.L$0 = SpillingKt.nullOutSpilledVariable(dateTimeFormatter);
            this.L$1 = SpillingKt.nullOutSpilledVariable(localDateTimeAtStartOfDay);
            this.label = 2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ExerciseLoadChartCard$LoadSportRecord$2$1(ExerciseLoadChartCard exerciseLoadChartCard, ExerciseLoadChartCard.MarkerData markerData, Continuation<? super ExerciseLoadChartCard$LoadSportRecord$2$1> continuation) {
        super(2, continuation);
        this.this$0 = exerciseLoadChartCard;
        this.$markerData = markerData;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ExerciseLoadChartCard$LoadSportRecord$2$1(this.this$0, this.$markerData, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        Job job = this.this$0.recordJob;
        if (job != null) {
            ExerciseLoadChartCard exerciseLoadChartCard = this.this$0;
            if (job.isActive()) {
                f2b.o("ExerciseLoadChartCard", exerciseLoadChartCard.getPage() + " loadSportRecords job cancel");
                Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
            }
        }
        ExerciseLoadChartCard exerciseLoadChartCard2 = this.this$0;
        exerciseLoadChartCard2.recordJob = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(exerciseLoadChartCard2.s()), fw8.a.b("ExLoadChart"), null, new AnonymousClass2(this.this$0, this.$markerData, null), 2, null);
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ExerciseLoadChartCard$LoadSportRecord$2$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
