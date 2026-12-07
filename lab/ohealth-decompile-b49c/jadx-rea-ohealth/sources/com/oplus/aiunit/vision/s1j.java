package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;
import com.heytap.databaseengineservice.db.table.datacollection.DBDataCollection;
import com.heytap.databaseengineservice.db.table.sleepdaystat.DBSleepDayStat;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Dao
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\t\n\u0002\b\u000e\bg\u0018\u00002\u00020\u0001J+\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00022\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0006\u001a\u00020\u0005H'¢\u0006\u0004\b\b\u0010\tJ5\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00070\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u0003H'¢\u0006\u0004\b\r\u0010\u000eJ\u001d\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00070\u00022\u0006\u0010\u0006\u001a\u00020\u0005H'¢\u0006\u0004\b\u000f\u0010\u0010J=\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00070\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u0003H'¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0006\u001a\u00020\u0005H'¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H'¢\u0006\u0004\b\u0017\u0010\u0018J=\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00070\u00022\u0006\u0010\n\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\u00032\u0006\u0010\u0019\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H'¢\u0006\u0004\b\u001a\u0010\u001bJ#\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00140\u00022\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00070\u0002H'¢\u0006\u0004\b\u001d\u0010\u001eJ\u001d\u0010\u001f\u001a\u00020\u00032\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00070\u0002H'¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010!\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H'¢\u0006\u0004\b!\u0010\u0018¨\u0006\"À\u0006\u0003"}, d2 = {"Lcom/oplus/aiunit/vision/s1j;", "", "", "", "dateList", "", "ssoid", "Lcom/heytap/databaseengineservice/db/table/sleepdaystat/DBSleepDayStat;", CmcdData.STREAM_TYPE_LIVE, "(Ljava/util/List;Ljava/lang/String;)Ljava/util/List;", "startDate", "endDate", "sortOrder", "n", "(Ljava/lang/String;III)Ljava/util/List;", "query", "(Ljava/lang/String;)Ljava/util/List;", DBDataCollection.COUNT, TtmlNode.TAG_P, "(Ljava/lang/String;IIII)Ljava/util/List;", "", "c", "(Ljava/lang/String;)J", "g", "(Ljava/lang/String;)I", "limitCount", "f", "(IIIILjava/lang/String;)Ljava/util/List;", "list", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/util/List;)Ljava/util/List;", "b", "(Ljava/util/List;)I", "d", "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public interface s1j {
    @Insert(onConflict = 1)
    @NotNull
    List<Long> a(@NotNull List<DBSleepDayStat> list);

    @Update
    int b(@NotNull List<DBSleepDayStat> list);

    @Query("select MAX(modified_timestamp) from DBSleepDayStat where ssoid = :ssoid")
    long c(@NotNull String ssoid);

    @Query("delete from DBSleepDayStat where ssoid = :ssoid")
    int d(@NotNull String ssoid);

    @Query("select '' as ssoid, device_unique_id, date, sleep_in_timestamp, sleep_out_timestamp, total_sleep_time, total_deep_sleep_time, total_lightly_sleep_time, total_rem_time, total_wake_up_time, sleep_score, wake_count, calibrated, sync_status, updated, modified_timestamp, sleep_main_data, sleep_frg_data, data_version, source, standard_time, rest_in_timestamp, rest_out_timestamp from DBSleepDayStat where ssoid = :ssoid and (sync_status = 0 or updated = 1) and total_wake_up_time >= 0 and total_sleep_time <= 1440 and sleep_in_timestamp >= 1546272000000 and date between :startDate and :endDate order by case when :sortOrder = 1 then date end desc, case when :sortOrder = 0 then date end asc limit :limitCount")
    @NotNull
    List<DBSleepDayStat> f(int startDate, int endDate, int limitCount, int sortOrder, @NotNull String ssoid);

    @Query("delete from DBSleepDayStat where ssoid = :ssoid")
    int g(@NotNull String ssoid);

    @Query("select * from DBSleepDayStat where ssoid = :ssoid and date in (:dateList) and sync_status = 0")
    @NotNull
    List<DBSleepDayStat> l(@NotNull List<Integer> dateList, @NotNull String ssoid);

    @Query("select * from DBSleepDayStat where ssoid = :ssoid and date between :startDate and :endDate order by case when :sortOrder = 1 then date end desc, case when :sortOrder = 0 then date end asc")
    @NotNull
    List<DBSleepDayStat> n(@NotNull String ssoid, int startDate, int endDate, int sortOrder);

    @Query("select * from DBSleepDayStat where ssoid = :ssoid and date between :startDate and :endDate order by case when :sortOrder = 1 then date end desc, case when :sortOrder = 0 then date end asc limit :count")
    @NotNull
    List<DBSleepDayStat> p(@NotNull String ssoid, int startDate, int endDate, int sortOrder, int count);

    @Query("select * from DBSleepDayStat where ssoid = :ssoid")
    @NotNull
    List<DBSleepDayStat> query(@NotNull String ssoid);
}
