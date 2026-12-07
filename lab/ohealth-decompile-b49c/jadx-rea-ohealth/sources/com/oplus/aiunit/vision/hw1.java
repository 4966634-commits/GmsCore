package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.sqlite.db.SupportSQLiteQuery;
import androidx.sqlite.db.SupportSQLiteQueryBuilder;
import com.heytap.databaseengine.model.bloodsugar.BloodSugarStat;
import com.heytap.databaseengine.option.DataReadOption;
import com.heytap.databaseengineservice.db.table.bloodsugar.DBBloodSugar;
import com.heytap.databaseengineservice.db.table.bloodsugar.DBBloodSugarStat;
import com.heytap.sporthealth.blib.Consistents;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 #2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001$B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\t\u001a\u00020\b2\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00062\u0006\u0010\f\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\r\u0010\u000eJ1\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00062\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00062\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0014¢\u0006\u0004\b\u0010\u0010\u0011J7\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001e\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0014\u0010\"\u001a\u00020\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!¨\u0006%"}, d2 = {"Lcom/oplus/aiunit/vision/hw1;", "Lcom/oplus/aiunit/vision/e8k;", "Lcom/heytap/databaseengineservice/db/table/bloodsugar/DBBloodSugarStat;", "Lcom/heytap/databaseengine/model/bloodsugar/BloodSugarStat;", "<init>", "()V", "", "list", "", "c", "(Ljava/util/List;)I", "Lcom/heytap/databaseengine/option/DataReadOption;", "option", "k", "(Lcom/heytap/databaseengine/option/DataReadOption;)Ljava/util/List;", "dbList", "g", "(Ljava/util/List;Lcom/heytap/databaseengine/option/DataReadOption;)Ljava/util/List;", "", "ssoid", "startDay", "endDay", "groupBy", "sortOrderAndLimit", "Landroidx/sqlite/db/SupportSQLiteQuery;", "n", "(Ljava/lang/String;IILjava/lang/String;Ljava/lang/String;)Landroidx/sqlite/db/SupportSQLiteQuery;", "Lcom/oplus/aiunit/vision/pv1;", "d", "Lcom/oplus/aiunit/vision/pv1;", "dao", "Lcom/oplus/aiunit/vision/av1;", "e", "Lcom/oplus/aiunit/vision/av1;", "detailDao", "f", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBloodSugarStatStore.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BloodSugarStatStore.kt\ncom/heytap/databaseengineservice/store/business/bloodsugar/BloodSugarStatStore\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,184:1\n1869#2,2:185\n*S KotlinDebug\n*F\n+ 1 BloodSugarStatStore.kt\ncom/heytap/databaseengineservice/store/business/bloodsugar/BloodSugarStatStore\n*L\n124#1:185,2\n*E\n"})
/* loaded from: classes8.dex */
public final class hw1 extends e8k<DBBloodSugarStat, BloodSugarStat> {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final pv1 dao;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final av1 detailDao;

    public hw1() {
        pv1 pv1VarS = this.c.s();
        Intrinsics.checkNotNullExpressionValue(pv1VarS, "bloodSugarStatDao(...)");
        this.dao = pv1VarS;
        av1 av1VarR = this.c.r();
        Intrinsics.checkNotNullExpressionValue(av1VarR, "bloodSugarDao(...)");
        this.detailDao = av1VarR;
    }

    @Override // com.oplus.aiunit.vision.e8k, com.oplus.aiunit.vision.bx9
    public int c(@Nullable List<BloodSugarStat> list) {
        List<BloodSugarStat> list2 = list;
        if (list2 == null || list2.isEmpty()) {
            wm4.d("BloodSugarStatStore", "save data list is null or empty!");
            return 0;
        }
        wm4.c("BloodSugarStatStore", "saveSportHealthData size is: " + list.size());
        ArrayList arrayList = new ArrayList();
        String ssoid = "";
        for (BloodSugarStat bloodSugarStat : list) {
            ssoid = bloodSugarStat.getSsoid();
            String ssoid2 = bloodSugarStat.getSsoid();
            String dataClient = bloodSugarStat.getDataClient();
            String clientModel = bloodSugarStat.getClientModel();
            int date = bloodSugarStat.getDate();
            String timezone = bloodSugarStat.getTimezone();
            Double average = bloodSugarStat.getAverage();
            Double min = bloodSugarStat.getMin();
            Double max = bloodSugarStat.getMax();
            int warningCounts = bloodSugarStat.getWarningCounts();
            Integer highCounts = bloodSugarStat.getHighCounts();
            int iIntValue = highCounts != null ? highCounts.intValue() : 0;
            Integer normalCounts = bloodSugarStat.getNormalCounts();
            int iIntValue2 = normalCounts != null ? normalCounts.intValue() : 0;
            Integer lowCounts = bloodSugarStat.getLowCounts();
            arrayList.add(new DBBloodSugarStat(ssoid2, dataClient, clientModel, date, timezone, average, min, max, warningCounts, iIntValue, iIntValue2, lowCounts != null ? lowCounts.intValue() : 0, bloodSugarStat.getNormalPercent(), bloodSugarStat.getLowThreshold(), bloodSugarStat.getHighThreshold(), bloodSugarStat.getGoalAchieved(), bloodSugarStat.getDeviceActiveTime(), bloodSugarStat.getSyncStatus(), 0L));
        }
        uck.b(1059).a(arrayList, false);
        List<DBBloodSugar> listI = this.detailDao.i(ssoid, h55.r(System.currentTimeMillis()), h55.l(System.currentTimeMillis()), 1, 1);
        if (listI != null) {
            uck.b(1058).a(listI, false);
        }
        return 0;
    }

