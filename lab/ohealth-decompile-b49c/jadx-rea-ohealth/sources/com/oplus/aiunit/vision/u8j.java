package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.model.SleepRRIntervalData;
import com.heytap.databaseengine.option.DataReadOption;
import com.heytap.databaseengineservice.db.table.DBSleepRRInterval;
import com.heytap.sporthealth.blib.Consistents;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000  2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001!B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\t\u001a\u00020\b2\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00062\u0006\u0010\f\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\r\u0010\u000eJ/\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00062\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00062\u0006\u0010\f\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\u0010\u0010\u0011JO\u0010\u001a\u001a*\u0012\u0004\u0012\u00020\u0012\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00180\u0017j\u0014\u0012\u0004\u0012\u00020\u0012\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u0018`\u00192\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001f\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001e¨\u0006\""}, d2 = {"Lcom/oplus/aiunit/vision/u8j;", "Lcom/oplus/aiunit/vision/e8k;", "Lcom/heytap/databaseengineservice/db/table/DBSleepRRInterval;", "Lcom/heytap/databaseengine/model/SleepRRInterval;", "<init>", "()V", "", "list", "", "c", "(Ljava/util/List;)I", "Lcom/heytap/databaseengine/option/DataReadOption;", "option", "k", "(Lcom/heytap/databaseengine/option/DataReadOption;)Ljava/util/List;", "dbList", "g", "(Ljava/util/List;Lcom/heytap/databaseengine/option/DataReadOption;)Ljava/util/List;", "", "ssoid", "", "startTime", "endTime", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "n", "(Ljava/lang/String;JJ)Ljava/util/HashMap;", "Lcom/oplus/aiunit/vision/l8j;", "d", "Lcom/oplus/aiunit/vision/l8j;", "dao", "e", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSleepRRIntervalStore.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SleepRRIntervalStore.kt\ncom/heytap/databaseengineservice/store/business/SleepRRIntervalStore\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,138:1\n1869#2,2:139\n1869#2,2:141\n*S KotlinDebug\n*F\n+ 1 SleepRRIntervalStore.kt\ncom/heytap/databaseengineservice/store/business/SleepRRIntervalStore\n*L\n80#1:139,2\n125#1:141,2\n*E\n"})
/* loaded from: classes8.dex */
public final class u8j extends e8k<DBSleepRRInterval, SleepRRIntervalData> {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final l8j dao;

    public u8j() {
        l8j l8jVarE0 = this.c.E0();
        Intrinsics.checkNotNullExpressionValue(l8jVarE0, "sleepRRIntervalDao(...)");
        this.dao = l8jVarE0;
    }

    @Override // com.oplus.aiunit.vision.e8k, com.oplus.aiunit.vision.bx9
    public int c(@Nullable List<SleepRRIntervalData> list) {
        List<SleepRRIntervalData> list2 = list;
        if (list2 == null || list2.isEmpty()) {
            wm4.d("SnoreOsaModelStore", "save data list is null or empty!");
            return 0;
        }
        wm4.c("SnoreOsaModelStore", "saveSportHealthData size is: " + list.size());
        ArrayList arrayList = new ArrayList();
        long dataCreatedTimestamp = list.get(0).getDataCreatedTimestamp();
        long dataCreatedTimestamp2 = list.get(0).getDataCreatedTimestamp();
        long jCoerceAtMost = dataCreatedTimestamp;
        long jCoerceAtLeast = dataCreatedTimestamp2;
        for (SleepRRIntervalData sleepRRIntervalData : list) {
            jCoerceAtMost = RangesKt.coerceAtMost(sleepRRIntervalData.getDataCreatedTimestamp(), jCoerceAtMost);
            jCoerceAtLeast = RangesKt.coerceAtLeast(sleepRRIntervalData.getDataCreatedTimestamp(), jCoerceAtLeast);
        }
        HashMap<String, List<DBSleepRRInterval>> mapN = n(list.get(0).getSsoid(), jCoerceAtMost, jCoerceAtLeast);
        for (SleepRRIntervalData sleepRRIntervalData2 : list) {
            if (mapN.get(sleepRRIntervalData2.getDataClient() + "_" + sleepRRIntervalData2.getDataCreatedTimestamp()) != null) {
                wm4.c("SnoreOsaModelStore", "saveSportHealthData data is invalid!");
            } else {
                arrayList.add(new DBSleepRRInterval(sleepRRIntervalData2.getSsoid(), sleepRRIntervalData2.getDataClient(), sleepRRIntervalData2.getDataCreatedTimestamp(), nk8.g(sleepRRIntervalData2.getDataList()), 0, 0L));
            }
        }
        return !this.dao.a(arrayList).isEmpty() ? 0 : 101001;
    }

    @Override // com.oplus.aiunit.vision.e8k
    @Nullable
    public List<SleepRRIntervalData> g(@Nullable List<DBSleepRRInterval> dbList, @NotNull DataReadOption option) {
        Intrinsics.checkNotNullParameter(option, "option");
        List<DBSleepRRInterval> list = dbList;
        if (list == null || list.isEmpty()) {
            wm4.d("SnoreOsaModelStore", "convertList dbList is null or empty!");
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (DBSleepRRInterval dBSleepRRInterval : dbList) {
            arrayList.add(new SleepRRIntervalData(dBSleepRRInterval.getSsoid(), dBSleepRRInterval.getDataClient(), dBSleepRRInterval.getDataCreatedTimestamp(), nk8.d(dBSleepRRInterval.getDataList(), Integer.class)));
        }
        wm4.c("SnoreOsaModelStore", "convertList size:" + arrayList.size());
        return arrayList;
    }

    @Override // com.oplus.aiunit.vision.e8k
    @Nullable
    public List<DBSleepRRInterval> k(@NotNull DataReadOption option) {
        Intrinsics.checkNotNullParameter(option, "option");
        long startTime = option.getStartTime();
        long endTime = option.getEndTime();
        String ssoid = option.getSsoid();
        wm4.c("SnoreOsaModelStore", "readSportHealthData: type is " + option.getReadHealthDataType() + ", interval: " + startTime + Consistents.SPLIT_DOS + endTime);
        StringBuilder sb = new StringBuilder();
        sb.append("readSportHealthData: who is ");
        sb.append(ssoid);
        wm4.a("SnoreOsaModelStore", sb.toString());
        int sortOrder = option.getSortOrder();
        int count = option.getCount();
        if (count > 0) {
            l8j l8jVar = this.dao;
            Intrinsics.checkNotNull(ssoid);
            return l8jVar.k(ssoid, startTime, endTime, sortOrder, count);
        }
        l8j l8jVar2 = this.dao;
        Intrinsics.checkNotNull(ssoid);
        return l8jVar2.j(ssoid, startTime, endTime, sortOrder);
    }

    public final HashMap<String, List<DBSleepRRInterval>> n(String ssoid, long startTime, long endTime) {
        List<DBSleepRRInterval> listF = this.dao.f(ssoid, startTime, endTime);
        HashMap<String, List<DBSleepRRInterval>> map = new HashMap<>();
        if (listF != null) {
            for (DBSleepRRInterval dBSleepRRInterval : listF) {
                List<DBSleepRRInterval> list = map.get(dBSleepRRInterval.getDataClient() + "_" + dBSleepRRInterval.getDataCreatedTimestamp());
                if (list == null) {
                    String str = dBSleepRRInterval.getDataClient() + "_" + dBSleepRRInterval.getDataCreatedTimestamp();
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(dBSleepRRInterval);
                    map.put(str, arrayList);
                } else {
                    list.add(dBSleepRRInterval);
                }
            }
        }
        return map;
    }
}
