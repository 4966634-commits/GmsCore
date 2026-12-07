package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.model.sleepdaystat.SleepPiece;
import com.heytap.databaseengine.option.DataReadOption;
import com.heytap.databaseengineservice.db.table.sleepdaystat.SleepMainData;
import com.heytap.sporthealth.blib.Consistents;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u001b2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u001cB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\t\u001a\u00020\b2\u000e\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ!\u0010\u000e\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0018\u00010\r2\u0006\u0010\f\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\u000e\u0010\u000fJ/\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\r2\u000e\u0010\u0010\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0016\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\u001a\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019¨\u0006\u001d"}, d2 = {"Lcom/oplus/aiunit/vision/z6j;", "Lcom/oplus/aiunit/vision/e8k;", "Lcom/heytap/databaseengineservice/db/table/sleepdaystat/DBSleepMainData;", "Lcom/heytap/databaseengine/model/sleepdaystat/SleepMainData;", "<init>", "()V", "", "list", "", "c", "(Ljava/util/List;)I", "Lcom/heytap/databaseengine/option/DataReadOption;", "option", "", "k", "(Lcom/heytap/databaseengine/option/DataReadOption;)Ljava/util/List;", "dbList", "g", "(Ljava/util/List;Lcom/heytap/databaseengine/option/DataReadOption;)Ljava/util/List;", "Lcom/oplus/aiunit/vision/c1j;", "d", "Lcom/oplus/aiunit/vision/c1j;", "sleepDayMainDao", "Lcom/oplus/aiunit/vision/i8j;", "e", "Lcom/oplus/aiunit/vision/i8j;", "sleepPieceStore", "f", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class z6j extends e8k<SleepMainData, com.heytap.databaseengine.model.sleepdaystat.SleepMainData> {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final c1j sleepDayMainDao;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final i8j sleepPieceStore;

    public z6j() {
        c1j c1jVarZ0 = this.c.z0();
        Intrinsics.checkNotNullExpressionValue(c1jVarZ0, "sleepDayMainDao(...)");
        this.sleepDayMainDao = c1jVarZ0;
        this.sleepPieceStore = new i8j();
    }

    @Override // com.oplus.aiunit.vision.e8k, com.oplus.aiunit.vision.bx9
    public int c(@NotNull List<com.heytap.databaseengine.model.sleepdaystat.SleepMainData> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        if (list.isEmpty()) {
            wm4.d("SleepMainDataStore", "save data list is null or empty!");
            return 0;
        }
        wm4.c("SleepMainDataStore", "saveSportHealthData size is " + list.size());
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (com.heytap.databaseengine.model.sleepdaystat.SleepMainData sleepMainData : list) {
            if (sleepMainData != null) {
                arrayList2.addAll(sleepMainData.getSleepUnitDataList());
                String ssoid = sleepMainData.getSsoid();
                if (ssoid == null) {
                    ssoid = "";
                }
                String deviceUniqueId = sleepMainData.getDeviceUniqueId();
                if (deviceUniqueId == null) {
                    deviceUniqueId = "";
                }
                arrayList.add(new SleepMainData(ssoid, deviceUniqueId, sleepMainData.getDate(), sleepMainData.getSleep3HoursBeforeTime(), sleepMainData.getSleepInTime(), sleepMainData.getSleepOutTime(), sleepMainData.getSleepInTimeMinutesOffset(), sleepMainData.getSleepOutTimeMinutesOffset(), sleepMainData.getTotalSleepTime(), sleepMainData.getTotalDeepSleepTime(), sleepMainData.getTotalLightlySleepTime(), sleepMainData.getTotalREMSleepTime(), sleepMainData.getTotalWakeTime(), sleepMainData.getWakeCount(), nk8.g(sleepMainData.getSleepUnitDataList()), sleepMainData.getSource()));
            }
        }
        this.sleepPieceStore.c(arrayList2);
        List<Long> listA = this.sleepDayMainDao.a(arrayList);
        Intrinsics.checkNotNull(listA);
        return !listA.isEmpty() ? 0 : 101001;
    }

    @Override // com.oplus.aiunit.vision.e8k
    @Nullable
    public List<com.heytap.databaseengine.model.sleepdaystat.SleepMainData> g(@NotNull List<SleepMainData> dbList, @NotNull DataReadOption option) {
        Intrinsics.checkNotNullParameter(dbList, "dbList");
        Intrinsics.checkNotNullParameter(option, "option");
        if (dbList.isEmpty()) {
            wm4.d("SleepMainDataStore", "convertList dbList is null or empty!");
            return null;
        }
        wm4.b("SleepMainDataStore", "convertList: " + dbList.size());
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        Iterator<SleepMainData> it = dbList.iterator();
        while (it.hasNext()) {
            SleepMainData next = it.next();
            if (next != null) {
                String ssoid = next.getSsoid();
                String deviceUniqueId = next.getDeviceUniqueId();
                int date = next.getDate();
                long sleep3HoursBeforeTime = next.getSleep3HoursBeforeTime();
                long sleepInTime = next.getSleepInTime();
                long sleepOutTime = next.getSleepOutTime();
                long sleepInTimeMinutesOffset = next.getSleepInTimeMinutesOffset();
                long sleepOutTimeMinutesOffset = next.getSleepOutTimeMinutesOffset();
                int totalSleepTime = next.getTotalSleepTime();
                int totalDeepSleepTime = next.getTotalDeepSleepTime();
                int totalLightlySleepTime = next.getTotalLightlySleepTime();
                int totalREMSleepTime = next.getTotalREMSleepTime();
                int totalWakeTime = next.getTotalWakeTime();
                int wakeCount = next.getWakeCount();
                Iterator<SleepMainData> it2 = it;
                List listD = nk8.d(next.getSleepUnitDataList(), SleepPiece.class);
                Intrinsics.checkNotNullExpressionValue(listD, "fromJsonToList(...)");
                copyOnWriteArrayList.add(new com.heytap.databaseengine.model.sleepdaystat.SleepMainData(ssoid, deviceUniqueId, date, sleep3HoursBeforeTime, sleepInTime, sleepOutTime, sleepInTimeMinutesOffset, sleepOutTimeMinutesOffset, totalSleepTime, totalDeepSleepTime, totalLightlySleepTime, totalREMSleepTime, totalWakeTime, wakeCount, listD, next.getSource()));
                it = it2;
            }
        }
        return copyOnWriteArrayList;
    }

    @Override // com.oplus.aiunit.vision.e8k
    @Nullable
    public List<SleepMainData> k(@NotNull DataReadOption option) {
        Intrinsics.checkNotNullParameter(option, "option");
        long startTime = option.getStartTime();
        long endTime = option.getEndTime();
        String ssoid = option.getSsoid();
        wm4.c("SleepMainDataStore", "readSportHealthData: type is " + option.getDataTable() + ", interval: " + startTime + Consistents.SPLIT_DOS + endTime);
        StringBuilder sb = new StringBuilder();
        sb.append("readSportHealthData: who is ");
        sb.append(ssoid);
        wm4.a("SleepMainDataStore", sb.toString());
        int i = h55.i(startTime);
        int i2 = h55.i(endTime);
        c1j c1jVar = this.sleepDayMainDao;
        Intrinsics.checkNotNull(ssoid);
        return c1jVar.e(ssoid, i, i2);
    }
}
