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
import com.heytap.databaseengineservice.db.table.sunshine.DBSunshineStat;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Dao
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\r\bg\u0018\u00002\u00020\u0001J5\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H'¢\u0006\u0004\b\n\u0010\u000bJ=\u0010\r\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u0004H'¢\u0006\u0004\b\r\u0010\u000eJ%\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u0004H'¢\u0006\u0004\b\u0010\u0010\u0011J%\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u0004H'¢\u0006\u0004\b\u0012\u0010\u0011J+\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\t0\b2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00040\b2\u0006\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u0014\u0010\u0015J\u001d\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0017\u001a\u00020\u0016H'¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u001b\u0010\u001cJ=\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u001d\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u001e\u0010\u001fJ#\u0010!\u001a\b\u0012\u0004\u0012\u00020\u001a0\b2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\t0\bH'¢\u0006\u0004\b!\u0010\"J\u001d\u0010#\u001a\u00020\u00042\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\t0\bH'¢\u0006\u0004\b#\u0010$J\u0017\u0010%\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b%\u0010&¨\u0006'À\u0006\u0003"}, d2 = {"Lcom/oplus/aiunit/vision/uvl;", "", "", "ssoid", "", "startDate", "endDate", "sortOrder", "", "Lcom/heytap/databaseengineservice/db/table/sunshine/DBSunshineStat;", "n", "(Ljava/lang/String;III)Ljava/util/List;", DataCollection.COUNT, TtmlNode.TAG_P, "(Ljava/lang/String;IIII)Ljava/util/List;", "date", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Ljava/lang/String;I)Ljava/util/List;", "e", "dateList", CmcdData.STREAM_TYPE_LIVE, "(Ljava/util/List;Ljava/lang/String;)Ljava/util/List;", "Landroidx/sqlite/db/SupportSQLiteQuery;", "query", "j", "(Landroidx/sqlite/db/SupportSQLiteQuery;)Ljava/util/List;", "", "c", "(Ljava/lang/String;)J", "limitCount", "f", "(IIIILjava/lang/String;)Ljava/util/List;", "list", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/util/List;)Ljava/util/List;", "b", "(Ljava/util/List;)I", "d", "(Ljava/lang/String;)I", "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public interface uvl {
    @Insert(onConflict = 1)
    @NotNull
    List<Long> a(@NotNull List<DBSunshineStat> list);

    @Update
    int b(@NotNull List<DBSunshineStat> list);

    @Query("select MAX(modified_timestamp) from DBSunshineStat where ssoid = :ssoid")
    long c(@NotNull String ssoid);

    @Query("delete from DBSunshineStat where ssoid = :ssoid")
    int d(@NotNull String ssoid);

    @Query("select * from DBSunshineStat where ssoid = :ssoid and date = :date and target_duration > 0")
    @NotNull
    List<DBSunshineStat> e(@NotNull String ssoid, int date);

    @Query("select '' as ssoid, data_client, client_model, date, total_duration, target_duration, vitamin_d, vitamin_d_ingestion, vitamin_d_ingestion_time, avg_v_d, goal_complete, favorite_time, sunshine_type, sync_status, modified_timestamp from DBSunshineStat where ssoid = :ssoid and sync_status = 0 and (total_duration > 0 or target_duration > 0) and date between :startDate and :endDate order by case when :sortOrder = 1 then date end desc, case when :sortOrder = 0 then date end asc limit :limitCount")
    @NotNull
    List<DBSunshineStat> f(int startDate, int endDate, int limitCount, int sortOrder, @NotNull String ssoid);

    @Query("select * from DBSunshineStat where ssoid = :ssoid and date = :date")
    @NotNull
    List<DBSunshineStat> i(@NotNull String ssoid, int date);

    @RawQuery
    @NotNull
    List<DBSunshineStat> j(@NotNull SupportSQLiteQuery query);

    @Query("select * from DBSunshineStat where ssoid = :ssoid and date in (:dateList) and sync_status = 0")
    @NotNull
    List<DBSunshineStat> l(@NotNull List<Integer> dateList, @NotNull String ssoid);

    @Query("select * from DBSunshineStat where ssoid = :ssoid and date between :startDate and :endDate order by case when :sortOrder = 1 then date end desc, case when :sortOrder = 0 then date end asc")
    @NotNull
    List<DBSunshineStat> n(@NotNull String ssoid, int startDate, int endDate, int sortOrder);

    @Query("select * from DBSunshineStat where ssoid = :ssoid and date between :startDate and :endDate order by case when :sortOrder = 1 then date end desc, case when :sortOrder = 0 then date end asc limit :count")
    @NotNull
    List<DBSunshineStat> p(@NotNull String ssoid, int startDate, int endDate, int sortOrder, int count);
}