    @Override // com.oplus.aiunit.vision.e8k
    @Nullable
    public List<BloodSugarStat> g(@Nullable List<DBBloodSugarStat> dbList, @Nullable DataReadOption option) {
        List<DBBloodSugarStat> list = dbList;
        if (list == null || list.isEmpty()) {
            wm4.d("BloodSugarStatStore", "convertList dbList is null or empty!");
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (DBBloodSugarStat dBBloodSugarStat : dbList) {
            arrayList.add(new BloodSugarStat(dBBloodSugarStat.getSsoid(), dBBloodSugarStat.getDataClient(), dBBloodSugarStat.getClientModel(), dBBloodSugarStat.getDate(), dBBloodSugarStat.getTimezone(), dBBloodSugarStat.getAverage(), dBBloodSugarStat.getMin(), dBBloodSugarStat.getMax(), dBBloodSugarStat.getWarningCounts(), Integer.valueOf(dBBloodSugarStat.getHighCounts()), Integer.valueOf(dBBloodSugarStat.getNormalCounts()), Integer.valueOf(dBBloodSugarStat.getLowCounts()), dBBloodSugarStat.getNormalPercent(), dBBloodSugarStat.getLowThreshold(), dBBloodSugarStat.getHighThreshold(), dBBloodSugarStat.getGoalAchieved(), dBBloodSugarStat.getDeviceActiveTime(), dBBloodSugarStat.getSyncStatus()));
        }
        wm4.c("BloodSugarStatStore", "convertList size:" + arrayList.size());
        return arrayList;
    }

    @Override // com.oplus.aiunit.vision.e8k
    @Nullable
    public List<DBBloodSugarStat> k(@NotNull DataReadOption option) {
        Intrinsics.checkNotNullParameter(option, "option");
        long startTime = option.getStartTime();
        long endTime = option.getEndTime();
        String ssoid = option.getSsoid();
        int groupUnitType = option.getGroupUnitType();
        int i = h55.i(startTime);
        int i2 = h55.i(endTime);
        wm4.c("BloodSugarStatStore", "readSportHealthData: type is " + option.getReadHealthDataType() + ", interval: " + startTime + Consistents.SPLIT_DOS + endTime);
        StringBuilder sb = new StringBuilder();
        sb.append("readSportHealthData: who is ");
        sb.append(ssoid);
        wm4.a("BloodSugarStatStore", sb.toString());
        if (groupUnitType < 1) {
            pv1 pv1Var = this.dao;
            Intrinsics.checkNotNull(ssoid);
            return pv1Var.e(ssoid, i, i2);
        }
        int anchor = option.getAnchor();
        int count = option.getCount();
        String strA = e4l.a(groupUnitType);
        String str = " date " + (option.getSortOrder() == 0 ? " asc" : " desc");
        if (count > anchor) {
            str = str + " limit " + anchor + Consistents.CONTACT_DOS + count;
        }
        Intrinsics.checkNotNull(ssoid);
        Intrinsics.checkNotNull(strA);
        SupportSQLiteQuery supportSQLiteQueryN = n(ssoid, i, i2, strA, str);
        wm4.a("BloodSugarStatStore", "aggregate query str:" + supportSQLiteQueryN.getQuery() + ", who is " + ssoid);
        return this.dao.j(supportSQLiteQueryN);
    }

    public final SupportSQLiteQuery n(String ssoid, int startDay, int endDay, String groupBy, String sortOrderAndLimit) {
        return SupportSQLiteQueryBuilder.INSTANCE.builder(DBBloodSugarStat.TABLE_NAME).columns(new String[]{"ssoid", "data_client", "client_model", "date", "timezone", "max(max_value) as max_value", "min(min_value) as min_value", "avg(avg_value) as avg_value", "sum(high_counts) as high_counts", "sum(normal_counts) as normal_counts", "sum(low_counts) as low_counts", "sum(warning_counts) as warning_counts", DBBloodSugarStat.NORMAL_PERCENT, DBBloodSugarStat.LOW_THRESHOLD, DBBloodSugarStat.HIGH_THRESHOLD, "sum(goal_achieved) as goal_achieved", "max(device_active_timestamp) as device_active_timestamp", "sync_status"}).groupBy(groupBy).orderBy(sortOrderAndLimit).selection("ssoid = ? and date between ? and ? and max_value > 0", new Object[]{ssoid, Integer.valueOf(startDay), Integer.valueOf(endDay)}).create();
    }
}
