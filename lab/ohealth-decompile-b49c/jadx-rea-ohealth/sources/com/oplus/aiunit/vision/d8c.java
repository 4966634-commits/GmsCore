package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.RawQuery;
import androidx.room.Update;
import androidx.sqlite.db.SupportSQLiteQuery;
import com.heytap.databaseengineservice.db.table.datacollection.DataCollection;
import com.heytap.databaseengineservice.db.table.metric.DBMetricData;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Dao
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\f\bg\u0018\u00002\u00020\u0001J#\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00022\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H'¢\u0006\u0004\b\u0006\u0010\u0007J5\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\fH'¢\u0006\u0004\b\u000e\u0010\u000fJ=\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\fH'¢\u0006\u0004\b\u0011\u0010\u0012J\u001d\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0014\u001a\u00020\u0013H'¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0017\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\bH'¢\u0006\u0004\b\u0017\u0010\u0018JK\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\f0\u0002H'¢\u0006\u0004\b\u001b\u0010\u001cJ\u001d\u0010\u001d\u001a\u00020\f2\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H'¢\u0006\u0004\b\u001d\u0010\u001e¨\u0006\u001fÀ\u0006\u0003"}, d2 = {"Lcom/oplus/aiunit/vision/d8c;", "", "", "Lcom/heytap/databaseengineservice/db/table/metric/DBMetricData;", "list", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/util/List;)Ljava/util/List;", "", "ssoid", "startTimestamp", "endTimestamp", "", "sortOrder", "f", "(Ljava/lang/String;JJI)Ljava/util/List;", DataCollection.COUNT, CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Ljava/lang/String;JJII)Ljava/util/List;", "Landroidx/sqlite/db/SupportSQLiteQuery;", "query", "e", "(Landroidx/sqlite/db/SupportSQLiteQuery;)Ljava/util/List;", "c", "(Ljava/lang/String;)J", "limitCount", "typeList", "d", "(JJIILjava/lang/String;Ljava/util/List;)Ljava/util/List;", "b", "(Ljava/util/List;)I", "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public interface d8c {
    @Insert(onConflict = 1)
    @NotNull
    List<Long> a(@NotNull List<DBMetricData> list);

    @Update
    int b(@NotNull List<DBMetricData> list);

    @Query("select MAX(modified_timestamp) from DBMetricData where ssoid = :ssoid")
    long c(@NotNull String ssoid);

    @Query("select * from DBMetricData where ssoid = :ssoid and sync_status = 0 and timestamp between :startTimestamp and :endTimestamp and type in (:typeList) order by case when :sortOrder = 1 then timestamp end desc, case when :sortOrder = 0 then timestamp end asc limit :limitCount")
    @NotNull
    List<DBMetricData> d(long startTimestamp, long endTimestamp, int limitCount, int sortOrder, @NotNull String ssoid, @NotNull List<Integer> typeList);

    @RawQuery
    @NotNull
    List<DBMetricData> e(@NotNull SupportSQLiteQuery query);

    @Query("select * from DBMetricData where ssoid = :ssoid and timestamp between :startTimestamp and :endTimestamp order by case when :sortOrder = 1 then timestamp end desc, case when :sortOrder = 0 then timestamp end asc")
    @NotNull
    List<DBMetricData> f(@NotNull String ssoid, long startTimestamp, long endTimestamp, int sortOrder);

    @Query("select * from DBMetricData where ssoid = :ssoid and timestamp between :startTimestamp and :endTimestamp order by case when :sortOrder = 1 then timestamp end desc, case when :sortOrder = 0 then timestamp end asc limit :count")
    @NotNull
    List<DBMetricData> i(@NotNull String ssoid, long startTimestamp, long endTimestamp, int sortOrder, int count);
}
