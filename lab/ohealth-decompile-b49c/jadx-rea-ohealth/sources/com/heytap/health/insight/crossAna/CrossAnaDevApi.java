package com.heytap.health.insight.crossAna;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.lifecycle.Observer;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.health.insight.DevSignsData;
import com.heytap.health.health.insight.NotifyCategoryId;
import com.heytap.health.insight.crossAna.CrossAnaDevApi;
import com.heytap.health.insight.device.InsightDeviceApi;
import com.heytap.health.insight.service.InsightDevSync;
import com.heytap.health.insight.signs.InsightRepository;
import com.heytap.health.insight.singledimen.util.TrackUtil;
import com.oplus.aiunit.vision.aaa;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.fx9;
import com.oplus.aiunit.vision.vaa;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 \u00102\u00020\u0001:\u0002\u0007\u0011B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\tR\u001b\u0010\u000f\u001a\u00020\n8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e¨\u0006\u0012"}, d2 = {"Lcom/heytap/health/insight/crossAna/CrossAnaDevApi;", "Lcom/oplus/aiunit/vision/fx9;", "Lcom/heytap/health/insight/service/InsightDevSync;", "insightSync", "<init>", "(Lcom/heytap/health/insight/service/InsightDevSync;)V", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()V", "Lcom/heytap/health/insight/service/InsightDevSync;", "Lcom/heytap/health/insight/crossAna/CrossAnaDevApi$CrossObserver;", "b", "Lkotlin/Lazy;", "f", "()Lcom/heytap/health/insight/crossAna/CrossAnaDevApi$CrossObserver;", "crossObserver", "c", "CrossObserver", "health_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class CrossAnaDevApi implements fx9 {
    public static final int d = 8;

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InsightDevSync insightSync;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final Lazy crossObserver;

    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\u000e\u001a\u00020\b2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ%\u0010\u0011\u001a\u00020\b2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\u0007\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/heytap/health/insight/crossAna/CrossAnaDevApi$CrossObserver;", "Landroidx/lifecycle/Observer;", "Lcom/heytap/health/insight/signs/InsightRepository$f;", "Lcom/heytap/health/insight/service/InsightDevSync;", "insightSync", "<init>", "(Lcom/heytap/health/insight/service/InsightDevSync;)V", "insightNetData", "", "c", "(Lcom/heytap/health/insight/signs/InsightRepository$f;)V", "", "Lcom/heytap/health/health/insight/DevSignsData;", "allCrossData", "f", "(Ljava/util/List;)V", "sleepCrossDataList", "d", "(Ljava/util/List;Lcom/heytap/health/insight/signs/InsightRepository$f;)V", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Lcom/heytap/health/insight/service/InsightDevSync;", "health_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nCrossAnaDevApi.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CrossAnaDevApi.kt\ncom/heytap/health/insight/crossAna/CrossAnaDevApi$CrossObserver\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n*L\n1#1,129:1\n1869#2,2:130\n1491#2:132\n1516#2,3:133\n1519#2,3:143\n1869#2:146\n1999#2,14:147\n1870#2:161\n774#2:162\n865#2,2:163\n1869#2,2:165\n382#3,7:136\n*S KotlinDebug\n*F\n+ 1 CrossAnaDevApi.kt\ncom/heytap/health/insight/crossAna/CrossAnaDevApi$CrossObserver\n*L\n59#1:130,2\n77#1:132\n77#1:133,3\n77#1:143,3\n80#1:146\n81#1:147,14\n80#1:161\n106#1:162\n106#1:163,2\n112#1:165,2\n77#1:136,7\n*E\n"})
    public static final class CrossObserver implements Observer<InsightRepository.InsightNetData> {

        /* renamed from: i, reason: from kotlin metadata */
        @NotNull
        public final InsightDevSync insightSync;

        public CrossObserver(@NotNull InsightDevSync insightSync) {
            Intrinsics.checkNotNullParameter(insightSync, "insightSync");
            this.insightSync = insightSync;
        }

        public static final Unit e(aaa aaaVar, DevSignsData devSignsData, List list, CrossObserver crossObserver, InsightRepository.InsightNetData insightNetData) {
            aaaVar.u(String.valueOf(devSignsData.getSignsType()));
            aaaVar.t(devSignsData.getUpdateTime());
            if (Intrinsics.areEqual(devSignsData, CollectionsKt.last(list))) {
                f2b.o("InsightCrossAnaDevApi", "sendData last data, send notify");
                crossObserver.f(insightNetData.a());
            }
            return Unit.INSTANCE;
        }

        public static final Unit g(aaa aaaVar, DevSignsData devSignsData) {
            aaaVar.u(String.valueOf(devSignsData.getSignsType()));
            return Unit.INSTANCE;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public void onChanged(@NotNull InsightRepository.InsightNetData insightNetData) {
            Intrinsics.checkNotNullParameter(insightNetData, "insightNetData");
            f2b.o("InsightCrossAnaDevApi", "cross data back");
            List<DevSignsData> listA = new vaa().a(insightNetData);
            f2b.o("InsightCrossAnaDevApi", "sleepCrossData size:" + listA.size());
            Iterator<T> it = insightNetData.a().iterator();
            while (it.hasNext()) {
                TrackUtil.a.c(TrackUtil.NotifySource.NET, ((DevSignsData) it.next()).getCode());
            }
            if (listA.isEmpty()) {
                f(insightNetData.a());
            } else {
                d(listA, insightNetData);
            }
        }

        public final void d(List<DevSignsData> sleepCrossDataList, final InsightRepository.InsightNetData insightNetData) {
            f2b.o("InsightCrossAnaDevApi", "sendData");
            final aaa aaaVarN = this.insightSync.n();
            final ArrayList<DevSignsData> arrayList = new ArrayList();
            for (Object obj : sleepCrossDataList) {
                if (aaaVarN.l(((DevSignsData) obj).getUpdateTime())) {
                    arrayList.add(obj);
                }
            }
            f2b.o("InsightCrossAnaDevApi", "sendData need send dataSize:" + arrayList.size());
            if (arrayList.isEmpty()) {
                f(insightNetData.a());
                return;
            }
            for (final DevSignsData devSignsData : arrayList) {
                this.insightSync.p().C(aaaVarN.i(String.valueOf(devSignsData.getSignsType())), devSignsData, new Function0() { // from class: com.oplus.aiunit.vision.pc4
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return CrossAnaDevApi.CrossObserver.e(aaaVarN, devSignsData, arrayList, this, insightNetData);
                    }
                });
            }
        }

        public final void f(List<DevSignsData> allCrossData) {
            Object obj;
            f2b.o("InsightCrossAnaDevApi", "sendNotify");
            if (allCrossData.isEmpty()) {
                return;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Object obj2 : allCrossData) {
                Integer numValueOf = Integer.valueOf(((DevSignsData) obj2).getSignsType());
                Object arrayList = linkedHashMap.get(numValueOf);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    linkedHashMap.put(numValueOf, arrayList);
                }
                ((List) arrayList).add(obj2);
            }
            final aaa aaaVarN = this.insightSync.n();
            InsightDeviceApi insightDeviceApiP = this.insightSync.p();
            Iterator it = linkedHashMap.entrySet().iterator();
            while (it.hasNext()) {
                Iterator it2 = ((Iterable) ((Map.Entry) it.next()).getValue()).iterator();
                if (it2.hasNext()) {
                    Object next = it2.next();
                    if (it2.hasNext()) {
                        int status = ((DevSignsData) next).getStatus();
                        do {
                            Object next2 = it2.next();
                            int status2 = ((DevSignsData) next2).getStatus();
                            if (status < status2) {
                                next = next2;
                                status = status2;
                            }
                        } while (it2.hasNext());
                    }
                    obj = next;
                } else {
                    obj = null;
                }
                Intrinsics.checkNotNull(obj);
                final DevSignsData devSignsData = (DevSignsData) obj;
                if (aaaVarN.i(String.valueOf(devSignsData.getSignsType()))) {
                    insightDeviceApiP.G(NotifyCategoryId.CROSS_ANALYSIS.getCategory(), devSignsData.getCode(), devSignsData.getDeviceTitle(), devSignsData.getDeviceContent(), new Function0() { // from class: com.oplus.aiunit.vision.qc4
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return CrossAnaDevApi.CrossObserver.g(aaaVarN, devSignsData);
                        }
                    });
                }
            }
        }
    }

    public CrossAnaDevApi(@NotNull InsightDevSync insightSync) {
        Intrinsics.checkNotNullParameter(insightSync, "insightSync");
        this.insightSync = insightSync;
        this.crossObserver = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.oc4
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return CrossAnaDevApi.e(this.i);
            }
        });
    }

    public static final CrossObserver e(CrossAnaDevApi crossAnaDevApi) {
        return new CrossObserver(crossAnaDevApi.insightSync);
    }

    @Override // com.oplus.aiunit.vision.fx9
    public void a() {
        f2b.o("InsightCrossAnaDevApi", "startCompute");
        BuildersKt__Builders_commonKt.launch$default(this.insightSync.s(), null, null, new CrossAnaDevApi$startCompute$1(this, null), 3, null);
    }

    public final CrossObserver f() {
        return (CrossObserver) this.crossObserver.getValue();
    }
}
