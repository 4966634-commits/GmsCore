package com.oplus.aiunit.vision;

import androidx.camera.video.AudioStats;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.model.SportHealthData;
import com.heytap.databaseengineservice.db.table.bloodsugar.DBBloodSugarStat;
import com.heytap.databaseengineservice.db.table.bloodsugar.DBBloodSugarWarning;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u00172\u00020\u0001:\u0001\fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\n\u001a\u00020\t2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000bJ%\u0010\f\u001a\u00020\t2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\f\u0010\u000bJ\u001f\u0010\u000f\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0013\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u0012R\u0016\u0010\u0016\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015¨\u0006\u0018"}, d2 = {"Lcom/oplus/aiunit/vision/x4l;", "Lcom/oplus/aiunit/vision/tck;", "<init>", "()V", "", "Lcom/heytap/databaseengine/model/SportHealthData;", "dbDataList", "", "needUpdate", "", "c", "(Ljava/util/List;Z)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/heytap/databaseengineservice/db/table/bloodsugar/DBBloodSugarWarning;", "dbData", "b", "(Lcom/heytap/databaseengineservice/db/table/bloodsugar/DBBloodSugarWarning;Z)V", "Lcom/oplus/aiunit/vision/jw1;", "Lcom/oplus/aiunit/vision/jw1;", "dao", "d", "Z", "sendBroadcast", "e", "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class x4l extends tck {

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public jw1 dao;

    /* renamed from: d, reason: from kotlin metadata */
    public boolean sendBroadcast;

    public x4l() {
        jw1 jw1VarT = this.b.t();
        Intrinsics.checkNotNullExpressionValue(jw1VarT, "bloodSugarWarningDao(...)");
        this.dao = jw1VarT;
    }

    private final synchronized void c(List<? extends SportHealthData> dbDataList, boolean needUpdate) {
        try {
            wm4.c("StatBloodSugarWarning", "stat start size:" + dbDataList.size());
            long jCurrentTimeMillis = System.currentTimeMillis();
            HashMap map = new HashMap();
            for (SportHealthData sportHealthData : dbDataList) {
                Intrinsics.checkNotNull(sportHealthData, "null cannot be cast to non-null type com.heytap.databaseengineservice.db.table.bloodsugar.DBBloodSugarWarning");
                DBBloodSugarWarning dBBloodSugarWarning = (DBBloodSugarWarning) sportHealthData;
                map.put(Integer.valueOf(h55.i(dBBloodSugarWarning.getTimestamp())), dBBloodSugarWarning);
            }
            this.sendBroadcast = false;
            Iterator it = map.values().iterator();
            while (it.hasNext()) {
                b((DBBloodSugarWarning) it.next(), needUpdate);
            }
            if (this.sendBroadcast) {
                wm4.c("StatBloodSugarWarning", "statDay today data stat changed!");
                z12.e(this.a, 18);
            }
            wm4.c("StatBloodSugarWarning", "Stat saveStat size:" + dbDataList.size() + ", totalTime:" + (System.currentTimeMillis() - jCurrentTimeMillis));
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.oplus.aiunit.vision.vw9
    public void a(@NotNull List<? extends SportHealthData> dbDataList, boolean needUpdate) {
        Intrinsics.checkNotNullParameter(dbDataList, "dbDataList");
        c(dbDataList, needUpdate);
    }

    public final void b(DBBloodSugarWarning dbData, boolean needUpdate) {
        String ssoid = dbData.getSsoid();
        long jR = h55.r(dbData.getTimestamp());
        long jL = h55.l(dbData.getTimestamp());
        int i = h55.i(jL);
        String strS = h55.s(null);
        List<DBBloodSugarWarning> listD = this.dao.d(ssoid, jR, jL);
        List<DBBloodSugarWarning> list = listD;
        if (list == null || list.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        DBBloodSugarStat dBBloodSugarStat = new DBBloodSugarStat(null, null, null, 0, null, null, null, null, 0, 0, 0, 0, 0, AudioStats.AUDIO_AMPLITUDE_NONE, AudioStats.AUDIO_AMPLITUDE_NONE, 0, 0L, 0, 0L, 524287, null);
        dBBloodSugarStat.setSsoid(dbData.getSsoid());
        dBBloodSugarStat.setDataClient(dbData.getDataClient());
        dBBloodSugarStat.setClientModel(dbData.getClientModel());
        dBBloodSugarStat.setDate(i);
        Intrinsics.checkNotNull(strS);
        dBBloodSugarStat.setTimezone(strS);
        dBBloodSugarStat.setWarningCounts(listD.size());
        dBBloodSugarStat.setSyncStatus(0);
        arrayList.add(dBBloodSugarStat);
        uck.b(1059).a(arrayList, needUpdate);
        if (i == h55.i(System.currentTimeMillis())) {
            this.sendBroadcast = true;
        }
    }
}
