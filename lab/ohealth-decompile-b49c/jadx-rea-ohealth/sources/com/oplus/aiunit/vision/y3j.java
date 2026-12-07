package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.RawQuery;
import androidx.sqlite.db.SupportSQLiteQuery;
import com.heytap.databaseengineservice.db.table.newsleep.DBSleepHeartRateStat;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Dao
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000f\bg\u0018\u00002\u00020\u0001J5\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H'¢\u0006\u0004\b\n\u0010\u000bJ=\u0010\r\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u0004H'¢\u0006\u0004\b\r\u0010\u000eJ)\u0010\u0012\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000fH'¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u0014\u0010\u0015J\u001d\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0017\u001a\u00020\u0016H'¢\u0006\u0004\b\u0018\u0010\u0019J+\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\t0\b2\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00040\b2\u0006\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u001b\u0010\u001cJ=\u0010 \u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u001d\u001a\u00020\u00042\u0006\u0010\u001e\u001a\u00020\u00042\u0006\u0010\u001f\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b \u0010!J#\u0010#\u001a\b\u0012\u0004\u0012\u00020\u000f0\b2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\t0\bH'¢\u0006\u0004\b#\u0010$¨\u0006%À\u0006\u0003"}, d2 = {"Lcom/oplus/aiunit/vision/y3j;", "", "", "ssoid", "", "startDay", "endDay", "sortOrder", "", "Lcom/heytap/databaseengineservice/db/table/newsleep/DBSleepHeartRateStat;", "e", "(Ljava/lang/String;III)Ljava/util/List;", "limit", "g", "(Ljava/lang/String;IIII)Ljava/util/List;", "", "startTime", "endTime", "b", "(Ljava/lang/String;JJ)Lcom/heytap/databaseengineservice/db/table/newsleep/DBSleepHeartRateStat;", "c", "(Ljava/lang/String;)J", "Landroidx/sqlite/db/SupportSQLiteQuery;", "query", "j", "(Landroidx/sqlite/db/SupportSQLiteQuery;)Ljava/util/List;", "dateList", CmcdData.STREAM_TYPE_LIVE, "(Ljava/util/List;Ljava/lang/String;)Ljava/util/List;", "startDate", "endDate", "limitCount", "f", "(IIIILjava/lang/String;)Ljava/util/List;", "list", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/util/List;)Ljava/util/List;", "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public interface y3j {
    @Insert(onConflict = 1)
    @NotNull
    List<Long> a(@NotNull List<DBSleepHeartRateStat> list);

    @Query("select ssoid, 0 as date, min(sleep_heart_rate_range_low) as min_hr, max(sleep_heart_rate_range_high) as max_hr, min(heart_rate_reasonable_range_low) as reasonable_range_low, max(heart_rate_reasonable_range_high) as reasonable_range_high, avg(avg_sleep_heart_rate) as avg_sleep_heart_rate, 0 as warning_number, sync_status, 0 as modified_timestamp from DBSleepIndex where ssoid = :ssoid and data_created_timestamp between :startTime and :endTime order by data_created_timestamp asc limit 1")
    @Nullable
    DBSleepHeartRateStat b(@NotNull String ssoid, long startTime, long endTime);

    @Query("select MAX(modified_timestamp) from DBSleepHeartRateStat where ssoid = :ssoid")
    long c(@NotNull String ssoid);

    @Query("select * from DBSleepHeartRateStat where ssoid = :ssoid and max_hr > 0 and date between :startDay and :endDay order by case when :sortOrder = 1 then date end desc, case when :sortOrder = 0 then date end asc")
    @NotNull
    List<DBSleepHeartRateStat> e(@NotNull String ssoid, int startDay, int endDay, int sortOrder);

    @Query("select '' as ssoid, date, min_hr, max_hr, reasonable_range_low, reasonable_range_high,warning_number, avg_sleep_heart_rate, sync_status, modified_timestamp from DBSleepHeartRateStat where ssoid = :ssoid and sync_status = 0 and max_hr > 0 and date between :startDate and :endDate order by case when :sortOrder = 1 then date end desc, case when :sortOrder = 0 then date end asc limit :limitCount")
    @NotNull
    List<DBSleepHeartRateStat> f(int startDate, int endDate, int limitCount, int sortOrder, @NotNull String ssoid);

    @Query("select * from DBSleepHeartRateStat where ssoid = :ssoid and max_hr > 0 and date between :startDay and :endDay order by  case when :sortOrder = 1 then date end desc, case when :sortOrder = 0 then date end asc limit :limit")
    @NotNull
    List<DBSleepHeartRateStat> g(@NotNull String ssoid, int startDay, int endDay, int sortOrder, int limit);

    @RawQuery
    @NotNull
    List<DBSleepHeartRateStat> j(@NotNull SupportSQLiteQuery query);

    @Query("select * from DBSleepHeartRateStat where ssoid = :ssoid and date in (:dateList) and sync_status = 0")
    @NotNull
    List<DBSleepHeartRateStat> l(@NotNull List<Integer> dateList, @NotNull String ssoid);
}
