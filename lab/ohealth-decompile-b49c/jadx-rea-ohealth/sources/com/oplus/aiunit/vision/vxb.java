package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengineservice.db.table.menstrualcycle.DBMenstrualCycleSymptom;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.function.Predicate;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u00172\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0018B\u0007¢\u0006\u0004\b\u0003\u0010\u0004JG\u0010\f\u001a*\u0012\u0004\u0012\u00020\t\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\n0\bj\u0014\u0012\u0004\u0012\u00020\t\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\n`\u000b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0011\u001a\u00020\u00102\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0016\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015¨\u0006\u0019"}, d2 = {"Lcom/oplus/aiunit/vision/vxb;", "Lcom/oplus/aiunit/vision/j8;", "Lcom/heytap/databaseengineservice/db/table/menstrualcycle/DBMenstrualCycleSymptom;", "<init>", "()V", "", "startTime", "endTime", "Ljava/util/HashMap;", "", "", "Lkotlin/collections/HashMap;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(JJ)Ljava/util/HashMap;", "", "dbList", "", "c", "(Ljava/util/List;)Z", "Lcom/oplus/aiunit/vision/fxb;", "e", "Lcom/oplus/aiunit/vision/fxb;", "dao", "f", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMenstrualCycleSymptomMerge.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MenstrualCycleSymptomMerge.kt\ncom/heytap/databaseengineservice/store/merge/MenstrualCycleSymptomMerge\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,117:1\n1021#2,2:118\n1869#2,2:120\n*S KotlinDebug\n*F\n+ 1 MenstrualCycleSymptomMerge.kt\ncom/heytap/databaseengineservice/store/merge/MenstrualCycleSymptomMerge\n*L\n66#1:118,2\n106#1:120,2\n*E\n"})
/* loaded from: classes8.dex */
public final class vxb extends j8<DBMenstrualCycleSymptom> {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public fxb dao;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareByDescending$1\n+ 2 MenstrualCycleSymptomMerge.kt\ncom/heytap/databaseengineservice/store/merge/MenstrualCycleSymptomMerge\n*L\n1#1,328:1\n66#2:329\n*E\n"})
    public static final class b<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return ComparisonsKt.compareValues(Long.valueOf(((DBMenstrualCycleSymptom) t2).getUpdateTimestamp()), Long.valueOf(((DBMenstrualCycleSymptom) t).getUpdateTimestamp()));
        }
    }

    public vxb() {
        super(DBMenstrualCycleSymptom.class);
        fxb fxbVarG0 = this.c.g0();
        Intrinsics.checkNotNullExpressionValue(fxbVarG0, "menstrualCycleSymptomDao(...)");
        this.dao = fxbVarG0;
    }

    public static final boolean g(DBMenstrualCycleSymptom dBMenstrualCycleSymptom, DBMenstrualCycleSymptom it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getUpdateTimestamp() == dBMenstrualCycleSymptom.getUpdateTimestamp();
    }

    public static final boolean h(Function1 function1, Object obj) {
        return ((Boolean) function1.invoke(obj)).booleanValue();
    }

    private final HashMap<String, List<DBMenstrualCycleSymptom>> i(long startTime, long endTime) {
        fxb fxbVar = this.dao;
        String ssoid = this.a;
        Intrinsics.checkNotNullExpressionValue(ssoid, "ssoid");
        List<DBMenstrualCycleSymptom> listF = fxbVar.f(ssoid, startTime, endTime);
        List<DBMenstrualCycleSymptom> list = listF;
        if (list == null || list.isEmpty()) {
            wm4.c("MenstrualCycleSymptomMerge", "db query list is null or empty");
            return new HashMap<>();
        }
        long dataCreatedTimestamp = listF.get(0).getDataCreatedTimestamp();
        int type = listF.get(0).getType();
        HashMap<String, List<DBMenstrualCycleSymptom>> map = new HashMap<>();
        ArrayList arrayList = new ArrayList();
        for (DBMenstrualCycleSymptom dBMenstrualCycleSymptom : listF) {
            if (dBMenstrualCycleSymptom.getDataCreatedTimestamp() != dataCreatedTimestamp || dBMenstrualCycleSymptom.getType() != type) {
                ArrayList arrayList2 = new ArrayList();
                dataCreatedTimestamp = dBMenstrualCycleSymptom.getDataCreatedTimestamp();
                arrayList = arrayList2;
                type = dBMenstrualCycleSymptom.getType();
            }
            arrayList.add(dBMenstrualCycleSymptom);
            map.put(dataCreatedTimestamp + "_" + type, arrayList);
        }
        return map;
    }

    @Override // com.oplus.aiunit.vision.j8
    public boolean c(@Nullable List<DBMenstrualCycleSymptom> dbList) {
        List<DBMenstrualCycleSymptom> list = dbList;
        if (list == null || list.isEmpty()) {
            wm4.c("MenstrualCycleSymptomMerge", "insert data is null or empty");
            return true;
        }
        long startTimestamp = dbList.get(0).getStartTimestamp();
        long endTimestamp = dbList.get(0).getEndTimestamp();
        this.a = dbList.get(0).getSsoid();
        for (DBMenstrualCycleSymptom dBMenstrualCycleSymptom : dbList) {
            startTimestamp = RangesKt.coerceAtMost(dBMenstrualCycleSymptom.getStartTimestamp(), startTimestamp);
            endTimestamp = RangesKt.coerceAtLeast(dBMenstrualCycleSymptom.getStartTimestamp(), endTimestamp);
        }
        HashMap<String, List<DBMenstrualCycleSymptom>> mapI = i(startTimestamp, endTimestamp);
        ArrayList arrayList = new ArrayList();
        for (final DBMenstrualCycleSymptom dBMenstrualCycleSymptom2 : dbList) {
            wm4.c("MenstrualCycleSymptomMerge", "merge detail insert data, data time:" + dBMenstrualCycleSymptom2.getDataCreatedTimestamp() + ", type:" + dBMenstrualCycleSymptom2.getType() + ", display:" + dBMenstrualCycleSymptom2.getDisplay() + ", value:" + dBMenstrualCycleSymptom2.getValue() + ", update time:" + dBMenstrualCycleSymptom2.getUpdateTimestamp() + ", client model:" + dBMenstrualCycleSymptom2.getClientModel());
            long dataCreatedTimestamp = dBMenstrualCycleSymptom2.getDataCreatedTimestamp();
            int type = dBMenstrualCycleSymptom2.getType();
            StringBuilder sb = new StringBuilder();
            sb.append(dataCreatedTimestamp);
            sb.append("_");
            sb.append(type);
            List<DBMenstrualCycleSymptom> list2 = mapI.get(sb.toString());
            StringBuilder sb2 = new StringBuilder();
            sb2.append("sameData:");
            sb2.append(list2);
            wm4.c("MenstrualCycleSymptomMerge", sb2.toString());
            if (list2 == null) {
                arrayList.add(dBMenstrualCycleSymptom2);
            } else {
                final Function1 function1 = new Function1() { // from class: com.oplus.aiunit.vision.txb
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Boolean.valueOf(vxb.g(dBMenstrualCycleSymptom2, (DBMenstrualCycleSymptom) obj));
                    }
                };
                list2.removeIf(new Predicate() { // from class: com.oplus.aiunit.vision.uxb
                    @Override // java.util.function.Predicate
                    public final boolean test(Object obj) {
                        return vxb.h(function1, obj);
                    }
                });
                list2.add(dBMenstrualCycleSymptom2);
                if (list2.size() > 1) {
                    CollectionsKt.sortWith(list2, new b());
                }
                int size = list2.size();
                for (int i = 0; i < size; i++) {
                    if (i == 0) {
                        if (list2.get(i).getDisplay() != 1) {
                            list2.get(i).setDisplay(1);
                            list2.get(i).setSyncStatus(0);
                        }
                        arrayList.add(list2.get(i));
                    } else if (!Intrinsics.areEqual(list2.get(i).getDataClient(), list2.get(0).getDataClient())) {
                        if (list2.get(i).getDisplay() == 1) {
                            list2.get(i).setDisplay(0);
                            list2.get(i).setSyncStatus(0);
                        }
                        arrayList.add(list2.get(i));
                    }
                }
            }
        }
        if (arrayList.isEmpty()) {
            return true;
        }
        wm4.c("MenstrualCycleSymptomMerge", "save data to db, size:" + arrayList.size());
        return !this.dao.a(arrayList).isEmpty();
    }
}
