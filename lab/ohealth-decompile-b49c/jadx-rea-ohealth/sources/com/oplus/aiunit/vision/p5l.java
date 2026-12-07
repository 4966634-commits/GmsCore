package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.model.SportHealthData;
import com.heytap.databaseengineservice.db.table.DBSleepIndex;
import com.heytap.databaseengineservice.db.table.newsleep.DBSleepHeartRateStat;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u00182\u00020\u0001:\u0001\fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\u00020\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0002¢\u0006\u0004\b\b\u0010\tJ%\u0010\f\u001a\u00020\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ%\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u000e2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0017\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\b\u0010\u0016¨\u0006\u0019"}, d2 = {"Lcom/oplus/aiunit/vision/p5l;", "Lcom/oplus/aiunit/vision/tck;", "<init>", "()V", "", "Lcom/heytap/databaseengine/model/SportHealthData;", "dbList", "", "c", "(Ljava/util/List;)V", "", "needUpdate", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/util/List;Z)V", "Lcom/heytap/databaseengineservice/db/table/DBSleepIndex;", "dbData", "", "Lcom/heytap/databaseengineservice/db/table/newsleep/DBSleepHeartRateStat;", "dataInsertList", "b", "(Lcom/heytap/databaseengineservice/db/table/DBSleepIndex;Ljava/util/List;)V", "Lcom/oplus/aiunit/vision/y3j;", "Lcom/oplus/aiunit/vision/y3j;", "dao", "d", "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class p5l extends tck {

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public y3j dao;

    public p5l() {
        y3j y3jVarB0 = this.b.B0();
        Intrinsics.checkNotNullExpressionValue(y3jVarB0, "sleepHeartRateStatDao(...)");
        this.dao = y3jVarB0;
    }

    private final synchronized void c(List<? extends SportHealthData> dbList) {
        try {
            wm4.c("StatSleepHeartRate", "stat start size:" + dbList.size());
            long jCurrentTimeMillis = System.currentTimeMillis();
            ArrayList arrayList = new ArrayList();
            for (SportHealthData sportHealthData : dbList) {
                Intrinsics.checkNotNull(sportHealthData, "null cannot be cast to non-null type com.heytap.databaseengineservice.db.table.DBSleepIndex");
                b((DBSleepIndex) sportHealthData, arrayList);
            }
            this.dao.a(arrayList);
            wm4.c("StatSleepHeartRate", "saveStat size:" + arrayList.size() + ", totalTime:" + (System.currentTimeMillis() - jCurrentTimeMillis));
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.oplus.aiunit.vision.vw9
    public void a(@NotNull List<? extends SportHealthData> dbList, boolean needUpdate) {
        Intrinsics.checkNotNullParameter(dbList, "dbList");
        c(dbList);
    }

    public final void b(DBSleepIndex dbData, List<DBSleepHeartRateStat> dataInsertList) {
        if (cgl.p(dbData.getSleepHeartRateRangeHigh())) {
            return;
        }
        long dataTimestamp = dbData.getDataTimestamp();
        y3j y3jVar = this.dao;
        String ssoid = dbData.getSsoid();
        Intrinsics.checkNotNullExpressionValue(ssoid, "getSsoid(...)");
        DBSleepHeartRateStat dBSleepHeartRateStatB = y3jVar.b(ssoid, dataTimestamp, dataTimestamp);
        if (dBSleepHeartRateStatB != null) {
            List<DBSleepIndex> listK = this.b.C0().k(dbData.getSsoid(), dataTimestamp, dataTimestamp);
            bq9 bq9VarB = q42.a.b();
            Intrinsics.checkNotNull(listK);
            dBSleepHeartRateStatB.setAvgSleepHeartRate(cgl.w(bq9VarB.b(listK).getAvgSleepHeartRate()));
            wm4.c("StatSleepHeartRate", "saveOneStat() stat data: time:" + dataTimestamp + ", max hr:" + dBSleepHeartRateStatB.getMaxHeartRate() + ", min hr:" + dBSleepHeartRateStatB.getMinHeartRate() + ", warning number:" + dBSleepHeartRateStatB.getWarningNumber() + ", sleep base hr:" + dBSleepHeartRateStatB.getAvgSleepHeartRate());
            if (dBSleepHeartRateStatB.getAvgSleepHeartRate() > dBSleepHeartRateStatB.getReasonableRangeHigh()) {
                dBSleepHeartRateStatB.setWarningNumber(1);
            }
            long modifiedTimestamp = dBSleepHeartRateStatB.getModifiedTimestamp();
            y3j y3jVar2 = this.dao;
            String ssoid2 = dbData.getSsoid();
            Intrinsics.checkNotNullExpressionValue(ssoid2, "getSsoid(...)");
            dBSleepHeartRateStatB.setModifiedTimestamp(RangesKt.coerceAtLeast(modifiedTimestamp, y3jVar2.c(ssoid2)));
            dBSleepHeartRateStatB.setDate(h55.i(dataTimestamp));
            dBSleepHeartRateStatB.setSyncStatus(dbData.getSyncStatus());
            dataInsertList.add(dBSleepHeartRateStatB);
        }
    }
}
