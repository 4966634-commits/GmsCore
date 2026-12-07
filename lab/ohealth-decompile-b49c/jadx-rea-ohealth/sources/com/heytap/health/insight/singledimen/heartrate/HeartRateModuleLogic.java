package com.heytap.health.insight.singledimen.heartrate;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.model.SleepIndex;
import com.heytap.health.health.insight.ModuleType;
import com.heytap.health.insight.singledimen.heartrate.HeartRateModuleLogic;
import com.oplus.aiunit.vision.RelativeDateRange;
import com.oplus.aiunit.vision.j39;
import com.oplus.aiunit.vision.q49;
import com.oplus.aiunit.vision.r51;
import com.oplus.aiunit.vision.rzn;
import com.oplus.aiunit.vision.sb1;
import com.oplus.aiunit.vision.th9;
import com.oplus.aiunit.vision.uh9;
import com.oplus.aiunit.vision.z45;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.SupervisorKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0016\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0096@¢\u0006\u0004\b\t\u0010\nJ&\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00072\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000bH\u0082@¢\u0006\u0004\b\u000f\u0010\u0010J1\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00072\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00072\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u0007H\u0002¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0018\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0017R!\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\b0\u00198BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c¨\u0006\u001e"}, d2 = {"Lcom/heytap/health/insight/singledimen/heartrate/HeartRateModuleLogic;", "Lcom/oplus/aiunit/vision/sb1;", "<init>", "()V", "Lcom/heytap/health/health/insight/ModuleType;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()Lcom/heytap/health/health/insight/ModuleType;", "", "Lcom/oplus/aiunit/vision/r51;", "b", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "startTime", "endTime", "Lcom/oplus/aiunit/vision/q49;", "g", "(JJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "statusBeanList", "Lcom/heytap/databaseengine/model/SleepIndex;", "sleepIndexList", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Ljava/util/List;Ljava/util/List;)Ljava/util/List;", "Lcom/oplus/aiunit/vision/j39;", "Lcom/oplus/aiunit/vision/j39;", "repository", "", "Lkotlin/Lazy;", CmcdData.STREAMING_FORMAT_HLS, "()Ljava/util/List;", "visibleContentLogics", "health_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class HeartRateModuleLogic implements sb1 {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final j39 repository = new j39();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final Lazy visibleContentLogics = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.v79
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return HeartRateModuleLogic.j();
        }
    });

    public static final List j() {
        return new ArrayList();
    }

    @Override // com.oplus.aiunit.vision.sb1
    @NotNull
    public ModuleType a() {
        return ModuleType.HEART_RATE;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    @Override // com.oplus.aiunit.vision.sb1
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object b(@NotNull Continuation<? super List<? extends r51>> continuation) {
        HeartRateModuleLogic$countContentLogic$1 heartRateModuleLogic$countContentLogic$1;
        RelativeDateRange relativeDateRangeL;
        HeartRateModuleLogic heartRateModuleLogic;
        RelativeDateRange relativeDateRange;
        if (continuation instanceof HeartRateModuleLogic$countContentLogic$1) {
            heartRateModuleLogic$countContentLogic$1 = (HeartRateModuleLogic$countContentLogic$1) continuation;
            int i = heartRateModuleLogic$countContentLogic$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                heartRateModuleLogic$countContentLogic$1.label = i - Integer.MIN_VALUE;
            } else {
                heartRateModuleLogic$countContentLogic$1 = new HeartRateModuleLogic$countContentLogic$1(this, continuation);
            }
        }
        HeartRateModuleLogic$countContentLogic$1 heartRateModuleLogic$countContentLogic$12 = heartRateModuleLogic$countContentLogic$1;
        Object objG = heartRateModuleLogic$countContentLogic$12.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = heartRateModuleLogic$countContentLogic$12.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objG);
            h().clear();
            LocalDate localDateMinusDays = LocalDate.now().minusDays(1L);
            Intrinsics.checkNotNull(localDateMinusDays);
            relativeDateRangeL = z45.l(localDateMinusDays);
            RelativeDateRange relativeDateRangeZ = z45.z(localDateMinusDays);
            long jN = z45.n(relativeDateRangeL.f());
            long jCurrentTimeMillis = System.currentTimeMillis();
            heartRateModuleLogic$countContentLogic$12.L$0 = SpillingKt.nullOutSpilledVariable(localDateMinusDays);
            heartRateModuleLogic$countContentLogic$12.L$1 = relativeDateRangeL;
            heartRateModuleLogic$countContentLogic$12.L$2 = relativeDateRangeZ;
            heartRateModuleLogic$countContentLogic$12.J$0 = jN;
            heartRateModuleLogic$countContentLogic$12.J$1 = jCurrentTimeMillis;
            heartRateModuleLogic$countContentLogic$12.label = 1;
            heartRateModuleLogic = this;
            objG = heartRateModuleLogic.g(jN, jCurrentTimeMillis, heartRateModuleLogic$countContentLogic$12);
            if (objG == coroutine_suspended) {
                return coroutine_suspended;
            }
            relativeDateRange = relativeDateRangeZ;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            relativeDateRange = (RelativeDateRange) heartRateModuleLogic$countContentLogic$12.L$2;
            RelativeDateRange relativeDateRange2 = (RelativeDateRange) heartRateModuleLogic$countContentLogic$12.L$1;
            ResultKt.throwOnFailure(objG);
            relativeDateRangeL = relativeDateRange2;
            heartRateModuleLogic = this;
        }
        List list = (List) objG;
        th9 th9Var = new th9(relativeDateRangeL, relativeDateRange, list);
        if (th9Var.w() != null) {
            Boxing.boxBoolean(heartRateModuleLogic.h().add(th9Var));
        }
        LocalDate localDateNow = LocalDate.now();
        Intrinsics.checkNotNull(localDateNow);
        uh9 uh9Var = new uh9(z45.l(localDateNow), z45.z(localDateNow), list);
        if (uh9Var.w() != null) {
            Boxing.boxBoolean(heartRateModuleLogic.h().add(uh9Var));
        }
        return heartRateModuleLogic.h();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object g(long j, long j2, Continuation<? super List<? extends q49>> continuation) {
        HeartRateModuleLogic$fetchHeartRateData$1 heartRateModuleLogic$fetchHeartRateData$1;
        Ref.ObjectRef objectRef;
        if (continuation instanceof HeartRateModuleLogic$fetchHeartRateData$1) {
            heartRateModuleLogic$fetchHeartRateData$1 = (HeartRateModuleLogic$fetchHeartRateData$1) continuation;
            int i = heartRateModuleLogic$fetchHeartRateData$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                heartRateModuleLogic$fetchHeartRateData$1.label = i - Integer.MIN_VALUE;
            } else {
                heartRateModuleLogic$fetchHeartRateData$1 = new HeartRateModuleLogic$fetchHeartRateData$1(this, continuation);
            }
        }
        Object obj = heartRateModuleLogic$fetchHeartRateData$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = heartRateModuleLogic$fetchHeartRateData$1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
            HeartRateModuleLogic$fetchHeartRateData$2 heartRateModuleLogic$fetchHeartRateData$2 = new HeartRateModuleLogic$fetchHeartRateData$2(objectRef2, this, j, j2, 4, null);
            heartRateModuleLogic$fetchHeartRateData$1.L$0 = objectRef2;
            heartRateModuleLogic$fetchHeartRateData$1.J$0 = j;
            heartRateModuleLogic$fetchHeartRateData$1.J$1 = j2;
            heartRateModuleLogic$fetchHeartRateData$1.I$0 = 4;
            heartRateModuleLogic$fetchHeartRateData$1.label = 1;
            if (SupervisorKt.supervisorScope(heartRateModuleLogic$fetchHeartRateData$2, heartRateModuleLogic$fetchHeartRateData$1) == coroutine_suspended) {
                return coroutine_suspended;
            }
            objectRef = objectRef2;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            objectRef = (Ref.ObjectRef) heartRateModuleLogic$fetchHeartRateData$1.L$0;
            ResultKt.throwOnFailure(obj);
        }
        return objectRef.element;
    }

    public final List<r51> h() {
        return (List) this.visibleContentLogics.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final List<q49> i(List<? extends q49> statusBeanList, List<? extends SleepIndex> sleepIndexList) {
        for (q49 q49Var : statusBeanList) {
            long jO = q49Var.o();
            long j = 86400000 + jO;
            if (q49Var.a() <= 0) {
                Iterator<? extends SleepIndex> it = sleepIndexList.iterator();
                while (true) {
                    if (it.hasNext()) {
                        SleepIndex next = it.next();
                        if (next.getDataTimestamp() >= jO && next.getDataTimestamp() < j) {
                            q49Var.p(rzn.b(next.getAvgSleepHeartRate()));
                            break;
                        }
                    }
                }
            }
        }
        return statusBeanList;
    }
}
