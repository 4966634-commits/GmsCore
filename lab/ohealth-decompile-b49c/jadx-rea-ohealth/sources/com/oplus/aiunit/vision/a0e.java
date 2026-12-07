package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;
import com.heytap.databaseengineservice.db.table.datacollection.DBDataCollection;
import com.heytap.databaseengineservice.db.table.menstrualcycle.DBOvulation;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Dao
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\t\n\u0002\b\u0013\bg\u0018\u00002\u00020\u0001J?\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0004H'¢\u0006\u0004\b\u000b\u0010\fJG\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u0004H'¢\u0006\u0004\b\u000e\u0010\u000fJ+\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\n0\t2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00040\t2\u0006\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u0014\u0010\u0015J=\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\u00132\u0006\u0010\u0019\u001a\u00020\nH'¢\u0006\u0004\b\u001a\u0010\u001bJ#\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00130\t2\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\n0\tH'¢\u0006\u0004\b\u001d\u0010\u001eJ\u001d\u0010\u001f\u001a\u00020\u00042\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\n0\tH'¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010!\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b!\u0010\"J\u001f\u0010$\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010#\u001a\u00020\u0013H'¢\u0006\u0004\b$\u0010%¨\u0006&À\u0006\u0003"}, d2 = {"Lcom/oplus/aiunit/vision/a0e;", "", "", "ssoid", "", "startDate", "endDate", "display", "sortOrder", "", "Lcom/heytap/databaseengineservice/db/table/menstrualcycle/DBOvulation;", "g", "(Ljava/lang/String;IIII)Ljava/util/List;", DBDataCollection.COUNT, "e", "(Ljava/lang/String;IIIII)Ljava/util/List;", "dateList", CmcdData.STREAM_TYPE_LIVE, "(Ljava/util/List;Ljava/lang/String;)Ljava/util/List;", "", "c", "(Ljava/lang/String;)J", "limitCount", "f", "(IIIILjava/lang/String;)Ljava/util/List;", "data", "d", "(Lcom/heytap/databaseengineservice/db/table/menstrualcycle/DBOvulation;)J", "list", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/util/List;)Ljava/util/List;", "b", "(Ljava/util/List;)I", "j", "(Ljava/lang/String;)I", "watermark", "k", "(Ljava/lang/String;J)I", "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public interface a0e {
    @Insert(onConflict = 1)
    @NotNull
    List<Long> a(@NotNull List<DBOvulation> list);

    @Update
    int b(@NotNull List<DBOvulation> list);

    @Query("select MAX(modified_timestamp) from DBOvulation where ssoid = :ssoid")
    long c(@NotNull String ssoid);

    @Insert(onConflict = 1)
    long d(@NotNull DBOvulation data);

    @Query("select * from DBOvulation where ssoid = :ssoid and ovula_date between :startDate and :endDate and display != :display order by case when :sortOrder = 1 then ovula_date end desc, case when :sortOrder = 0 then ovula_date end asc limit :count")
    @Nullable
    List<DBOvulation> e(@NotNull String ssoid, int startDate, int endDate, int display, int sortOrder, int count);

    @Query("select '' as ssoid, data_client, client_model, ovula_date, ovulation_pre_type, ovula_date_algor_time, ovula_begin_date, ovula_end_date, display, sync_status, modified_timestamp from DBOvulation where ssoid = :ssoid and sync_status = 0 and ovula_date between :startDate and :endDate order by case when :sortOrder = 1 then ovula_date end desc, case when :sortOrder = 0 then ovula_date end asc limit :limitCount")
    @NotNull
    List<DBOvulation> f(int startDate, int endDate, int limitCount, int sortOrder, @NotNull String ssoid);

    @Query("select * from DBOvulation where ssoid = :ssoid and ovula_date between :startDate and :endDate and display != :display order by case when :sortOrder = 1 then ovula_date end desc, case when :sortOrder = 0 then ovula_date end asc")
    @Nullable
    List<DBOvulation> g(@NotNull String ssoid, int startDate, int endDate, int display, int sortOrder);

    @Query("DELETE FROM DBOvulation WHERE ssoid = :ssoid")
    int j(@NotNull String ssoid);

    @Query("DELETE FROM DBOvulation WHERE ssoid = :ssoid AND ovula_date_algor_time <= :watermark")
    int k(@NotNull String ssoid, long watermark);

    @Query("select * from DBOvulation where ssoid = :ssoid and ovula_date in (:dateList) and sync_status = 0")
    @NotNull
    List<DBOvulation> l(@NotNull List<Integer> dateList, @NotNull String ssoid);
}
