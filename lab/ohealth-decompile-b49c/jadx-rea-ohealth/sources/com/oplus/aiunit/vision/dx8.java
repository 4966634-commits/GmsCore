package com.oplus.aiunit.vision;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengine.model.healtharchive.IndicatorStat;
import com.heytap.databaseengine.model.healtharchive.IndicatorTrend;
import com.heytap.databaseengine.option.DataDeleteOption;
import com.heytap.databaseengine.option.DataReadOption;
import com.heytap.databaseengine.option.DataReadOptionV2;
import com.heytap.databaseengineservice.db.table.healtharchives.DBHealthIndicatorStat;
import com.heytap.databaseengineservice.db.table.healtharchives.DBIndicatorStat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Regex;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 22\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u00013B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\t\u001a\u00020\b2\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00102\u0006\u0010\f\u001a\u00020\u000fH\u0014¢\u0006\u0004\b\u0011\u0010\u0012J/\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00062\u000e\u0010\u0013\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00062\u0006\u0010\f\u001a\u00020\u000fH\u0014¢\u0006\u0004\b\u0014\u0010\u0015J-\u0010\u001b\u001a\u00020\u00192\u0006\u0010\u0017\u001a\u00020\u00162\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00162\b\b\u0002\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ1\u0010\u001f\u001a\u00020\u001e2\u000e\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00102\u0006\u0010\u0017\u001a\u00020\u00162\b\b\u0002\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001f\u0010 J)\u0010\"\u001a\u00020\u001e2\u000e\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00102\b\b\u0002\u0010!\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\"\u0010#J\u001f\u0010&\u001a\u0004\u0018\u00010\u00162\f\u0010%\u001a\b\u0012\u0004\u0012\u00020$0\u0010H\u0002¢\u0006\u0004\b&\u0010'J\u001d\u0010(\u001a\u00020\u001e2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00020\u0006H\u0002¢\u0006\u0004\b(\u0010)J\u0019\u0010+\u001a\u00020\u00192\b\u0010*\u001a\u0004\u0018\u00010\u0016H\u0002¢\u0006\u0004\b+\u0010,R\u001c\u00101\u001a\n .*\u0004\u0018\u00010-0-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00100¨\u00064"}, d2 = {"Lcom/oplus/aiunit/vision/dx8;", "Lcom/oplus/aiunit/vision/e8k;", "Lcom/heytap/databaseengineservice/db/table/healtharchives/DBHealthIndicatorDetail;", "Lcom/heytap/databaseengine/model/healtharchive/HealthIndicatorDetail;", "<init>", "()V", "", "list", "", "c", "(Ljava/util/List;)I", "Lcom/heytap/databaseengine/option/DataDeleteOption;", "option", "b", "(Lcom/heytap/databaseengine/option/DataDeleteOption;)I", "Lcom/heytap/databaseengine/option/DataReadOption;", "", "k", "(Lcom/heytap/databaseengine/option/DataReadOption;)Ljava/util/List;", "dbList", "g", "(Ljava/util/List;Lcom/heytap/databaseengine/option/DataReadOption;)Ljava/util/List;", "", "ssoid", "docId", "", "isFromDelete", "q", "(Ljava/lang/String;Ljava/lang/String;Z)Z", "dbDataList", "", "o", "(Ljava/util/List;Ljava/lang/String;Z)V", "hasDeleted", "n", "(Ljava/util/List;Z)V", "Lcom/heytap/databaseengine/model/healtharchive/IndicatorTrend;", "trendList", TtmlNode.TAG_P, "(Ljava/util/List;)Ljava/lang/String;", CmcdData.STREAMING_FORMAT_SS, "(Ljava/util/List;)V", "str", "t", "(Ljava/lang/String;)Z", "Lcom/oplus/aiunit/vision/vw8;", "kotlin.jvm.PlatformType", "d", "Lcom/oplus/aiunit/vision/vw8;", "mHealthIndicatorDetailStoreDao", "e", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHealthIndicatorDetailStore.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HealthIndicatorDetailStore.kt\ncom/heytap/databaseengineservice/store/business/healtharchives/HealthIndicatorDetailStore\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n*L\n1#1,613:1\n1#2:614\n1563#3:615\n1634#3,3:616\n1491#3:619\n1516#3,3:620\n1519#3,3:630\n774#3:633\n865#3,2:634\n1491#3:636\n1516#3,3:637\n1519#3,3:647\n1563#3:657\n1634#3,3:658\n1869#3:661\n774#3:662\n865#3,2:663\n1870#3:665\n1491#3:666\n1516#3,3:667\n1519#3,3:677\n774#3:680\n865#3,2:681\n1491#3:683\n1516#3,3:684\n1519#3,3:694\n1056#3:704\n1056#3:705\n1740#3,3:706\n1761#3,3:709\n382#4,7:623\n382#4,7:640\n488#4,7:650\n382#4,7:670\n382#4,7:687\n488#4,7:697\n*S KotlinDebug\n*F\n+ 1 HealthIndicatorDetailStore.kt\ncom/heytap/databaseengineservice/store/business/healtharchives/HealthIndicatorDetailStore\n*L\n161#1:615\n161#1:616,3\n185#1:619\n185#1:620,3\n185#1:630,3\n190#1:633\n190#1:634,2\n190#1:636\n190#1:637,3\n190#1:647,3\n198#1:657\n198#1:658,3\n237#1:661\n242#1:662\n242#1:663,2\n237#1:665\n291#1:666\n291#1:667,3\n291#1:677,3\n296#1:680\n296#1:681,2\n296#1:683\n296#1:684,3\n296#1:694,3\n404#1:704\n445#1:705\n463#1:706,3\n464#1:709,3\n185#1:623,7\n190#1:640,7\n191#1:650,7\n291#1:670,7\n296#1:687,7\n297#1:697,7\n*E\n"})
/* loaded from: classes8.dex */
public final class dx8 extends e8k<DBIndicatorStat, IndicatorStat> {

    /* renamed from: d, reason: from kotlin metadata */
    public final vw8 mHealthIndicatorDetailStoreDao = this.c.R();

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2\n+ 2 HealthIndicatorDetailStore.kt\ncom/heytap/databaseengineservice/store/business/healtharchives/HealthIndicatorDetailStore\n*L\n1#1,328:1\n404#2:329\n*E\n"})
    public static final class b<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return ComparisonsKt.compareValues(Long.valueOf(((IndicatorTrend) t).getTime()), Long.valueOf(((IndicatorTrend) t2).getTime()));
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2\n+ 2 HealthIndicatorDetailStore.kt\ncom/heytap/databaseengineservice/store/business/healtharchives/HealthIndicatorDetailStore\n*L\n1#1,328:1\n445#2:329\n*E\n"})
    public static final class c<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return ComparisonsKt.compareValues(Long.valueOf(((IndicatorTrend) t).getTime()), Long.valueOf(((IndicatorTrend) t2).getTime()));
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2\n+ 2 HealthIndicatorDetailStore.kt\ncom/heytap/databaseengineservice/store/business/healtharchives/HealthIndicatorDetailStore\n*L\n1#1,328:1\n475#2:329\n*E\n"})
    public static final class d<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return ComparisonsKt.compareValues(Long.valueOf(((DBIndicatorStat) t).getDataCreatedTimestamp()), Long.valueOf(((DBIndicatorStat) t2).getDataCreatedTimestamp()));
        }
    }

    public static /* synthetic */ boolean r(dx8 dx8Var, String str, String str2, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = null;
        }
        if ((i & 4) != 0) {
            z = false;
        }
        return dx8Var.q(str, str2, z);
    }

    @Override // com.oplus.aiunit.vision.e8k, com.oplus.aiunit.vision.bx9
    public int b(@NotNull DataDeleteOption option) {
        Intrinsics.checkNotNullParameter(option, "option");
        String ssoid = option.getSsoid();
        Intrinsics.checkNotNullExpressionValue(ssoid, "getSsoid(...)");
        boolean zQ = q(ssoid, option.getClientDataId(), true);
        if (zQ) {
            z12.i(this.a);
        }
        return zQ ? 0 : 101003;
    }

    @Override // com.oplus.aiunit.vision.e8k, com.oplus.aiunit.vision.bx9
    public int c(@NotNull List<IndicatorStat> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        if (list.isEmpty()) {
            wm4.d("HealthIndicatorDetailStore", "save data list is null or empty!");
            return 101001;
        }
        vw8 vw8Var = this.mHealthIndicatorDetailStoreDao;
        String ssoid = list.get(0).getSsoid();
        if (ssoid.length() == 0) {
            ssoid = qm.a.b();
            Intrinsics.checkNotNull(ssoid);
        }
        List listF = vw8.f(vw8Var, ssoid, list.get(0).getDocId(), null, null, null, null, null, null, 252, null);
        String ssoid2 = list.get(0).getSsoid();
        if (ssoid2.length() == 0) {
            ssoid2 = qm.a.b();
            Intrinsics.checkNotNull(ssoid2);
        }
        r(this, ssoid2, list.get(0).getDocId(), false, 4, null);
        ArrayList arrayList = new ArrayList();
        for (IndicatorStat indicatorStat : list) {
            long dataId = indicatorStat.getDataId();
            String ssoid3 = indicatorStat.getSsoid();
            if (ssoid3.length() == 0) {
                ssoid3 = qm.a.b();
                Intrinsics.checkNotNull(ssoid3);
            }
            arrayList.add(new DBIndicatorStat(dataId, ssoid3, indicatorStat.getDocId(), indicatorStat.getFileIndex(), indicatorStat.getBodySystem(), indicatorStat.getCategory(), indicatorStat.getOwner(), indicatorStat.getInstitute(), indicatorStat.getName(), indicatorStat.getUniformName(), indicatorStat.getValue(), indicatorStat.getUniformValue(), indicatorStat.getUnit(), indicatorStat.getUniformUnit(), indicatorStat.getRefer(), indicatorStat.getUniformReferMan(), indicatorStat.getUniformReferWoman(), indicatorStat.getRemind(), indicatorStat.getUniformRemind(), indicatorStat.getValueState(), indicatorStat.getType(), indicatorStat.getDataCreatedTimestamp(), indicatorStat.getDescription(), indicatorStat.getSort(), indicatorStat.getUniformValueType(), indicatorStat.isUniform(), indicatorStat.getRiskRank(), indicatorStat.getExplain(), null, 0, 0, 0, 0L, -268435456, 1, null));
        }
        List<Long> listB = this.mHealthIndicatorDetailStoreDao.b(arrayList);
        Intrinsics.checkNotNull(listB);
        boolean zIsEmpty = listB.isEmpty();
        if (!zIsEmpty) {
            n(arrayList, !l80.b(listF));
            z12.i(this.a);
        }
        return !zIsEmpty ? 0 : 101001;
    }

    @Override // com.oplus.aiunit.vision.e8k
    @Nullable
    public List<IndicatorStat> g(@NotNull List<DBIndicatorStat> dbList, @NotNull DataReadOption option) {
        Intrinsics.checkNotNullParameter(dbList, "dbList");
        Intrinsics.checkNotNullParameter(option, "option");
        if (dbList.isEmpty()) {
            wm4.d("HealthIndicatorDetailStore", "convertList dbList is null or empty!");
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (DBIndicatorStat dBIndicatorStat : dbList) {
            if (dBIndicatorStat != null) {
                long dataId = dBIndicatorStat.getDataId();
                String ssoid = dBIndicatorStat.getSsoid();
                String docId = dBIndicatorStat.getDocId();
                int fileIndex = dBIndicatorStat.getFileIndex();
                String bodySystem = dBIndicatorStat.getBodySystem();
                String category = dBIndicatorStat.getCategory();
                String owner = dBIndicatorStat.getOwner();
                String institute = dBIndicatorStat.getInstitute();
                String name = dBIndicatorStat.getName();
                String uniformName = dBIndicatorStat.getUniformName();
                String value = dBIndicatorStat.getValue();
                String unit = dBIndicatorStat.getUnit();
                String uniformUnit = dBIndicatorStat.getUniformUnit();
                String uniformValue = dBIndicatorStat.getUniformValue();
                String refer = dBIndicatorStat.getRefer();
                String uniformReferMan = dBIndicatorStat.getUniformReferMan();
                String uniformReferWoman = dBIndicatorStat.getUniformReferWoman();
                String remind = dBIndicatorStat.getRemind();
                String uniformRemind = dBIndicatorStat.getUniformRemind();
                int valueState = dBIndicatorStat.getValueState();
                String type = dBIndicatorStat.getType();
                long dataCreatedTimestamp = dBIndicatorStat.getDataCreatedTimestamp();
                String description = dBIndicatorStat.getDescription();
                boolean zIsUniform = dBIndicatorStat.isUniform();
                int riskRank = dBIndicatorStat.getRiskRank();
                arrayList.add(new IndicatorStat(dataId, ssoid, docId, fileIndex, bodySystem, category, owner, institute, name, uniformName, value, uniformValue, unit, uniformUnit, refer, uniformReferMan, uniformReferWoman, remind, uniformRemind, valueState, type, dataCreatedTimestamp, description, dBIndicatorStat.getUniformValueType(), dBIndicatorStat.getSort(), zIsUniform, riskRank, dBIndicatorStat.getExplain()));
            }
        }
        return arrayList;
    }

    @Override // com.oplus.aiunit.vision.e8k
    @Nullable
    public List<DBIndicatorStat> k(@NotNull DataReadOption option) {
        String str;
        String str2;
        String str3;
        Integer numValueOf;
        Boolean boolValueOf;
        String str4;
        Integer num;
        String str5;
        String str6;
        String str7;
        Intrinsics.checkNotNullParameter(option, "option");
        String ssoid = option.getSsoid();
        long startTime = option.getStartTime();
        long endTime = option.getEndTime();
        f2b.c("HealthIndicatorDetailStore", "readActual option " + nk8.g(option));
        Integer numValueOf2 = null;
        if (option instanceof DataReadOptionV2) {
            Map<String, String> readCondition = ((DataReadOptionV2) option).getReadCondition();
            if (readCondition.containsKey("docId")) {
                String str8 = readCondition.get("docId");
                Intrinsics.checkNotNull(str8, "null cannot be cast to non-null type kotlin.String");
                str5 = str8;
            } else {
                str5 = null;
            }
            if (readCondition.containsKey("type")) {
                String str9 = readCondition.get("type");
                Intrinsics.checkNotNull(str9, "null cannot be cast to non-null type kotlin.String");
                str6 = str9;
            } else {
                str6 = null;
            }
            if (readCondition.containsKey("bodySystem")) {
                String str10 = readCondition.get("bodySystem");
                Intrinsics.checkNotNull(str10, "null cannot be cast to non-null type kotlin.String");
                str7 = str10;
            } else {
                str7 = null;
            }
            if (readCondition.containsKey("indicatorState")) {
                String str11 = readCondition.get("indicatorState");
                Intrinsics.checkNotNull(str11, "null cannot be cast to non-null type kotlin.String");
                numValueOf = Integer.valueOf(Integer.parseInt(str11));
            } else {
                numValueOf = null;
            }
            if (readCondition.containsKey("indicatorUniform")) {
                String str12 = readCondition.get("indicatorUniform");
                Intrinsics.checkNotNull(str12, "null cannot be cast to non-null type kotlin.String");
                boolValueOf = Boolean.valueOf(Integer.parseInt(str12) == 1);
            } else {
                boolValueOf = null;
            }
            if (readCondition.containsKey("owner")) {
                String str13 = readCondition.get("owner");
                Intrinsics.checkNotNull(str13, "null cannot be cast to non-null type kotlin.String");
                str4 = str13;
            } else {
                str4 = null;
            }
            if (readCondition.containsKey("filePage")) {
                String str14 = readCondition.get("filePage");
                Intrinsics.checkNotNull(str14, "null cannot be cast to non-null type kotlin.String");
                numValueOf2 = Integer.valueOf(Integer.parseInt(str14));
            }
            num = numValueOf2;
            str2 = str7;
            str3 = str6;
            str = str5;
        } else {
            str = null;
            str2 = null;
            str3 = null;
            numValueOf = null;
            boolValueOf = null;
            str4 = null;
            num = null;
        }
        if (endTime == 0 || endTime < startTime) {
            vw8 vw8Var = this.mHealthIndicatorDetailStoreDao;
            Intrinsics.checkNotNull(ssoid);
            return vw8Var.a(ssoid, str, str2, str3, numValueOf, boolValueOf, str4, num);
        }
        vw8 vw8Var2 = this.mHealthIndicatorDetailStoreDao;
        Intrinsics.checkNotNull(ssoid);
        return vw8Var2.d(ssoid, str, str2, str3, numValueOf, boolValueOf, str4, num, startTime, endTime);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v1, types: [java.util.AbstractMap, java.util.LinkedHashMap, java.util.Map] */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v27, types: [java.util.Map] */
    public final void n(List<DBIndicatorStat> dbDataList, boolean hasDeleted) {
        LinkedHashMap linkedHashMap;
        int i;
        long j;
        List<DBIndicatorStat> list;
        List listG;
        String str;
        String str2;
        lx8 lx8Var;
        lx8 lx8VarT = this.c.T();
        List<DBIndicatorStat> list2 = dbDataList;
        if (list2 == null || list2.isEmpty()) {
            wm4.d("HealthIndicatorDetailStore", "calculateAndInsertStat DBHealthIndicatorDetail list is null or empty!");
            return;
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (Object obj : dbDataList) {
            String uniformName = ((DBIndicatorStat) obj).getUniformName();
            Object arrayList = linkedHashMap2.get(uniformName);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap2.put(uniformName, arrayList);
            }
            ((List) arrayList).add(obj);
        }
        String str3 = "";
        f2b.c("HealthIndicatorDetailStore", " noUniform list : " + nk8.g(linkedHashMap2.get("")));
        List list3 = (List) linkedHashMap2.get("");
        if (list3 != null) {
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : list3) {
                if (((DBIndicatorStat) obj2).getValueState() == 2) {
                    arrayList2.add(obj2);
                }
            }
            linkedHashMap = new LinkedHashMap();
            for (Object obj3 : arrayList2) {
                String name = ((DBIndicatorStat) obj3).getName();
                Object arrayList3 = linkedHashMap.get(name);
                if (arrayList3 == null) {
                    arrayList3 = new ArrayList();
                    linkedHashMap.put(name, arrayList3);
                }
                ((List) arrayList3).add(obj3);
            }
        } else {
            linkedHashMap = null;
        }
        ?? linkedHashMap3 = new LinkedHashMap();
        Iterator it = linkedHashMap2.entrySet().iterator();
        while (true) {
            i = 0;
            if (!it.hasNext()) {
                break;
            }
            Map.Entry entry = (Map.Entry) it.next();
            String str4 = (String) entry.getKey();
            if (!(str4 == null || str4.length() == 0)) {
                linkedHashMap3.put(entry.getKey(), entry.getValue());
            }
        }
        if (linkedHashMap != null && !linkedHashMap.isEmpty()) {
            linkedHashMap3 = MapsKt.plus((Map) linkedHashMap3, linkedHashMap);
        }
        Map map = linkedHashMap3;
        int size = linkedHashMap2.size();
        Integer numValueOf = linkedHashMap != null ? Integer.valueOf(linkedHashMap.size()) : null;
        f2b.c("HealthIndicatorDetailStore", " uniformMap size  : " + size + ", noUniformMap size :" + numValueOf + " , map size: " + map.size());
        Intrinsics.checkNotNull(dbDataList);
        String owner = dbDataList.get(0).getOwner();
        String str5 = owner == null ? "" : owner;
        String ssoid = dbDataList.get(0).getSsoid();
        if (ssoid.length() == 0) {
            ssoid = qm.a.b();
            Intrinsics.checkNotNull(ssoid);
        }
        String str6 = ssoid;
        ArrayList arrayList4 = new ArrayList();
        long jCurrentTimeMillis = System.currentTimeMillis();
        for (String str7 : map.keySet()) {
            f2b.c("HealthIndicatorDetailStore", " name :" + str7 + " , list:" + map.get(str7));
            if (!l80.a(str7)) {
                Object obj4 = map.get(str7);
                Intrinsics.checkNotNull(obj4);
                List<DBIndicatorStat> mutableList = CollectionsKt.toMutableList((Collection) obj4);
                s(mutableList);
                if (mutableList.isEmpty()) {
                    wm4.d("HealthIndicatorDetailStore", "calculateAndInsertStat valid data is null or empty!");
                } else {
                    if (hasDeleted) {
                        list = mutableList;
                        j = jCurrentTimeMillis;
                        listG = lx8.g(lx8VarT, str6, str7, str5, null, null, null, 56, null);
                    } else {
                        j = jCurrentTimeMillis;
                        list = mutableList;
                        listG = lx8.g(lx8VarT, str6, str7, str5, null, null, Integer.valueOf(i), 24, null);
                    }
                    List list4 = listG;
                    if (list4 == null || list4.isEmpty()) {
                        str = str6;
                        jCurrentTimeMillis = j;
                        str2 = str3;
                        lx8 lx8Var2 = lx8VarT;
                        String ssoid2 = ((DBIndicatorStat) CollectionsKt.last((List) list)).getSsoid();
                        if (ssoid2.length() == 0) {
                            ssoid2 = qm.a.b();
                            Intrinsics.checkNotNull(ssoid2);
                        }
                        DBHealthIndicatorStat dBHealthIndicatorStat = new DBHealthIndicatorStat(ssoid2, null, null, null, null, null, null, 0, null, 0, null, null, 0L, null, null, null, 0L, null, 0, 0, 0, 0L, 4194302, null);
                        Intrinsics.checkNotNull(str7);
                        dBHealthIndicatorStat.setIndicatorName(str7);
                        String owner2 = ((DBIndicatorStat) CollectionsKt.last((List) list)).getOwner();
                        if (owner2 == null) {
                            owner2 = str2;
                        }
                        dBHealthIndicatorStat.setOwner(owner2);
                        dBHealthIndicatorStat.setState(((DBIndicatorStat) CollectionsKt.last((List) list)).getValueState());
                        dBHealthIndicatorStat.setType(((DBIndicatorStat) CollectionsKt.last((List) list)).getType());
                        dBHealthIndicatorStat.setBodySystem(((DBIndicatorStat) CollectionsKt.last((List) list)).getBodySystem());
                        dBHealthIndicatorStat.setCategory(((DBIndicatorStat) CollectionsKt.last((List) list)).getCategory());
                        dBHealthIndicatorStat.setExplain(((DBIndicatorStat) CollectionsKt.last((List) list)).getExplain());
                        dBHealthIndicatorStat.setDataUpdateTime(jCurrentTimeMillis);
                        dBHealthIndicatorStat.setUpdated(1);
                        ArrayList arrayList5 = new ArrayList();
                        for (DBIndicatorStat dBIndicatorStat : list) {
                            IndicatorTrend indicatorTrend = new IndicatorTrend(null, 0L, null, null, null, null, null, 0, null, null, 0, false, 4095, null);
                            indicatorTrend.setDocId(dBIndicatorStat.getDocId());
                            lx8 lx8Var3 = lx8Var2;
                            indicatorTrend.setTime(dBIndicatorStat.getDataCreatedTimestamp());
                            String uniformValue = dBIndicatorStat.getUniformValue();
                            indicatorTrend.setValue((uniformValue == null || uniformValue.length() == 0) ? dBIndicatorStat.getValue() : dBIndicatorStat.getUniformValue());
                            indicatorTrend.setOriginalName(dBIndicatorStat.getName());
                            indicatorTrend.setOriginalValue(dBIndicatorStat.getValue());
                            indicatorTrend.setInstitute(dBIndicatorStat.getInstitute());
                            indicatorTrend.setRange(dBIndicatorStat.getRefer());
                            indicatorTrend.setValueState(dBIndicatorStat.getValueState());
                            indicatorTrend.setRemind(dBIndicatorStat.getRemind());
                            String uniformUnit = dBIndicatorStat.getUniformUnit();
                            indicatorTrend.setUnit((uniformUnit == null || uniformUnit.length() == 0) ? dBIndicatorStat.getUnit() : dBIndicatorStat.getUniformUnit());
                            indicatorTrend.setRiskRank(dBIndicatorStat.getRiskRank());
                            indicatorTrend.setUniform(dBIndicatorStat.isUniform());
                            arrayList5.add(indicatorTrend);
                            lx8Var2 = lx8Var3;
                        }
                        lx8Var = lx8Var2;
                        dBHealthIndicatorStat.setUniformValueType(p(arrayList5));
                        String strG = nk8.g(CollectionsKt.sortedWith(arrayList5, new c()));
                        Intrinsics.checkNotNullExpressionValue(strG, "toJson(...)");
                        dBHealthIndicatorStat.setTrendList(strG);
                        f2b.c("HealthIndicatorDetailStore", " stat:" + nk8.g(dBHealthIndicatorStat));
                        arrayList4.add(dBHealthIndicatorStat);
                    } else {
                        DBHealthIndicatorStat dBHealthIndicatorStat2 = (DBHealthIndicatorStat) listG.get(i);
                        dBHealthIndicatorStat2.setType(((DBIndicatorStat) CollectionsKt.last((List) list)).getType());
                        dBHealthIndicatorStat2.setBodySystem(((DBIndicatorStat) CollectionsKt.last((List) list)).getBodySystem());
                        dBHealthIndicatorStat2.setCategory(((DBIndicatorStat) CollectionsKt.last((List) list)).getCategory());
                        dBHealthIndicatorStat2.setExplain(((DBIndicatorStat) CollectionsKt.last((List) list)).getExplain());
                        jCurrentTimeMillis = j;
                        dBHealthIndicatorStat2.setDataUpdateTime(jCurrentTimeMillis);
                        List<IndicatorTrend> listD = nk8.d(dBHealthIndicatorStat2.getTrendList(), IndicatorTrend.class);
                        if (listD == null) {
                            listD = new ArrayList<>();
                        }
                        if (listD.isEmpty()) {
                            dBHealthIndicatorStat2.setState(((DBIndicatorStat) CollectionsKt.last((List) list)).getValueState());
                        } else {
                            if (((IndicatorTrend) CollectionsKt.last((List) listD)).getTime() <= ((DBIndicatorStat) CollectionsKt.last((List) list)).getDataCreatedTimestamp()) {
                                dBHealthIndicatorStat2.setState(((DBIndicatorStat) CollectionsKt.last((List) list)).getValueState());
                            }
                            ListIterator<DBIndicatorStat> listIterator = list.listIterator();
                            while (listIterator.hasNext()) {
                                DBIndicatorStat next = listIterator.next();
                                for (IndicatorTrend indicatorTrend2 : listD) {
                                    String str8 = str3;
                                    String str9 = str6;
                                    if (Intrinsics.areEqual(indicatorTrend2.getDocId(), next.getDocId())) {
                                        indicatorTrend2.setDocId(next.getDocId());
                                        lx8 lx8Var4 = lx8VarT;
                                        indicatorTrend2.setTime(next.getDataCreatedTimestamp());
                                        String uniformValue2 = next.getUniformValue();
                                        indicatorTrend2.setValue((uniformValue2 == null || uniformValue2.length() == 0) ? next.getValue() : next.getUniformValue());
                                        indicatorTrend2.setOriginalName(next.getName());
                                        indicatorTrend2.setOriginalValue(next.getValue());
                                        indicatorTrend2.setInstitute(next.getInstitute());
                                        indicatorTrend2.setRange(next.getRefer());
                                        indicatorTrend2.setValueState(next.getValueState());
                                        indicatorTrend2.setRemind(next.getRemind());
                                        String uniformUnit2 = next.getUniformUnit();
                                        indicatorTrend2.setUnit((uniformUnit2 == null || uniformUnit2.length() == 0) ? next.getUnit() : next.getUniformUnit());
                                        indicatorTrend2.setRiskRank(next.getRiskRank());
                                        indicatorTrend2.setUniform(next.isUniform());
                                        listIterator.remove();
                                        lx8VarT = lx8Var4;
                                        str3 = str8;
                                        str6 = str9;
                                    } else {
                                        str6 = str9;
                                        str3 = str8;
                                    }
                                }
                            }
                        }
                        str2 = str3;
                        str = str6;
                        lx8 lx8Var5 = lx8VarT;
                        Iterator<DBIndicatorStat> it2 = list.iterator();
                        while (it2.hasNext()) {
                            DBIndicatorStat next2 = it2.next();
                            IndicatorTrend indicatorTrend3 = new IndicatorTrend(null, 0L, null, null, null, null, null, 0, null, null, 0, false, 4095, null);
                            indicatorTrend3.setDocId(next2.getDocId());
                            Iterator<DBIndicatorStat> it3 = it2;
                            indicatorTrend3.setTime(next2.getDataCreatedTimestamp());
                            String uniformValue3 = next2.getUniformValue();
                            indicatorTrend3.setValue((uniformValue3 == null || uniformValue3.length() == 0) ? next2.getValue() : next2.getUniformValue());
                            indicatorTrend3.setOriginalName(next2.getName());
                            indicatorTrend3.setOriginalValue(next2.getValue());
                            indicatorTrend3.setInstitute(next2.getInstitute());
                            indicatorTrend3.setRange(next2.getRefer());
                            indicatorTrend3.setValueState(next2.getValueState());
                            indicatorTrend3.setRemind(next2.getRemind());
                            String uniformUnit3 = next2.getUniformUnit();
                            indicatorTrend3.setUnit((uniformUnit3 == null || uniformUnit3.length() == 0) ? next2.getUnit() : next2.getUniformUnit());
                            indicatorTrend3.setRiskRank(next2.getRiskRank());
                            indicatorTrend3.setUniform(next2.isUniform());
                            listD.add(indicatorTrend3);
                            it2 = it3;
                        }
                        if (!listD.isEmpty()) {
                            dBHealthIndicatorStat2.setDeleted(0);
                        }
                        dBHealthIndicatorStat2.setUniformValueType(p(listD));
                        String strG2 = nk8.g(CollectionsKt.sortedWith(listD, new b()));
                        Intrinsics.checkNotNullExpressionValue(strG2, "toJson(...)");
                        dBHealthIndicatorStat2.setTrendList(strG2);
                        dBHealthIndicatorStat2.setUpdated(1);
                        f2b.c("HealthIndicatorDetailStore", " stat:" + nk8.g(dBHealthIndicatorStat2));
                        arrayList4.add(dBHealthIndicatorStat2);
                        lx8Var = lx8Var5;
                    }
                    str6 = str;
                    lx8VarT = lx8Var;
                    str3 = str2;
                    i = 0;
                }
            }
        }
        lx8VarT.f(arrayList4);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v16, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r7v2, types: [java.util.AbstractMap, java.util.LinkedHashMap, java.util.Map] */
    /* JADX WARN: Type inference failed for: r7v3 */
    public final void o(List<DBIndicatorStat> dbDataList, String ssoid, boolean isFromDelete) {
        int i;
        LinkedHashMap linkedHashMap;
        boolean z;
        dx8 dx8Var = this;
        lx8 lx8VarT = dx8Var.c.T();
        List<DBIndicatorStat> list = dbDataList;
        if (list == null || list.isEmpty()) {
            wm4.d("HealthIndicatorDetailStore", "calculateAndInsertStat DBHealthIndicatorDetail list is null or empty!");
            return;
        }
        boolean z2 = true;
        int i2 = 0;
        ArrayList arrayList = null;
        if (Intrinsics.areEqual(ssoid, "example_user_0000")) {
            f2b.c("HealthIndicatorDetailStore", "calculateStatByDelete is example user , delete all data");
            List listG = lx8.g(lx8VarT, ssoid, null, null, null, null, 0, 30, null);
            if (listG != null) {
                List<DBHealthIndicatorStat> list2 = listG;
                ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
                for (DBHealthIndicatorStat dBHealthIndicatorStat : list2) {
                    dBHealthIndicatorStat.setDeleted(1);
                    dBHealthIndicatorStat.setBodySystem(null);
                    dBHealthIndicatorStat.setCategory(null);
                    dBHealthIndicatorStat.setType(null);
                    dBHealthIndicatorStat.setUniformValueType(null);
                    dBHealthIndicatorStat.setState(0);
                    dBHealthIndicatorStat.setAnalysis(null);
                    dBHealthIndicatorStat.setSuggestion(null);
                    dBHealthIndicatorStat.setGuessQuestions(null);
                    if (isFromDelete) {
                        dBHealthIndicatorStat.setTag(0);
                    }
                    dBHealthIndicatorStat.setExplain(null);
                    dBHealthIndicatorStat.setUpdated(0);
                    dBHealthIndicatorStat.setSyncStatus(1);
                    dBHealthIndicatorStat.setTrendList("");
                    dBHealthIndicatorStat.setDataUpdateTime(System.currentTimeMillis());
                    arrayList2.add(dBHealthIndicatorStat);
                }
                arrayList = arrayList2;
            }
            if (arrayList != null) {
                lx8VarT.b(arrayList);
                return;
            }
            return;
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (Object obj : dbDataList) {
            String uniformName = ((DBIndicatorStat) obj).getUniformName();
            Object arrayList3 = linkedHashMap2.get(uniformName);
            if (arrayList3 == null) {
                arrayList3 = new ArrayList();
                linkedHashMap2.put(uniformName, arrayList3);
            }
            ((List) arrayList3).add(obj);
        }
        f2b.c("HealthIndicatorDetailStore", " noUniform list : " + nk8.g(linkedHashMap2.get("")));
        List list3 = (List) linkedHashMap2.get("");
        if (list3 != null) {
            ArrayList arrayList4 = new ArrayList();
            for (Object obj2 : list3) {
                int i3 = i2;
                if (((DBIndicatorStat) obj2).getValueState() == 2) {
                    arrayList4.add(obj2);
                }
                i2 = i3;
            }
            i = i2;
            linkedHashMap = new LinkedHashMap();
            for (Object obj3 : arrayList4) {
                String name = ((DBIndicatorStat) obj3).getName();
                Object arrayList5 = linkedHashMap.get(name);
                if (arrayList5 == null) {
                    arrayList5 = new ArrayList();
                    linkedHashMap.put(name, arrayList5);
                }
                ((List) arrayList5).add(obj3);
            }
        } else {
            i = 0;
            linkedHashMap = null;
        }
        ?? linkedHashMap3 = new LinkedHashMap();
        for (Map.Entry entry : linkedHashMap2.entrySet()) {
            String str = (String) entry.getKey();
            if (((str == null || str.length() == 0) ? 1 : i) == 0) {
                linkedHashMap3.put(entry.getKey(), entry.getValue());
            }
        }
        if (linkedHashMap != null && !linkedHashMap.isEmpty()) {
            linkedHashMap3 = MapsKt.plus((Map) linkedHashMap3, linkedHashMap);
        }
        Map map = linkedHashMap3;
        ArrayList arrayList6 = new ArrayList();
        if (Intrinsics.areEqual(ssoid, "example_user_0000")) {
            f2b.c("HealthIndicatorDetailStore", "calculateStatByDelete is example user , delete all data");
            List listG2 = lx8.g(lx8VarT, ssoid, null, null, null, null, Integer.valueOf(i), 30, null);
            if (listG2 != null) {
                List<DBHealthIndicatorStat> list4 = listG2;
                ArrayList arrayList7 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list4, 10));
                for (DBHealthIndicatorStat dBHealthIndicatorStat2 : list4) {
                    dBHealthIndicatorStat2.setDeleted(1);
                    dBHealthIndicatorStat2.setBodySystem(null);
                    dBHealthIndicatorStat2.setCategory(null);
                    dBHealthIndicatorStat2.setType(null);
                    dBHealthIndicatorStat2.setUniformValueType(null);
                    int i4 = i;
                    dBHealthIndicatorStat2.setState(i4);
                    dBHealthIndicatorStat2.setAnalysis(null);
                    dBHealthIndicatorStat2.setSuggestion(null);
                    dBHealthIndicatorStat2.setGuessQuestions(null);
                    if (isFromDelete) {
                        dBHealthIndicatorStat2.setTag(i4);
                    }
                    dBHealthIndicatorStat2.setExplain(null);
                    dBHealthIndicatorStat2.setUpdated(i4);
                    dBHealthIndicatorStat2.setSyncStatus(1);
                    dBHealthIndicatorStat2.setTrendList("");
                    dBHealthIndicatorStat2.setDataUpdateTime(System.currentTimeMillis());
                    arrayList7.add(dBHealthIndicatorStat2);
                    i = 0;
                }
                arrayList = arrayList7;
            }
            if (arrayList != null) {
                lx8VarT.b(arrayList);
                return;
            }
            return;
        }
        for (String str2 : map.keySet()) {
            Object obj4 = map.get(str2);
            Intrinsics.checkNotNull(obj4);
            List<DBIndicatorStat> mutableList = CollectionsKt.toMutableList((Collection) obj4);
            dx8Var.s(mutableList);
            wm4.a("HealthIndicatorDetailStore", "calculateStatByDelete list after filterCanStatDataAndSort is " + nk8.g(mutableList));
            if (mutableList.isEmpty()) {
                wm4.d("HealthIndicatorDetailStore", "calculateStatByDelete valid data is null or empty!");
            } else {
                lx8 lx8Var = lx8VarT;
                List listG3 = lx8.g(lx8Var, ssoid, str2, null, null, null, 0, 28, null);
                lx8VarT = lx8Var;
                long jCurrentTimeMillis = System.currentTimeMillis();
                List list5 = listG3;
                if (list5 != null && !list5.isEmpty()) {
                    Intrinsics.checkNotNull(listG3);
                    Iterator it = listG3.iterator();
                    while (it.hasNext()) {
                        DBHealthIndicatorStat dBHealthIndicatorStat3 = (DBHealthIndicatorStat) it.next();
                        List listD = nk8.d(dBHealthIndicatorStat3.getTrendList(), IndicatorTrend.class);
                        if (listD == null) {
                            listD = new ArrayList();
                        }
                        ArrayList arrayList8 = new ArrayList();
                        for (Object obj5 : listD) {
                            Iterator it2 = it;
                            if (Intrinsics.areEqual(((IndicatorTrend) obj5).getDocId(), mutableList.get(0).getDocId())) {
                                arrayList8.add(obj5);
                            }
                            it = it2;
                        }
                        Iterator it3 = it;
                        if (listD.isEmpty() || listD.size() == arrayList8.size()) {
                            dBHealthIndicatorStat3.setDeleted(1);
                            dBHealthIndicatorStat3.setBodySystem(null);
                            dBHealthIndicatorStat3.setCategory(null);
                            dBHealthIndicatorStat3.setType(null);
                            dBHealthIndicatorStat3.setUniformValueType(null);
                            dBHealthIndicatorStat3.setState(0);
                            dBHealthIndicatorStat3.setAnalysis(null);
                            dBHealthIndicatorStat3.setSuggestion(null);
                            dBHealthIndicatorStat3.setGuessQuestions(null);
                            if (isFromDelete) {
                                dBHealthIndicatorStat3.setTag(0);
                            }
                            dBHealthIndicatorStat3.setExplain(null);
                            z = true;
                            dBHealthIndicatorStat3.setUpdated(1);
                            dBHealthIndicatorStat3.setTrendList("");
                            dBHealthIndicatorStat3.setDataUpdateTime(jCurrentTimeMillis);
                            arrayList6.add(dBHealthIndicatorStat3);
                        } else if (arrayList8.isEmpty()) {
                            z = true;
                        } else {
                            List mutableList2 = CollectionsKt.toMutableList((Collection) listD);
                            mutableList2.removeAll(arrayList8);
                            dBHealthIndicatorStat3.setState(((IndicatorTrend) CollectionsKt.last(mutableList2)).getValueState());
                            String strG = nk8.g(mutableList2);
                            Intrinsics.checkNotNullExpressionValue(strG, "toJson(...)");
                            dBHealthIndicatorStat3.setTrendList(strG);
                            dBHealthIndicatorStat3.setDataUpdateTime(jCurrentTimeMillis);
                            dBHealthIndicatorStat3.setUpdated(1);
                            arrayList6.add(dBHealthIndicatorStat3);
                            z = true;
                        }
                        it = it3;
                        z2 = z;
                    }
                }
                wm4.a("HealthIndicatorDetailStore", "calculateStatByDelete statList is " + nk8.g(listG3));
                z2 = z2;
                dx8Var = this;
            }
        }
        wm4.a("HealthIndicatorDetailStore", "calculateStatByDelete needDeleteList size " + arrayList6.size());
        if (arrayList6.isEmpty()) {
            return;
        }
        lx8VarT.b(arrayList6);
    }

    public final String p(List<IndicatorTrend> trendList) {
        boolean z;
        if (trendList.isEmpty()) {
            return null;
        }
        List<IndicatorTrend> list = trendList;
        boolean z2 = list instanceof Collection;
        boolean z3 = false;
        if (z2 && list.isEmpty()) {
            z = true;
        } else {
            for (IndicatorTrend indicatorTrend : list) {
                if (!indicatorTrend.isUniform() || !t(indicatorTrend.getOriginalValue())) {
                    z = false;
                    break;
                }
            }
            z = true;
        }
        if (!z2 || !list.isEmpty()) {
            Iterator<T> it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                IndicatorTrend indicatorTrend2 = (IndicatorTrend) it.next();
                if (indicatorTrend2.isUniform() && t(indicatorTrend2.getOriginalValue())) {
                    z3 = true;
                    break;
                }
            }
        }
        return z ? "number" : z3 ? "mix" : TypedValues.Custom.S_STRING;
    }

    public final boolean q(String ssoid, String docId, boolean isFromDelete) {
        List<DBIndicatorStat> listF = vw8.f(this.mHealthIndicatorDetailStoreDao, ssoid, docId, null, null, null, null, null, null, 252, null);
        if (l80.b(listF)) {
            return true;
        }
        Intrinsics.checkNotNull(listF);
        for (DBIndicatorStat dBIndicatorStat : listF) {
            dBIndicatorStat.setDeleted(1);
            dBIndicatorStat.setUpdated(1);
            wm4.a("HealthIndicatorDetailStore", "deleteIndicatorByDocId indicator is " + nk8.g(dBIndicatorStat));
        }
        if (this.mHealthIndicatorDetailStoreDao.e(listF) > 0) {
            o(listF, ssoid, isFromDelete);
            for (DBIndicatorStat dBIndicatorStat2 : listF) {
                dBIndicatorStat2.setBodySystem(null);
                dBIndicatorStat2.setCategory(null);
                dBIndicatorStat2.setOwner(null);
                dBIndicatorStat2.setName(null);
                dBIndicatorStat2.setInstitute(null);
                dBIndicatorStat2.setUniformName(null);
                dBIndicatorStat2.setValue(null);
                dBIndicatorStat2.setUniformValue(null);
                dBIndicatorStat2.setUnit(null);
                dBIndicatorStat2.setUniformUnit(null);
                dBIndicatorStat2.setRefer(null);
                dBIndicatorStat2.setUniformReferMan(null);
                dBIndicatorStat2.setUniformReferWoman(null);
                dBIndicatorStat2.setRemind(null);
                dBIndicatorStat2.setUniformRemind(null);
                dBIndicatorStat2.setValueState(0);
                dBIndicatorStat2.setRiskRank(0);
                dBIndicatorStat2.setDescription(null);
                dBIndicatorStat2.setExplain(null);
            }
            if (this.mHealthIndicatorDetailStoreDao.e(listF) > 0) {
                return true;
            }
        }
        return false;
    }

    public final void s(List<DBIndicatorStat> dbDataList) {
        CollectionsKt.sortWith(dbDataList, new d());
        ListIterator<DBIndicatorStat> listIterator = dbDataList.listIterator();
        while (listIterator.hasNext()) {
            DBIndicatorStat next = listIterator.next();
            if (!next.isUniform() || l80.a(next.getUniformName())) {
                if (next.getValueState() == 1) {
                    listIterator.remove();
                }
            }
        }
    }

    public final boolean t(String str) {
        if (str != null) {
            return new Regex("-?\\d+(\\.\\d+)?").matches(str);
        }
        return false;
    }
}
