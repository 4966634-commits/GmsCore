package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;
import com.heytap.databaseengineservice.db.table.newsleep.DBSleepAdvice;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Dao
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0015\bg\u0018\u00002\u00020\u0001J+\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00022\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0006\u001a\u00020\u0005H'¢\u0006\u0004\b\b\u0010\tJ5\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00070\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\fH'¢\u0006\u0004\b\u000e\u0010\u000fJ=\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00070\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\fH'¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H'¢\u0006\u0004\b\u0013\u0010\u0014J'\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\u0003H'¢\u0006\u0004\b\u0017\u0010\u0018J=\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00070\u00022\u0006\u0010\n\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\u00032\u0006\u0010\u0019\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0006\u001a\u00020\u0005H'¢\u0006\u0004\b\u001a\u0010\u001bJ#\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00070\u0002H'¢\u0006\u0004\b\u001d\u0010\u001eJ\u001d\u0010\u001f\u001a\u00020\f2\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00070\u0002H'¢\u0006\u0004\b\u001f\u0010 ¨\u0006!À\u0006\u0003"}, d2 = {"Lcom/oplus/aiunit/vision/dri;", "", "", "", "dateList", "", "ssoid", "Lcom/heytap/databaseengineservice/db/table/newsleep/DBSleepAdvice;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Ljava/util/List;Ljava/lang/String;)Ljava/util/List;", "startTime", "endTime", "", "sortOrder", "j", "(Ljava/lang/String;JJI)Ljava/util/List;", "limit", "k", "(Ljava/lang/String;JJII)Ljava/util/List;", "c", "(Ljava/lang/String;)J", "startOfToday", "currentTime", CmcdData.STREAMING_FORMAT_HLS, "(Ljava/lang/String;JJ)J", "limitCount", "e", "(JJIILjava/lang/String;)Ljava/util/List;", "list", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/util/List;)Ljava/util/List;", "b", "(Ljava/util/List;)I", "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public interface dri {
    @Insert(onConflict = 1)
    @NotNull
    List<Long> a(@NotNull List<DBSleepAdvice> list);

    @Update
    int b(@NotNull List<DBSleepAdvice> list);

    @Query("select MAX(modified_timestamp) from DBSleepAdvice where ssoid = :ssoid")
    long c(@NotNull String ssoid);

    @Query("select '' as ssoid, data_client, data_timestamp, bedtime, out_bedtime, duration, burden, sync_status, modified_timestamp from DBSleepAdvice where ssoid = :ssoid and sync_status = 0 and data_timestamp between :startTime and :endTime order by case when :sortOrder = 1 then data_timestamp end desc, case when :sortOrder = 0 then data_timestamp end asc limit :limitCount")
    @NotNull
    List<DBSleepAdvice> e(long startTime, long endTime, int limitCount, int sortOrder, @NotNull String ssoid);

    @Query("select MAX(modified_timestamp) from DBSleepAdvice where ssoid = :ssoid and modified_timestamp between :startOfToday and :currentTime")
    long h(@NotNull String ssoid, long startOfToday, long currentTime);

    @Query("select * from DBSleepAdvice where ssoid = :ssoid and data_timestamp in (:dateList) and sync_status = 0")
    @NotNull
    List<DBSleepAdvice> i(@NotNull List<Long> dateList, @NotNull String ssoid);

    @Query("select * from DBSleepAdvice where ssoid = :ssoid and data_timestamp between :startTime and :endTime order by case when :sortOrder = 1 then data_timestamp end desc, case when :sortOrder = 0 then data_timestamp end asc")
    @NotNull
    List<DBSleepAdvice> j(@NotNull String ssoid, long startTime, long endTime, int sortOrder);

    @Query("select * from DBSleepAdvice where ssoid = :ssoid and data_timestamp between :startTime and :endTime order by case when :sortOrder = 1 then data_timestamp end desc, case when :sortOrder = 0 then data_timestamp end asc limit :limit")
    @NotNull
    List<DBSleepAdvice> k(@NotNull String ssoid, long startTime, long endTime, int sortOrder, int limit);
}
