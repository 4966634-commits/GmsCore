package com.heytap.health.insight.singledimen.sleep;

import android.content.Context;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.health.insight.ModuleType;
import com.heytap.health.insight.singledimen.sleep.SleepModuleLogic;
import com.heytap.health.sleep.service.homecard.SleepCardService;
import com.oplus.aiunit.vision.RelativeDateRange;
import com.oplus.aiunit.vision.ddj;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.jf8;
import com.oplus.aiunit.vision.pki;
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
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\b\u0005\b\u0007\u0018\u0000 \u00142\u00020\u0001:\u0001\u0005B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0016\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0096@¢\u0006\u0004\b\t\u0010\nR\u001b\u0010\u000f\u001a\u00020\u000b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0005\u0010\f\u001a\u0004\b\r\u0010\u000eR!\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\b0\u00108BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\f\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0015"}, d2 = {"Lcom/heytap/health/insight/singledimen/sleep/SleepModuleLogic;", "Lcom/oplus/aiunit/vision/sb1;", "<init>", "()V", "Lcom/heytap/health/health/insight/ModuleType;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()Lcom/heytap/health/health/insight/ModuleType;", "", "Lcom/oplus/aiunit/vision/r51;", "b", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/heytap/health/sleep/service/homecard/SleepCardService;", "Lkotlin/Lazy;", "e", "()Lcom/heytap/health/sleep/service/homecard/SleepCardService;", "sleepService", "", "f", "()Ljava/util/List;", "visibleContentLogics", "c", "health_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSleepModuleLogic.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SleepModuleLogic.kt\ncom/heytap/health/insight/singledimen/sleep/SleepModuleLogic\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,71:1\n1563#2:72\n1634#2,3:73\n1011#2,2:76\n*S KotlinDebug\n*F\n+ 1 SleepModuleLogic.kt\ncom/heytap/health/insight/singledimen/sleep/SleepModuleLogic\n*L\n59#1:72\n59#1:73,3\n69#1:76,2\n*E\n"})
/* loaded from: classes10.dex */
public final class SleepModuleLogic implements sb1 {
    public static final int d = 8;

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Lazy sleepService = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.n7j
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return SleepModuleLogic.g();
        }
    });

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final Lazy visibleContentLogics = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.o7j
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return SleepModuleLogic.h();
        }
    });

    private final List<r51> f() {
        return (List) this.visibleContentLogics.getValue();
    }

    public static final SleepCardService g() {
        return (SleepCardService) u1.c().g(SleepCardService.class);
    }

    public static final List h() {
        return new ArrayList();
    }

    @Override // com.oplus.aiunit.vision.sb1
    @NotNull
    public ModuleType a() {
        return ModuleType.SLEEP;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    @Override // com.oplus.aiunit.vision.sb1
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object b(@NotNull Continuation<? super List<? extends r51>> continuation) {
        SleepModuleLogic$countContentLogic$1 sleepModuleLogic$countContentLogic$1;
        long j;
        if (continuation instanceof SleepModuleLogic$countContentLogic$1) {
            sleepModuleLogic$countContentLogic$1 = (SleepModuleLogic$countContentLogic$1) continuation;
            int i = sleepModuleLogic$countContentLogic$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                sleepModuleLogic$countContentLogic$1.label = i - Integer.MIN_VALUE;
            } else {
                sleepModuleLogic$countContentLogic$1 = new SleepModuleLogic$countContentLogic$1(this, continuation);
            }
        }
        SleepModuleLogic$countContentLogic$1 sleepModuleLogic$countContentLogic$12 = sleepModuleLogic$countContentLogic$1;
        Object objO1 = sleepModuleLogic$countContentLogic$12.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = sleepModuleLogic$countContentLogic$12.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objO1);
            long jCurrentTimeMillis = System.currentTimeMillis();
            f2b.o("InsightSleepModuleLogic", "sleep countContentLogic start");
            LocalDate localDateNow = LocalDate.now();
            Intrinsics.checkNotNullExpressionValue(localDateNow, "now(...)");
            RelativeDateRange relativeDateRangeZ = z45.z(localDateNow);
            Context contextA = jf8.a();
            f2b.c("InsightSleepModuleLogic", "sleep countContentLogic | context is " + contextA);
            SleepCardService sleepCardServiceE = e();
            Intrinsics.checkNotNull(contextA);
            long jX = z45.x(relativeDateRangeZ.h());
            long jX2 = z45.x(relativeDateRangeZ.g());
            sleepModuleLogic$countContentLogic$12.L$0 = SpillingKt.nullOutSpilledVariable(relativeDateRangeZ);
            sleepModuleLogic$countContentLogic$12.L$1 = SpillingKt.nullOutSpilledVariable(contextA);
            sleepModuleLogic$countContentLogic$12.J$0 = jCurrentTimeMillis;
            sleepModuleLogic$countContentLogic$12.label = 1;
            objO1 = sleepCardServiceE.o1(contextA, jX, jX2, sleepModuleLogic$countContentLogic$12);
            if (objO1 == coroutine_suspended) {
                return coroutine_suspended;
            }
            j = jCurrentTimeMillis;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j = sleepModuleLogic$countContentLogic$12.J$0;
            ResultKt.throwOnFailure(objO1);
        }
        List list = (List) objO1;
        f2b.o("InsightSleepModuleLogic", "sleep countContentLogic weekResult:" + list);
        f().clear();
        List<r51> listF = f();
        List list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(new ddj((pki) it.next()));
        }
        listF.addAll(arrayList);
        f2b.c("InsightSleepModuleLogic", "countContentLogic visibleContentLogics size is " + f().size());
        f2b.o("InsightSleepModuleLogic", "sleep countContentLogic end, cost:" + (System.currentTimeMillis() - j));
        return f();
    }

    public final SleepCardService e() {
        Object value = this.sleepService.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (SleepCardService) value;
    }
}
