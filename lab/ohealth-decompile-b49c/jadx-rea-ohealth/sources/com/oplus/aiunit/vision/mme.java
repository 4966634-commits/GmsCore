package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.model.SportHealthData;
import com.heytap.databaseengineservice.db.table.phycialmental.DBPhysicalMentalStat;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u00122\u00020\u0001:\u0001\nB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\n\u001a\u00020\t2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJ+\u0010\r\u001a\u00020\t2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u0007¢\u0006\u0004\b\r\u0010\u000eJ'\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u001a\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u001f\u0010\u001c\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001c\u0010\u001bJ\u001f\u0010\u001d\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001d\u0010\u001bJ\u001f\u0010\u001e\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001e\u0010\u001bJ\u001f\u0010\u001f\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001f\u0010\u001bR\u0016\u0010\"\u001a\u00020 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010!R\u0016\u0010$\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010#¨\u0006%"}, d2 = {"Lcom/oplus/aiunit/vision/mme;", "Lcom/oplus/aiunit/vision/tck;", "<init>", "()V", "", "Lcom/heytap/databaseengine/model/SportHealthData;", "dbList", "", "needUpdate", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/util/List;Z)V", "forceBroadcast", "d", "(Ljava/util/List;ZZ)V", "Lcom/heytap/databaseengineservice/db/table/phycialmental/DBPhysicalMentalStat;", "dbStat", "update", "e", "(Lcom/heytap/databaseengineservice/db/table/phycialmental/DBPhysicalMentalStat;ZZ)V", "stat", "b", "(Lcom/heytap/databaseengineservice/db/table/phycialmental/DBPhysicalMentalStat;)Lcom/heytap/databaseengineservice/db/table/phycialmental/DBPhysicalMentalStat;", "", "new", "old", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(II)I", "g", "c", CmcdData.STREAMING_FORMAT_HLS, "f", "Lcom/oplus/aiunit/vision/yle;", "Lcom/oplus/aiunit/vision/yle;", "dao", "Z", "sendBroadcast", "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPhysicalMentalStatProcess.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhysicalMentalStatProcess.kt\ncom/heytap/databaseengineservice/store/stat/PhysicalMentalStatProcess\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,232:1\n1869#2,2:233\n*S KotlinDebug\n*F\n+ 1 PhysicalMentalStatProcess.kt\ncom/heytap/databaseengineservice/store/stat/PhysicalMentalStatProcess\n*L\n72#1:233,2\n*E\n"})
/* loaded from: classes8.dex */
public final class mme extends tck {

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public yle dao;

    /* renamed from: d, reason: from kotlin metadata */
    public boolean sendBroadcast;

    public mme() {
        yle yleVarN0 = this.b.n0();
        Intrinsics.checkNotNullExpressionValue(yleVarN0, "physicalMentalStatDao(...)");
        this.dao = yleVarN0;
    }

    @Override // com.oplus.aiunit.vision.vw9
    public void a(@NotNull List<? extends SportHealthData> dbList, boolean needUpdate) {
        Intrinsics.checkNotNullParameter(dbList, "dbList");
        d(dbList, needUpdate, false);
    }

