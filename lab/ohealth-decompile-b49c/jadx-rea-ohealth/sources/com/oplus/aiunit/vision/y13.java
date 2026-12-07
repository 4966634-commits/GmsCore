package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;
import com.heytap.databaseengineservice.db.table.cervicalspine.DBCervicalSpineAction;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Dao
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0011\bg\u0018\u00002\u00020\u0001J=\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007H'¢\u0006\u0004\b\f\u0010\rJ5\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0007H'¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u0010\u0010\u0011J=\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u0013\u0010\u0014J#\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00040\n2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH'¢\u0006\u0004\b\u0016\u0010\u0017J\u001d\u0010\u0018\u001a\u00020\u00072\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH'¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001a\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u001a\u0010\u001b¨\u0006\u001cÀ\u0006\u0003"}, d2 = {"Lcom/oplus/aiunit/vision/y13;", "", "", "ssoid", "", "startTime", "endTime", "", "limit", "sortOrder", "", "Lcom/heytap/databaseengineservice/db/table/cervicalspine/DBCervicalSpineAction;", CmcdData.STREAMING_FORMAT_HLS, "(Ljava/lang/String;JJII)Ljava/util/List;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Ljava/lang/String;JJI)Ljava/util/List;", "c", "(Ljava/lang/String;)J", "limitCount", "e", "(JJIILjava/lang/String;)Ljava/util/List;", "list", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/util/List;)Ljava/util/List;", "b", "(Ljava/util/List;)I", "d", "(Ljava/lang/String;)I", "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public interface y13 {
    @Insert(onConflict = 1)
    @NotNull
    List<Long> a(@NotNull List<DBCervicalSpineAction> list);

    @Update
    int b(@NotNull List<DBCervicalSpineAction> list);

    @Query("select MAX(modified_timestamp) from DBCervicalSpineAction where ssoid = :ssoid")
    long c(@NotNull String ssoid);

    @Query("delete from DBCervicalSpineAction where ssoid = :ssoid")
    int d(@NotNull String ssoid);

    @Query("select '' as ssoid, start_timestamp, data_client, client_model, detect_type_data, sync_status, modified_timestamp from DBCervicalSpineAction where ssoid = :ssoid and sync_status = 0 and start_timestamp between :startTime and :endTime and detect_type_data is not null order by case when :sortOrder = 1 then start_timestamp end desc, case when :sortOrder = 0 then start_timestamp end asc limit :limitCount")
    @NotNull
    List<DBCervicalSpineAction> e(long startTime, long endTime, int limitCount, int sortOrder, @NotNull String ssoid);

    @Query("select * from DBCervicalSpineAction where ssoid = :ssoid and start_timestamp between :startTime and :endTime  order by case when :sortOrder = 1 then start_timestamp end desc, case when :sortOrder = 0 then start_timestamp end asc limit :limit")
    @NotNull
    List<DBCervicalSpineAction> h(@NotNull String ssoid, long startTime, long endTime, int limit, int sortOrder);

    @Query("select * from DBCervicalSpineAction where ssoid = :ssoid and start_timestamp between :startTime and :endTime group by start_timestamp order by case when :sortOrder = 1 then start_timestamp end desc, case when :sortOrder = 0 then start_timestamp end asc")
    @NotNull
    List<DBCervicalSpineAction> i(@NotNull String ssoid, long startTime, long endTime, int sortOrder);
}
