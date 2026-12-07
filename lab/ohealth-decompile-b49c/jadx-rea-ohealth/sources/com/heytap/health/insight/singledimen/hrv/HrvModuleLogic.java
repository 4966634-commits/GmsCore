package com.heytap.health.insight.singledimen.hrv;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.health.hrv.HrvService;
import com.heytap.health.health.insight.ModuleType;
import com.heytap.health.insight.singledimen.hrv.HrvModuleLogic;
import com.oplus.aiunit.vision.HrvDateRangeStat;
import com.oplus.aiunit.vision.RelativeDateRange;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.ni9;
import com.oplus.aiunit.vision.r51;
import com.oplus.aiunit.vision.sb1;
import com.oplus.aiunit.vision.u1;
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
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 \u00132\u00020\u0001:\u0001\u0005B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0016\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0096@¢\u0006\u0004\b\t\u0010\nR\u001a\u0010\r\u001a\b\u0012\u0004\u0012\u00020\b0\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\fR\u001b\u0010\u0012\u001a\u00020\u000e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0014"}, d2 = {"Lcom/heytap/health/insight/singledimen/hrv/HrvModuleLogic;", "Lcom/oplus/aiunit/vision/sb1;", "<init>", "()V", "Lcom/heytap/health/health/insight/ModuleType;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()Lcom/heytap/health/health/insight/ModuleType;", "", "Lcom/oplus/aiunit/vision/r51;", "b", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "Ljava/util/List;", "visibleList", "Lcom/heytap/health/health/hrv/HrvService;", "Lkotlin/Lazy;", "e", "()Lcom/heytap/health/health/hrv/HrvService;", "hrvService", "c", "health_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHrvModuleLogic.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HrvModuleLogic.kt\ncom/heytap/health/insight/singledimen/hrv/HrvModuleLogic\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,126:1\n1869#2,2:127\n*S KotlinDebug\n*F\n+ 1 HrvModuleLogic.kt\ncom/heytap/health/insight/singledimen/hrv/HrvModuleLogic\n*L\n64#1:127,2\n*E\n"})
/* loaded from: classes10.dex */
public final class HrvModuleLogic implements sb1 {
    public static final int d = 8;

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final List<r51> visibleList = new ArrayList();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final Lazy hrvService = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.wj9
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return HrvModuleLogic.f();
        }
    });

    public static final HrvService f() {
        return (HrvService) u1.c().g(HrvService.class);
    }

    @Override // com.oplus.aiunit.vision.sb1
    @NotNull
    public ModuleType a() {
        return ModuleType.HRV;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    @Override // com.oplus.aiunit.vision.sb1
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object b(@NotNull Continuation<? super List<? extends r51>> continuation) {
        HrvModuleLogic$countContentLogic$1 hrvModuleLogic$countContentLogic$1;
        Ref.ObjectRef objectRef;
        Job job;
        Job job2;
        List list;
        RelativeDateRange relativeDateRange;
        RelativeDateRange relativeDateRange2;
        Iterator it;
        LocalDate localDate;
        Ref.ObjectRef objectRef2;
        int i;
        Iterable iterable;
        if (continuation instanceof HrvModuleLogic$countContentLogic$1) {
            hrvModuleLogic$countContentLogic$1 = (HrvModuleLogic$countContentLogic$1) continuation;
            int i2 = hrvModuleLogic$countContentLogic$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                hrvModuleLogic$countContentLogic$1.label = i2 - Integer.MIN_VALUE;
            } else {
                hrvModuleLogic$countContentLogic$1 = new HrvModuleLogic$countContentLogic$1(this, continuation);
            }
        }
        Object obj = hrvModuleLogic$countContentLogic$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = hrvModuleLogic$countContentLogic$1.label;
        if (i3 == 0) {
            ResultKt.throwOnFailure(obj);
            f2b.o("HrvModuleLogic", "Step countContentLogic begin");
            LocalDate localDateMinusDays = LocalDate.now().minusDays(1L);
            Intrinsics.checkNotNull(localDateMinusDays);
            RelativeDateRange relativeDateRangeL = z45.l(localDateMinusDays);
            RelativeDateRange relativeDateRangeZ = z45.z(localDateMinusDays);
            f2b.c("HrvModuleLogic", "fetchDateRangeStepStat");
            ArrayList arrayList = new ArrayList();
            Ref.ObjectRef objectRef3 = new Ref.ObjectRef();
            Ref.ObjectRef objectRef4 = new Ref.ObjectRef();
            Job jobLaunch$default = BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getIO()), null, null, new HrvModuleLogic$countContentLogic$monthJob$1(objectRef3, this, relativeDateRangeL, null), 3, null);
            arrayList.add(jobLaunch$default);
            Job jobLaunch$default2 = BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getIO()), null, null, new HrvModuleLogic$countContentLogic$weekJob$1(objectRef4, this, relativeDateRangeZ, null), 3, null);
            arrayList.add(jobLaunch$default2);
            objectRef = objectRef4;
            job = jobLaunch$default2;
            job2 = jobLaunch$default;
            list = arrayList;
            relativeDateRange = relativeDateRangeL;
            relativeDateRange2 = relativeDateRangeZ;
            it = arrayList.iterator();
            localDate = localDateMinusDays;
            objectRef2 = objectRef3;
            i = 0;
            iterable = list;
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i = hrvModuleLogic$countContentLogic$1.I$0;
            it = (Iterator) hrvModuleLogic$countContentLogic$1.L$9;
            iterable = (Iterable) hrvModuleLogic$countContentLogic$1.L$8;
            job = (Job) hrvModuleLogic$countContentLogic$1.L$7;
            job2 = (Job) hrvModuleLogic$countContentLogic$1.L$6;
            objectRef = (Ref.ObjectRef) hrvModuleLogic$countContentLogic$1.L$5;
            objectRef2 = (Ref.ObjectRef) hrvModuleLogic$countContentLogic$1.L$4;
            list = (List) hrvModuleLogic$countContentLogic$1.L$3;
            relativeDateRange2 = (RelativeDateRange) hrvModuleLogic$countContentLogic$1.L$2;
            relativeDateRange = (RelativeDateRange) hrvModuleLogic$countContentLogic$1.L$1;
            localDate = (LocalDate) hrvModuleLogic$countContentLogic$1.L$0;
            ResultKt.throwOnFailure(obj);
        }
        while (it.hasNext()) {
            Object next = it.next();
            Job job3 = (Job) next;
            hrvModuleLogic$countContentLogic$1.L$0 = SpillingKt.nullOutSpilledVariable(localDate);
            hrvModuleLogic$countContentLogic$1.L$1 = relativeDateRange;
            hrvModuleLogic$countContentLogic$1.L$2 = relativeDateRange2;
            hrvModuleLogic$countContentLogic$1.L$3 = SpillingKt.nullOutSpilledVariable(list);
            hrvModuleLogic$countContentLogic$1.L$4 = objectRef2;
            hrvModuleLogic$countContentLogic$1.L$5 = objectRef;
            hrvModuleLogic$countContentLogic$1.L$6 = SpillingKt.nullOutSpilledVariable(job2);
            hrvModuleLogic$countContentLogic$1.L$7 = SpillingKt.nullOutSpilledVariable(job);
            hrvModuleLogic$countContentLogic$1.L$8 = SpillingKt.nullOutSpilledVariable(iterable);
            hrvModuleLogic$countContentLogic$1.L$9 = it;
            hrvModuleLogic$countContentLogic$1.L$10 = SpillingKt.nullOutSpilledVariable(next);
            hrvModuleLogic$countContentLogic$1.L$11 = SpillingKt.nullOutSpilledVariable(job3);
            hrvModuleLogic$countContentLogic$1.I$0 = i;
            hrvModuleLogic$countContentLogic$1.I$1 = 0;
            hrvModuleLogic$countContentLogic$1.label = 1;
            if (job3.join(hrvModuleLogic$countContentLogic$1) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        ni9 ni9Var = new ni9();
        if (ni9Var.p(relativeDateRange, relativeDateRange2, (HrvDateRangeStat) objectRef2.element, (HrvDateRangeStat) objectRef.element) != null) {
            this.visibleList.add(ni9Var);
        }
        return this.visibleList;
    }

    public final HrvService e() {
        Object value = this.hrvService.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (HrvService) value;
    }
}