    public final DBPhysicalMentalStat b(DBPhysicalMentalStat stat) {
        DBPhysicalMentalStat dBPhysicalMentalStat = new DBPhysicalMentalStat();
        dBPhysicalMentalStat.setSsoid(stat.getSsoid());
        dBPhysicalMentalStat.setDate(stat.getDate());
        dBPhysicalMentalStat.setDataClient(stat.getDataClient());
        dBPhysicalMentalStat.setClientModel(stat.getClientModel());
        dBPhysicalMentalStat.setAvgHrv(stat.getAvgHrv());
        dBPhysicalMentalStat.setMinHrv(stat.getMinHrv());
        dBPhysicalMentalStat.setMaxHrv(stat.getMaxHrv());
        dBPhysicalMentalStat.setAvgStress(stat.getAvgStress());
        dBPhysicalMentalStat.setMinStress(stat.getMinStress());
        dBPhysicalMentalStat.setMinStressTimestamp(stat.getMinStressTimestamp());
        dBPhysicalMentalStat.setMaxStress(stat.getMaxStress());
        dBPhysicalMentalStat.setMaxStressTimestamp(stat.getMaxStressTimestamp());
        dBPhysicalMentalStat.setStressState(stat.getStressState());
        dBPhysicalMentalStat.setBaseLineLow(stat.getBaseLineLow());
        dBPhysicalMentalStat.setBaseLineMiddle(stat.getBaseLineMiddle());
        dBPhysicalMentalStat.setBaseLineHigh(stat.getBaseLineHigh());
        dBPhysicalMentalStat.setBaseHrv(stat.getBaseHrv());
        dBPhysicalMentalStat.setAvgSleepHrv(stat.getAvgSleepHrv());
        dBPhysicalMentalStat.setMinSleepHrv(stat.getMinSleepHrv());
        dBPhysicalMentalStat.setMaxSleepHrv(stat.getMaxSleepHrv());
        dBPhysicalMentalStat.setHrvReasonableRangeLow(stat.getHrvReasonableRangeLow());
        dBPhysicalMentalStat.setHrvReasonableRangeHigh(stat.getHrvReasonableRangeHigh());
        dBPhysicalMentalStat.setAvgRestingHeartRate(stat.getAvgRestingHeartRate());
        dBPhysicalMentalStat.setStressReminder(stat.getStressReminder());
        dBPhysicalMentalStat.setDisplay(stat.getDisplay());
        dBPhysicalMentalStat.setSyncStatus(stat.getSyncStatus());
        dBPhysicalMentalStat.setModifiedTimestamp(stat.getModifiedTimestamp());
        return dBPhysicalMentalStat;
    }

    public final int c(int i, int old) {
        return cgl.M(Integer.valueOf(i)) ? old : cgl.M(Integer.valueOf(old)) ? i : RangesKt.coerceAtMost(i, old);
    }

    public final void d(@NotNull List<? extends SportHealthData> dbList, boolean needUpdate, boolean forceBroadcast) {
        Intrinsics.checkNotNullParameter(dbList, "dbList");
        this.sendBroadcast = false;
        for (SportHealthData sportHealthData : dbList) {
            Intrinsics.checkNotNull(sportHealthData, "null cannot be cast to non-null type com.heytap.databaseengineservice.db.table.phycialmental.DBPhysicalMentalStat");
            e((DBPhysicalMentalStat) sportHealthData, needUpdate, forceBroadcast);
        }
        if (this.sendBroadcast) {
            wm4.c("PhysicalMentalStatProcess", "statDay today physical mental stat changed!");
            z12.e(this.a, 23);
        }
    }

