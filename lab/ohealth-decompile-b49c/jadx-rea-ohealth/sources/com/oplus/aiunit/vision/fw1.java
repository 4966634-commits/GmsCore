package com.oplus.aiunit.vision;

import androidx.camera.video.AudioStats;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.model.SportHealthData;
import com.heytap.databaseengineservice.db.table.bloodsugar.DBBloodSugarStat;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u00192\u00020\u0001:\u0001\nB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\n\u001a\u00020\t2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u000f\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000f\u0010\u0010J-\u0010\u0014\u001a\u0004\u0018\u00010\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\u0010\u0013\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u000e\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0014\u0010\u0015R\u0016\u0010\u0018\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0017¨\u0006\u001a"}, d2 = {"Lcom/oplus/aiunit/vision/fw1;", "Lcom/oplus/aiunit/vision/tck;", "<init>", "()V", "", "Lcom/heytap/databaseengine/model/SportHealthData;", "dbList", "", "needUpdate", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/util/List;Z)V", "Lcom/heytap/databaseengineservice/db/table/bloodsugar/DBBloodSugarStat;", "dbStat", "update", "c", "(Lcom/heytap/databaseengineservice/db/table/bloodsugar/DBBloodSugarStat;Z)V", "", "oldData", "newData", "b", "(Ljava/lang/Double;Ljava/lang/Double;Z)Ljava/lang/Double;", "Lcom/oplus/aiunit/vision/pv1;", "Lcom/oplus/aiunit/vision/pv1;", "dao", "d", "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class fw1 extends tck {

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public pv1 dao;

    public fw1() {
        pv1 pv1VarS = this.b.s();
        Intrinsics.checkNotNullExpressionValue(pv1VarS, "bloodSugarStatDao(...)");
        this.dao = pv1VarS;
    }

    @Override // com.oplus.aiunit.vision.vw9
    public void a(@NotNull List<? extends SportHealthData> dbList, boolean needUpdate) {
        Intrinsics.checkNotNullParameter(dbList, "dbList");
        for (SportHealthData sportHealthData : dbList) {
            Intrinsics.checkNotNull(sportHealthData, "null cannot be cast to non-null type com.heytap.databaseengineservice.db.table.bloodsugar.DBBloodSugarStat");
            c((DBBloodSugarStat) sportHealthData, needUpdate);
        }
    }

    public final Double b(Double oldData, Double newData, boolean update) {
        return (!cgl.d(newData) || update) ? newData : oldData;
    }

    public final synchronized void c(DBBloodSugarStat dbStat, boolean update) {
        try {
            String ssoid = dbStat.getSsoid();
            int date = dbStat.getDate();
            wm4.c("BloodSugarStatProcess", "insertOrUpdate() stat data: date:" + date + ", max:" + dbStat.getMax() + ", min:" + dbStat.getMin() + ", np:" + dbStat.getNormalPercent() + ", achieve:" + dbStat.getGoalAchieved() + ", avg:" + dbStat.getAverage() + ", highCounts:" + dbStat.getHighCounts() + ", normalCounts:" + dbStat.getNormalCounts() + ", lowCounts:" + dbStat.getLowCounts());
            DBBloodSugarStat dBBloodSugarStatM = this.dao.m(ssoid, date);
            if (dBBloodSugarStatM != null) {
                wm4.c("BloodSugarStatProcess", "insertOrUpdate() old stat data: date:" + date + ", max:" + dBBloodSugarStatM.getMax() + ", min:" + dBBloodSugarStatM.getMin() + ", np:" + dBBloodSugarStatM.getNormalPercent() + ", achieve:" + dBBloodSugarStatM.getGoalAchieved() + ", avg:" + dBBloodSugarStatM.getAverage() + ", highCounts:" + dBBloodSugarStatM.getHighCounts() + ", normalCounts:" + dBBloodSugarStatM.getNormalCounts() + ", lowCounts:" + dBBloodSugarStatM.getLowCounts());
                dBBloodSugarStatM.setMax(b(dBBloodSugarStatM.getMax(), dbStat.getMax(), update));
                dBBloodSugarStatM.setMin(b(dBBloodSugarStatM.getMin(), dbStat.getMin(), update));
                dBBloodSugarStatM.setAverage(b(dBBloodSugarStatM.getAverage(), dbStat.getAverage(), update));
                dBBloodSugarStatM.setWarningCounts(RangesKt.coerceAtLeast(dbStat.getWarningCounts(), dBBloodSugarStatM.getWarningCounts()));
                if (!cgl.d(dbStat.getMax())) {
                    dBBloodSugarStatM.setHighCounts(RangesKt.coerceAtLeast(dbStat.getHighCounts(), 0));
                    dBBloodSugarStatM.setNormalCounts(RangesKt.coerceAtLeast(dbStat.getNormalCounts(), 0));
                    dBBloodSugarStatM.setLowCounts(RangesKt.coerceAtLeast(dbStat.getLowCounts(), 0));
                    dBBloodSugarStatM.setNormalPercent(dbStat.getNormalPercent());
                }
                dBBloodSugarStatM.setLowThreshold(dbStat.getLowThreshold() > AudioStats.AUDIO_AMPLITUDE_NONE ? dbStat.getLowThreshold() : dBBloodSugarStatM.getLowThreshold());
                dBBloodSugarStatM.setHighThreshold(dbStat.getHighThreshold() > AudioStats.AUDIO_AMPLITUDE_NONE ? dbStat.getHighThreshold() : dBBloodSugarStatM.getHighThreshold());
                if (dbStat.getMax() != null) {
                    dBBloodSugarStatM.setGoalAchieved(dbStat.getGoalAchieved());
                }
                dBBloodSugarStatM.setDeviceActiveTime(RangesKt.coerceAtLeast(dbStat.getDeviceActiveTime(), dBBloodSugarStatM.getDeviceActiveTime()));
                dBBloodSugarStatM.setModifiedTimestamp(RangesKt.coerceAtLeast(dbStat.getModifiedTimestamp(), dBBloodSugarStatM.getModifiedTimestamp()));
                if (update || dbStat.getSyncStatus() == 0) {
                    dBBloodSugarStatM.setSyncStatus(0);
                    wm4.c("BloodSugarStatProcess", "insertOrUpdate() old data need to push to cloud!, date = " + date);
                }
                this.dao.n(dBBloodSugarStatM);
            } else {
                wm4.c("BloodSugarStatProcess", " insertOrUpdate() insert result = " + this.dao.p(dbStat) + ", date = " + date);
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
