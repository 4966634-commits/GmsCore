package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.RawQuery;
import androidx.room.Update;
import androidx.sqlite.db.SupportSQLiteQuery;
import com.heytap.databaseengineservice.db.table.phycialmental.DBPhysicalMentalAchievement;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Dao
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u000e\bg\u0018\u00002\u00020\u0001J5\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H'¢\u0006\u0004\b\n\u0010\u000bJ=\u0010\r\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\r\u0010\u000eJ+\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\t0\b2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00040\b2\u0006\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u0010\u0010\u0011J+\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\t0\b2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00040\b2\u0006\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u0012\u0010\u0011J\u001d\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0014\u001a\u00020\u0013H'¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u0018\u0010\u0019J=\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u001d\u0010\u000eJ#\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00170\b2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\t0\bH'¢\u0006\u0004\b\u001f\u0010 J\u001d\u0010!\u001a\u00020\u00042\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\t0\bH'¢\u0006\u0004\b!\u0010\"J\u0017\u0010#\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b#\u0010$¨\u0006%À\u0006\u0003"}, d2 = {"Lcom/oplus/aiunit/vision/ike;", "", "", "ssoid", "", "startDay", "endDay", "sortOrder", "", "Lcom/heytap/databaseengineservice/db/table/phycialmental/DBPhysicalMentalAchievement;", "e", "(Ljava/lang/String;III)Ljava/util/List;", "limit", "k", "(IIIILjava/lang/String;)Ljava/util/List;", "dateList", CmcdData.STREAM_TYPE_LIVE, "(Ljava/util/List;Ljava/lang/String;)Ljava/util/List;", CmcdData.OBJECT_TYPE_MANIFEST, "Landroidx/sqlite/db/SupportSQLiteQuery;", "query", "j", "(Landroidx/sqlite/db/SupportSQLiteQuery;)Ljava/util/List;", "", "c", "(Ljava/lang/String;)J", "startDate", "endDate", "limitCount", "f", "list", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/util/List;)Ljava/util/List;", "b", "(Ljava/util/List;)I", "d", "(Ljava/lang/String;)I", "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public interface ike {
    @Insert(onConflict = 1)
    @NotNull
    List<Long> a(@NotNull List<DBPhysicalMentalAchievement> list);

    @Update
    int b(@NotNull List<DBPhysicalMentalAchievement> list);

    @Query("select MAX(modified_timestamp) from DBPhysicalMentalAchievement where ssoid = :ssoid")
    long c(@NotNull String ssoid);

    @Query("delete from DBPhysicalMentalAchievement where ssoid = :ssoid")
    int d(@NotNull String ssoid);

    @Query("select * from DBPhysicalMentalAchievement where ssoid = :ssoid and (status_level > 0 or step > 0 or sleep_duration > 0 or should_skip_today > 0 or sunshine > 0 or regular_bed_time > 0 or exercise > 0 or calorie > 0) and date between :startDay and :endDay order by case when :sortOrder = 1 then date end desc, case when :sortOrder = 0 then date end asc")
    @NotNull
    List<DBPhysicalMentalAchievement> e(@NotNull String ssoid, int startDay, int endDay, int sortOrder);

    @Query("select '' as ssoid, data_client, client_model, date, level, progress, physical_mental_avg, status_level, vitality_avg, vitality_goal, step, step_goal, activity_count, activity_count_goal, sleep_duration, sleep_duration_goal_min, sleep_duration_goal_max,relax_duration, relax_duration_goal, display, sync_status, modified_timestamp, stats_version, should_skip_today, today_skip_reason, sunshine, sunshine_goal, regular_bed_time, regular_bed_time_goal, exercise, exercise_goal, calorie, calorie_goal, target_item_display from DBPhysicalMentalAchievement where ssoid = :ssoid and sync_status = 0 and (status_level > 0 or step > 0 or should_skip_today > 0) and date between :startDate and :endDate order by case when :sortOrder = 1 then date end desc, case when :sortOrder = 0 then date end asc limit :limitCount")
    @NotNull
    List<DBPhysicalMentalAchievement> f(int startDate, int endDate, int limitCount, int sortOrder, @NotNull String ssoid);

    @RawQuery
    @NotNull
    List<DBPhysicalMentalAchievement> j(@NotNull SupportSQLiteQuery query);

    @Query("select * from DBPhysicalMentalAchievement where ssoid = :ssoid and date between :startDay and :endDay order by case when :sortOrder = 1 then date end desc, case when :sortOrder = 0 then date end asc limit :limit")
    @NotNull
    List<DBPhysicalMentalAchievement> k(int startDay, int endDay, int limit, int sortOrder, @NotNull String ssoid);

    @Query("select * from DBPhysicalMentalAchievement where ssoid = :ssoid and date in (:dateList) and sync_status = 0")
    @NotNull
    List<DBPhysicalMentalAchievement> l(@NotNull List<Integer> dateList, @NotNull String ssoid);

    @Query("select * from DBPhysicalMentalAchievement where ssoid = :ssoid and date in (:dateList)")
    @NotNull
    List<DBPhysicalMentalAchievement> m(@NotNull List<Integer> dateList, @NotNull String ssoid);
}
