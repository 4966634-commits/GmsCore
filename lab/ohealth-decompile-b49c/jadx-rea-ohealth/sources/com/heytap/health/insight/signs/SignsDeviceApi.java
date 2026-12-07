package com.heytap.health.insight.signs;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.lifecycle.Observer;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.health.insight.DevSignsData;
import com.heytap.health.insight.device.InsightDeviceApi;
import com.heytap.health.insight.service.InsightDevSync;
import com.heytap.health.insight.signs.InsightRepository;
import com.heytap.health.insight.signs.SignsDeviceApi;
import com.heytap.sporthealth.blib.Consistents;
import com.oplus.aiunit.vision.aaa;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.fx9;
import com.oplus.aiunit.vision.s8a;
import java.util.Comparator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 \u00102\u00020\u0001:\u0002\u0007\u0011B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\tR\u001b\u0010\u000f\u001a\u00020\n8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e¨\u0006\u0012"}, d2 = {"Lcom/heytap/health/insight/signs/SignsDeviceApi;", "Lcom/oplus/aiunit/vision/fx9;", "Lcom/heytap/health/insight/service/InsightDevSync;", "insightSync", "<init>", "(Lcom/heytap/health/insight/service/InsightDevSync;)V", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()V", "Lcom/heytap/health/insight/service/InsightDevSync;", "Lcom/heytap/health/insight/signs/SignsDeviceApi$SignsObserver;", "b", "Lkotlin/Lazy;", "e", "()Lcom/heytap/health/insight/signs/SignsDeviceApi$SignsObserver;", "observer", "c", "SignsObserver", "health_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class SignsDeviceApi implements fx9 {
    public static final int d = 8;

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InsightDevSync insightSync;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final Lazy observer;

    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/heytap/health/insight/signs/SignsDeviceApi$SignsObserver;", "Landroidx/lifecycle/Observer;", "Lcom/heytap/health/insight/signs/InsightRepository$f;", "Lcom/heytap/health/insight/service/InsightDevSync;", "insightSync", "<init>", "(Lcom/heytap/health/insight/service/InsightDevSync;)V", "insightNetData", "", "b", "(Lcom/heytap/health/insight/signs/InsightRepository$f;)V", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Lcom/heytap/health/insight/service/InsightDevSync;", "health_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSignsDeviceApi.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SignsDeviceApi.kt\ncom/heytap/health/insight/signs/SignsDeviceApi$SignsObserver\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,94:1\n1056#2:95\n1869#2,2:96\n*S KotlinDebug\n*F\n+ 1 SignsDeviceApi.kt\ncom/heytap/health/insight/signs/SignsDeviceApi$SignsObserver\n*L\n44#1:95\n46#1:96,2\n*E\n"})
    public static final class SignsObserver implements Observer<InsightRepository.InsightNetData> {

        /* renamed from: i, reason: from kotlin metadata */
        @NotNull
        public final InsightDevSync insightSync;

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2\n+ 2 SignsDeviceApi.kt\ncom/heytap/health/insight/signs/SignsDeviceApi$SignsObserver\n*L\n1#1,328:1\n44#2:329\n*E\n"})
        public static final class a<T> implements Comparator {
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues(Long.valueOf(((DevSignsData) t).getUpdateTime()), Long.valueOf(((DevSignsData) t2).getUpdateTime()));
            }
        }

        public SignsObserver(@NotNull InsightDevSync insightSync) {
            Intrinsics.checkNotNullParameter(insightSync, "insightSync");
            this.insightSync = insightSync;
        }

        public static final Unit c(aaa aaaVar, DevSignsData devSignsData, s8a s8aVar) {
            aaaVar.y(devSignsData.getUpdateTime(), devSignsData.getCode());
            if (s8aVar.m(devSignsData)) {
                aaaVar.C(devSignsData);
            }
            return Unit.INSTANCE;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onChanged(@NotNull InsightRepository.InsightNetData insightNetData) {
            Intrinsics.checkNotNullParameter(insightNetData, "insightNetData");
            f2b.o("InsightSignsDeviceApi", "startCompute obtain signsData");
            if (insightNetData.b().isEmpty()) {
                f2b.o("InsightSignsDeviceApi", "signsData is empty, do nothing");
                return;
            }
            final aaa aaaVarN = this.insightSync.n();
            InsightDeviceApi insightDeviceApiP = this.insightSync.p();
            List<DevSignsData> listSortedWith = CollectionsKt.sortedWith(insightNetData.b(), new a());
            final s8a s8aVarO = this.insightSync.o();
            for (final DevSignsData devSignsData : listSortedWith) {
                f2b.o("InsightSignsDeviceApi", "check if need sendSignsData code: " + devSignsData.getCode() + Consistents.SPLIT_DOS + devSignsData.getUpdateTime());
                if (aaaVarN.n(devSignsData.getUpdateTime(), devSignsData.getCode()) && (!s8aVarO.m(devSignsData) || aaaVarN.o(devSignsData))) {
                    insightDeviceApiP.O(!s8aVarO.n(devSignsData), devSignsData, new Function0() { // from class: com.oplus.aiunit.vision.lgi
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return SignsDeviceApi.SignsObserver.c(aaaVarN, devSignsData, s8aVarO);
                        }
                    });
                }
            }
        }
    }

    public SignsDeviceApi(@NotNull InsightDevSync insightSync) {
        Intrinsics.checkNotNullParameter(insightSync, "insightSync");
        this.insightSync = insightSync;
        this.observer = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.kgi
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SignsDeviceApi.f(this.i);
            }
        });
    }

    public static final SignsObserver f(SignsDeviceApi signsDeviceApi) {
        return new SignsObserver(signsDeviceApi.insightSync);
    }

    @Override // com.oplus.aiunit.vision.fx9
    public void a() {
        f2b.o("InsightSignsDeviceApi", "startCompute");
        BuildersKt__Builders_commonKt.launch$default(this.insightSync.s(), null, null, new SignsDeviceApi$startCompute$1(this, null), 3, null);
    }

    public final SignsObserver e() {
        return (SignsObserver) this.observer.getValue();
    }
}
