package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;
import com.heytap.databaseengineservice.db.table.DBSedentary;
import com.heytap.databaseengineservice.db.table.datacollection.DBDataCollection;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Dao
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0012\bg\u0018\u00002\u00020\u0001J5\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H'¢\u0006\u0004\b\u000b\u0010\fJ=\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0007H'¢\u0006\u0004\b\u000e\u0010\u000fJ'\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u0004H'¢\u0006\u0004\b\u0012\u0010\u0013J=\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u0015\u0010\u0016J#\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00040\t2\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\n0\tH'¢\u0006\u0004\b\u0018\u0010\u0019J\u001d\u0010\u001a\u001a\u00020\u00072\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\n0\tH'¢\u0006\u0004\b\u001a\u0010\u001b¨\u0006\u001cÀ\u0006\u0003"}, d2 = {"Lcom/oplus/aiunit/vision/evh;", "", "", "ssoid", "", "startTime", "endTime", "", "sortOrder", "", "Lcom/heytap/databaseengineservice/db/table/DBSedentary;", "f", "(Ljava/lang/String;JJI)Ljava/util/List;", DBDataCollection.COUNT, CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Ljava/lang/String;JJII)Ljava/util/List;", "startOfToday", "currentTime", CmcdData.STREAMING_FORMAT_HLS, "(Ljava/lang/String;JJ)J", "limitCount", "e", "(JJIILjava/lang/String;)Ljava/util/List;", "list", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/util/List;)Ljava/util/List;", "b", "(Ljava/util/List;)I", "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public interface evh {
    @Insert(onConflict = 1)
    @NotNull
    List<Long> a(@NotNull List<DBSedentary> list);

    @Update
    int b(@NotNull List<DBSedentary> list);

    @Query("select '' as ssoid, start_timestamp, end_timestamp, data_client, value, sync_status, modified_timestamp from DBSedentary where ssoid = :ssoid and sync_status = 0 and value > 0 and start_timestamp between :startTime and :endTime order by case when :sortOrder = 1 then start_timestamp end desc, case when :sortOrder = 0 then start_timestamp end asc limit :limitCount")
    @NotNull
    List<DBSedentary> e(long startTime, long endTime, int limitCount, int sortOrder, @NotNull String ssoid);

    @Query("select * from DBSedentary where ssoid = :ssoid and start_timestamp between :startTime and :endTime order by case when :sortOrder = 1 then start_timestamp end desc, case when :sortOrder = 0 then start_timestamp end asc")
    @NotNull
    List<DBSedentary> f(@NotNull String ssoid, long startTime, long endTime, int sortOrder);

    @Query("select MAX(modified_timestamp) from DBSedentary where ssoid = :ssoid and modified_timestamp between :startOfToday and :currentTime")
    long h(@NotNull String ssoid, long startOfToday, long currentTime);

    @Query("select * from DBSedentary where ssoid = :ssoid and start_timestamp between :startTime and :endTime order by case when :sortOrder = 1 then start_timestamp end desc, case when :sortOrder = 0 then start_timestamp end asc limit :count")
    @NotNull
    List<DBSedentary> i(@NotNull String ssoid, long startTime, long endTime, int sortOrder, int count);
}
