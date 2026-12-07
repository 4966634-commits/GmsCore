package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.RawQuery;
import androidx.room.Update;
import androidx.sqlite.db.SupportSQLiteQuery;
import com.heytap.databaseengineservice.db.table.bloodsugar.DBBloodSugarStat;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Dao
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0015\bg\u0018\u00002\u00020\u0001J\u001f\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\u0006\u0010\u0007J!\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\f\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u0004H'¢\u0006\u0004\b\f\u0010\u0007J/\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u000f2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u0004H'¢\u0006\u0004\b\u0010\u0010\u0011J+\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\b0\u000f2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00040\u000f2\u0006\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u0013\u0010\u0014J\u001d\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\b0\u00172\u0006\u0010\u0016\u001a\u00020\u0015H'¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u001b\u0010\u001cJ=\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\b0\u000f2\u0006\u0010\r\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u001d\u001a\u00020\u00042\u0006\u0010\u001e\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010!\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b!\u0010\"J!\u0010$\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010#\u001a\u00020\u0004H'¢\u0006\u0004\b$\u0010\nJ\u0017\u0010&\u001a\u00020\u001a2\u0006\u0010%\u001a\u00020\bH'¢\u0006\u0004\b&\u0010'J#\u0010)\u001a\b\u0012\u0004\u0012\u00020\u001a0\u000f2\f\u0010(\u001a\b\u0012\u0004\u0012\u00020\b0\u000fH'¢\u0006\u0004\b)\u0010*J\u0017\u0010+\u001a\u00020\u00042\u0006\u0010%\u001a\u00020\bH'¢\u0006\u0004\b+\u0010,J\u001d\u0010-\u001a\u00020\u00042\f\u0010(\u001a\b\u0012\u0004\u0012\u00020\b0\u000fH'¢\u0006\u0004\b-\u0010.¨\u0006/À\u0006\u0003"}, d2 = {"Lcom/oplus/aiunit/vision/pv1;", "", "", "ssoid", "", "today", "k", "(Ljava/lang/String;I)I", "Lcom/heytap/databaseengineservice/db/table/bloodsugar/DBBloodSugarStat;", "o", "(Ljava/lang/String;I)Lcom/heytap/databaseengineservice/db/table/bloodsugar/DBBloodSugarStat;", "oldestDay", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "startDate", "endDate", "", "e", "(Ljava/lang/String;II)Ljava/util/List;", "dateList", CmcdData.STREAM_TYPE_LIVE, "(Ljava/util/List;Ljava/lang/String;)Ljava/util/List;", "Landroidx/sqlite/db/SupportSQLiteQuery;", "query", "", "j", "(Landroidx/sqlite/db/SupportSQLiteQuery;)Ljava/util/List;", "", "c", "(Ljava/lang/String;)J", "limitCount", "sortOrder", "f", "(IIIILjava/lang/String;)Ljava/util/List;", "g", "(Ljava/lang/String;)I", "date", CmcdData.OBJECT_TYPE_MANIFEST, "bloodPressureStat", TtmlNode.TAG_P, "(Lcom/heytap/databaseengineservice/db/table/bloodsugar/DBBloodSugarStat;)J", "list", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/util/List;)Ljava/util/List;", "n", "(Lcom/heytap/databaseengineservice/db/table/bloodsugar/DBBloodSugarStat;)I", "b", "(Ljava/util/List;)I", "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public interface pv1 {
    @Insert(onConflict = 1)
    @NotNull
    List<Long> a(@NotNull List<DBBloodSugarStat> list);

    @Update
    int b(@NotNull List<DBBloodSugarStat> list);

    @Query("select MAX(modified_Timestamp) from DBBloodSugarStat where ssoid = :ssoid")
    long c(@NotNull String ssoid);

    @Query("select * from DBBloodSugarStat where ssoid = :ssoid and date between :startDate and :endDate and max_value > 0")
    @Nullable
    List<DBBloodSugarStat> e(@NotNull String ssoid, int startDate, int endDate);

    @Query("select '' as ssoid, data_client, client_model, date, timezone, avg_value, min_value, max_value, warning_counts, high_counts, normal_counts, low_counts, normal_percent, low_threshold, high_threshold, goal_achieved, device_active_timestamp, sync_status, modified_timestamp  from DBBloodSugarStat where ssoid = :ssoid and sync_status = 0 and date between :startDate and :endDate and max_value > 0 order by case when :sortOrder = 1 then date end desc, case when :sortOrder = 0 then date end asc limit :limitCount")
    @NotNull
    List<DBBloodSugarStat> f(int startDate, int endDate, int limitCount, int sortOrder, @NotNull String ssoid);

    @Query("delete from DBBloodSugarStat where ssoid = :ssoid")
    int g(@NotNull String ssoid);

    @Query("select min(date) from DBBloodSugarStat where ssoid = :ssoid and date >= :oldestDay")
    int i(@NotNull String ssoid, int oldestDay);

    @RawQuery
    @NotNull
    List<DBBloodSugarStat> j(@NotNull SupportSQLiteQuery query);

    @Query("select MAX(date) from DBBloodSugarStat where ssoid = :ssoid and date <= :today")
    int k(@NotNull String ssoid, int today);

    @Query("select * from DBBloodSugarStat where ssoid = :ssoid and date in (:dateList) and sync_status = 0")
    @NotNull
    List<DBBloodSugarStat> l(@NotNull List<Integer> dateList, @NotNull String ssoid);

    @Query("select * from DBBloodSugarStat where ssoid = :ssoid and date = :date")
    @Nullable
    DBBloodSugarStat m(@NotNull String ssoid, int date);

    @Update
    int n(@NotNull DBBloodSugarStat bloodPressureStat);

    @Query("select * from DBBloodSugarStat where ssoid = :ssoid and date <= :today order by date desc limit 1")
    @Nullable
    DBBloodSugarStat o(@NotNull String ssoid, int today);

    @Insert(onConflict = 1)
    long p(@NotNull DBBloodSugarStat bloodPressureStat);
}
