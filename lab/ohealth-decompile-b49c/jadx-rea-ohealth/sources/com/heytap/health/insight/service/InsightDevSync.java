package com.heytap.health.insight.service;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.lifecycle.MutableLiveData;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.health.health.insight.DevSignsData;
import com.heytap.health.home.IInsightPreloadData;
import com.heytap.health.insight.crossAna.CrossAnaDevApi;
import com.heytap.health.insight.device.InsightDeviceApi;
import com.heytap.health.insight.service.InsightDevSync;
import com.heytap.health.insight.signs.InsightRepository;
import com.heytap.health.insight.signs.SignsDeviceApi;
import com.heytap.health.insight.singledimen.SingleDimenDevApi;
import com.oplus.aiunit.vision.aaa;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.fx9;
import com.oplus.aiunit.vision.s8a;
import com.oplus.aiunit.vision.u1;
import com.oplus.aiunit.vision.vaa;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.ExceptionsKt;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineExceptionHandler;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0003J\u0013\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ#\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0002¢\u0006\u0004\b\u000e\u0010\u000fR!\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\n0\u00108FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001b\u0010\u001a\u001a\u00020\u00168FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0017\u0010\u0012\u001a\u0004\b\u0018\u0010\u0019R\u001b\u0010\u001f\u001a\u00020\u001b8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u001c\u0010\u0012\u001a\u0004\b\u001d\u0010\u001eR\u001b\u0010$\u001a\u00020 8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b!\u0010\u0012\u001a\u0004\b\"\u0010#R\u001b\u0010)\u001a\u00020%8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b&\u0010\u0012\u001a\u0004\b'\u0010(R\u001b\u0010.\u001a\u00020*8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b+\u0010\u0012\u001a\u0004\b,\u0010-R\u0014\u00102\u001a\u00020/8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101R!\u00106\u001a\b\u0012\u0004\u0012\u0002030\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b4\u0010\u0012\u001a\u0004\b5\u0010\tR\u001b\u0010:\u001a\u0002078FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u0012\u001a\u0004\b8\u00109¨\u0006;"}, d2 = {"Lcom/heytap/health/insight/service/InsightDevSync;", "", "<init>", "()V", "", "B", "", "Lcom/heytap/health/health/insight/DevSignsData;", CmcdData.OBJECT_TYPE_MANIFEST, "()Ljava/util/List;", "Lcom/heytap/health/insight/signs/InsightRepository$f;", CmcdData.STREAM_TYPE_LIVE, "()Lcom/heytap/health/insight/signs/InsightRepository$f;", "crossDataList", "j", "(Ljava/util/List;)Ljava/util/List;", "Landroidx/lifecycle/MutableLiveData;", "b", "Lkotlin/Lazy;", "t", "()Landroidx/lifecycle/MutableLiveData;", "signsLiveData", "Lkotlinx/coroutines/CoroutineScope;", "c", CmcdData.STREAMING_FORMAT_SS, "()Lkotlinx/coroutines/CoroutineScope;", "mainScope", "Lcom/heytap/health/insight/signs/InsightRepository;", "d", "r", "()Lcom/heytap/health/insight/signs/InsightRepository;", "insightRepository", "Lcom/heytap/health/insight/device/InsightDeviceApi;", "e", TtmlNode.TAG_P, "()Lcom/heytap/health/insight/device/InsightDeviceApi;", "insightDeviceApi", "Lcom/oplus/aiunit/vision/s8a;", "f", "o", "()Lcom/oplus/aiunit/vision/s8a;", "insightDataChecker", "Lcom/oplus/aiunit/vision/vaa;", "g", "q", "()Lcom/oplus/aiunit/vision/vaa;", "insightNetHelper", "Lkotlinx/coroutines/CoroutineExceptionHandler;", CmcdData.STREAMING_FORMAT_HLS, "Lkotlinx/coroutines/CoroutineExceptionHandler;", "exceptionHandler", "Lcom/oplus/aiunit/vision/fx9;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "u", "syncModule", "Lcom/oplus/aiunit/vision/aaa;", "n", "()Lcom/oplus/aiunit/vision/aaa;", "freqControl", "health_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nInsightDevSync.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InsightDevSync.kt\ncom/heytap/health/insight/service/InsightDevSync\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 4 CoroutineExceptionHandler.kt\nkotlinx/coroutines/CoroutineExceptionHandlerKt\n*L\n1#1,123:1\n774#2:124\n865#2,2:125\n774#2:127\n865#2,2:128\n1068#2:130\n1056#2:131\n1491#2:132\n1516#2,3:133\n1519#2,3:143\n1999#2,14:146\n382#3,7:136\n46#4,4:160\n*S KotlinDebug\n*F\n+ 1 InsightDevSync.kt\ncom/heytap/health/insight/service/InsightDevSync\n*L\n95#1:124\n95#1:125,2\n96#1:127\n96#1:128,2\n104#1:130\n116#1:131\n116#1:132\n116#1:133,3\n116#1:143,3\n119#1:146,14\n116#1:136,7\n49#1:160,4\n*E\n"})
/* loaded from: classes10.dex */
public final class InsightDevSync {

