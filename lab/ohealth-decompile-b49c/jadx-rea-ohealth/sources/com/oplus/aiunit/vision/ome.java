package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.sqlite.db.SupportSQLiteQuery;
import androidx.sqlite.db.SupportSQLiteQueryBuilder;
import com.heytap.databaseengine.model.physicalMental.PhysicalMentalStat;
import com.heytap.databaseengine.option.DataReadOption;
import com.heytap.databaseengineservice.db.table.phycialmental.DBPhysicalMentalStat;
import com.heytap.sporthealth.blib.Consistents;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u00162\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0017B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\t\u001a\u00020\b2\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00020\u00062\u0006\u0010\f\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\r\u0010\u000eJ+\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00030\u00062\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00020\u00062\u0006\u0010\f\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0015\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014¨\u0006\u0018"}, d2 = {"Lcom/oplus/aiunit/vision/ome;", "Lcom/oplus/aiunit/vision/e8k;", "Lcom/heytap/databaseengineservice/db/table/phycialmental/DBPhysicalMentalStat;", "Lcom/heytap/databaseengine/model/physicalMental/PhysicalMentalStat;", "<init>", "()V", "", "list", "", "c", "(Ljava/util/List;)I", "Lcom/heytap/databaseengine/option/DataReadOption;", "option", "k", "(Lcom/heytap/databaseengine/option/DataReadOption;)Ljava/util/List;", "dbList", "g", "(Ljava/util/List;Lcom/heytap/databaseengine/option/DataReadOption;)Ljava/util/List;", "Lcom/oplus/aiunit/vision/yle;", "d", "Lcom/oplus/aiunit/vision/yle;", "dao", "e", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPhysicalMentalStatStore.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhysicalMentalStatStore.kt\ncom/heytap/databaseengineservice/store/business/physicalmental/PhysicalMentalStatStore\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,223:1\n1869#2,2:224\n*S KotlinDebug\n*F\n+ 1 PhysicalMentalStatStore.kt\ncom/heytap/databaseengineservice/store/business/physicalmental/PhysicalMentalStatStore\n*L\n190#1:224,2\n*E\n"})
/* loaded from: classes8.dex */
public final class ome extends e8k<DBPhysicalMentalStat, PhysicalMentalStat> {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final yle dao;

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J5\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u0004¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/oplus/aiunit/vision/ome$a;", "", "<init>", "()V", "", "ssoid", "", "startDay", "endDay", "groupBy", "sortOrderAndLimit", "Landroidx/sqlite/db/SupportSQLiteQuery;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;IILjava/lang/String;Ljava/lang/String;)Landroidx/sqlite/db/SupportSQLiteQuery;", "TAG", "Ljava/lang/String;", "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.oplus.aiunit.vision.ome$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final SupportSQLiteQuery a(@NotNull String ssoid, int startDay, int endDay, @NotNull String groupBy, @NotNull String sortOrderAndLimit) {
            String str;
            String str2;
            String groupBy2 = groupBy;
            Intrinsics.checkNotNullParameter(ssoid, "ssoid");
            Intrinsics.checkNotNullParameter(groupBy2, "groupBy");
            Intrinsics.checkNotNullParameter(sortOrderAndLimit, "sortOrderAndLimit");
            if (Intrinsics.areEqual(groupBy2, "date")) {
                str2 = "max(avg_stress) as avg_stress";
                str = "max(stress_state) as stress_state";
            } else {
                String strReplace$default = StringsKt.replace$default(groupBy2, "date", "t.date", false, 4, (Object) null);
                groupBy2 = groupBy;
                String strReplace$default2 = StringsKt.replace$default(groupBy2, "date", "DBPhysicalMentalStat.date", false, 4, (Object) null);
                str = "(select avg(daily_max_stress_state) from (select max(t.stress_state) as daily_max_stress_state from DBPhysicalMentalStat t where t.ssoid = DBPhysicalMentalStat.ssoid and t.stress_state > 0 and t.date between " + startDay + " and " + endDay + " and " + strReplace$default + " = " + strReplace$default2 + " group by t.date)) as stress_state";
                str2 = "(select avg(daily_max_avg_stress) from (select max(t.avg_stress) as daily_max_avg_stress from DBPhysicalMentalStat t where t.ssoid = DBPhysicalMentalStat.ssoid and t.stress_state > 0 and t.date between " + startDay + " and " + endDay + " and " + strReplace$default + " = " + strReplace$default2 + " group by t.date)) as avg_stress";
            }
            return SupportSQLiteQueryBuilder.INSTANCE.builder(DBPhysicalMentalStat.TABLE_NAME).columns(new String[]{"ssoid", "date", "data_client", "client_model", "avg(case when avg_hrv > 0 then avg_hrv end) as avg_hrv", "min(case when min_hrv > 0 then min_hrv end) as min_hrv", "max(max_hrv) as max_hrv", str2, "min(case when min_stress > 0 then min_stress end) as min_stress", "max(min_stress_timestamp) as min_stress_timestamp", "max(max_stress) as max_stress", "max(max_stress_timestamp) as max_stress_timestamp", str, "avg(case when baseline_low > 0 then baseline_low end) as baseline_low", "avg(case when baseline_middle > 0 then baseline_middle end) as baseline_middle", "avg(case when baseline_high > 0 then baseline_high end) as baseline_high", "avg(case when base_hrv > 0 then base_hrv end) as base_hrv", "avg(case when avg_sleep_hrv > 0 then avg_sleep_hrv end) as avg_sleep_hrv", "min(case when min_sleep_hrv > 0 then min_sleep_hrv end) as min_sleep_hrv", "max(max_sleep_hrv) as max_sleep_hrv", "min(case when hrv_reasonable_range_low > 0 then hrv_reasonable_range_low end) as hrv_reasonable_range_low", "max(hrv_reasonable_range_high) as hrv_reasonable_range_high", "avg(case when avg_resting_heart_rate > 0 then avg_resting_heart_rate end) as avg_resting_heart_rate", "sum(stress_reminder) as stress_reminder", "display", "sync_status", "modified_timestamp"}).groupBy(groupBy2).orderBy(sortOrderAndLimit).selection("ssoid = ? and stress_state > 0 and date between ? and ?", new Object[]{ssoid, Integer.valueOf(startDay), Integer.valueOf(endDay)}).create();
        }

        public Companion() {
        }
    }

    public ome() {
        yle yleVarN0 = this.c.n0();
        Intrinsics.checkNotNullExpressionValue(yleVarN0, "physicalMentalStatDao(...)");
        this.dao = yleVarN0;
    }

    @Override // com.oplus.aiunit.vision.e8k, com.oplus.aiunit.vision.bx9
    public int c(@Nullable List<PhysicalMentalStat> list) {
        List<PhysicalMentalStat> list2 = list;
        if (list2 == null || list2.isEmpty()) {
            wm4.d("PhysicalMentalStatStore", "save data list is null or empty!");
            return 0;
        }
        wm4.c("PhysicalMentalStatStore", "saveSportHealthData size is: " + list.size());
        ArrayList arrayList = new ArrayList();
        long jC = this.dao.c(list.get(0).getSsoid());
        for (PhysicalMentalStat physicalMentalStat : list) {
            arrayList.add(new DBPhysicalMentalStat(physicalMentalStat.getSsoid(), physicalMentalStat.getDate(), physicalMentalStat.getDataClient(), physicalMentalStat.getClientModel(), physicalMentalStat.getAvgHrv(), physicalMentalStat.getMinHrv(), physicalMentalStat.getMaxHrv(), physicalMentalStat.getAvgStress(), physicalMentalStat.getMinStress(), physicalMentalStat.getMinStressTimestamp(), physicalMentalStat.getMaxStress(), physicalMentalStat.getMaxStressTimestamp(), physicalMentalStat.getStressState(), physicalMentalStat.getBaseLineLow(), physicalMentalStat.getBaseLineMiddle(), physicalMentalStat.getBaseLineHigh(), physicalMentalStat.getBaseHrv(), physicalMentalStat.getAvgSleepHrv(), physicalMentalStat.getMinSleepHrv(), physicalMentalStat.getMaxSleepHrv(), physicalMentalStat.getHrvReasonableRangeLow(), physicalMentalStat.getHrvReasonableRangeHigh(), physicalMentalStat.getAvgRestingHeartRate(), physicalMentalStat.getStressReminder(), 1, 0, jC));
        }
        uck.b(1074).a(new ArrayList(arrayList), false);
        return 0;
    }

    @Override // com.oplus.aiunit.vision.e8k
    @NotNull
    public List<PhysicalMentalStat> g(@NotNull List<DBPhysicalMentalStat> dbList, @NotNull DataReadOption option) {
        Intrinsics.checkNotNullParameter(dbList, "dbList");
        Intrinsics.checkNotNullParameter(option, "option");
        ArrayList arrayList = new ArrayList();
        for (DBPhysicalMentalStat dBPhysicalMentalStat : dbList) {
            arrayList.add(new PhysicalMentalStat(dBPhysicalMentalStat.getSsoid(), dBPhysicalMentalStat.getDate(), dBPhysicalMentalStat.getDataClient(), dBPhysicalMentalStat.getClientModel(), dBPhysicalMentalStat.getAvgHrv(), dBPhysicalMentalStat.getMinHrv(), dBPhysicalMentalStat.getMaxHrv(), dBPhysicalMentalStat.getAvgStress(), dBPhysicalMentalStat.getMinStress(), dBPhysicalMentalStat.getMinStressTimestamp(), dBPhysicalMentalStat.getMaxStress(), dBPhysicalMentalStat.getMaxStressTimestamp(), dBPhysicalMentalStat.getStressState(), dBPhysicalMentalStat.getBaseLineLow(), dBPhysicalMentalStat.getBaseLineMiddle(), dBPhysicalMentalStat.getBaseLineHigh(), dBPhysicalMentalStat.getBaseHrv(), dBPhysicalMentalStat.getBaseHrv(), dBPhysicalMentalStat.getMinSleepHrv(), dBPhysicalMentalStat.getMaxSleepHrv(), dBPhysicalMentalStat.getHrvReasonableRangeLow(), dBPhysicalMentalStat.getHrvReasonableRangeHigh(), dBPhysicalMentalStat.getAvgRestingHeartRate(), dBPhysicalMentalStat.getStressReminder()));
        }
        wm4.c("PhysicalMentalStatStore", "convertList size:" + arrayList.size());
        return arrayList;
    }

    @Override // com.oplus.aiunit.vision.e8k
    @NotNull
    public List<DBPhysicalMentalStat> k(@NotNull DataReadOption option) {
        Intrinsics.checkNotNullParameter(option, "option");
        int i = h55.i(option.getStartTime());
        int i2 = h55.i(option.getEndTime());
        String ssoid = option.getSsoid();
        wm4.c("PhysicalMentalStatStore", "readSportHealthData: type is " + option.getReadHealthDataType() + ", interval: " + i + Consistents.SPLIT_DOS + i2 + ", user:" + ssoid);
        int sortOrder = option.getSortOrder();
        int count = option.getCount();
        int groupUnitType = option.getGroupUnitType();
        if (groupUnitType < 1) {
            if (count > 0) {
                yle yleVar = this.dao;
                Intrinsics.checkNotNull(ssoid);
                return yleVar.g(ssoid, i, i2, sortOrder, count);
            }
            yle yleVar2 = this.dao;
            Intrinsics.checkNotNull(ssoid);
            return yleVar2.e(ssoid, i, i2, sortOrder);
        }
        String str = option.getSortOrder() == 0 ? " asc" : " desc";
        int anchor = option.getAnchor();
        String strA = e4l.a(groupUnitType);
        String str2 = " date " + str;
        if (count > anchor) {
            str2 = str2 + " limit " + anchor + Consistents.SPLIT_DOS + count;
        }
        Companion companion = INSTANCE;
        Intrinsics.checkNotNull(ssoid);
        Intrinsics.checkNotNull(strA);
        SupportSQLiteQuery supportSQLiteQueryA = companion.a(ssoid, i, i2, strA, str2);
        List<DBPhysicalMentalStat> listJ = this.dao.j(supportSQLiteQueryA);
        wm4.a("PhysicalMentalStatStore", "aggregate query str:" + supportSQLiteQueryA.getQuery() + ", who is " + ssoid + ", data:" + listJ);
        return listJ;
    }
}
