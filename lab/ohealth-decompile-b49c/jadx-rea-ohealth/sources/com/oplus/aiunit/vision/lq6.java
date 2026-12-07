package com.oplus.aiunit.vision;

import androidx.core.util.Consumer;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.api.SportHealthDataAPI;
import com.heytap.databaseengine.model.CommonBackBean;
import com.heytap.databaseengine.model.ECGRecord;
import com.heytap.databaseengine.option.DataReadOption;
import com.heytap.health.core.widget.charts.utils.SlicePageUtil;
import com.heytap.sporthealth.blib.Consistents;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000e\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\t\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u00050\u0004H\u0007¢\u0006\u0004\b\t\u0010\nJC\u0010\u000e\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\r0\u00042 \u0010\f\u001a\u001c\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u0005\u0018\u00010\u000bH\u0007¢\u0006\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0014\u001a\u00020\u00108\u0006X\u0086D¢\u0006\f\n\u0004\b\u000e\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R$\u0010\u001a\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017\"\u0004\b\u0018\u0010\u0019R$\u0010\u001d\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u0016\u001a\u0004\b\u001b\u0010\u0017\"\u0004\b\u001c\u0010\u0019¨\u0006\u001e"}, d2 = {"Lcom/oplus/aiunit/vision/lq6;", "", "<init>", "()V", "Lcom/oplus/aiunit/vision/ocd;", "", "", "", "Lcom/heytap/databaseengine/model/ECGRecord;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()Lcom/oplus/aiunit/vision/ocd;", "Landroidx/core/util/Consumer;", "consumer", "Lkotlin/Pair;", "b", "(Landroidx/core/util/Consumer;)Lcom/oplus/aiunit/vision/ocd;", "", "Ljava/lang/String;", "getTag", "()Ljava/lang/String;", "tag", "c", "Ljava/lang/Boolean;", "()Ljava/lang/Boolean;", "e", "(Ljava/lang/Boolean;)V", "hasNewEcgData", "d", "f", "hasOldEcgData", "operation_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class lq6 {

    @NotNull
    public static final lq6 a = new lq6();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final String tag = "EcgDataWorker";

    /* renamed from: c, reason: from kotlin metadata */
    @Nullable
    public static Boolean hasNewEcgData;

    /* renamed from: d, reason: from kotlin metadata */
    @Nullable
    public static Boolean hasOldEcgData;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nEcgDataWorker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EcgDataWorker.kt\ncom/heytap/health/operation/ecg/datasource/EcgDataWorker$allEcgRecord$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n*L\n1#1,89:1\n1491#2:90\n1516#2,3:91\n1519#2,3:101\n382#3,7:94\n*S KotlinDebug\n*F\n+ 1 EcgDataWorker.kt\ncom/heytap/health/operation/ecg/datasource/EcgDataWorker$allEcgRecord$1\n*L\n50#1:90\n50#1:91,3\n50#1:101,3\n50#1:94,7\n*E\n"})
    public static final class a<T, R> implements g98 {
        public static final a<T, R> i = new a<>();

        @Override // com.oplus.aiunit.vision.g98
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Map<Boolean, List<ECGRecord>> apply(CommonBackBean it) {
            Intrinsics.checkNotNullParameter(it, "it");
            if (!qya.a(it)) {
                tn6.a("allEcgRecord");
                return MapsKt.emptyMap();
            }
            Object obj = it.getObj();
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.List<com.heytap.databaseengine.model.ECGRecord>");
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (T t : (List) obj) {
                ECGRecord eCGRecord = (ECGRecord) t;
                f2b.c("EcgDataWorker", "allEcgRecord " + eCGRecord.getClientDataId() + Consistents.SPLIT_DOS + mq6.a(eCGRecord));
                Boolean boolValueOf = Boolean.valueOf(mq6.a(eCGRecord));
                Object arrayList = linkedHashMap.get(boolValueOf);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    linkedHashMap.put(boolValueOf, arrayList);
                }
                ((List) arrayList).add(t);
            }
            return linkedHashMap;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class b<T, R> implements g98 {
        public static final b<T, R> i = new b<>();

        @Override // com.oplus.aiunit.vision.g98
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Map<Boolean, List<ECGRecord>> apply(Throwable it) {
            Intrinsics.checkNotNullParameter(it, "it");
            tn6.c(it);
            return MapsKt.emptyMap();
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class c<T, R> implements g98 {
        public final /* synthetic */ boolean i;
        public final /* synthetic */ Consumer<Map<Boolean, List<ECGRecord>>> j;

        public c(boolean z, Consumer<Map<Boolean, List<ECGRecord>>> consumer) {
            this.i = z;
            this.j = consumer;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.oplus.aiunit.vision.g98
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Pair<Boolean, Boolean> apply(Map<Boolean, ? extends List<? extends ECGRecord>> it) {
            Intrinsics.checkNotNullParameter(it, "it");
            if (!this.i) {
                Boolean bool = Boolean.FALSE;
                List<? extends ECGRecord> listEmptyList = it.get(bool);
                if (listEmptyList == null) {
                    listEmptyList = CollectionsKt.emptyList();
                }
                it = MapsKt.mapOf(TuplesKt.to(bool, listEmptyList));
            }
            Consumer<Map<Boolean, List<ECGRecord>>> consumer = this.j;
            if (consumer != 0) {
                consumer.accept(it);
            }
            List<? extends ECGRecord> list = it.get(Boolean.TRUE);
            List<? extends ECGRecord> list2 = it.get(Boolean.FALSE);
            lq6 lq6Var = lq6.a;
            List<? extends ECGRecord> list3 = list;
            lq6Var.e(Boolean.valueOf(!(list3 == null || list3.isEmpty())));
            List<? extends ECGRecord> list4 = list2;
            lq6Var.f(Boolean.valueOf(!(list4 == null || list4.isEmpty())));
            tn6.b("checkDataType >> allEcgRecord hasOldEcgData  " + lq6Var.d() + " || hasNewEcgData " + lq6Var.c());
            Boolean boolC = lq6Var.c();
            Intrinsics.checkNotNull(boolC);
            Boolean boolD = lq6Var.d();
            Intrinsics.checkNotNull(boolD);
            return TuplesKt.to(boolC, boolD);
        }
    }

    @JvmStatic
    @NotNull
    public static final ocd<Map<Boolean, List<ECGRecord>>> a() {
        DataReadOption dataReadOption = new DataReadOption();
        dataReadOption.setSsoid(bm.a().getSsoid());
        dataReadOption.setDataTable(1012);
        dataReadOption.setEndTime(System.currentTimeMillis());
        dataReadOption.setStartTime(SlicePageUtil.CHART_DETAILS_START_TIME);
        ocd<Map<Boolean, List<ECGRecord>>> ocdVarN0 = SportHealthDataAPI.getInstance().readSportHealthData(dataReadOption).e0(a.i).n0(b.i);
        Intrinsics.checkNotNullExpressionValue(ocdVarN0, "onErrorReturn(...)");
        return ocdVarN0;
    }

    @JvmStatic
    @NotNull
    public static final ocd<Pair<Boolean, Boolean>> b(@Nullable Consumer<Map<Boolean, List<ECGRecord>>> consumer) {
        ocd ocdVarE0 = a().e0(new c(true, consumer));
        Intrinsics.checkNotNullExpressionValue(ocdVarE0, "map(...)");
        return ocdVarE0;
    }

    @Nullable
    public final Boolean c() {
        return hasNewEcgData;
    }

    @Nullable
    public final Boolean d() {
        return hasOldEcgData;
    }

    public final void e(@Nullable Boolean bool) {
        hasNewEcgData = bool;
    }

    public final void f(@Nullable Boolean bool) {
        hasOldEcgData = bool;
    }
}
