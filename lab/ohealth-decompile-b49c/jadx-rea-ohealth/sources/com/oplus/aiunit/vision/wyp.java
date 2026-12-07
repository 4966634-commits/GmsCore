package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.RawQuery;
import androidx.room.Update;
import androidx.sqlite.db.SupportSQLiteQuery;
import com.heytap.databaseengineservice.db.table.datacollection.DataCollection;
import com.heytap.databaseengineservice.db.table.wristtemperature.DBWristTemperatureStat;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Dao
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0019\bg\u0018\u00002\u00020\u0001J\u001f\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\t\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0004H'¢\u0006\u0004\b\t\u0010\u0007J5\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u0004H'¢\u0006\u0004\b\u000f\u0010\u0010J=\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u0002H'¢\u0006\u0004\b\u0012\u0010\u0013J=\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u0004H'¢\u0006\u0004\b\u0015\u0010\u0016J!\u0010\u0018\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u0004H'¢\u0006\u0004\b\u0018\u0010\u0019J+\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00040\r2\u0006\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u001b\u0010\u001cJ\u001f\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r2\u0006\u0010\u001e\u001a\u00020\u001dH'¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010\"\u001a\u00020!2\u0006\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\"\u0010#J=\u0010%\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010$\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b%\u0010&J\u0017\u0010'\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b'\u0010(JA\u0010-\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u00042\u0006\u0010)\u001a\u00020\u00022\u0006\u0010*\u001a\u00020!2\u0006\u0010+\u001a\u00020!2\u0006\u0010,\u001a\u00020\u0002H'¢\u0006\u0004\b-\u0010.J\u0017\u00100\u001a\u00020!2\u0006\u0010/\u001a\u00020\u000eH'¢\u0006\u0004\b0\u00101J#\u00103\u001a\b\u0012\u0004\u0012\u00020!0\r2\f\u00102\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH'¢\u0006\u0004\b3\u00104J\u0017\u00105\u001a\u00020\u00042\u0006\u0010/\u001a\u00020\u000eH'¢\u0006\u0004\b5\u00106J\u001d\u00107\u001a\u00020\u00042\f\u00102\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH'¢\u0006\u0004\b7\u00108J\u0017\u00109\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b9\u0010(¨\u0006:À\u0006\u0003"}, d2 = {"Lcom/oplus/aiunit/vision/wyp;", "", "", "ssoid", "", "today", "k", "(Ljava/lang/String;I)I", "oldestDay", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "startDate", "endDate", "sortOrder", "", "Lcom/heytap/databaseengineservice/db/table/wristtemperature/DBWristTemperatureStat;", "n", "(Ljava/lang/String;III)Ljava/util/List;", "dataClient", CmcdData.STREAM_TYPE_LIVE, "(Ljava/lang/String;IIILjava/lang/String;)Ljava/util/List;", DataCollection.COUNT, TtmlNode.TAG_P, "(Ljava/lang/String;IIII)Ljava/util/List;", "date", CmcdData.OBJECT_TYPE_MANIFEST, "(Ljava/lang/String;I)Lcom/heytap/databaseengineservice/db/table/wristtemperature/DBWristTemperatureStat;", "dateList", CmcdData.STREAMING_FORMAT_HLS, "(Ljava/util/List;Ljava/lang/String;)Ljava/util/List;", "Landroidx/sqlite/db/SupportSQLiteQuery;", "query", "o", "(Landroidx/sqlite/db/SupportSQLiteQuery;)Ljava/util/List;", "", "c", "(Ljava/lang/String;)J", "limitCount", "f", "(IIIILjava/lang/String;)Ljava/util/List;", "g", "(Ljava/lang/String;)I", "timezone", "startTime", "endTime", "groupBy", "e", "(Ljava/lang/String;ILjava/lang/String;JJLjava/lang/String;)Lcom/heytap/databaseengineservice/db/table/wristtemperature/DBWristTemperatureStat;", "data", "q", "(Lcom/heytap/databaseengineservice/db/table/wristtemperature/DBWristTemperatureStat;)J", "list", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/util/List;)Ljava/util/List;", "j", "(Lcom/heytap/databaseengineservice/db/table/wristtemperature/DBWristTemperatureStat;)I", "b", "(Ljava/util/List;)I", "d", "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public interface wyp {
    @Insert(onConflict = 1)
    @NotNull
    List<Long> a(@NotNull List<DBWristTemperatureStat> list);

    @Update
    int b(@NotNull List<DBWristTemperatureStat> list);

    @Query("select MAX(modified_timestamp) from DBWristTemperatureStat where ssoid = :ssoid")
    long c(@NotNull String ssoid);

    @Query("delete from DBWristTemperatureStat where ssoid = :ssoid")
    int d(@NotNull String ssoid);

    @Query("select ssoid, :date as date, :timezone as timezone, data_client, client_model, min(value - base_line) as min_value, max(value - base_line) as max_value, confidence, 0 as day_baseline_value, 0 as value, 0 as symptoms, 0 as actions, 0 as update_timestamp, sync_status, 0 as modified_timestamp from DBWristTemperature where ssoid = :ssoid and start_timestamp between :startTime and :endTime and confidence = 1 group by :groupBy order by start_timestamp asc limit 1")
    @Nullable
    DBWristTemperatureStat e(@NotNull String ssoid, int date, @NotNull String timezone, long startTime, long endTime, @NotNull String groupBy);

    @Query("select '' as ssoid, data_client, client_model, date, timezone, day_baseline_value, value, confidence, min_value, max_value, symptoms, actions, update_timestamp, sync_status, modified_timestamp from DBWristTemperatureStat where ssoid = :ssoid and sync_status = 0 and date between :startDate and :endDate order by case when :sortOrder = 1 then date end desc, case when :sortOrder = 0 then date end asc limit :limitCount")
    @NotNull
    List<DBWristTemperatureStat> f(int startDate, int endDate, int limitCount, int sortOrder, @NotNull String ssoid);

    @Query("delete from DBWristTemperatureStat where ssoid = :ssoid")
    int g(@NotNull String ssoid);

    @Query("select * from DBWristTemperatureStat where ssoid = :ssoid and date in (:dateList) and sync_status = 0")
    @NotNull
    List<DBWristTemperatureStat> h(@NotNull List<Integer> dateList, @NotNull String ssoid);

    @Query("select min(date) from DBWristTemperatureStat where ssoid = :ssoid and date >= :oldestDay")
    int i(@NotNull String ssoid, int oldestDay);

    @Update
    int j(@NotNull DBWristTemperatureStat data);

    @Query("select MAX(date) from DBWristTemperatureStat where ssoid = :ssoid and date <= :today")
    int k(@NotNull String ssoid, int today);

    @Query("select * from DBWristTemperatureStat where ssoid = :ssoid and date between :startDate and :endDate and data_client = :dataClient order by case when :sortOrder = 1 then date end desc, case when :sortOrder = 0 then date end asc")
    @NotNull
    List<DBWristTemperatureStat> l(@NotNull String ssoid, int startDate, int endDate, int sortOrder, @NotNull String dataClient);

    @Query("select * from DBWristTemperatureStat where ssoid = :ssoid and date = :date")
    @Nullable
    DBWristTemperatureStat m(@NotNull String ssoid, int date);

    @Query("select * from DBWristTemperatureStat where ssoid = :ssoid and date between :startDate and :endDate order by case when :sortOrder = 1 then date end desc, case when :sortOrder = 0 then date end asc")
    @NotNull
    List<DBWristTemperatureStat> n(@NotNull String ssoid, int startDate, int endDate, int sortOrder);

    @RawQuery
    @Nullable
    List<DBWristTemperatureStat> o(@NotNull SupportSQLiteQuery query);

    @Query("select * from DBWristTemperatureStat where ssoid = :ssoid and date between :startDate and :endDate order by case when :sortOrder = 1 then date end desc, case when :sortOrder = 0 then date end asc limit :count")
    @NotNull
    List<DBWristTemperatureStat> p(@NotNull String ssoid, int startDate, int endDate, int sortOrder, int count);

    @Insert(onConflict = 1)
    long q(@NotNull DBWristTemperatureStat data);
}
