package com.heytap.health.insight.singledimen.snore;

import android.content.Context;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.health.insight.ModuleType;
import com.heytap.health.insight.singledimen.snore.SnoreModuleLogic;
import com.heytap.health.sleep.service.homecard.SleepCardService;
import com.oplus.aiunit.vision.RelativeDateRange;
import com.oplus.aiunit.vision.ddj;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.jf8;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.pki;
import com.oplus.aiunit.vision.r51;
import com.oplus.aiunit.vision.sb1;
import com.oplus.aiunit.vision.u1;
import com.oplus.aiunit.vision.ur5;
import com.oplus.aiunit.vision.uv5;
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
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\b\u0005\b\u0007\u0018\u0000 \u00142\u00020\u0001:\u0001\u0005B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0016\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0096@¢\u0006\u0004\b\t\u0010\nR\u001b\u0010\u000f\u001a\u00020\u000b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0005\u0010\f\u001a\u0004\b\r\u0010\u000eR!\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\b0\u00108BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\f\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0015"}, d2 = {"Lcom/heytap/health/insight/singledimen/snore/SnoreModuleLogic;", "Lcom/oplus/aiunit/vision/sb1;", "<init>", "()V", "Lcom/heytap/health/health/insight/ModuleType;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()Lcom/heytap/health/health/insight/ModuleType;", "", "Lcom/oplus/aiunit/vision/r51;", "b", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/heytap/health/sleep/service/homecard/SleepCardService;", "Lkotlin/Lazy;", "g", "()Lcom/heytap/health/sleep/service/homecard/SleepCardService;", "snoreService", "", CmcdData.STREAMING_FORMAT_HLS, "()Ljava/util/List;", "visibleContentLogics", "c", "health_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSnoreModuleLogic.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SnoreModuleLogic.kt\ncom/heytap/health/insight/singledimen/snore/SnoreModuleLogic\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,75:1\n1563#2:76\n1634#2,3:77\n1011#2,2:80\n*S KotlinDebug\n*F\n+ 1 SnoreModuleLogic.kt\ncom/heytap/health/insight/singledimen/snore/SnoreModuleLogic\n*L\n63#1:76\n63#1:77,3\n73#1:80,2\n*E\n"})
/* loaded from: classes10.dex */
public final class SnoreModuleLogic implements sb1 {
    public static final int d = 8;

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Lazy snoreService = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.boj
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return SnoreModuleLogic.i();
        }
    });

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final Lazy visibleContentLogics = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.coj
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return SnoreModuleLogic.j();
        }
    });

    public static final boolean f(uv5 applyInfo) {
        Intrinsics.checkNotNullParameter(applyInfo, "$this$applyInfo");
        return applyInfo.g8() || applyInfo.p8();
    }

    private final List<r51> h() {
        return (List) this.visibleContentLogics.getValue();
    }

    public static final SleepCardService i() {
        return (SleepCardService) u1.c().g(SleepCardService.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List j() {
        return new ArrayList();
    }

    @Override // com.oplus.aiunit.vision.sb1
    @NotNull
    public ModuleType a() {
        return ModuleType.SNORE;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    @Override // com.oplus.aiunit.vision.sb1
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object b(@NotNull Continuation<? super List<? extends r51>> continuation) {
        SnoreModuleLogic$countContentLogic$1 snoreModuleLogic$countContentLogic$1;
        long j;
        if (continuation instanceof SnoreModuleLogic$countContentLogic$1) {
            snoreModuleLogic$countContentLogic$1 = (SnoreModuleLogic$countContentLogic$1) continuation;
            int i = snoreModuleLogic$countContentLogic$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                snoreModuleLogic$countContentLogic$1.label = i - Integer.MIN_VALUE;
            } else {
                snoreModuleLogic$countContentLogic$1 = new SnoreModuleLogic$countContentLogic$1(this, continuation);
            }
        }
        SnoreModuleLogic$countContentLogic$1 snoreModuleLogic$countContentLogic$12 = snoreModuleLogic$countContentLogic$1;
        Object objW2 = snoreModuleLogic$countContentLogic$12.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = snoreModuleLogic$countContentLogic$12.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objW2);
            if (((Boolean) ur5.d(lo4.managerApi.getActiveNodeId()).a(new Function1() { // from class: com.oplus.aiunit.vision.aoj
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(SnoreModuleLogic.f((uv5) obj));
                }
            })).booleanValue()) {
                f2b.o("SnoreModuleLogic", "not support snore card, intercept");
                return new ArrayList();
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            f2b.o("SnoreModuleLogic", "snore countContentLogic begin");
            LocalDate localDateNow = LocalDate.now();
            Intrinsics.checkNotNullExpressionValue(localDateNow, "now(...)");
            RelativeDateRange relativeDateRangeZ = z45.z(localDateNow);
            Context contextA = jf8.a();
            SleepCardService sleepCardServiceG = g();
            Intrinsics.checkNotNull(contextA);
            long jX = z45.x(relativeDateRangeZ.h());
            long jX2 = z45.x(relativeDateRangeZ.g());
            snoreModuleLogic$countContentLogic$12.L$0 = SpillingKt.nullOutSpilledVariable(relativeDateRangeZ);
            snoreModuleLogic$countContentLogic$12.L$1 = SpillingKt.nullOutSpilledVariable(contextA);
            snoreModuleLogic$countContentLogic$12.J$0 = jCurrentTimeMillis;
            snoreModuleLogic$countContentLogic$12.label = 1;
            objW2 = sleepCardServiceG.W2(contextA, jX, jX2, snoreModuleLogic$countContentLogic$12);
            if (objW2 == coroutine_suspended) {
                return coroutine_suspended;
            }
            j = jCurrentTimeMillis;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j = snoreModuleLogic$countContentLogic$12.J$0;
            ResultKt.throwOnFailure(objW2);
        }
        List list = (List) objW2;
        h().clear();
        f2b.o("SnoreModuleLogic", "countContentLogic weekResult:" + list);
        List<r51> listH = h();
        List list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(new ddj((pki) it.next()));
        }
        listH.addAll(arrayList);
        f2b.c("SnoreModuleLogic", "countContentLogic visibleContentLogics size is " + h().size());
        f2b.o("SnoreModuleLogic", "Snore countContentLogic end, cost:" + (System.currentTimeMillis() - j));
        return h();
    }

    public final SleepCardService g() {
        Object value = this.snoreService.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (SleepCardService) value;
    }
}
