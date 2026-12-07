package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;
import com.heytap.databaseengineservice.db.table.menstrualcycle.DBMenstrualCycleSymptom;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Dao
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u001b\bg\u0018\u00002\u00020\u0001JE\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u0007H'¢\u0006\u0004\b\r\u0010\u000eJ=\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u000f\u0010\u0010J=\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007H'¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u0013\u0010\u0014J+\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00040\u000b2\u0006\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u0016\u0010\u0017J=\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u0019\u0010\u0010J-\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H'¢\u0006\u0004\b\u001a\u0010\u001bJ#\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00040\u000b2\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH'¢\u0006\u0004\b\u001d\u0010\u001eJ\u001d\u0010\u001f\u001a\u00020\u00072\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH'¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010!\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b!\u0010\"J\u0017\u0010#\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b#\u0010\"J\u001f\u0010%\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010$\u001a\u00020\u0004H'¢\u0006\u0004\b%\u0010&¨\u0006'À\u0006\u0003"}, d2 = {"Lcom/oplus/aiunit/vision/fxb;", "", "", "ssoid", "", "startTime", "endTime", "", "display", "sortOrder", "limit", "", "Lcom/heytap/databaseengineservice/db/table/menstrualcycle/DBMenstrualCycleSymptom;", CmcdData.OBJECT_TYPE_MANIFEST, "(Ljava/lang/String;JJIII)Ljava/util/List;", CmcdData.STREAM_TYPE_LIVE, "(JJIILjava/lang/String;)Ljava/util/List;", "g", "(Ljava/lang/String;JJII)Ljava/util/List;", "c", "(Ljava/lang/String;)J", "dateList", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Ljava/util/List;Ljava/lang/String;)Ljava/util/List;", "limitCount", "e", "f", "(Ljava/lang/String;JJ)Ljava/util/List;", "list", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/util/List;)Ljava/util/List;", "b", "(Ljava/util/List;)I", "d", "(Ljava/lang/String;)I", "j", "watermark", "k", "(Ljava/lang/String;J)I", "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public interface fxb {
    @Insert(onConflict = 1)
    @NotNull
    List<Long> a(@NotNull List<DBMenstrualCycleSymptom> list);

    @Update
    int b(@NotNull List<DBMenstrualCycleSymptom> list);

    @Query("select MAX(modified_timestamp) from DBMenstrualCycleSymptom where ssoid = :ssoid")
    long c(@NotNull String ssoid);

    @Query("delete from DBMenstrualCycleSymptom where ssoid = :ssoid")
    int d(@NotNull String ssoid);

    @Query("select '' as ssoid, data_created_timestamp, data_client, client_model, type, value, update_timestamp, sync_status, modified_timestamp, display from DBMenstrualCycleSymptom where ssoid = :ssoid and sync_status = 0 and data_created_timestamp between :startTime and :endTime and value is not null order by case when :sortOrder = 1 then data_created_timestamp end desc, case when :sortOrder = 0 then data_created_timestamp end asc limit :limitCount")
    @NotNull
    List<DBMenstrualCycleSymptom> e(long startTime, long endTime, int limitCount, int sortOrder, @NotNull String ssoid);

    @Query("select * from DBMenstrualCycleSymptom where ssoid = :ssoid and data_created_timestamp between :startTime and :endTime order by data_created_timestamp, type desc")
    @NotNull
    List<DBMenstrualCycleSymptom> f(@NotNull String ssoid, long startTime, long endTime);

    @Query("select * from DBMenstrualCycleSymptom where ssoid = :ssoid and data_created_timestamp between :startTime and :endTime and display = :display order by case when :sortOrder = 1 then data_created_timestamp end desc, case when :sortOrder = 0 then data_created_timestamp end asc")
    @NotNull
    List<DBMenstrualCycleSymptom> g(@NotNull String ssoid, long startTime, long endTime, int display, int sortOrder);

    @Query("select * from DBMenstrualCycleSymptom where ssoid = :ssoid and data_created_timestamp in (:dateList) and sync_status = 0")
    @NotNull
    List<DBMenstrualCycleSymptom> i(@NotNull List<Long> dateList, @NotNull String ssoid);

    @Query("DELETE FROM DBMenstrualCycleSymptom WHERE ssoid = :ssoid")
    int j(@NotNull String ssoid);

    @Query("DELETE FROM DBMenstrualCycleSymptom WHERE ssoid = :ssoid AND update_timestamp <= :watermark")
    int k(@NotNull String ssoid, long watermark);

    @Query("select * from DBMenstrualCycleSymptom where ssoid = :ssoid and data_created_timestamp between :startTime and :endTime order by case when :sortOrder = 1 then data_created_timestamp end desc, case when :sortOrder = 0 then data_created_timestamp end asc limit :limit")
    @NotNull
    List<DBMenstrualCycleSymptom> l(long startTime, long endTime, int limit, int sortOrder, @NotNull String ssoid);

    @Query("select * from DBMenstrualCycleSymptom where ssoid = :ssoid and data_created_timestamp between :startTime and :endTime and display = :display order by case when :sortOrder = 1 then data_created_timestamp end desc, case when :sortOrder = 0 then data_created_timestamp end asc limit :limit")
    @NotNull
    List<DBMenstrualCycleSymptom> m(@NotNull String ssoid, long startTime, long endTime, int display, int sortOrder, int limit);
}
