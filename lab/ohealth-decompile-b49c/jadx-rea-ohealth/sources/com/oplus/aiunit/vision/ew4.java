package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.RawQuery;
import androidx.sqlite.db.SupportSQLiteQuery;
import com.heytap.databaseengineservice.db.table.datacollection.DataCollection;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Dao
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\bg\u0018\u00002\u00020\u0001J7\u0010\t\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H'¢\u0006\u0004\b\t\u0010\nJ/\u0010\u000e\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000b2\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0006H'¢\u0006\u0004\b\u000e\u0010\u000fJ\u001d\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\u0006\u0010\u0011\u001a\u00020\u0010H'¢\u0006\u0004\b\u0014\u0010\u0015J#\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00122\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012H'¢\u0006\u0004\b\u0017\u0010\u0018¨\u0006\u0019À\u0006\u0003"}, d2 = {"Lcom/oplus/aiunit/vision/ew4;", "", "", "date", DataCollection.FIELD, DataCollection.BUSINESS, "", "ssoid", "clientId", "c", "(IIILjava/lang/String;Ljava/lang/String;)I", "", "startTimestamp", "endTimestamp", "b", "(JJILjava/lang/String;)Ljava/lang/String;", "Landroidx/sqlite/db/SupportSQLiteQuery;", "query", "", "Lcom/heytap/databaseengineservice/db/table/datacollection/DBDataCollection;", "j", "(Landroidx/sqlite/db/SupportSQLiteQuery;)Ljava/util/List;", "list", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/util/List;)Ljava/util/List;", "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public interface ew4 {
    @Insert(onConflict = 1)
    @NotNull
    List<Long> a(@NotNull List<DataCollection> list);

    @Query("select content from DBDataCollection where ssoid = :ssoid and start_timestamp between :startTimestamp and :endTimestamp and field = :field order by end_timestamp desc limit 1")
    @NotNull
    String b(long startTimestamp, long endTimestamp, int field, @NotNull String ssoid);

    @Query("select count from DBDataCollection where ssoid = :ssoid and date = :date and field = :field and client_id = :clientId and business = :business")
    int c(int date, int field, int business, @NotNull String ssoid, @NotNull String clientId);

    @RawQuery
    @NotNull
    List<DataCollection> j(@NotNull SupportSQLiteQuery query);
}
