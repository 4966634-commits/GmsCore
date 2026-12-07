package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.model.sleepdaystat.SleepDayFrgData;
import com.heytap.databaseengine.model.sleepdaystat.SleepPiece;
import com.heytap.databaseengine.option.DataReadOption;
import com.heytap.databaseengineservice.db.table.sleepdaystat.DBSleepDayFrgData;
import com.heytap.sporthealth.blib.Consistents;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u001a2\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u001bB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\t\u001a\u00020\b2\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ!\u0010\r\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0018\u00010\u00062\u0006\u0010\f\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\r\u0010\u000eJ/\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00062\u000e\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00062\u0006\u0010\f\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0015\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0019\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018¨\u0006\u001c"}, d2 = {"Lcom/oplus/aiunit/vision/s3j;", "Lcom/oplus/aiunit/vision/e8k;", "Lcom/heytap/databaseengineservice/db/table/sleepdaystat/DBSleepDayFrgData;", "Lcom/heytap/databaseengine/model/sleepdaystat/SleepDayFrgData;", "<init>", "()V", "", "list", "", "c", "(Ljava/util/List;)I", "Lcom/heytap/databaseengine/option/DataReadOption;", "option", "k", "(Lcom/heytap/databaseengine/option/DataReadOption;)Ljava/util/List;", "dbList", "g", "(Ljava/util/List;Lcom/heytap/databaseengine/option/DataReadOption;)Ljava/util/List;", "Lcom/oplus/aiunit/vision/j0j;", "d", "Lcom/oplus/aiunit/vision/j0j;", "sleepDayFrgDao", "Lcom/oplus/aiunit/vision/i8j;", "e", "Lcom/oplus/aiunit/vision/i8j;", "sleepPieceStore", "f", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class s3j extends e8k<DBSleepDayFrgData, SleepDayFrgData> {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final j0j sleepDayFrgDao;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final i8j sleepPieceStore;

    public s3j() {
        j0j j0jVarY0 = this.c.y0();
        Intrinsics.checkNotNullExpressionValue(j0jVarY0, "sleepDayFrgDao(...)");
        this.sleepDayFrgDao = j0jVarY0;
        this.sleepPieceStore = new i8j();
    }

    @Override // com.oplus.aiunit.vision.e8k, com.oplus.aiunit.vision.bx9
    public int c(@NotNull List<SleepDayFrgData> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        if (list.isEmpty()) {
            wm4.d("SleepFrgDataStore", "save data list is null or empty!");
            return 0;
        }
        wm4.c("SleepFrgDataStore", "saveSportHealthData size is " + list.size());
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (SleepDayFrgData sleepDayFrgData : list) {
            arrayList2.addAll(sleepDayFrgData.getSleepUnitDataList());
            String ssoid = sleepDayFrgData.getSsoid();
            if (ssoid == null) {
                ssoid = "";
            }
            String deviceUniqueId = sleepDayFrgData.getDeviceUniqueId();
            if (deviceUniqueId == null) {
                deviceUniqueId = "";
            }
            arrayList.add(new DBSleepDayFrgData(ssoid, deviceUniqueId, sleepDayFrgData.getDate(), sleepDayFrgData.getSleepInTime(), sleepDayFrgData.getSleepOutTime(), sleepDayFrgData.getTotalSleepTime(), sleepDayFrgData.getTotalDeepSleepTime(), sleepDayFrgData.getTotalLightlySleepTime(), sleepDayFrgData.getTotalREMSleepTime(), sleepDayFrgData.getTotalWakeTime(), sleepDayFrgData.getWakeCount(), sleepDayFrgData.getDeviceType(), nk8.g(sleepDayFrgData.getSleepUnitDataList()), sleepDayFrgData.getSource()));
        }
        this.sleepPieceStore.c(arrayList2);
        return !this.sleepDayFrgDao.a(arrayList).isEmpty() ? 0 : 101001;
    }

    @Override // com.oplus.aiunit.vision.e8k
    @Nullable
    public List<SleepDayFrgData> g(@NotNull List<DBSleepDayFrgData> dbList, @NotNull DataReadOption option) {
        Intrinsics.checkNotNullParameter(dbList, "dbList");
        Intrinsics.checkNotNullParameter(option, "option");
        if (dbList.isEmpty()) {
            wm4.d("SleepFrgDataStore", "convertList dbList is null or empty!");
            return null;
        }
        wm4.b("SleepFrgDataStore", "convertList:" + dbList.size());
        ArrayList arrayList = new ArrayList();
        Iterator<DBSleepDayFrgData> it = dbList.iterator();
        while (it.hasNext()) {
            DBSleepDayFrgData next = it.next();
            if (next != null) {
                String ssoid = next.getSsoid();
                String deviceUniqueId = next.getDeviceUniqueId();
                int date = next.getDate();
                long sleepInTime = next.getSleepInTime();
                long sleepOutTime = next.getSleepOutTime();
                int totalSleepTime = next.getTotalSleepTime();
                int totalDeepSleepTime = next.getTotalDeepSleepTime();
                int totalLightlySleepTime = next.getTotalLightlySleepTime();
                int totalREMSleepTime = next.getTotalREMSleepTime();
                int totalWakeTime = next.getTotalWakeTime();
                int wakeCount = next.getWakeCount();
                Integer deviceType = next.getDeviceType();
                Iterator<DBSleepDayFrgData> it2 = it;
                List listD = nk8.d(next.getSleepUnitDataList(), SleepPiece.class);
                Intrinsics.checkNotNullExpressionValue(listD, "fromJsonToList(...)");
                arrayList.add(new SleepDayFrgData(ssoid, deviceUniqueId, date, sleepInTime, sleepOutTime, totalSleepTime, totalDeepSleepTime, totalLightlySleepTime, totalREMSleepTime, totalWakeTime, wakeCount, deviceType, listD, next.getSource()));
                it = it2;
            }
        }
        return arrayList;
    }

    @Override // com.oplus.aiunit.vision.e8k
    @Nullable
    public List<DBSleepDayFrgData> k(@NotNull DataReadOption option) {
        Intrinsics.checkNotNullParameter(option, "option");
        long startTime = option.getStartTime();
        long endTime = option.getEndTime();
        String ssoid = option.getSsoid();
        wm4.c("SleepFrgDataStore", "readSportHealthData: type is " + option.getDataTable() + ", interval: " + startTime + Consistents.SPLIT_DOS + endTime);
        StringBuilder sb = new StringBuilder();
        sb.append("readSportHealthData: who is ");
        sb.append(ssoid);
        wm4.a("SleepFrgDataStore", sb.toString());
        int i = h55.i(startTime);
        int i2 = h55.i(endTime);
        j0j j0jVar = this.sleepDayFrgDao;
        Intrinsics.checkNotNull(ssoid);
        return j0jVar.e(ssoid, i, i2);
    }
}
