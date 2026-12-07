package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.model.SportHealthData;
import com.heytap.databaseengineservice.db.table.wristtemperature.DBWristTemperature;
import com.heytap.databaseengineservice.db.table.wristtemperature.DBWristTemperatureStat;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u00142\u00020\u0001:\u0001\fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\n\u001a\u00020\t2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000bJ%\u0010\f\u001a\u00020\t2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\f\u0010\u000bJ\u001f\u0010\u000f\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0013\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u0012¨\u0006\u0015"}, d2 = {"Lcom/oplus/aiunit/vision/u5l;", "Lcom/oplus/aiunit/vision/tck;", "<init>", "()V", "", "Lcom/heytap/databaseengine/model/SportHealthData;", "dbList", "", "needUpdate", "", "c", "(Ljava/util/List;Z)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/heytap/databaseengineservice/db/table/wristtemperature/DBWristTemperature;", "dbData", "b", "(Lcom/heytap/databaseengineservice/db/table/wristtemperature/DBWristTemperature;Z)V", "Lcom/oplus/aiunit/vision/wyp;", "Lcom/oplus/aiunit/vision/wyp;", "dao", "d", "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class u5l extends tck {

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public wyp dao;

    public u5l() {
        wyp wypVarN1 = this.b.n1();
        Intrinsics.checkNotNullExpressionValue(wypVarN1, "wristTemperatureStatDao(...)");
        this.dao = wypVarN1;
    }

    private final synchronized void c(List<? extends SportHealthData> dbList, boolean needUpdate) {
        try {
            wm4.c("StatWristTemperature", "stat start size:" + dbList.size());
            long jCurrentTimeMillis = System.currentTimeMillis();
            HashMap map = new HashMap();
            for (SportHealthData sportHealthData : dbList) {
                Intrinsics.checkNotNull(sportHealthData, "null cannot be cast to non-null type com.heytap.databaseengineservice.db.table.wristtemperature.DBWristTemperature");
                DBWristTemperature dBWristTemperature = (DBWristTemperature) sportHealthData;
                map.put(Integer.valueOf(h55.i(h55.p(dBWristTemperature.getStartTimestamp()))), dBWristTemperature);
            }
            Iterator it = map.values().iterator();
            while (it.hasNext()) {
                b((DBWristTemperature) it.next(), needUpdate);
            }
            wm4.c("StatWristTemperature", "saveStat size:" + dbList.size() + ", totalTime:" + (System.currentTimeMillis() - jCurrentTimeMillis));
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.oplus.aiunit.vision.vw9
    public void a(@NotNull List<? extends SportHealthData> dbList, boolean needUpdate) {
        Intrinsics.checkNotNullParameter(dbList, "dbList");
        c(dbList, needUpdate);
    }

    public final void b(DBWristTemperature dbData, boolean needUpdate) {
        String ssoid = dbData.getSsoid();
        long jQ = h55.q(dbData.getStartTimestamp());
        long jP = h55.p(dbData.getEndTimestamp());
        int i = h55.i(jP);
        String strS = h55.s(null);
        String strB = e4l.b(4, 0, DBWristTemperature.TABLE_NAME);
        wyp wypVar = this.dao;
        Intrinsics.checkNotNull(strS);
        Intrinsics.checkNotNull(strB);
        DBWristTemperatureStat dBWristTemperatureStatE = wypVar.e(ssoid, i, strS, jQ, jP, strB);
        if (dBWristTemperatureStatE != null) {
            wm4.c("StatWristTemperature", "saveOneStat() stat data: date:" + i + ", max:" + dBWristTemperatureStatE.getMax() + ", min:" + dBWristTemperatureStatE.getMin() + ", wristTemperature:" + dBWristTemperatureStatE.getWristTemperature() + ", dayBaseValue:" + dBWristTemperatureStatE.getDayBaseLineWristTemperature() + ", confidence:" + dBWristTemperatureStatE.getConfidence() + ", symptoms:" + dBWristTemperatureStatE.getSymptoms() + ", actions:" + dBWristTemperatureStatE.getActions());
            dBWristTemperatureStatE.setSyncStatus(dbData.getSyncStatus());
            uck.b(1064).a(CollectionsKt.listOf(dBWristTemperatureStatE), needUpdate);
        }
    }
}
