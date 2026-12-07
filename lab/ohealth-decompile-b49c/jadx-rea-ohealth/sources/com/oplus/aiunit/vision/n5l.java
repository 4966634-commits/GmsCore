package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.model.SportHealthData;
import com.heytap.databaseengineservice.db.table.phycialmental.DBPhysicalMentalStat;
import com.heytap.databaseengineservice.db.table.phycialmental.DBPhysicalMentalStatus;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u00142\u00020\u0001:\u0001\fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\n\u001a\u00020\t2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000bJ%\u0010\f\u001a\u00020\t2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\f\u0010\u000bJ\u001f\u0010\u000f\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0013\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u0012¨\u0006\u0015"}, d2 = {"Lcom/oplus/aiunit/vision/n5l;", "Lcom/oplus/aiunit/vision/tck;", "<init>", "()V", "", "Lcom/heytap/databaseengine/model/SportHealthData;", "dbList", "", "needUpdate", "", "c", "(Ljava/util/List;Z)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/heytap/databaseengineservice/db/table/phycialmental/DBPhysicalMentalStatus;", "dbData", "b", "(Lcom/heytap/databaseengineservice/db/table/phycialmental/DBPhysicalMentalStatus;Z)V", "Lcom/oplus/aiunit/vision/yle;", "Lcom/oplus/aiunit/vision/yle;", "dao", "d", "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class n5l extends tck {

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public yle dao;

    public n5l() {
        yle yleVarN0 = this.b.n0();
        Intrinsics.checkNotNullExpressionValue(yleVarN0, "physicalMentalStatDao(...)");
        this.dao = yleVarN0;
    }

    private final synchronized void c(List<? extends SportHealthData> dbList, boolean needUpdate) {
        try {
            wm4.c("StatPhysicalMental", "stat start size:" + dbList.size());
            long jCurrentTimeMillis = System.currentTimeMillis();
            HashMap map = new HashMap();
            for (SportHealthData sportHealthData : dbList) {
                Intrinsics.checkNotNull(sportHealthData, "null cannot be cast to non-null type com.heytap.databaseengineservice.db.table.phycialmental.DBPhysicalMentalStatus");
                DBPhysicalMentalStatus dBPhysicalMentalStatus = (DBPhysicalMentalStatus) sportHealthData;
                map.put(Integer.valueOf(h55.i(dBPhysicalMentalStatus.getStartTimestamp())), dBPhysicalMentalStatus);
            }
            Iterator it = map.values().iterator();
            while (it.hasNext()) {
                b((DBPhysicalMentalStatus) it.next(), needUpdate);
            }
            wm4.c("StatPhysicalMental", "saveStat size:" + dbList.size() + ", totalTime:" + (System.currentTimeMillis() - jCurrentTimeMillis));
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.oplus.aiunit.vision.vw9
    public void a(@NotNull List<? extends SportHealthData> dbList, boolean needUpdate) {
        Intrinsics.checkNotNullParameter(dbList, "dbList");
        c(dbList, needUpdate);
    }

    public final void b(DBPhysicalMentalStatus dbData, boolean needUpdate) {
        String ssoid = dbData.getSsoid();
        long jR = h55.r(dbData.getStartTimestamp());
        long jL = h55.l(dbData.getEndTimestamp());
        int i = h55.i(jL);
        String strB = e4l.b(4, 0, DBPhysicalMentalStatus.TABLE_NAME);
        yle yleVar = this.dao;
        Intrinsics.checkNotNull(strB);
        DBPhysicalMentalStat dBPhysicalMentalStatL = yleVar.l(ssoid, i, jR, jL, strB);
        if (dBPhysicalMentalStatL != null) {
            int avgStress = dBPhysicalMentalStatL.getAvgStress();
            if (1 <= avgStress && avgStress < 25) {
                dBPhysicalMentalStatL.setStressState(1);
            } else if (25 <= avgStress && avgStress < 50) {
                dBPhysicalMentalStatL.setStressState(2);
            } else if (50 <= avgStress && avgStress < 75) {
                dBPhysicalMentalStatL.setStressState(3);
            } else if (75 <= avgStress && avgStress < 101) {
                dBPhysicalMentalStatL.setStressState(4);
            }
            wm4.c("StatPhysicalMental", "saveOneStat() stat data: " + dBPhysicalMentalStatL);
            dBPhysicalMentalStatL.setSyncStatus(dbData.getSyncStatus());
            if (dbData.getSyncStatus() == 0) {
                vw9 vw9VarB = uck.b(1074);
                Intrinsics.checkNotNull(vw9VarB, "null cannot be cast to non-null type com.heytap.databaseengineservice.store.stat.PhysicalMentalStatProcess");
                ((mme) vw9VarB).d(CollectionsKt.listOf(dBPhysicalMentalStatL), needUpdate, true);
            } else {
                vw9 vw9VarB2 = uck.b(1074);
                Intrinsics.checkNotNull(vw9VarB2, "null cannot be cast to non-null type com.heytap.databaseengineservice.store.stat.PhysicalMentalStatProcess");
                ((mme) vw9VarB2).a(CollectionsKt.listOf(dBPhysicalMentalStatL), needUpdate);
            }
        }
    }
}
