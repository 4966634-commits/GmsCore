package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.sqlite.db.SupportSQLiteQuery;
import androidx.sqlite.db.SupportSQLiteQueryBuilder;
import com.heytap.databaseengine.model.newsleep.SleepHeartRateStat;
import com.heytap.databaseengine.option.DataReadOption;
import com.heytap.databaseengineservice.db.table.newsleep.DBSleepHeartRateStat;
import com.heytap.sporthealth.blib.Consistents;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u001c2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u001dB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J7\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0014¢\u0006\u0004\b\u0013\u0010\u0014J+\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00030\u00122\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0014¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u001b\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a¨\u0006\u001e"}, d2 = {"Lcom/oplus/aiunit/vision/i4j;", "Lcom/oplus/aiunit/vision/e8k;", "Lcom/heytap/databaseengineservice/db/table/newsleep/DBSleepHeartRateStat;", "Lcom/heytap/databaseengine/model/newsleep/SleepHeartRateStat;", "<init>", "()V", "", "ssoid", "", "startDay", "endDay", "groupBy", "sortOrderAndLimit", "Landroidx/sqlite/db/SupportSQLiteQuery;", "n", "(Ljava/lang/String;IILjava/lang/String;Ljava/lang/String;)Landroidx/sqlite/db/SupportSQLiteQuery;", "Lcom/heytap/databaseengine/option/DataReadOption;", "option", "", "k", "(Lcom/heytap/databaseengine/option/DataReadOption;)Ljava/util/List;", "dbList", "g", "(Ljava/util/List;Lcom/heytap/databaseengine/option/DataReadOption;)Ljava/util/List;", "Lcom/oplus/aiunit/vision/y3j;", "d", "Lcom/oplus/aiunit/vision/y3j;", "dao", "e", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSleepHeartRateStatStore.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SleepHeartRateStatStore.kt\ncom/heytap/databaseengineservice/store/business/newsleep/SleepHeartRateStatStore\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,115:1\n1869#2,2:116\n*S KotlinDebug\n*F\n+ 1 SleepHeartRateStatStore.kt\ncom/heytap/databaseengineservice/store/business/newsleep/SleepHeartRateStatStore\n*L\n97#1:116,2\n*E\n"})
/* loaded from: classes8.dex */
public final class i4j extends e8k<DBSleepHeartRateStat, SleepHeartRateStat> {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final y3j dao;

    public i4j() {
        y3j y3jVarB0 = this.c.B0();
        Intrinsics.checkNotNullExpressionValue(y3jVarB0, "sleepHeartRateStatDao(...)");
        this.dao = y3jVarB0;
    }

    private final SupportSQLiteQuery n(String ssoid, int startDay, int endDay, String groupBy, String sortOrderAndLimit) {
        return SupportSQLiteQueryBuilder.INSTANCE.builder(DBSleepHeartRateStat.TABLE_NAME).columns(new String[]{"ssoid", "date", "min(case when min_hr > 0 then min_hr end) as min_hr", "max(max_hr) as max_hr", "min(case when reasonable_range_low > 0 then reasonable_range_low end) as reasonable_range_low", "max(reasonable_range_high) as reasonable_range_high", "sum(warning_number) as warning_number", "avg(case when avg_sleep_heart_rate > 0 then avg_sleep_heart_rate end) as avg_sleep_heart_rate", "sync_status", "modified_timestamp"}).groupBy(groupBy).orderBy(sortOrderAndLimit).selection("ssoid = ? and max_hr > 0 and date between ? and ?", new Object[]{ssoid, Integer.valueOf(startDay), Integer.valueOf(endDay)}).create();
    }

    @Override // com.oplus.aiunit.vision.e8k
    @NotNull
    public List<SleepHeartRateStat> g(@NotNull List<DBSleepHeartRateStat> dbList, @NotNull DataReadOption option) {
        Intrinsics.checkNotNullParameter(dbList, "dbList");
        Intrinsics.checkNotNullParameter(option, "option");
        ArrayList arrayList = new ArrayList();
        for (DBSleepHeartRateStat dBSleepHeartRateStat : dbList) {
            arrayList.add(new SleepHeartRateStat(dBSleepHeartRateStat.getSsoid(), dBSleepHeartRateStat.getDate(), dBSleepHeartRateStat.getMinHeartRate(), dBSleepHeartRateStat.getMaxHeartRate(), dBSleepHeartRateStat.getReasonableRangeLow(), dBSleepHeartRateStat.getReasonableRangeHigh(), dBSleepHeartRateStat.getWarningNumber(), dBSleepHeartRateStat.getAvgSleepHeartRate(), dBSleepHeartRateStat.getSyncStatus()));
        }
        wm4.c("SleepHeartRateStatStore", "convertList size:" + arrayList.size());
        return arrayList;
    }

    @Override // com.oplus.aiunit.vision.e8k
    @NotNull
    public List<DBSleepHeartRateStat> k(@NotNull DataReadOption option) {
        Intrinsics.checkNotNullParameter(option, "option");
        long startTime = option.getStartTime();
        long endTime = option.getEndTime();
        String ssoid = option.getSsoid();
        wm4.c("SleepHeartRateStatStore", "readSportHealthData: type is " + option.getReadHealthDataType() + ", interval: " + startTime + Consistents.SPLIT_DOS + endTime);
        StringBuilder sb = new StringBuilder();
        sb.append("readSportHealthData: who is ");
        sb.append(ssoid);
        wm4.a("SleepHeartRateStatStore", sb.toString());
        int sortOrder = option.getSortOrder();
        int count = option.getCount();
        int i = h55.i(startTime);
        int i2 = h55.i(endTime);
        int groupUnitType = option.getGroupUnitType();
        if (groupUnitType < 1) {
            if (count > 0) {
                y3j y3jVar = this.dao;
                Intrinsics.checkNotNull(ssoid);
                return y3jVar.g(ssoid, i, i2, sortOrder, count);
            }
            y3j y3jVar2 = this.dao;
            Intrinsics.checkNotNull(ssoid);
            return y3jVar2.e(ssoid, i, i2, sortOrder);
        }
        String str = option.getSortOrder() == 0 ? " asc" : " desc";
        int anchor = option.getAnchor();
        String strA = e4l.a(groupUnitType);
        String str2 = " date " + str;
        if (count > anchor) {
            str2 = str2 + " limit " + anchor + Consistents.SPLIT_DOS + count;
        }
        Intrinsics.checkNotNull(ssoid);
        Intrinsics.checkNotNull(strA);
        SupportSQLiteQuery supportSQLiteQueryN = n(ssoid, i, i2, strA, str2);
        List<DBSleepHeartRateStat> listJ = this.dao.j(supportSQLiteQueryN);
        wm4.a("SleepHeartRateStatStore", "aggregate query str:" + supportSQLiteQueryN.getQuery() + ", who is " + ssoid + ", data:" + listJ);
        return listJ;
    }
}
