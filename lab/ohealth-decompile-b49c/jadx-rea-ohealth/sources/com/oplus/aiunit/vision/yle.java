package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.RawQuery;
import androidx.room.Update;
import androidx.sqlite.db.SupportSQLiteQuery;
import com.heytap.databaseengineservice.db.table.phycialmental.DBPhysicalMentalStat;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Dao
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0012\bg\u0018\u00002\u00020\u0001J5\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H'¢\u0006\u0004\b\n\u0010\u000bJ=\u0010\r\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u0004H'¢\u0006\u0004\b\r\u0010\u000eJ=\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u0010\u0010\u0011J%\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u0004H'¢\u0006\u0004\b\u0013\u0010\u0014J+\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\t0\b2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00040\b2\u0006\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u0016\u0010\u0017J\u001d\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0019\u001a\u00020\u0018H'¢\u0006\u0004\b\u001a\u0010\u001bJ9\u0010 \u001a\u0004\u0018\u00010\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020\u0002H'¢\u0006\u0004\b \u0010!J\u0017\u0010\"\u001a\u00020\u001c2\u0006\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\"\u0010#J=\u0010&\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010$\u001a\u00020\u00042\u0006\u0010%\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b&\u0010\u0011J#\u0010(\u001a\b\u0012\u0004\u0012\u00020\u001c0\b2\f\u0010'\u001a\b\u0012\u0004\u0012\u00020\t0\bH'¢\u0006\u0004\b(\u0010)J\u001d\u0010*\u001a\u00020\u00042\f\u0010'\u001a\b\u0012\u0004\u0012\u00020\t0\bH'¢\u0006\u0004\b*\u0010+J\u0017\u0010,\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b,\u0010-¨\u0006.À\u0006\u0003"}, d2 = {"Lcom/oplus/aiunit/vision/yle;", "", "", "ssoid", "", "startDay", "endDay", "sortOrder", "", "Lcom/heytap/databaseengineservice/db/table/phycialmental/DBPhysicalMentalStat;", "e", "(Ljava/lang/String;III)Ljava/util/List;", "limit", "g", "(Ljava/lang/String;IIII)Ljava/util/List;", "limitCount", "k", "(IIIILjava/lang/String;)Ljava/util/List;", "date", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Ljava/lang/String;I)Ljava/util/List;", "dateList", CmcdData.STREAMING_FORMAT_HLS, "(Ljava/util/List;Ljava/lang/String;)Ljava/util/List;", "Landroidx/sqlite/db/SupportSQLiteQuery;", "query", "j", "(Landroidx/sqlite/db/SupportSQLiteQuery;)Ljava/util/List;", "", "startTime", "endTime", "groupBy", CmcdData.STREAM_TYPE_LIVE, "(Ljava/lang/String;IJJLjava/lang/String;)Lcom/heytap/databaseengineservice/db/table/phycialmental/DBPhysicalMentalStat;", "c", "(Ljava/lang/String;)J", "startDate", "endDate", "f", "list", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/util/List;)Ljava/util/List;", "b", "(Ljava/util/List;)I", "d", "(Ljava/lang/String;)I", "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public interface yle {
    @Insert(onConflict = 1)
    @NotNull
    List<Long> a(@NotNull List<DBPhysicalMentalStat> list);

    @Update
    int b(@NotNull List<DBPhysicalMentalStat> list);

    @Query("select MAX(modified_timestamp) from DBPhysicalMentalStat where ssoid = :ssoid")
    long c(@NotNull String ssoid);

    @Query("delete from DBPhysicalMentalStat where ssoid = :ssoid")
    int d(@NotNull String ssoid);

    @Query("select * from DBPhysicalMentalStat where ssoid = :ssoid and stress_state > 0 and date between :startDay and :endDay order by case when :sortOrder = 1 then date end desc, case when :sortOrder = 0 then date end asc")
    @NotNull
    List<DBPhysicalMentalStat> e(@NotNull String ssoid, int startDay, int endDay, int sortOrder);

    @Query("select '' as ssoid, data_client, client_model, date, avg_hrv, min_hrv, max_hrv, avg_stress, min_stress, min_stress_timestamp, max_stress, max_stress_timestamp, stress_state, baseline_low, baseline_middle, baseline_high, base_hrv, avg_sleep_hrv, min_sleep_hrv, max_sleep_hrv, hrv_reasonable_range_low,hrv_reasonable_range_high, avg_resting_heart_rate, stress_reminder, display, sync_status, modified_timestamp from DBPhysicalMentalStat where ssoid = :ssoid and sync_status = 0 and stress_state > 0 and date between :startDate and :endDate order by case when :sortOrder = 1 then date end desc, case when :sortOrder = 0 then date end asc limit :limitCount")
    @NotNull
    List<DBPhysicalMentalStat> f(int startDate, int endDate, int limitCount, int sortOrder, @NotNull String ssoid);

    @Query("select * from DBPhysicalMentalStat where ssoid = :ssoid and stress_state > 0 and date between :startDay and :endDay order by  case when :sortOrder = 1 then date end desc, case when :sortOrder = 0 then date end asc limit :limit")
    @NotNull
    List<DBPhysicalMentalStat> g(@NotNull String ssoid, int startDay, int endDay, int sortOrder, int limit);

    @Query("select * from DBPhysicalMentalStat where ssoid = :ssoid and date in (:dateList) and sync_status = 0")
    @NotNull
    List<DBPhysicalMentalStat> h(@NotNull List<Integer> dateList, @NotNull String ssoid);

    @Query("select * from DBPhysicalMentalStat where ssoid = :ssoid and date = :date")
    @NotNull
    List<DBPhysicalMentalStat> i(@NotNull String ssoid, int date);

    @RawQuery
    @NotNull
    List<DBPhysicalMentalStat> j(@NotNull SupportSQLiteQuery query);

    @Query("select * from DBPhysicalMentalStat where ssoid = :ssoid and date between :startDay and :endDay order by case when :sortOrder = 1 then date end desc, case when :sortOrder = 0 then date end asc limit :limitCount")
    @NotNull
    List<DBPhysicalMentalStat> k(int startDay, int endDay, int limitCount, int sortOrder, @NotNull String ssoid);

    @Query("select ssoid, :date as date, data_client, client_model, avg(case when value > 0 then value end) as avg_hrv, min(case when value > 0 then value end) as min_hrv, max(value) as max_hrv, max(case stress when (select min(case when stress > 0 then stress end) from DBPhysicalMentalStatus where ssoid = :ssoid and start_timestamp between :startTime and :endTime and display = 1) then start_timestamp end) as min_stress_timestamp, max(case stress when (select max(stress) from DBPhysicalMentalStatus where ssoid = :ssoid and start_timestamp between :startTime and :endTime and display = 1) then start_timestamp end) as max_stress_timestamp, avg(case when stress > 0 then stress end) as avg_stress, min(case when stress > 0 then stress end) as min_stress, max(stress) as max_stress, count(case when stress_state = 1 then stress_state end) as stress_reminder, stress_state, 0 as baseline_low, 0 as baseline_middle, 0 as baseline_high, 0 as base_hrv, 0 as avg_sleep_hrv, 0 as min_sleep_hrv, 0 as max_sleep_hrv, 0 as hrv_reasonable_range_low, 0 as hrv_reasonable_range_high, 0 as avg_resting_heart_rate, display, sync_status, 0 as modified_timestamp from DBPhysicalMentalStatus where ssoid = :ssoid and start_timestamp between :startTime and :endTime and display = 1 group by :groupBy order by start_timestamp desc limit 1")
    @Nullable
    DBPhysicalMentalStat l(@NotNull String ssoid, int date, long startTime, long endTime, @NotNull String groupBy);
}