    @NotNull
    public static final InsightDevSync a = new InsightDevSync();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final Lazy signsLiveData = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.t8a
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return InsightDevSync.A();
        }
    });

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final Lazy mainScope = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.u8a
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return InsightDevSync.z();
        }
    });

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final Lazy insightRepository = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.v8a
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return InsightDevSync.y();
        }
    });

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Lazy insightDeviceApi = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.w8a
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return InsightDevSync.w();
        }
    });

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final Lazy insightDataChecker = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.x8a
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return InsightDevSync.v();
        }
    });

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final Lazy insightNetHelper = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.y8a
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return InsightDevSync.x();
        }
    });

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public static final CoroutineExceptionHandler exceptionHandler = new c(CoroutineExceptionHandler.INSTANCE);

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public static final Lazy syncModule = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.z8a
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return InsightDevSync.C();
        }
    });

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public static final Lazy freqControl = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.a9a
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return InsightDevSync.k();
        }
    });
    public static final int k = 8;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2\n+ 2 InsightDevSync.kt\ncom/heytap/health/insight/service/InsightDevSync\n*L\n1#1,328:1\n116#2:329\n*E\n"})
    public static final class a<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return ComparisonsKt.compareValues(Integer.valueOf(((DevSignsData) t).getSignsType()), Integer.valueOf(((DevSignsData) t2).getSignsType()));
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareByDescending$1\n+ 2 InsightDevSync.kt\ncom/heytap/health/insight/service/InsightDevSync\n*L\n1#1,328:1\n104#2:329\n*E\n"})
    public static final class b<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return ComparisonsKt.compareValues(Long.valueOf(((DevSignsData) t2).getUpdateTime()), Long.valueOf(((DevSignsData) t).getUpdateTime()));
        }
    }

    @Metadata(d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u00012\u00020\u0002J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\n¸\u0006\u0000"}, d2 = {"kotlinx/coroutines/CoroutineExceptionHandlerKt$CoroutineExceptionHandler$1", "Lkotlin/coroutines/AbstractCoroutineContextElement;", "Lkotlinx/coroutines/CoroutineExceptionHandler;", "Lkotlin/coroutines/CoroutineContext;", "context", "", "exception", "", "handleException", "(Lkotlin/coroutines/CoroutineContext;Ljava/lang/Throwable;)V", "kotlinx-coroutines-core"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nCoroutineExceptionHandler.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CoroutineExceptionHandler.kt\nkotlinx/coroutines/CoroutineExceptionHandlerKt$CoroutineExceptionHandler$1\n+ 2 InsightDevSync.kt\ncom/heytap/health/insight/service/InsightDevSync\n*L\n1#1,48:1\n50#2,8:49\n*E\n"})
    public static final class c extends AbstractCoroutineContextElement implements CoroutineExceptionHandler {
        public c(CoroutineExceptionHandler.Companion companion) {
            super(companion);
        }

        @Override // kotlinx.coroutines.CoroutineExceptionHandler
        public void handleException(CoroutineContext context, Throwable exception) {
            f2b.g("InsightDevSync", "insightNet exception msg:" + exception.getMessage());
            f2b.c("InsightDevSync", "insightNet stack:" + ExceptionsKt.stackTraceToString(exception));
            InsightDevSync.a.t().postValue(new InsightRepository.InsightNetData(CollectionsKt.emptyList(), CollectionsKt.emptyList()));
            ((IInsightPreloadData) u1.c().g(IInsightPreloadData.class)).G3();
        }
    }

    public static final MutableLiveData A() {
        return new MutableLiveData();
    }

    public static final List C() {
        InsightDevSync insightDevSync = a;
        return CollectionsKt.listOf((Object[]) new fx9[]{new SignsDeviceApi(insightDevSync), new CrossAnaDevApi(insightDevSync), new SingleDimenDevApi(insightDevSync)});
    }

    public static final aaa k() {
        return new aaa();
    }

    public static final s8a v() {
        return new s8a();
    }

    public static final InsightDeviceApi w() {
        return new InsightDeviceApi();
    }

    public static final vaa x() {
        return new vaa();
    }

    public static final InsightRepository y() {
        return new InsightRepository();
    }

    public static final CoroutineScope z() {
        return CoroutineScopeKt.MainScope();
    }

    public final void B() {
        CoroutineScope CoroutineScope = CoroutineScopeKt.CoroutineScope(Dispatchers.getIO());
        f2b.o("InsightDevSync", "startCompute scope:" + CoroutineScopeKt.isActive(CoroutineScope));
        CoroutineScopeKt.ensureActive(CoroutineScope);
        BuildersKt__Builders_commonKt.launch$default(CoroutineScope, exceptionHandler, null, new InsightDevSync$startCompute$1(null), 2, null);
    }

    public final List<DevSignsData> j(List<DevSignsData> crossDataList) {
        Object obj;
        List listSortedWith = CollectionsKt.sortedWith(crossDataList, new a());
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj2 : listSortedWith) {
            Integer numValueOf = Integer.valueOf(((DevSignsData) obj2).getSignsType());
            Object arrayList = linkedHashMap.get(numValueOf);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(numValueOf, arrayList);
            }
            ((List) arrayList).add(obj2);
        }
        Collection collectionValues = linkedHashMap.values();
        ArrayList arrayList2 = new ArrayList();
        Iterator it = collectionValues.iterator();
        while (it.hasNext()) {
            Iterator it2 = ((List) it.next()).iterator();
            if (it2.hasNext()) {
                Object next = it2.next();
                if (it2.hasNext()) {
                    long updateTime = ((DevSignsData) next).getUpdateTime();
                    do {
                        Object next2 = it2.next();
                        long updateTime2 = ((DevSignsData) next2).getUpdateTime();
                        if (updateTime < updateTime2) {
                            next = next2;
                            updateTime = updateTime2;
                        }
                    } while (it2.hasNext());
                }
                obj = next;
            } else {
                obj = null;
            }
            Intrinsics.checkNotNull(obj);
            arrayList2.add(obj);
        }
        return arrayList2;
    }

    public final InsightRepository.InsightNetData l() {
        InsightRepository.InsightNetData value = t().getValue();
        if (value == null) {
            return new InsightRepository.InsightNetData(CollectionsKt.emptyList(), CollectionsKt.emptyList());
        }
        List<DevSignsData> listB = value.b();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listB) {
            if (a.q().c((DevSignsData) obj)) {
                arrayList.add(obj);
            }
        }
        List<DevSignsData> listA = value.a();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : listA) {
            if (a.q().c((DevSignsData) obj2)) {
                arrayList2.add(obj2);
            }
        }
        return new InsightRepository.InsightNetData(arrayList, arrayList2);
    }

    @NotNull
    public final List<DevSignsData> m() {
        ArrayList arrayList = new ArrayList();
        InsightRepository.InsightNetData fVarL = l();
        arrayList.addAll(CollectionsKt.sortedWith(fVarL.b(), new b()).subList(0, RangesKt.coerceAtLeast(RangesKt.coerceAtMost(fVarL.b().size(), 3), 0)));
        arrayList.addAll(a.j(fVarL.a()));
        return arrayList;
    }

    @NotNull
    public final aaa n() {
        return (aaa) freqControl.getValue();
    }

    @NotNull
    public final s8a o() {
        return (s8a) insightDataChecker.getValue();
    }

    @NotNull
    public final InsightDeviceApi p() {
        return (InsightDeviceApi) insightDeviceApi.getValue();
    }

    public final vaa q() {
        return (vaa) insightNetHelper.getValue();
    }

    @NotNull
    public final InsightRepository r() {
        return (InsightRepository) insightRepository.getValue();
    }

    @NotNull
    public final CoroutineScope s() {
        return (CoroutineScope) mainScope.getValue();
    }

    @NotNull
    public final MutableLiveData<InsightRepository.InsightNetData> t() {
        return (MutableLiveData) signsLiveData.getValue();
    }

    public final List<fx9> u() {
        return (List) syncModule.getValue();
    }
}
