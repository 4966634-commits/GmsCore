package com.heytap.health.insight.singledimen;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.health.band.cities.CityBean;
import com.heytap.health.health.insight.ModuleType;
import com.heytap.health.insight.singledimen.DimenDataFetcher;
import com.heytap.health.insight.singledimen.heartrate.HeartRateModuleLogic;
import com.heytap.health.insight.singledimen.hrv.HrvModuleLogic;
import com.heytap.health.insight.singledimen.sleep.SleepModuleLogic;
import com.heytap.health.insight.singledimen.snore.SnoreModuleLogic;
import com.heytap.sporthealth.blib.Consistents;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.lf4;
import com.oplus.aiunit.vision.p88;
import com.oplus.aiunit.vision.r51;
import com.oplus.aiunit.vision.rp7;
import com.oplus.aiunit.vision.sb1;
import com.oplus.aiunit.vision.ski;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0011\b\u0007\u0018\u0000 :2\u00020\u0001:\u0001$B)\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\b\u0010\tJ\r\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0010\u001a\u00020\u0006¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0012\u001a\u00020\r¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0016\u0010\u0011J(\u0010\u001b\u001a\u00020\u00062\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u00022\b\b\u0002\u0010\u001a\u001a\u00020\u0019H\u0082@¢\u0006\u0004\b\u001b\u0010\u001cJE\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00130\u00022.\u0010!\u001a*\u0012\u0004\u0012\u00020\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u001f0\u001dj\u0014\u0012\u0004\u0012\u00020\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u001f` H\u0002¢\u0006\u0004\b\"\u0010#R \u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00060\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u0014\u0010)\u001a\u00020&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u0014\u0010-\u001a\u00020*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R!\u00102\u001a\b\u0012\u0004\u0012\u00020\u00170\u00028BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b0\u00101RC\u00106\u001a*\u0012\u0004\u0012\u00020\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u001f0\u001dj\u0014\u0012\u0004\u0012\u00020\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u001f` 8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b3\u0010/\u001a\u0004\b4\u00105R!\u00109\u001a\b\u0012\u0004\u0012\u00020\u00130\u001f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b7\u0010/\u001a\u0004\b8\u00101¨\u0006;"}, d2 = {"Lcom/heytap/health/insight/singledimen/DimenDataFetcher;", "", "", "Lcom/oplus/aiunit/vision/ski;", "eventList", "Lkotlin/Function1;", "", "onDataFinished", "<init>", "(Ljava/util/List;Lkotlin/jvm/functions/Function1;)V", "", "w", "()Ljava/lang/String;", "", "q", "()I", "x", "()V", CityBean.POS, "Lcom/oplus/aiunit/vision/r51;", "n", "(I)Lcom/oplus/aiunit/vision/r51;", "t", "Lcom/oplus/aiunit/vision/sb1;", "needComputeModule", "", "update", CmcdData.STREAM_TYPE_LIVE, "(Ljava/util/List;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Ljava/util/LinkedHashMap;", "Lcom/heytap/health/health/insight/ModuleType;", "", "Lkotlin/collections/LinkedHashMap;", "cardMap", CmcdData.STREAMING_FORMAT_SS, "(Ljava/util/LinkedHashMap;)Ljava/util/List;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lkotlin/jvm/functions/Function1;", "Lkotlinx/coroutines/sync/Mutex;", "b", "Lkotlinx/coroutines/sync/Mutex;", "mutex", "Lcom/oplus/aiunit/vision/lf4;", "c", "Lcom/oplus/aiunit/vision/lf4;", "customStrategy", "d", "Lkotlin/Lazy;", "o", "()Ljava/util/List;", "moduleLogicList", "e", TtmlNode.TAG_P, "()Ljava/util/LinkedHashMap;", "moduleLogicMap", "f", "r", "visibleLogic", "g", "health_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDimenDataFetcher.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DimenDataFetcher.kt\ncom/heytap/health/insight/singledimen/DimenDataFetcher\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,157:1\n1563#2:158\n1634#2,3:159\n1869#2,2:162\n*S KotlinDebug\n*F\n+ 1 DimenDataFetcher.kt\ncom/heytap/health/insight/singledimen/DimenDataFetcher\n*L\n78#1:158\n78#1:159,3\n93#1:162,2\n*E\n"})
/* loaded from: classes10.dex */
public final class DimenDataFetcher {

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int h = 8;

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Function1<DimenDataFetcher, Unit> onDataFinished;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final Mutex mutex;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final lf4 customStrategy;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final Lazy moduleLogicList;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final Lazy moduleLogicMap;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final Lazy visibleLogic;

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\u00020\u00072\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/heytap/health/insight/singledimen/DimenDataFetcher$a;", "", "<init>", "()V", "", "Lcom/oplus/aiunit/vision/r51;", "visibleLogics", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/util/List;)Ljava/lang/String;", "TAG", "Ljava/lang/String;", "health_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nDimenDataFetcher.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DimenDataFetcher.kt\ncom/heytap/health/insight/singledimen/DimenDataFetcher$Companion\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,157:1\n1563#2:158\n1634#2,3:159\n*S KotlinDebug\n*F\n+ 1 DimenDataFetcher.kt\ncom/heytap/health/insight/singledimen/DimenDataFetcher$Companion\n*L\n48#1:158\n48#1:159,3\n*E\n"})
    /* renamed from: com.heytap.health.insight.singledimen.DimenDataFetcher$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final String a(@Nullable List<? extends r51> visibleLogics) {
            if (visibleLogics == null || visibleLogics.isEmpty()) {
                return "Trend, logics is empty";
            }
            int size = visibleLogics.size();
            List<? extends r51> list = visibleLogics;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((r51) it.next()).getFinalVisibleType());
            }
            return "Trend:" + size + Consistents.CONTACT_DOS + arrayList;
        }

        public Companion() {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public DimenDataFetcher(@NotNull List<? extends ski> eventList, @NotNull Function1<? super DimenDataFetcher, Unit> onDataFinished) {
        Intrinsics.checkNotNullParameter(eventList, "eventList");
        Intrinsics.checkNotNullParameter(onDataFinished, "onDataFinished");
        this.onDataFinished = onDataFinished;
        this.mutex = MutexKt.Mutex$default(false, 1, null);
        this.customStrategy = new lf4(eventList);
        this.moduleLogicList = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.l96
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return DimenDataFetcher.u();
            }
        });
        this.moduleLogicMap = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.m96
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return DimenDataFetcher.v();
            }
        });
        this.visibleLogic = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.n96
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return DimenDataFetcher.y();
            }
        });
    }

    public static /* synthetic */ Object m(DimenDataFetcher dimenDataFetcher, List list, boolean z, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return dimenDataFetcher.l(list, z, continuation);
    }

    public static final List u() {
        return CollectionsKt.listOf((Object[]) new sb1[]{new SleepModuleLogic(), new HeartRateModuleLogic(), new SnoreModuleLogic(), new HrvModuleLogic()});
    }

    public static final LinkedHashMap v() {
        return new LinkedHashMap();
    }

    public static final List y() {
        return new ArrayList();
    }

    public final Object l(List<? extends sb1> list, boolean z, Continuation<? super Unit> continuation) {
        Object objSupervisorScope = SupervisorKt.supervisorScope(new DimenDataFetcher$doRealCompute$2(list, z, this, null), continuation);
        return objSupervisorScope == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objSupervisorScope : Unit.INSTANCE;
    }

    @Nullable
    public final r51 n(int pos) {
        return (r51) CollectionsKt.getOrNull(r(), pos);
    }

    public final List<sb1> o() {
        return (List) this.moduleLogicList.getValue();
    }

    public final LinkedHashMap<ModuleType, List<r51>> p() {
        return (LinkedHashMap) this.moduleLogicMap.getValue();
    }

    public final int q() {
        return r().size();
    }

    public final List<r51> r() {
        return (List) this.visibleLogic.getValue();
    }

    public final List<r51> s(LinkedHashMap<ModuleType, List<r51>> cardMap) {
        Collection<List<r51>> collectionValues = cardMap.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        return this.customStrategy.b(new rp7().a(new p88().c(CollectionsKt.toMutableList((Collection) CollectionsKt.flatten(collectionValues)))));
    }

    public final void t() {
        p().clear();
        Iterator<T> it = o().iterator();
        while (it.hasNext()) {
            p().put(((sb1) it.next()).a(), new ArrayList());
        }
    }

    @NotNull
    public final String w() {
        if (r().isEmpty()) {
            return "Trend, logics is empty";
        }
        int size = r().size();
        List<r51> listR = r();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listR, 10));
        Iterator<T> it = listR.iterator();
        while (it.hasNext()) {
            arrayList.add(((r51) it.next()).getFinalVisibleType());
        }
        return "Trend:" + size + Consistents.CONTACT_DOS + arrayList;
    }

    public final void x() {
        if (this.customStrategy.e() == 0) {
            f2b.g("InsightDimenDataFetcher", "startCompute still needCardNum == 0, do nothing");
        } else {
            BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getIO()), null, null, new DimenDataFetcher$startCompute$1(this, null), 3, null);
        }
    }
}
