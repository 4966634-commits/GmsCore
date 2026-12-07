package com.oplus.aiunit.vision;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import com.heytap.databaseengineservice.db.table.snore.DBSnoreDbFileInfo;
import java.util.List;

@Dao
/* loaded from: classes8.dex */
public interface ljj {
    @Insert(onConflict = 1)
    List<Long> a(List<DBSnoreDbFileInfo> list);

    @Query("select * from DBSnoreDbFileInfo where client_file_id = :clientFileId")
    DBSnoreDbFileInfo b(String str);

    @Query("select client_file_id from DBSnoreDbFileInfo where ssoid = :ssoid and date = :date")
    List<String> c(String str, int i);

    @Query("update DBSnoreDbFileInfo set ssoid = :ssoid where ssoid = :noAccountSsoid")
    int d(String str, String str2);

    @Query("select * from DBSnoreDbFileInfo where ssoid = :ssoid and date between :startDay and :endDay")
    List<DBSnoreDbFileInfo> e(String str, int i, int i2);

    @Query("select * from DBSnoreDbFileInfo where ssoid = :ssoid and date = :date")
    List<DBSnoreDbFileInfo> f(String str, int i);

    @Query("select client_file_id from DBSnoreDbFileInfo where ssoid = :ssoid and date = :date")
    List<String> g(String str, int i);

    @Query("select client_file_id from DBSnoreDbFileInfo where ssoid = :ssoid and display = :display")
    List<String> h(String str, int i);

    @Query("select * from DBSnoreDbFileInfo where ssoid = :ssoid and start_timestamp between :startTimestamp and :endTimestamp order by start_timestamp desc limit :count")
    List<DBSnoreDbFileInfo> i(long j, long j2, int i, String str);

    @Delete
    int j(List<DBSnoreDbFileInfo> list);

    @Query("select * from DBSnoreDbFileInfo where ssoid = :ssoid and start_timestamp = :startTimestamp and end_timestamp = :endTimestamp")
    DBSnoreDbFileInfo k(String str, long j, long j2);

    @Query("select * from DBSnoreDbFileInfo where ssoid = :ssoid and sync_status = :syncStatus")
    List<DBSnoreDbFileInfo> l(String str, int i);
}
