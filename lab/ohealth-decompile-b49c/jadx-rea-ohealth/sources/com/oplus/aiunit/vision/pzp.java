package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.model.SportHealthData;
import com.heytap.databaseengineservice.db.table.wristtemperature.DBWristTemperatureStat;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u001c2\u00020\u0001:\u0001\u000fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ%\u0010\u000f\u001a\u00020\u000e2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0014\u0010\u0015R\u0016\u0010\u0018\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\u0017R\u0016\u0010\u001b\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a¨\u0006\u001d"}, d2 = {"Lcom/oplus/aiunit/vision/pzp;", "Lcom/oplus/aiunit/vision/tck;", "<init>", "()V", "", "new", "old", "c", "(II)I", "", "Lcom/heytap/databaseengine/model/SportHealthData;", "dbList", "", "needUpdate", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/util/List;Z)V", "Lcom/heytap/databaseengineservice/db/table/wristtemperature/DBWristTemperatureStat;", "dbStat", "update", "b", "(Lcom/heytap/databaseengineservice/db/table/wristtemperature/DBWristTemperatureStat;Z)V", "Lcom/oplus/aiunit/vision/wyp;", "Lcom/oplus/aiunit/vision/wyp;", "dao", "d", "Z", "sendBroadcast", "e", "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class pzp extends tck {

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public wyp dao;

    /* renamed from: d, reason: from kotlin metadata */
    public boolean sendBroadcast;

    public pzp() {
        wyp wypVarN1 = this.b.n1();
        Intrinsics.checkNotNullExpressionValue(wypVarN1, "wristTemperatureStatDao(...)");
        this.dao = wypVarN1;
    }

    private final int c(int i, int old) {
        return i > 0 ? i : old;
    }

    @Override // com.oplus.aiunit.vision.vw9
    public void a(@NotNull List<? extends SportHealthData> dbList, boolean needUpdate) {
        Intrinsics.checkNotNullParameter(dbList, "dbList");
        this.sendBroadcast = false;
        for (SportHealthData sportHealthData : dbList) {
            Intrinsics.checkNotNull(sportHealthData, "null cannot be cast to non-null type com.heytap.databaseengineservice.db.table.wristtemperature.DBWristTemperatureStat");
            b((DBWristTemperatureStat) sportHealthData, needUpdate);
        }
        if (this.sendBroadcast) {
            wm4.c("StatWristTemperature", "statDay today wristTemperature stat changed!");
            z12.e(this.a, 19);
        }
    }

    public final synchronized void b(DBWristTemperatureStat dbStat, boolean update) {
        try {
            String ssoid = dbStat.getSsoid();
            int date = dbStat.getDate();
            wm4.c("StatWristTemperature", "insertOrUpdate() stat data: date:" + date + ", max:" + dbStat.getMax() + ", min:" + dbStat.getMin() + ", avg:" + dbStat.getWristTemperature() + ", confidence:" + dbStat.getConfidence() + ", dayBaseValue:" + dbStat.getDayBaseLineWristTemperature() + ", symptoms:" + dbStat.getSymptoms() + ", actions:" + dbStat.getActions());
            DBWristTemperatureStat dBWristTemperatureStatM = this.dao.m(ssoid, date);
            if (dBWristTemperatureStatM != null) {
                wm4.c("StatWristTemperature", "insertOrUpdate() old stat data: date:" + date + ", max:" + dBWristTemperatureStatM.getMax() + ", min:" + dBWristTemperatureStatM.getMin() + ", avg:" + dBWristTemperatureStatM.getWristTemperature() + ", confidence:" + dBWristTemperatureStatM.getConfidence() + ", dayBaseValue:" + dBWristTemperatureStatM.getDayBaseLineWristTemperature() + ", symptoms:" + dBWristTemperatureStatM.getSymptoms() + ", actions:" + dBWristTemperatureStatM.getActions());
                dBWristTemperatureStatM.setMin(c(dbStat.getMin(), dBWristTemperatureStatM.getMin()));
                dBWristTemperatureStatM.setMax(c(dbStat.getMax(), dBWristTemperatureStatM.getMax()));
                dBWristTemperatureStatM.setConfidence(c(dbStat.getConfidence(), dBWristTemperatureStatM.getConfidence()));
                dBWristTemperatureStatM.setDayBaseLineWristTemperature(c(dbStat.getDayBaseLineWristTemperature(), dBWristTemperatureStatM.getDayBaseLineWristTemperature()));
                dBWristTemperatureStatM.setWristTemperature(c(dbStat.getWristTemperature(), dBWristTemperatureStatM.getWristTemperature()));
                if (dbStat.getUpdateTimestamp() > dBWristTemperatureStatM.getUpdateTimestamp()) {
                    dBWristTemperatureStatM.setSymptoms(dbStat.getSymptoms() != 255 ? dbStat.getSymptoms() : dBWristTemperatureStatM.getSymptoms());
                    dBWristTemperatureStatM.setActions(dbStat.getActions() != 255 ? dbStat.getActions() : dBWristTemperatureStatM.getActions());
                }
                dBWristTemperatureStatM.setUpdateTimestamp(RangesKt.coerceAtLeast(dbStat.getUpdateTimestamp(), dBWristTemperatureStatM.getUpdateTimestamp()));
                dBWristTemperatureStatM.setModifiedTimestamp(RangesKt.coerceAtLeast(dbStat.getModifiedTimestamp(), dBWristTemperatureStatM.getModifiedTimestamp()));
                if (update || dbStat.getSyncStatus() == 0) {
                    dBWristTemperatureStatM.setSyncStatus(0);
                    wm4.c("StatWristTemperature", "insertOrUpdate() old data need to push to cloud!, date = " + date);
                }
                this.dao.j(dBWristTemperatureStatM);
            } else {
                wm4.c("StatWristTemperature", " insertOrUpdate() insert result = " + this.dao.q(dbStat) + ", date = " + date);
            }
            if (date == h55.i(System.currentTimeMillis())) {
                this.sendBroadcast = true;
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
