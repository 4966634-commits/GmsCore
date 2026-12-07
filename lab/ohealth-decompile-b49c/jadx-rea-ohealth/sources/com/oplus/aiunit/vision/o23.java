package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.RawQuery;
import androidx.room.Update;
import androidx.sqlite.db.SupportSQLiteQuery;
import com.heytap.databaseengineservice.db.table.cervicalspine.DBCervicalSpine;
import com.heytap.databaseengineservice.db.table.datacollection.DataCollection;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Dao
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0010\bg\u0018\u00002\u00020\u0001J5\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H'¢\u0006\u0004\b\u000b\u0010\fJ=\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0007H'¢\u0006\u0004\b\u000e\u0010\u000fJ-\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00040\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H'¢\u0006\u0004\b\u0010\u0010\u0011J\u001d\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u0013\u001a\u00020\u0012H'¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u0016\u0010\u0017J=\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u0019\u0010\u001aJ#\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00040\t2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\n0\tH'¢\u0006\u0004\b\u001c\u0010\u001dJ\u001d\u0010\u001e\u001a\u00020\u00072\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\n0\tH'¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010 \u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b \u0010!¨\u0006\"À\u0006\u0003"}, d2 = {"Lcom/oplus/aiunit/vision/o23;", "", "", "ssoid", "", "startTime", "endTime", "", "sortOrder", "", "Lcom/heytap/databaseengineservice/db/table/cervicalspine/DBCervicalSpine;", "f", "(Ljava/lang/String;JJI)Ljava/util/List;", DataCollection.COUNT, CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Ljava/lang/String;JJII)Ljava/util/List;", TtmlNode.TAG_P, "(Ljava/lang/String;JJ)Ljava/util/List;", "Landroidx/sqlite/db/SupportSQLiteQuery;", "query", "o", "(Landroidx/sqlite/db/SupportSQLiteQuery;)Ljava/util/List;", "c", "(Ljava/lang/String;)J", "limitCount", "e", "(JJIILjava/lang/String;)Ljava/util/List;", "list", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/util/List;)Ljava/util/List;", "b", "(Ljava/util/List;)I", "d", "(Ljava/lang/String;)I", "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public interface o23 {
    @Insert(onConflict = 1)
    @NotNull
    List<Long> a(@NotNull List<DBCervicalSpine> list);

    @Update
    int b(@NotNull List<DBCervicalSpine> list);

    @Query("select MAX(modified_timestamp) from DBCervicalSpine where ssoid = :ssoid")
    long c(@NotNull String ssoid);

    @Query("delete from DBCervicalSpine where ssoid = :ssoid")
    int d(@NotNull String ssoid);

    @Query("select '' as ssoid, start_timestamp, end_timestamp, data_client, client_model, low_head_seconds, wear_seconds, good_seconds, mild_seconds, heavy_seconds, low_head_percent, sync_status, modified_timestamp from DBCervicalSpine where ssoid = :ssoid and sync_status = 0  and start_timestamp between :startTime and :endTime order by case when :sortOrder = 1 then start_timestamp end desc, case when :sortOrder = 0 then start_timestamp end asc limit :limitCount")
    @NotNull
    List<DBCervicalSpine> e(long startTime, long endTime, int limitCount, int sortOrder, @NotNull String ssoid);

    @Query("select * from DBCervicalSpine where ssoid = :ssoid and start_timestamp between :startTime and :endTime order by case when :sortOrder = 1 then start_timestamp end desc, case when :sortOrder = 0 then start_timestamp end asc")
    @NotNull
    List<DBCervicalSpine> f(@NotNull String ssoid, long startTime, long endTime, int sortOrder);

    @Query("select * from DBCervicalSpine where ssoid = :ssoid and start_timestamp between :startTime and :endTime order by case when :sortOrder = 1 then start_timestamp end desc, case when :sortOrder = 0 then start_timestamp end asc limit :count")
    @NotNull
    List<DBCervicalSpine> i(@NotNull String ssoid, long startTime, long endTime, int sortOrder, int count);

    @RawQuery
    @NotNull
    List<DBCervicalSpine> o(@NotNull SupportSQLiteQuery query);

    @Query("select start_timestamp from DBCervicalSpine where ssoid = :ssoid and start_timestamp between :startTime and :endTime and (good_seconds + mild_seconds + heavy_seconds) > 0 group by strftime('%Y-%m-%d', datetime(start_timestamp/1000+0800*36, 'unixepoch'))")
    @NotNull
    List<Long> p(@NotNull String ssoid, long startTime, long endTime);
}
