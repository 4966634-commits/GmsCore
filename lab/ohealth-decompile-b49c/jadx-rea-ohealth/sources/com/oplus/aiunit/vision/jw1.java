package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;
import com.heytap.databaseengineservice.db.table.bloodsugar.DBBloodSugarWarning;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Dao
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0013\bg\u0018\u00002\u00020\u0001J-\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H'¢\u0006\u0004\b\t\u0010\nJ5\u0010\r\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000bH'¢\u0006\u0004\b\r\u0010\u000eJ=\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000bH'¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u0012\u0010\u0013J=\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u0017\u0010\u0018J#\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00040\u00072\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H'¢\u0006\u0004\b\u001a\u0010\u001bJ\u001d\u0010\u001c\u001a\u00020\u000b2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H'¢\u0006\u0004\b\u001c\u0010\u001d¨\u0006\u001eÀ\u0006\u0003"}, d2 = {"Lcom/oplus/aiunit/vision/jw1;", "", "", "ssoid", "", "startTime", "endTime", "", "Lcom/heytap/databaseengineservice/db/table/bloodsugar/DBBloodSugarWarning;", "d", "(Ljava/lang/String;JJ)Ljava/util/List;", "", "sortOrder", "f", "(Ljava/lang/String;JJI)Ljava/util/List;", "limit", CmcdData.STREAMING_FORMAT_HLS, "(Ljava/lang/String;JJII)Ljava/util/List;", "c", "(Ljava/lang/String;)J", "limitCount", "e", "(JJIILjava/lang/String;)Ljava/util/List;", "g", "(Ljava/lang/String;)I", "list", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/util/List;)Ljava/util/List;", "b", "(Ljava/util/List;)I", "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public interface jw1 {
    @Insert(onConflict = 1)
    @NotNull
    List<Long> a(@NotNull List<DBBloodSugarWarning> list);

    @Update
    int b(@NotNull List<DBBloodSugarWarning> list);

    @Query("select MAX(modified_timestamp) from DBBloodSugarWarning where ssoid = :ssoid")
    long c(@NotNull String ssoid);

    @Query("select * from DBBloodSugarWarning where ssoid = :ssoid and timestamp >= :startTime and timestamp <= :endTime group by timestamp order by timestamp desc")
    @NotNull
    List<DBBloodSugarWarning> d(@NotNull String ssoid, long startTime, long endTime);

    @Query("select * from DBBloodSugarWarning where ssoid = :ssoid and sync_status = 0 and timestamp between :startTime and :endTime order by case when :sortOrder = 1 then timestamp end desc, case when :sortOrder = 0 then timestamp end asc limit :limitCount")
    @NotNull
    List<DBBloodSugarWarning> e(long startTime, long endTime, int limitCount, int sortOrder, @NotNull String ssoid);

    @Query("select * from DBBloodSugarWarning where ssoid = :ssoid and timestamp between :startTime and :endTime order by case when :sortOrder = 1 then timestamp end desc, case when :sortOrder = 0 then timestamp end asc")
    @NotNull
    List<DBBloodSugarWarning> f(@NotNull String ssoid, long startTime, long endTime, int sortOrder);

    @Query("delete from DBBloodSugarWarning where ssoid = :ssoid")
    int g(@NotNull String ssoid);

    @Query("select * from DBBloodSugarWarning where ssoid = :ssoid and timestamp between :startTime and :endTime order by case when :sortOrder = 1 then timestamp end desc, case when :sortOrder = 0 then timestamp end asc limit :limit")
    @NotNull
    List<DBBloodSugarWarning> h(@NotNull String ssoid, long startTime, long endTime, int sortOrder, int limit);
}
