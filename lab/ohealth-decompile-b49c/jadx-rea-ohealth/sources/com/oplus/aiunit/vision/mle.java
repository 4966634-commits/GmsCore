package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengineservice.db.table.phycialmental.DBPhysicalMentalStatus;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u001f2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001 B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\b\u001a\u00020\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ1\u0010\u000e\u001a\u0014\u0012\u0004\u0012\u00020\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00050\r2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u001d\u0010\u0013\u001a\u00020\u00122\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00020\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014JA\u0010\u0019\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u00022\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00020\u00102\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00020\u00052\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00020\u0005H\u0002¢\u0006\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001e\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001d¨\u0006!"}, d2 = {"Lcom/oplus/aiunit/vision/mle;", "Lcom/oplus/aiunit/vision/j8;", "Lcom/heytap/databaseengineservice/db/table/phycialmental/DBPhysicalMentalStatus;", "<init>", "()V", "", "list", "", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Ljava/util/List;)V", "", "startTime", "endTime", "Ljava/util/concurrent/ConcurrentHashMap;", CmcdData.STREAMING_FORMAT_HLS, "(JJ)Ljava/util/concurrent/ConcurrentHashMap;", "", "dbList", "", "c", "(Ljava/util/List;)Z", "insertData", "sameTimeOldDetailData", "insertList", "needMergeList", "g", "(Lcom/heytap/databaseengineservice/db/table/phycialmental/DBPhysicalMentalStatus;Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "Lcom/oplus/aiunit/vision/wke;", "e", "Lcom/oplus/aiunit/vision/wke;", "dao", "f", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class mle extends j8<DBPhysicalMentalStatus> {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final wke dao;

    public mle() {
        super(DBPhysicalMentalStatus.class);
        wke wkeVarM0 = this.c.m0();
        Intrinsics.checkNotNullExpressionValue(wkeVarM0, "physicalMentalDao(...)");
        this.dao = wkeVarM0;
    }

    private final ConcurrentHashMap<Long, List<DBPhysicalMentalStatus>> h(long startTime, long endTime) {
        wke wkeVar = this.dao;
        String ssoid = this.a;
        Intrinsics.checkNotNullExpressionValue(ssoid, "ssoid");
        List<DBPhysicalMentalStatus> listF = wkeVar.f(ssoid, startTime, endTime);
        ConcurrentHashMap<Long, List<DBPhysicalMentalStatus>> concurrentHashMap = new ConcurrentHashMap<>();
        for (DBPhysicalMentalStatus dBPhysicalMentalStatus : listF) {
            List<DBPhysicalMentalStatus> list = concurrentHashMap.get(Long.valueOf(dBPhysicalMentalStatus.getStartTimestamp()));
            if (list == null || list.isEmpty()) {
                concurrentHashMap.put(Long.valueOf(dBPhysicalMentalStatus.getStartTimestamp()), CollectionsKt.mutableListOf(dBPhysicalMentalStatus));
            } else {
                List<DBPhysicalMentalStatus> list2 = concurrentHashMap.get(Long.valueOf(dBPhysicalMentalStatus.getStartTimestamp()));
                if (list2 != null) {
                    list2.add(dBPhysicalMentalStatus);
                }
            }
        }
        return concurrentHashMap;
    }

    private final void i(List<DBPhysicalMentalStatus> list) {
        final Function2 function2 = new Function2() { // from class: com.oplus.aiunit.vision.kle
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return Integer.valueOf(mle.j((DBPhysicalMentalStatus) obj, (DBPhysicalMentalStatus) obj2));
            }
        };
        CollectionsKt.sortWith(list, new Comparator() { // from class: com.oplus.aiunit.vision.lle
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return mle.k(function2, obj, obj2);
            }
        });
        for (int size = list.size() - 1; -1 < size; size--) {
            if (size != 0 && list.get(size).getDisplay() == 1) {
                list.get(size).setDisplay(0);
                if (list.get(size).getSyncStatus() == 1) {
                    list.get(size).setSyncStatus(0);
                }
            } else if (size == 0 && list.get(size).getDisplay() == 0) {
                list.get(size).setDisplay(1);
                if (list.get(size).getSyncStatus() == 1) {
                    list.get(size).setSyncStatus(0);
                }
            }
        }
    }

    public static final int j(DBPhysicalMentalStatus dBPhysicalMentalStatus, DBPhysicalMentalStatus dBPhysicalMentalStatus2) {
        return dBPhysicalMentalStatus.getValue() != dBPhysicalMentalStatus2.getValue() ? Intrinsics.compare(dBPhysicalMentalStatus.getValue(), dBPhysicalMentalStatus2.getValue()) : Intrinsics.compare(dBPhysicalMentalStatus.getModifiedTimestamp(), dBPhysicalMentalStatus2.getModifiedTimestamp());
    }

    public static final int k(Function2 function2, Object obj, Object obj2) {
        return ((Number) function2.invoke(obj, obj2)).intValue();
    }

    @Override // com.oplus.aiunit.vision.j8
    public boolean c(@NotNull List<DBPhysicalMentalStatus> dbList) {
        boolean z;
        Intrinsics.checkNotNullParameter(dbList, "dbList");
        long startTimestamp = dbList.get(0).getStartTimestamp();
        long endTimestamp = dbList.get(0).getEndTimestamp();
        this.a = dbList.get(0).getSsoid();
        for (DBPhysicalMentalStatus dBPhysicalMentalStatus : dbList) {
            startTimestamp = RangesKt.coerceAtMost(dBPhysicalMentalStatus.getStartTimestamp(), startTimestamp);
            endTimestamp = RangesKt.coerceAtLeast(dBPhysicalMentalStatus.getEndTimestamp(), endTimestamp);
        }
        ConcurrentHashMap<Long, List<DBPhysicalMentalStatus>> concurrentHashMapH = h(startTimestamp, endTimestamp);
        List<DBPhysicalMentalStatus> arrayList = new ArrayList<>();
        Iterator<DBPhysicalMentalStatus> it = dbList.iterator();
        while (true) {
            boolean z2 = true;
            if (!it.hasNext()) {
                break;
            }
            DBPhysicalMentalStatus next = it.next();
            if (cgl.A(Integer.valueOf(next.getValue()))) {
                wm4.d("PhysicalMentalMerge", "merge value is out of range!, time: " + next.getStartTimestamp());
                q42.a.k().g("PhysicalMentalMerge", 1, 1);
                z = true;
            } else {
                z = false;
            }
            if (next.getStartTimestamp() <= 1420041600000L || next.getEndTimestamp() >= LocalDateTime.now().plusYears(1L).atZone(ZoneId.systemDefault()).toInstant().toEpochMilli()) {
                q42.a.k().g("PhysicalMentalMerge", 1, 2);
            } else {
                z2 = z;
            }
            if (!z2) {
                List<DBPhysicalMentalStatus> list = concurrentHashMapH.get(Long.valueOf(next.getStartTimestamp()));
                List<DBPhysicalMentalStatus> arrayList2 = new ArrayList<>();
                if (list == null) {
                    arrayList.add(next);
                } else {
                    g(next, list, arrayList, arrayList2);
                    if (!arrayList2.isEmpty()) {
                        i(arrayList2);
                        arrayList.addAll(arrayList2);
                    }
                }
            }
        }
        if (arrayList.isEmpty()) {
            return true;
        }
        return !this.dao.a(arrayList).isEmpty();
    }

    public final void g(DBPhysicalMentalStatus insertData, List<DBPhysicalMentalStatus> sameTimeOldDetailData, List<DBPhysicalMentalStatus> insertList, List<DBPhysicalMentalStatus> needMergeList) {
        boolean z = true;
        boolean z2 = true;
        for (DBPhysicalMentalStatus dBPhysicalMentalStatus : sameTimeOldDetailData) {
            if (dBPhysicalMentalStatus.getType() == insertData.getType()) {
                if (Intrinsics.areEqual(insertData.getDataClient(), dBPhysicalMentalStatus.getDataClient())) {
                    if (dBPhysicalMentalStatus.getValue() != insertData.getValue() && insertData.getSyncStatus() == 0) {
                        dBPhysicalMentalStatus.setValue(insertData.getValue());
                        if (dBPhysicalMentalStatus.getSyncStatus() > 0) {
                            dBPhysicalMentalStatus.setSyncStatus(0);
                        }
                    }
                    if (insertData.getSyncStatus() > 0) {
                        dBPhysicalMentalStatus.setSyncStatus(insertData.getSyncStatus());
                        dBPhysicalMentalStatus.setModifiedTimestamp(insertData.getModifiedTimestamp());
                    }
                    z2 = false;
                }
                needMergeList.add(dBPhysicalMentalStatus);
                z = false;
            }
        }
        if (z) {
            insertList.add(insertData);
        } else if (z2) {
            needMergeList.add(insertData);
        }
    }
}
