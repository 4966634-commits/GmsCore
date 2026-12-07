package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengineservice.db.table.menstrualcycle.DBMenstrualCycle;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u001e2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u001fB\u0007¢\u0006\u0004\b\u0003\u0010\u0004JG\u0010\f\u001a*\u0012\u0004\u0012\u00020\t\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\n0\bj\u0014\u0012\u0004\u0012\u00020\t\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\n`\u000b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0011\u001a\u00020\u00102\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J+\u0010\u0016\u001a\u00020\u00152\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00020\n2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00020\nH\u0002¢\u0006\u0004\b\u0016\u0010\u0017J+\u0010\u0019\u001a\u00020\u00152\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00020\n2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00020\nH\u0002¢\u0006\u0004\b\u0019\u0010\u0017R\u0016\u0010\u001d\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c¨\u0006 "}, d2 = {"Lcom/oplus/aiunit/vision/xwb;", "Lcom/oplus/aiunit/vision/j8;", "Lcom/heytap/databaseengineservice/db/table/menstrualcycle/DBMenstrualCycle;", "<init>", "()V", "", "startTime", "endTime", "Ljava/util/HashMap;", "", "", "Lkotlin/collections/HashMap;", "g", "(JJ)Ljava/util/HashMap;", "", "dbList", "", "c", "(Ljava/util/List;)Z", "stopList", "insertList", "", CmcdData.STREAMING_FORMAT_HLS, "(Ljava/util/List;Ljava/util/List;)V", "validList", "k", "Lcom/oplus/aiunit/vision/gvb;", "e", "Lcom/oplus/aiunit/vision/gvb;", "dao", "f", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMenstrualCycleMerge.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MenstrualCycleMerge.kt\ncom/heytap/databaseengineservice/store/merge/MenstrualCycleMerge\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,183:1\n1869#2,2:184\n1021#2,2:186\n1869#2,2:188\n1869#2,2:190\n1869#2,2:192\n1869#2,2:194\n*S KotlinDebug\n*F\n+ 1 MenstrualCycleMerge.kt\ncom/heytap/databaseengineservice/store/merge/MenstrualCycleMerge\n*L\n48#1:184,2\n69#1:186,2\n72#1:188,2\n83#1:190,2\n94#1:192,2\n174#1:194,2\n*E\n"})
/* loaded from: classes8.dex */
public final class xwb extends j8<DBMenstrualCycle> {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public gvb dao;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareByDescending$1\n+ 2 MenstrualCycleMerge.kt\ncom/heytap/databaseengineservice/store/merge/MenstrualCycleMerge\n*L\n1#1,328:1\n69#2:329\n*E\n"})
    public static final class b<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return ComparisonsKt.compareValues(Long.valueOf(((DBMenstrualCycle) t2).getUpdateTimestamp()), Long.valueOf(((DBMenstrualCycle) t).getUpdateTimestamp()));
        }
    }

    public xwb() {
        super(DBMenstrualCycle.class);
        gvb gvbVarF0 = this.c.f0();
        Intrinsics.checkNotNullExpressionValue(gvbVarF0, "menstrualCycleDao(...)");
        this.dao = gvbVarF0;
    }

    private final HashMap<String, List<DBMenstrualCycle>> g(long startTime, long endTime) {
        gvb gvbVar = this.dao;
        String ssoid = this.a;
        Intrinsics.checkNotNullExpressionValue(ssoid, "ssoid");
        List<DBMenstrualCycle> listP = gvbVar.p(ssoid, startTime, endTime);
        List<DBMenstrualCycle> list = listP;
        if (list == null || list.isEmpty()) {
            wm4.c("MenstrualCycleMerge", "db query list is null or empty");
            return new HashMap<>();
        }
        HashMap<String, List<DBMenstrualCycle>> map = new HashMap<>();
        for (DBMenstrualCycle dBMenstrualCycle : listP) {
            List<DBMenstrualCycle> list2 = map.get(dBMenstrualCycle.getStartTimestamp() + "_" + dBMenstrualCycle.getEndTimestamp());
            if (list2 == null || list2.isEmpty()) {
                map.put(dBMenstrualCycle.getStartTimestamp() + "_" + dBMenstrualCycle.getEndTimestamp(), CollectionsKt.mutableListOf(dBMenstrualCycle));
            } else {
                List<DBMenstrualCycle> list3 = map.get(dBMenstrualCycle.getStartTimestamp() + "_" + dBMenstrualCycle.getEndTimestamp());
                if (list3 != null) {
                    list3.add(dBMenstrualCycle);
                }
            }
        }
        return map;
    }

    public static final int i(DBMenstrualCycle dBMenstrualCycle, DBMenstrualCycle dBMenstrualCycle2) {
        return (dBMenstrualCycle.getStopType() == dBMenstrualCycle2.getStopType() || dBMenstrualCycle.getDisplay() == 2 || dBMenstrualCycle2.getDisplay() == 2) ? Intrinsics.compare(dBMenstrualCycle2.getUpdateTimestamp(), dBMenstrualCycle.getUpdateTimestamp()) : Intrinsics.compare(dBMenstrualCycle2.getStopType(), dBMenstrualCycle.getStopType());
    }

    public static final int j(Function2 function2, Object obj, Object obj2) {
        return ((Number) function2.invoke(obj, obj2)).intValue();
    }

    @Override // com.oplus.aiunit.vision.j8
    public boolean c(@Nullable List<DBMenstrualCycle> dbList) {
        boolean z;
        List<DBMenstrualCycle> list;
        List<DBMenstrualCycle> list2 = dbList;
        if (list2 == null || list2.isEmpty()) {
            wm4.c("MenstrualCycleMerge", "insert data is null or empty");
            return true;
        }
        this.a = dbList.get(0).getSsoid();
        for (DBMenstrualCycle dBMenstrualCycle : dbList) {
            wm4.c("MenstrualCycleMerge", "merge detail insert data, start time:" + dBMenstrualCycle.getStartTimestamp() + ", end time:" + dBMenstrualCycle.getEndTimestamp() + ", display:" + dBMenstrualCycle.getDisplay() + ", stop type:" + dBMenstrualCycle.getStopType() + ", update time:" + dBMenstrualCycle.getUpdateTimestamp() + ", client model:" + dBMenstrualCycle.getClientModel());
            HashMap<String, List<DBMenstrualCycle>> mapG = g(dBMenstrualCycle.getStartTimestamp(), dBMenstrualCycle.getEndTimestamp());
            StringBuilder sb = new StringBuilder();
            sb.append("old data:");
            sb.append(mapG);
            wm4.a("MenstrualCycleMerge", sb.toString());
            ArrayList<DBMenstrualCycle> arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            Set<String> setKeySet = mapG.keySet();
            Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
            for (String str : setKeySet) {
                long startTimestamp = dBMenstrualCycle.getStartTimestamp();
                Intrinsics.checkNotNull(str);
                if (startTimestamp <= Long.parseLong((String) StringsKt.split$default((CharSequence) str, new String[]{"_"}, false, 0, 6, (Object) null).get(1)) && Long.parseLong((String) StringsKt.split$default((CharSequence) str, new String[]{"_"}, false, 0, 6, (Object) null).get(0)) <= dBMenstrualCycle.getEndTimestamp() && (list = mapG.get(str)) != null) {
                    arrayList.addAll(list);
                }
            }
            if (arrayList.isEmpty()) {
                arrayList2.add(dBMenstrualCycle);
                if (!arrayList2.isEmpty()) {
                    wm4.c("MenstrualCycleMerge", "insert save data to db");
                    this.dao.a(arrayList2).isEmpty();
                }
            } else {
                arrayList.add(dBMenstrualCycle);
                if (arrayList.size() > 1) {
                    CollectionsKt.sortWith(arrayList, new b());
                }
                ArrayList<DBMenstrualCycle> arrayList3 = new ArrayList();
                ArrayList<DBMenstrualCycle> arrayList4 = new ArrayList();
                for (DBMenstrualCycle dBMenstrualCycle2 : arrayList) {
                    if (dBMenstrualCycle2.getStopType() == 0) {
                        arrayList3.add(dBMenstrualCycle2);
                    } else {
                        arrayList4.add(dBMenstrualCycle2);
                    }
                }
                if (arrayList3.isEmpty() || arrayList4.isEmpty()) {
                    z = false;
                    if (arrayList3.isEmpty()) {
                        h(arrayList4, arrayList2);
                    } else {
                        k(arrayList3, arrayList2);
                    }
                } else if (arrayList3.get(0).getUpdateTimestamp() > arrayList4.get(0).getUpdateTimestamp()) {
                    for (DBMenstrualCycle dBMenstrualCycle3 : arrayList4) {
                        if (dBMenstrualCycle3.getDisplay() == 1) {
                            dBMenstrualCycle3.setDisplay(0);
                            dBMenstrualCycle3.setSyncStatus(0);
                        }
                        arrayList2.add(dBMenstrualCycle3);
                    }
                    k(arrayList3, arrayList2);
                } else {
                    for (DBMenstrualCycle dBMenstrualCycle4 : arrayList3) {
                        if (dBMenstrualCycle4.getDisplay() == 1) {
                            dBMenstrualCycle4.setDisplay(0);
                            dBMenstrualCycle4.setSyncStatus(0);
                        }
                        arrayList2.add(dBMenstrualCycle4);
                    }
                    z = false;
                    h(arrayList4, arrayList2);
                }
            }
        }
        return true;
    }

    public final void h(List<DBMenstrualCycle> stopList, List<DBMenstrualCycle> insertList) {
        if (stopList.get(0).getDisplay() != 2) {
            final Function2 function2 = new Function2() { // from class: com.oplus.aiunit.vision.vwb
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return Integer.valueOf(xwb.i((DBMenstrualCycle) obj, (DBMenstrualCycle) obj2));
                }
            };
            CollectionsKt.sortWith(stopList, new Comparator() { // from class: com.oplus.aiunit.vision.wwb
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return xwb.j(function2, obj, obj2);
                }
            });
        }
        k(stopList, insertList);
    }

    public final void k(List<DBMenstrualCycle> validList, List<DBMenstrualCycle> insertList) {
        for (int size = validList.size() - 1; -1 < size; size--) {
            if (size == 0) {
                if (validList.get(size).getDisplay() == 0) {
                    validList.get(size).setDisplay(1);
                    validList.get(size).setSyncStatus(0);
                }
                insertList.add(validList.get(size));
            } else if ((!Intrinsics.areEqual(validList.get(size).getDataClient(), validList.get(0).getDataClient()) || validList.get(size).getStartTimestamp() != validList.get(0).getStartTimestamp() || validList.get(size).getEndTimestamp() != validList.get(0).getEndTimestamp()) && validList.get(size).getDisplay() == 1) {
                validList.get(size).setDisplay(0);
                validList.get(size).setSyncStatus(0);
                insertList.add(validList.get(size));
            }
        }
        if (insertList.isEmpty()) {
            return;
        }
        wm4.c("MenstrualCycleMerge", "update save data to db");
        this.dao.a(insertList).isEmpty();
    }
}
