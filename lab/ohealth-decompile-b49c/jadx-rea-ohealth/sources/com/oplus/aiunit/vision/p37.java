package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;
import com.heytap.databaseengineservice.db.table.exerciseload.DBExerciseIntensity;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Dao
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b\u0014\bg\u0018\u00002\u00020\u0001J1\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007H'¢\u0006\u0004\b\n\u0010\u000bJ)\u0010\f\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0002H'¢\u0006\u0004\b\f\u0010\rJ=\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\t0\u00102\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0002H'¢\u0006\u0004\b\u0011\u0010\u0012JE\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\t0\u00102\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0002H'¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u0016\u0010\u0017J=\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\t0\u00102\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u0019\u0010\u001aJ=\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\t0\u00102\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u001b\u0010\u001aJ#\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00040\u00102\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\t0\u0010H'¢\u0006\u0004\b\u001d\u0010\u001eJ\u001d\u0010\u001f\u001a\u00020\u00072\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\t0\u0010H'¢\u0006\u0004\b\u001f\u0010 J\u001f\u0010\"\u001a\u00020\u00072\u0006\u0010!\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\"\u0010#¨\u0006$À\u0006\u0003"}, d2 = {"Lcom/oplus/aiunit/vision/p37;", "", "", "ssoid", "", "startTime", "dataClient", "", "display", "Lcom/heytap/databaseengineservice/db/table/exerciseload/DBExerciseIntensity;", CmcdData.STREAM_TYPE_LIVE, "(Ljava/lang/String;JLjava/lang/String;I)Lcom/heytap/databaseengineservice/db/table/exerciseload/DBExerciseIntensity;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Ljava/lang/String;JLjava/lang/String;)Lcom/heytap/databaseengineservice/db/table/exerciseload/DBExerciseIntensity;", "endTime", "sortOrder", "", CmcdData.STREAMING_FORMAT_HLS, "(Ljava/lang/String;JJILjava/lang/String;)Ljava/util/List;", "limit", "f", "(Ljava/lang/String;JJIILjava/lang/String;)Ljava/util/List;", "c", "(Ljava/lang/String;)J", "limitCount", "e", "(JJIILjava/lang/String;)Ljava/util/List;", "g", "list", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/util/List;)Ljava/util/List;", "b", "(Ljava/util/List;)I", "noAccountSsoid", "d", "(Ljava/lang/String;Ljava/lang/String;)I", "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public interface p37 {
    @Insert(onConflict = 1)
    @NotNull
    List<Long> a(@NotNull List<DBExerciseIntensity> list);

    @Update
    int b(@NotNull List<DBExerciseIntensity> list);

    @Query("select MAX(modified_timestamp) from DBExerciseIntensity where ssoid = :ssoid")
    long c(@NotNull String ssoid);

    @Query("update DBExerciseIntensity set ssoid = :ssoid where ssoid = :noAccountSsoid")
    int d(@NotNull String noAccountSsoid, @NotNull String ssoid);

    @Query("select '' as ssoid, data_client, client_model, start_timestamp, sport_mode, duration, value, raw_exercise_intensity, algo_exercise_load, algo_result, flash_id, modify_source, update_timestamp, sync_to_device, display, sync_status, modified_timestamp from DBExerciseIntensity where ssoid = :ssoid and sync_status = 0 and start_timestamp between :startTime and :endTime order by case when :sortOrder = 1 then update_timestamp end desc, case when :sortOrder = 0 then update_timestamp end asc limit :limitCount")
    @NotNull
    List<DBExerciseIntensity> e(long startTime, long endTime, int limitCount, int sortOrder, @NotNull String ssoid);

    @Query("select * from DBExerciseIntensity where ssoid = :ssoid and data_client = :dataClient and display != 2 and start_timestamp between :startTime and :endTime order by  case when :sortOrder = 1 then update_timestamp end desc, case when :sortOrder = 0 then update_timestamp end asc limit :limit")
    @NotNull
    List<DBExerciseIntensity> f(@NotNull String ssoid, long startTime, long endTime, int sortOrder, int limit, @NotNull String dataClient);

    @Query("select * from DBExerciseIntensity where ssoid = :ssoid and start_timestamp between :startTime and :endTime and display != 2 order by case when :sortOrder = 1 then start_timestamp end desc, case when :sortOrder = 0 then start_timestamp end asc limit :limitCount")
    @NotNull
    List<DBExerciseIntensity> g(long startTime, long endTime, int limitCount, int sortOrder, @NotNull String ssoid);

    @Query("select * from DBExerciseIntensity where ssoid = :ssoid and data_client = :dataClient and display != 2 and start_timestamp between :startTime and :endTime order by case when :sortOrder = 1 then update_timestamp end desc, case when :sortOrder = 0 then update_timestamp end asc")
    @NotNull
    List<DBExerciseIntensity> h(@NotNull String ssoid, long startTime, long endTime, int sortOrder, @NotNull String dataClient);

    @Query("select * from DBExerciseIntensity where ssoid = :ssoid and start_timestamp = :startTime and data_client = :dataClient order by start_timestamp desc")
    @Nullable
    DBExerciseIntensity i(@NotNull String ssoid, long startTime, @NotNull String dataClient);

    @Query("select * from DBExerciseIntensity where ssoid = :ssoid and start_timestamp = :startTime and data_client = :dataClient and display = :display order by start_timestamp desc")
    @Nullable
    DBExerciseIntensity l(@NotNull String ssoid, long startTime, @NotNull String dataClient, int display);
}
