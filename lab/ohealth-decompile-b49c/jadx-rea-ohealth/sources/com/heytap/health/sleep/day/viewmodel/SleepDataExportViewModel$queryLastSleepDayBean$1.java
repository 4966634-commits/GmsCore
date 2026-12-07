package com.heytap.health.sleep.day.viewmodel;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.model.sleepdaystat.SleepDayStat;
import com.heytap.health.protocol.fitness.FitnessProto$FitnessCmdId;
import com.heytap.health.sleep.bean.SleepDayBean;
import com.heytap.health.sleep.day.viewmodel.a;
import com.oplus.aiunit.vision.ci3;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.qeh;
import com.oplus.aiunit.vision.udd;
import com.oplus.aiunit.vision.wv8;
import java.util.ArrayList;
import java.util.List;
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
import kotlinx.coroutines.Deferred;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.sleep.day.viewmodel.SleepDataExportViewModel$queryLastSleepDayBean$1", f = "SleepDataExportViewModel.kt", i = {0, 1}, l = {FitnessProto$FitnessCmdId.CMD_MENSTRUAL_SYMPTOM_SELECTED_SEND_VALUE, FitnessProto$FitnessCmdId.CMD_MENSTRUAL_SYMPTOM_SELECTED_SEND_VALUE}, m = "invokeSuspend", n = {"$this$launch", "$this$launch"}, s = {"L$0", "L$0"})
/* loaded from: classes11.dex */
final class SleepDataExportViewModel$queryLastSleepDayBean$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ ci3<List<SleepDayBean>> $callback;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ com.heytap.health.sleep.day.viewmodel.a this$0;

    @Metadata(d1 = {"\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001d\u0010\u0006\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"com/heytap/health/sleep/day/viewmodel/SleepDataExportViewModel$queryLastSleepDayBean$1$a", "Lcom/heytap/health/sleep/day/viewmodel/a$a;", "", "Lcom/heytap/health/sleep/bean/SleepDayBean;", "dataList", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/util/List;)V", "sleep_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a implements a.InterfaceC0386a {
        public final /* synthetic */ ci3<List<SleepDayBean>> a;

        public a(ci3<List<SleepDayBean>> ci3Var) {
            this.a = ci3Var;
        }

        @Override // com.heytap.health.sleep.day.viewmodel.a.InterfaceC0386a
        public void a(List<? extends SleepDayBean> dataList) {
            Intrinsics.checkNotNullParameter(dataList, "dataList");
            this.a.onResult(dataList);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SleepDataExportViewModel$queryLastSleepDayBean$1(com.heytap.health.sleep.day.viewmodel.a aVar, ci3<List<SleepDayBean>> ci3Var, Continuation<? super SleepDataExportViewModel$queryLastSleepDayBean$1> continuation) {
        super(2, continuation);
        this.this$0 = aVar;
        this.$callback = ci3Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        SleepDataExportViewModel$queryLastSleepDayBean$1 sleepDataExportViewModel$queryLastSleepDayBean$1 = new SleepDataExportViewModel$queryLastSleepDayBean$1(this.this$0, this.$callback, continuation);
        sleepDataExportViewModel$queryLastSleepDayBean$1.L$0 = obj;
        return sleepDataExportViewModel$queryLastSleepDayBean$1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0052, code lost:
    
        if (r10 == r0) goto L15;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Deferred deferredAsync$default = BuildersKt__Builders_commonKt.async$default(coroutineScope, null, null, new SleepDataExportViewModel$queryLastSleepDayBean$1$sleepDayStat$1(this.this$0, null), 3, null);
            this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
            this.label = 1;
            obj = deferredAsync$default.await(this);
            if (obj != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i != 1) {
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            Intrinsics.checkNotNullExpressionValue(obj, "awaitOnce(...)");
            List list = (List) obj;
            if (list.isEmpty()) {
                f2b.o(this.this$0.TAG, "no sleep data");
                this.$callback.onResult(new ArrayList());
            } else {
                SleepDayStat sleepDayStat = (SleepDayStat) list.get(0);
                wv8 wv8Var = wv8.a;
                long jF = wv8Var.f(sleepDayStat.getDate());
                long jO = wv8Var.o(jF);
                long jN = wv8Var.n(jF);
                f2b.o(this.this$0.TAG, "item date:" + sleepDayStat.getDate() + ",startTime:" + jO + ",endTime:" + jN);
                this.this$0.d(jO, jN - 1000, new a(this.$callback));
            }
            return Unit.INSTANCE;
        }
        ResultKt.throwOnFailure(obj);
        this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
        this.label = 2;
        obj = qeh.c((udd) obj, this);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((SleepDataExportViewModel$queryLastSleepDayBean$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