    public final synchronized void e(DBPhysicalMentalStat dbStat, boolean update, boolean forceBroadcast) {
        boolean z;
        boolean z2;
        try {
            String ssoid = dbStat.getSsoid();
            int date = dbStat.getDate();
            wm4.c("PhysicalMentalStatProcess", "insertOrUpdate() stat data: " + dbStat);
            List<DBPhysicalMentalStat> listI = this.dao.i(ssoid, date);
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = listI.iterator();
            while (true) {
                z = false;
                if (!it.hasNext()) {
                    z2 = false;
                    break;
                }
                DBPhysicalMentalStat dBPhysicalMentalStat = (DBPhysicalMentalStat) it.next();
                if (Intrinsics.areEqual(dBPhysicalMentalStat.getDataClient(), dbStat.getDataClient())) {
                    wm4.c("PhysicalMentalStatProcess", "insertOrUpdate() old stat data: " + dBPhysicalMentalStat);
                    DBPhysicalMentalStat dBPhysicalMentalStatB = b(dBPhysicalMentalStat);
                    dBPhysicalMentalStat.setAvgHrv(h(dbStat.getAvgHrv(), dBPhysicalMentalStat.getAvgHrv()));
                    dBPhysicalMentalStat.setMinHrv(h(dbStat.getMinHrv(), dBPhysicalMentalStat.getMinHrv()));
                    dBPhysicalMentalStat.setMaxHrv(RangesKt.coerceAtLeast(dbStat.getMaxHrv(), dBPhysicalMentalStat.getMaxHrv()));
                    dBPhysicalMentalStat.setAvgStress(f(dbStat.getAvgStress(), dBPhysicalMentalStat.getAvgStress()));
                    dBPhysicalMentalStat.setMinStress(c(dbStat.getMinStress(), dBPhysicalMentalStat.getMinStress()));
                    if (dbStat.getMinStressTimestamp() > 1727712000000L) {
                        dBPhysicalMentalStat.setMinStressTimestamp(dbStat.getMinStressTimestamp());
                    }
                    dBPhysicalMentalStat.setMaxStress(RangesKt.coerceAtLeast(dbStat.getMaxStress(), dBPhysicalMentalStat.getMaxStress()));
                    if (dbStat.getMaxStressTimestamp() > 1727712000000L) {
                        dBPhysicalMentalStat.setMaxStressTimestamp(dbStat.getMaxStressTimestamp());
                    }
                    dBPhysicalMentalStat.setStressState(i(dbStat.getStressState(), dBPhysicalMentalStat.getStressState()));
                    dBPhysicalMentalStat.setStressReminder(RangesKt.coerceAtLeast(dbStat.getStressReminder(), dBPhysicalMentalStat.getStressReminder()));
                    dBPhysicalMentalStat.setBaseLineLow(h(dbStat.getBaseLineLow(), dBPhysicalMentalStat.getBaseLineLow()));
                    dBPhysicalMentalStat.setBaseLineMiddle(h(dbStat.getBaseLineMiddle(), dBPhysicalMentalStat.getBaseLineMiddle()));
                    dBPhysicalMentalStat.setBaseLineHigh(h(dbStat.getBaseLineHigh(), dBPhysicalMentalStat.getBaseLineHigh()));
                    dBPhysicalMentalStat.setBaseHrv(h(dbStat.getBaseHrv(), dBPhysicalMentalStat.getBaseHrv()));
                    dBPhysicalMentalStat.setAvgSleepHrv(h(dbStat.getAvgSleepHrv(), dBPhysicalMentalStat.getAvgSleepHrv()));
                    dBPhysicalMentalStat.setMinSleepHrv(h(dbStat.getMinSleepHrv(), dBPhysicalMentalStat.getMinSleepHrv()));
                    dBPhysicalMentalStat.setMaxSleepHrv(h(dbStat.getMaxSleepHrv(), dBPhysicalMentalStat.getMaxSleepHrv()));
                    dBPhysicalMentalStat.setHrvReasonableRangeLow(h(dbStat.getHrvReasonableRangeLow(), dBPhysicalMentalStat.getHrvReasonableRangeLow()));
                    dBPhysicalMentalStat.setHrvReasonableRangeHigh(h(dbStat.getHrvReasonableRangeHigh(), dBPhysicalMentalStat.getHrvReasonableRangeHigh()));
                    dBPhysicalMentalStat.setAvgRestingHeartRate(g(dbStat.getAvgRestingHeartRate(), dBPhysicalMentalStat.getAvgRestingHeartRate()));
                    dBPhysicalMentalStat.setModifiedTimestamp(RangesKt.coerceAtLeast(dbStat.getModifiedTimestamp(), dBPhysicalMentalStat.getModifiedTimestamp()));
                    if (update || dbStat.getSyncStatus() == 0) {
                        dBPhysicalMentalStat.setSyncStatus(0);
                        wm4.c("PhysicalMentalStatProcess", "insertOrUpdate() old data need to push to cloud!, date = " + date);
                    }
                    if (dBPhysicalMentalStat.sameValue(dBPhysicalMentalStatB)) {
                        wm4.c("PhysicalMentalStatProcess", "insertOrUpdate() data unchanged, skip update and broadcast, date = " + date);
                        if (forceBroadcast && date == h55.i(System.currentTimeMillis())) {
                            wm4.c("PhysicalMentalStatProcess", "insertOrUpdate() detail data changed, force broadcast, date = " + date);
                            this.sendBroadcast = true;
                        }
                        z2 = false;
                        z = true;
                    } else {
                        z2 = true;
                        z = true;
                    }
                }
            }
            if (!z || z2) {
                if (z) {
                    arrayList.addAll(listI);
                } else {
                    arrayList.add(dbStat);
                }
                wm4.c("PhysicalMentalStatProcess", " insertOrUpdate() insert result = " + this.dao.a(arrayList) + ", date = " + date);
                if (date == h55.i(System.currentTimeMillis())) {
                    this.sendBroadcast = true;
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final int f(int i, int old) {
        return !cgl.M(Integer.valueOf(i)) ? i : old;
    }

    public final int g(int i, int old) {
        return !cgl.p(Integer.valueOf(i)) ? i : old;
    }

    public final int h(int i, int old) {
        return (cgl.A(Integer.valueOf(i)) || i <= 0) ? old : i;
    }

    public final int i(int i, int old) {
        return i > 0 ? i : old;
    }
}
