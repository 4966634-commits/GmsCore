package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.model.SportHealthData;
import com.heytap.databaseengineservice.db.table.sunshine.DBSunshineStat;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u00182\u00020\u0001:\u0001\nB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\n\u001a\u00020\t2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u000f\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0014\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0017\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u0019"}, d2 = {"Lcom/oplus/aiunit/vision/iwl;", "Lcom/oplus/aiunit/vision/tck;", "<init>", "()V", "", "Lcom/heytap/databaseengine/model/SportHealthData;", "dbList", "", "needUpdate", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/util/List;Z)V", "Lcom/heytap/databaseengineservice/db/table/sunshine/DBSunshineStat;", "dbStat", "update", "b", "(Lcom/heytap/databaseengineservice/db/table/sunshine/DBSunshineStat;Z)V", "Lcom/oplus/aiunit/vision/uvl;", "c", "Lcom/oplus/aiunit/vision/uvl;", "dao", "d", "Z", "sendBroadcast", "e", "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSunshineStatProcess.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SunshineStatProcess.kt\ncom/heytap/databaseengineservice/store/stat/SunshineStatProcess\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,85:1\n1869#2,2:86\n*S KotlinDebug\n*F\n+ 1 SunshineStatProcess.kt\ncom/heytap/databaseengineservice/store/stat/SunshineStatProcess\n*L\n54#1:86,2\n*E\n"})
/* loaded from: classes8.dex */
public final class iwl extends tck {

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public uvl dao;

    /* renamed from: d, reason: from kotlin metadata */
    public boolean sendBroadcast;

    public iwl() {
        uvl uvlVarX0 = this.b.X0();
        Intrinsics.checkNotNullExpressionValue(uvlVarX0, "sunshineStatDao(...)");
        this.dao = uvlVarX0;
    }

    @Override // com.oplus.aiunit.vision.vw9
    public void a(@NotNull List<? extends SportHealthData> dbList, boolean needUpdate) {
        Intrinsics.checkNotNullParameter(dbList, "dbList");
        this.sendBroadcast = false;
        for (SportHealthData sportHealthData : dbList) {
            Intrinsics.checkNotNull(sportHealthData, "null cannot be cast to non-null type com.heytap.databaseengineservice.db.table.sunshine.DBSunshineStat");
            b((DBSunshineStat) sportHealthData, needUpdate);
        }
        if (this.sendBroadcast) {
            wm4.c("SunshineStatProcess", "statDay today sunshine stat changed!");
            z12.e(this.a, 27);
        }
    }

    public final synchronized void b(DBSunshineStat dbStat, boolean update) {
        try {
            String ssoid = dbStat.getSsoid();
            int date = dbStat.getDate();
            wm4.c("SunshineStatProcess", "insertOrUpdate() stat data: " + dbStat);
            List<DBSunshineStat> listI = this.dao.i(ssoid, date);
            ArrayList arrayList = new ArrayList();
            boolean z = false;
            for (DBSunshineStat dBSunshineStat : listI) {
                if (Intrinsics.areEqual(dBSunshineStat.getDataClient(), dbStat.getDataClient())) {
                    wm4.c("SunshineStatProcess", "insertOrUpdate() old stat data: " + dBSunshineStat);
                    DBSunshineStat dBSunshineStatCopy$default = DBSunshineStat.copy$default(dBSunshineStat, null, null, null, 0, 0, 0, 0, 0, 0L, 0, 0, 0, 0, 0, 0L, 32767, null);
                    dBSunshineStat.setTotalDuration(RangesKt.coerceAtLeast(dBSunshineStat.getTotalDuration(), dbStat.getTotalDuration()));
                    dBSunshineStat.setVitaminD(RangesKt.coerceAtLeast(dBSunshineStat.getVitaminD(), dbStat.getVitaminD()));
                    dBSunshineStat.setTargetDuration(dbStat.getTargetDuration() > 0 ? dbStat.getTargetDuration() : dBSunshineStat.getTargetDuration());
                    dBSunshineStat.setVitaminDIngestion(dbStat.getVitaminDIngestion() > 0 ? dbStat.getVitaminDIngestion() : dBSunshineStat.getVitaminDIngestion());
                    dBSunshineStat.setVitaminDIngestionTime(dbStat.getVitaminDIngestionTime() > 0 ? dbStat.getVitaminDIngestionTime() : dBSunshineStat.getVitaminDIngestionTime());
                    dBSunshineStat.setAvgVD(dbStat.getAvgVD() > 0 ? dbStat.getAvgVD() : dBSunshineStat.getAvgVD());
                    dBSunshineStat.setGoalComplete(dBSunshineStat.getTotalDuration() >= dBSunshineStat.getTargetDuration() ? 1 : 0);
                    dBSunshineStat.setFavoriteTime(dbStat.getFavoriteTime() > 0 ? dbStat.getFavoriteTime() : dBSunshineStat.getFavoriteTime());
                    dBSunshineStat.setSunshineType(dbStat.getSunshineType() > 0 ? dbStat.getSunshineType() : dBSunshineStat.getSunshineType());
                    dBSunshineStat.setModifiedTimestamp(RangesKt.coerceAtLeast(dbStat.getModifiedTimestamp(), dBSunshineStat.getModifiedTimestamp()));
                    if (!dBSunshineStat.sameValue(dBSunshineStatCopy$default) || update) {
                        dBSunshineStat.setSyncStatus(0);
                        wm4.c("SunshineStatProcess", "insertOrUpdate() old data need to push to cloud!, date = " + date);
                    }
                    z = true;
                }
            }
            arrayList.addAll(listI);
            if (!z) {
                arrayList.add(dbStat);
            }
            wm4.c("SunshineStatProcess", " insertOrUpdate() insert result = " + this.dao.a(arrayList) + ", date = " + date);
            if (date == h55.i(System.currentTimeMillis())) {
                this.sendBroadcast = true;
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
