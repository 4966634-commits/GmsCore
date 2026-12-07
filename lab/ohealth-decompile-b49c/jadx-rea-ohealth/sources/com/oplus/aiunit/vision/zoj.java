package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;
import com.heytap.databaseengineservice.db.table.snore.DBSnoreOsaSummarize;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Dao
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0014\bg\u0018\u00002\u00020\u0001J-\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H'¢\u0006\u0004\b\t\u0010\nJ=\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000bH'¢\u0006\u0004\b\u000e\u0010\u000fJE\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u000bH'¢\u0006\u0004\b\u0011\u0010\u0012J'\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u0004H'¢\u0006\u0004\b\u0015\u0010\u0016J=\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u0018\u0010\u0019J#\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00040\u00072\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H'¢\u0006\u0004\b\u001b\u0010\u001cJ\u001d\u0010\u001d\u001a\u00020\u000b2\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H'¢\u0006\u0004\b\u001d\u0010\u001e¨\u0006\u001fÀ\u0006\u0003"}, d2 = {"Lcom/oplus/aiunit/vision/zoj;", "", "", "ssoid", "", "startTime", "endTime", "", "Lcom/heytap/databaseengineservice/db/table/snore/DBSnoreOsaSummarize;", "f", "(Ljava/lang/String;JJ)Ljava/util/List;", "", "display", "sortOrder", CmcdData.STREAM_TYPE_LIVE, "(Ljava/lang/String;JJII)Ljava/util/List;", "limit", "c", "(Ljava/lang/String;JJIII)Ljava/util/List;", "startOfToday", "currentTime", CmcdData.STREAMING_FORMAT_HLS, "(Ljava/lang/String;JJ)J", "limitCount", "e", "(JJIILjava/lang/String;)Ljava/util/List;", "list", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/util/List;)Ljava/util/List;", "b", "(Ljava/util/List;)I", "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public interface zoj {
    @Insert(onConflict = 1)
    @NotNull
    List<Long> a(@NotNull List<DBSnoreOsaSummarize> list);

    @Update
    int b(@NotNull List<DBSnoreOsaSummarize> list);

    @Query("select * from DBSnoreOsaSummarize where ssoid = :ssoid and data_created_timestamp between :startTime and :endTime and display = :display order by  case when :sortOrder = 1 then data_created_timestamp end desc, case when :sortOrder = 0 then data_created_timestamp end asc limit :limit")
    @NotNull
    List<DBSnoreOsaSummarize> c(@NotNull String ssoid, long startTime, long endTime, int display, int sortOrder, int limit);

    @Query("select '' as ssoid, data_client, data_created_timestamp, record_start_timestamp, record_end_timestamp, result_code, ai, rei, snore_num, valid_signal_len, snore_freq, total_signal_len, mean_resp_rate, snore_features, silenced_ratio, silenced_time, audio_states, sync_status, modified_timestamp, display, updated from DBSnoreOsaSummarize where ssoid = :ssoid and (sync_status = 0 or updated = 1) and data_created_timestamp between :startTime and :endTime order by case when :sortOrder = 1 then data_created_timestamp end desc, case when :sortOrder = 0 then data_created_timestamp end asc limit :limitCount")
    @NotNull
    List<DBSnoreOsaSummarize> e(long startTime, long endTime, int limitCount, int sortOrder, @NotNull String ssoid);

    @Query("select * from DBSnoreOsaSummarize where ssoid = :ssoid and data_created_timestamp >= :startTime and :endTime order by data_created_timestamp desc")
    @NotNull
    List<DBSnoreOsaSummarize> f(@NotNull String ssoid, long startTime, long endTime);

    @Query("select MAX(modified_timestamp) from DBSnoreOsaSummarize where ssoid = :ssoid and modified_timestamp between :startOfToday and :currentTime")
    long h(@NotNull String ssoid, long startOfToday, long currentTime);

    @Query("select * from DBSnoreOsaSummarize where ssoid = :ssoid and data_created_timestamp between :startTime and :endTime and display = :display order by case when :sortOrder = 1 then data_created_timestamp end desc, case when :sortOrder = 0 then data_created_timestamp end asc")
    @NotNull
    List<DBSnoreOsaSummarize> l(@NotNull String ssoid, long startTime, long endTime, int display, int sortOrder);
}
