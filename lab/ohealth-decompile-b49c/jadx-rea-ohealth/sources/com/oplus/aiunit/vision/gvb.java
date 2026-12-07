package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;
import com.heytap.databaseengineservice.db.table.datacollection.DBDataCollection;
import com.heytap.databaseengineservice.db.table.menstrualcycle.DBMenstrualCycle;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Dao
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\"\bg\u0018\u00002\u00020\u0001J=\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007H'¢\u0006\u0004\b\f\u0010\rJE\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u0007H'¢\u0006\u0004\b\u000f\u0010\u0010J=\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u0011\u0010\u0012J-\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H'¢\u0006\u0004\b\u0013\u0010\u0014J1\u0010\u0016\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007H'¢\u0006\u0004\b\u0016\u0010\u0017J+\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00040\n2\u0006\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u001b\u0010\u001cJ=\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u001d\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u001e\u0010\u0012J\u0017\u0010 \u001a\u00020\u00042\u0006\u0010\u001f\u001a\u00020\u000bH'¢\u0006\u0004\b \u0010!J#\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00040\n2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH'¢\u0006\u0004\b#\u0010$J\u001d\u0010%\u001a\u00020\u00072\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH'¢\u0006\u0004\b%\u0010&J\u0017\u0010'\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b'\u0010(J\u0017\u0010)\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b)\u0010(J\u001f\u0010+\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010*\u001a\u00020\u0004H'¢\u0006\u0004\b+\u0010,¨\u0006-À\u0006\u0003"}, d2 = {"Lcom/oplus/aiunit/vision/gvb;", "", "", "ssoid", "", "startTime", "endTime", "", "display", "sortOrder", "", "Lcom/heytap/databaseengineservice/db/table/menstrualcycle/DBMenstrualCycle;", "q", "(Ljava/lang/String;JJII)Ljava/util/List;", DBDataCollection.COUNT, "o", "(Ljava/lang/String;JJIII)Ljava/util/List;", CmcdData.OBJECT_TYPE_MANIFEST, "(JJIILjava/lang/String;)Ljava/util/List;", TtmlNode.TAG_P, "(Ljava/lang/String;JJ)Ljava/util/List;", "dataClient", CmcdData.STREAM_TYPE_LIVE, "(Ljava/lang/String;JLjava/lang/String;I)Lcom/heytap/databaseengineservice/db/table/menstrualcycle/DBMenstrualCycle;", "dateList", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Ljava/util/List;Ljava/lang/String;)Ljava/util/List;", "c", "(Ljava/lang/String;)J", "limitCount", "e", "dbMenstrualCycle", "n", "(Lcom/heytap/databaseengineservice/db/table/menstrualcycle/DBMenstrualCycle;)J", "list", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/util/List;)Ljava/util/List;", "b", "(Ljava/util/List;)I", "d", "(Ljava/lang/String;)I", "j", "watermark", "k", "(Ljava/lang/String;J)I", "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public interface gvb {
    @Insert(onConflict = 1)
    @NotNull
    List<Long> a(@NotNull List<DBMenstrualCycle> list);

    @Update
    int b(@NotNull List<DBMenstrualCycle> list);

    @Query("select MAX(modified_timestamp) from DBMenstrualCycle where ssoid = :ssoid")
    long c(@NotNull String ssoid);

    @Query("delete from DBMenstrualCycle where ssoid = :ssoid")
    int d(@NotNull String ssoid);

    @Query("select '' as ssoid, start_timestamp, end_timestamp, stop_type, data_client, client_model, display, update_timestamp, sync_status, modified_timestamp from DBMenstrualCycle where ssoid = :ssoid and sync_status = 0  and start_timestamp between :startTime and :endTime order by case when :sortOrder = 1 then start_timestamp end desc, case when :sortOrder = 0 then start_timestamp end asc limit :limitCount")
    @NotNull
    List<DBMenstrualCycle> e(long startTime, long endTime, int limitCount, int sortOrder, @NotNull String ssoid);

    @Query("select * from DBMenstrualCycle where ssoid = :ssoid and start_timestamp in (:dateList) and sync_status = 0")
    @NotNull
    List<DBMenstrualCycle> i(@NotNull List<Long> dateList, @NotNull String ssoid);

    @Query("DELETE FROM DBMenstrualCycle WHERE ssoid = :ssoid")
    int j(@NotNull String ssoid);

    @Query("DELETE FROM DBMenstrualCycle WHERE ssoid = :ssoid AND update_timestamp <= :watermark")
    int k(@NotNull String ssoid, long watermark);

    @Query("select * from DBMenstrualCycle where ssoid = :ssoid and start_timestamp = :startTime and data_client = :dataClient and display = :display order by start_timestamp desc")
    @Nullable
    DBMenstrualCycle l(@NotNull String ssoid, long startTime, @NotNull String dataClient, int display);

    @Query("select * from DBMenstrualCycle where ssoid = :ssoid and start_timestamp between :startTime and :endTime order by case when :sortOrder = 1 then start_timestamp end desc, case when :sortOrder = 0 then start_timestamp end asc limit :count")
    @NotNull
    List<DBMenstrualCycle> m(long startTime, long endTime, int count, int sortOrder, @NotNull String ssoid);

    @Insert(onConflict = 1)
    long n(@NotNull DBMenstrualCycle dbMenstrualCycle);

    @Query("select * from DBMenstrualCycle where ssoid = :ssoid and start_timestamp between :startTime and :endTime and display = :display order by case when :sortOrder = 1 then start_timestamp end desc, case when :sortOrder = 0 then start_timestamp end asc limit :count")
    @NotNull
    List<DBMenstrualCycle> o(@NotNull String ssoid, long startTime, long endTime, int display, int sortOrder, int count);

    @Query("select * from DBMenstrualCycle where ssoid = :ssoid and ((start_timestamp <= :endTime) and (end_timestamp >= :startTime)) and display != 0 order by start_timestamp desc")
    @NotNull
    List<DBMenstrualCycle> p(@NotNull String ssoid, long startTime, long endTime);

    @Query("select * from DBMenstrualCycle where ssoid = :ssoid and start_timestamp between :startTime and :endTime and display = :display order by case when :sortOrder = 1 then start_timestamp end desc, case when :sortOrder = 0 then start_timestamp end asc")
    @NotNull
    List<DBMenstrualCycle> q(@NotNull String ssoid, long startTime, long endTime, int display, int sortOrder);
}
