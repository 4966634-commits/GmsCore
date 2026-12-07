package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;
import com.heytap.databaseengineservice.db.table.bloodsugar.DBBloodSugar;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Dao
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b!\bg\u0018\u00002\u00020\u0001J?\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007H'¢\u0006\u0004\b\f\u0010\rJM\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00072\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00020\nH'¢\u0006\u0004\b\u000f\u0010\u0010JE\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00020\nH'¢\u0006\u0004\b\u0011\u0010\u0012J7\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H'¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u0015\u0010\u0016J1\u0010\u0019\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u0007H'¢\u0006\u0004\b\u0019\u0010\u001aJ'\u0010\u001d\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u001b\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\u0004H'¢\u0006\u0004\b\u001d\u0010\u001eJ=\u0010 \u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u001f\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b \u0010!J\u0017\u0010\"\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\"\u0010#J\u0017\u0010%\u001a\u00020\u00042\u0006\u0010$\u001a\u00020\u000bH'¢\u0006\u0004\b%\u0010&J#\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00040\n2\f\u0010'\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH'¢\u0006\u0004\b(\u0010)J\u001d\u0010*\u001a\u00020\u00072\f\u0010'\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH'¢\u0006\u0004\b*\u0010+¨\u0006,À\u0006\u0003"}, d2 = {"Lcom/oplus/aiunit/vision/av1;", "", "", "ssoid", "", "startTime", "endTime", "", "sortOrder", "limit", "", "Lcom/heytap/databaseengineservice/db/table/bloodsugar/DBBloodSugar;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Ljava/lang/String;JJII)Ljava/util/List;", "deviceCategoryList", "n", "(Ljava/lang/String;JJIILjava/util/List;)Ljava/util/List;", CmcdData.OBJECT_TYPE_MANIFEST, "(Ljava/lang/String;JJILjava/util/List;)Ljava/util/List;", "f", "(Ljava/lang/String;JJI)Ljava/util/List;", "c", "(Ljava/lang/String;)J", "dataClient", "display", CmcdData.STREAM_TYPE_LIVE, "(Ljava/lang/String;JLjava/lang/String;I)Lcom/heytap/databaseengineservice/db/table/bloodsugar/DBBloodSugar;", "startOfToday", "currentTime", "j", "(Ljava/lang/String;JJ)J", "limitCount", "e", "(JJIILjava/lang/String;)Ljava/util/List;", "g", "(Ljava/lang/String;)I", "bloodSugar", "o", "(Lcom/heytap/databaseengineservice/db/table/bloodsugar/DBBloodSugar;)J", "list", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/util/List;)Ljava/util/List;", "b", "(Ljava/util/List;)I", "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public interface av1 {
    @Insert(onConflict = 1)
    @NotNull
    List<Long> a(@NotNull List<DBBloodSugar> list);

    @Update
    int b(@NotNull List<DBBloodSugar> list);

    @Query("select MAX(modified_timestamp) from DBBloodSugar where ssoid = :ssoid")
    long c(@NotNull String ssoid);

    @Query("select '' as ssoid, data_client, client_model, data_created_timestamp, type, value, trend, display, sync_status, modified_timestamp from DBBloodSugar where ssoid = :ssoid and sync_status = 0 and data_created_timestamp between :startTime and :endTime order by case when :sortOrder = 1 then data_created_timestamp end desc, case when :sortOrder = 0 then data_created_timestamp end asc limit :limitCount")
    @NotNull
    List<DBBloodSugar> e(long startTime, long endTime, int limitCount, int sortOrder, @NotNull String ssoid);

    @Query("select * from DBBloodSugar where ssoid = :ssoid and data_created_timestamp >= :startTime and data_created_timestamp <= :endTime and display = 1 order by case when :sortOrder = 1 then data_created_timestamp end desc, case when :sortOrder = 0 then data_created_timestamp end asc")
    @Nullable
    List<DBBloodSugar> f(@NotNull String ssoid, long startTime, long endTime, int sortOrder);

    @Query("delete from DBBloodSugar where ssoid = :ssoid")
    int g(@NotNull String ssoid);

    @Query("select * from DBBloodSugar where ssoid = :ssoid and data_created_timestamp >= :startTime and data_created_timestamp <= :endTime and display = 1 order by case when :sortOrder = 1 then data_created_timestamp end desc, case when :sortOrder = 0 then data_created_timestamp end asc limit :limit")
    @Nullable
    List<DBBloodSugar> i(@NotNull String ssoid, long startTime, long endTime, int sortOrder, int limit);

    @Query("select MAX(modified_timestamp) from DBBloodSugar where ssoid = :ssoid and modified_timestamp between :startOfToday and :currentTime")
    long j(@NotNull String ssoid, long startOfToday, long currentTime);

    @Query("select * from DBBloodSugar where ssoid = :ssoid and data_created_timestamp = :startTime and data_client = :dataClient and display = :display order by data_created_timestamp desc")
    @Nullable
    DBBloodSugar l(@NotNull String ssoid, long startTime, @NotNull String dataClient, int display);

    @Query("select * from DBBloodSugar where ssoid = :ssoid and data_created_timestamp >= :startTime and data_created_timestamp <= :endTime and display = 1  and client_model in (:deviceCategoryList) order by case when :sortOrder = 1 then data_created_timestamp end desc, case when :sortOrder = 0 then data_created_timestamp end asc")
    @Nullable
    List<DBBloodSugar> m(@NotNull String ssoid, long startTime, long endTime, int sortOrder, @NotNull List<String> deviceCategoryList);

    @Query("select * from DBBloodSugar where ssoid = :ssoid and data_created_timestamp >= :startTime and data_created_timestamp <= :endTime and display = 1 and client_model in (:deviceCategoryList) order by case when :sortOrder = 1 then data_created_timestamp end desc, case when :sortOrder = 0 then data_created_timestamp end asc limit :limit")
    @Nullable
    List<DBBloodSugar> n(@NotNull String ssoid, long startTime, long endTime, int sortOrder, int limit, @NotNull List<String> deviceCategoryList);

    @Insert(onConflict = 1)
    long o(@NotNull DBBloodSugar bloodSugar);
}
