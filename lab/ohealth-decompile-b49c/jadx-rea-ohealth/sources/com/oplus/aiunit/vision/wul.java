package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.RawQuery;
import androidx.room.Update;
import androidx.sqlite.db.SupportSQLiteQuery;
import com.heytap.databaseengineservice.db.table.datacollection.DataCollection;
import com.heytap.databaseengineservice.db.table.sunshine.DBSunshineDetail;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Dao
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\b\u0013\bg\u0018\u00002\u00020\u0001J7\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H'¢\u0006\u0004\b\u000b\u0010\fJ=\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0007H'¢\u0006\u0004\b\u000e\u0010\u000fJ\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\n0\u00122\u0006\u0010\u0011\u001a\u00020\u0010H'¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u0015\u0010\u0016J'\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u0004H'¢\u0006\u0004\b\u0019\u0010\u001aJ=\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u001c\u0010\u001dJ#\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00040\t2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\n0\tH'¢\u0006\u0004\b\u001f\u0010 J\u001d\u0010!\u001a\u00020\u00072\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\n0\tH'¢\u0006\u0004\b!\u0010\"J\u0017\u0010#\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b#\u0010$¨\u0006%À\u0006\u0003"}, d2 = {"Lcom/oplus/aiunit/vision/wul;", "", "", "ssoid", "", "startTimestamp", "endTimestamp", "", "sortOrder", "", "Lcom/heytap/databaseengineservice/db/table/sunshine/DBSunshineDetail;", "f", "(Ljava/lang/String;JJI)Ljava/util/List;", DataCollection.COUNT, CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Ljava/lang/String;JJII)Ljava/util/List;", "Landroidx/sqlite/db/SupportSQLiteQuery;", "query", "", "e", "(Landroidx/sqlite/db/SupportSQLiteQuery;)Ljava/util/List;", "c", "(Ljava/lang/String;)J", "startOfToday", "currentTime", "j", "(Ljava/lang/String;JJ)J", "limitCount", "g", "(JJIILjava/lang/String;)Ljava/util/List;", "list", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/util/List;)Ljava/util/List;", "b", "(Ljava/util/List;)I", "d", "(Ljava/lang/String;)I", "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public interface wul {
    @Insert(onConflict = 1)
    @NotNull
    List<Long> a(@NotNull List<DBSunshineDetail> list);

    @Update
    int b(@NotNull List<DBSunshineDetail> list);

    @Query("select MAX(modified_timestamp) from DBSunshineDetail where ssoid = :ssoid")
    long c(@NotNull String ssoid);

    @Query("delete from DBSunshineDetail where ssoid = :ssoid")
    int d(@NotNull String ssoid);

    @RawQuery
    @NotNull
    List<DBSunshineDetail> e(@NotNull SupportSQLiteQuery query);

    @Query("select * from DBSunshineDetail where ssoid = :ssoid and data_created_timestamp between :startTimestamp and :endTimestamp order by case when :sortOrder = 1 then data_created_timestamp end desc, case when :sortOrder = 0 then data_created_timestamp end asc")
    @Nullable
    List<DBSunshineDetail> f(@NotNull String ssoid, long startTimestamp, long endTimestamp, int sortOrder);

    @Query("select '' as ssoid, data_client, client_model, data_created_timestamp, sun_bathing, light_intensity, vitamin_d_ingestion, display, sync_status, modified_timestamp from DBSunshineDetail where ssoid = :ssoid and sync_status = 0 and vitamin_d_ingestion = 0 and data_created_timestamp between :startTimestamp and :endTimestamp order by case when :sortOrder = 1 then data_created_timestamp end desc, case when :sortOrder = 0 then data_created_timestamp end asc limit :limitCount")
    @NotNull
    List<DBSunshineDetail> g(long startTimestamp, long endTimestamp, int limitCount, int sortOrder, @NotNull String ssoid);

    @Query("select * from DBSunshineDetail where ssoid = :ssoid and data_created_timestamp between :startTimestamp and :endTimestamp order by case when :sortOrder = 1 then data_created_timestamp end desc, case when :sortOrder = 0 then data_created_timestamp end asc limit :count")
    @NotNull
    List<DBSunshineDetail> i(@NotNull String ssoid, long startTimestamp, long endTimestamp, int sortOrder, int count);

    @Query("select MAX(modified_timestamp) from DBSunshineDetail where ssoid = :ssoid and modified_timestamp between :startOfToday and :currentTime")
    long j(@NotNull String ssoid, long startOfToday, long currentTime);
}
