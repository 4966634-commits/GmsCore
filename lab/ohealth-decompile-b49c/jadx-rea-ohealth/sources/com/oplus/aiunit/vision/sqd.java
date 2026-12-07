package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;
import androidx.room.EntityDeleteOrUpdateAdapter;
import androidx.room.EntityInsertAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomRawQuery;
import androidx.room.RoomSQLiteQuery;
import androidx.room.util.DBUtil;
import androidx.room.util.SQLiteConnectionUtil;
import androidx.room.util.SQLiteStatementUtil;
import androidx.room.util.StringUtil;
import androidx.sqlite.SQLiteConnection;
import androidx.sqlite.SQLiteStatement;
import androidx.sqlite.db.SupportSQLiteQuery;
import com.heytap.databaseengineservice.db.table.snore.DBOsaResult;
import com.heytap.databaseengineservice.db.table.snore.DBSnoreOsaSummarize;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* loaded from: classes8.dex */
public final class sqd implements aqd {
    public final RoomDatabase a;
    public final EntityInsertAdapter<DBOsaResult> b = new a();
    public final EntityDeleteOrUpdateAdapter<DBOsaResult> c = new b();
    public final EntityDeleteOrUpdateAdapter<DBOsaResult> d = new c();

    public class a extends EntityInsertAdapter<DBOsaResult> {
        public a() {
        }

        @Override // androidx.room.EntityInsertAdapter
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull SQLiteStatement sQLiteStatement, DBOsaResult dBOsaResult) {
            if (dBOsaResult.getSsoid() == null) {
                sQLiteStatement.mo4746bindNull(1);
            } else {
                sQLiteStatement.mo4747bindText(1, dBOsaResult.getSsoid());
            }
            sQLiteStatement.mo4745bindLong(2, dBOsaResult.getDate());
            if (dBOsaResult.getTimezone() == null) {
                sQLiteStatement.mo4746bindNull(3);
            } else {
                sQLiteStatement.mo4747bindText(3, dBOsaResult.getTimezone());
            }
            sQLiteStatement.mo4745bindLong(4, dBOsaResult.getFirstSleepTime());
            sQLiteStatement.mo4745bindLong(5, dBOsaResult.getLastSleepTime());
            sQLiteStatement.mo4745bindLong(6, dBOsaResult.getFirstSpo2Time());
            sQLiteStatement.mo4745bindLong(7, dBOsaResult.getLastSpo2Time());
            sQLiteStatement.mo4745bindLong(8, dBOsaResult.getFirstHrvTime());
            sQLiteStatement.mo4745bindLong(9, dBOsaResult.getLastHrvTime());
            sQLiteStatement.mo4745bindLong(10, dBOsaResult.getFirstSnoreInfoTime());
            sQLiteStatement.mo4745bindLong(11, dBOsaResult.getLastSnoreInfoTime());
            if (dBOsaResult.getRecordTimeInterval() == null) {
                sQLiteStatement.mo4746bindNull(12);
            } else {
                sQLiteStatement.mo4747bindText(12, dBOsaResult.getRecordTimeInterval());
            }
            sQLiteStatement.mo4745bindLong(13, dBOsaResult.getOsaLevel());
            if (dBOsaResult.getSnoreResultBean() == null) {
                sQLiteStatement.mo4746bindNull(14);
            } else {
                sQLiteStatement.mo4747bindText(14, dBOsaResult.getSnoreResultBean());
            }
            if (dBOsaResult.getTypicalFragmentBeanList() == null) {
                sQLiteStatement.mo4746bindNull(15);
            } else {
                sQLiteStatement.mo4747bindText(15, dBOsaResult.getTypicalFragmentBeanList());
            }
            sQLiteStatement.mo4745bindLong(16, dBOsaResult.getTypicalFragmentNum());
            if (dBOsaResult.getOsaFeature() == null) {
                sQLiteStatement.mo4746bindNull(17);
            } else {
                sQLiteStatement.mo4747bindText(17, dBOsaResult.getOsaFeature());
            }
            sQLiteStatement.mo4745bindLong(18, dBOsaResult.getSleepBreathType());
            sQLiteStatement.mo4745bindLong(19, dBOsaResult.getInvalidSpo2Ratio());
            sQLiteStatement.mo4745bindLong(20, dBOsaResult.getSnoreRatio());
            if (dBOsaResult.getExtension() == null) {
                sQLiteStatement.mo4746bindNull(21);
            } else {
                sQLiteStatement.mo4747bindText(21, dBOsaResult.getExtension());
            }
            sQLiteStatement.mo4745bindLong(22, dBOsaResult.getSyncStatus());
            sQLiteStatement.mo4745bindLong(23, dBOsaResult.getModifiedTimestamp());
            sQLiteStatement.mo4745bindLong(24, dBOsaResult.getUpdated());
            sQLiteStatement.mo4745bindLong(25, dBOsaResult.getVersion());
            if (dBOsaResult.getSnoreFileDataIdList() == null) {
                sQLiteStatement.mo4746bindNull(26);
            } else {
                sQLiteStatement.mo4747bindText(26, dBOsaResult.getSnoreFileDataIdList());
            }
            if (dBOsaResult.getAhi() == null) {
                sQLiteStatement.mo4746bindNull(27);
            } else {
                sQLiteStatement.mo4744bindDouble(27, dBOsaResult.getAhi().floatValue());
            }
            sQLiteStatement.mo4745bindLong(28, dBOsaResult.getFromType());
            sQLiteStatement.mo4745bindLong(29, dBOsaResult.getSilencedRatio());
            sQLiteStatement.mo4745bindLong(30, dBOsaResult.getSilencedTime());
        }

        @Override // androidx.room.EntityInsertAdapter
        @NonNull
        public String createQuery() {
            return "INSERT OR REPLACE INTO `DBOsaResult` (`ssoid`,`date`,`timezone`,`first_sleep_time`,`last_sleep_time`,`first_spo2_time`,`last_spo2_time`,`first_hrv_time`,`last_hrv_time`,`first_snore_info_time`,`last_snore_info_time`,`record_time_interval`,`osa_level`,`snore_result_bean`,`typical_fragment`,`typical_fragment_num`,`osa_feature`,`sleep_breath_type`,`invalid_spo2_ratio`,`snore_ratio`,`extension`,`sync_status`,`modified_timestamp`,`updated`,`version`,`snore_file_id_list`,`ahi`,`from_type`,`silenced_ratio`,`silenced_time`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
        }
    }

    public class b extends EntityDeleteOrUpdateAdapter<DBOsaResult> {
        public b() {
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull SQLiteStatement sQLiteStatement, DBOsaResult dBOsaResult) {
            if (dBOsaResult.getSsoid() == null) {
                sQLiteStatement.mo4746bindNull(1);
            } else {
                sQLiteStatement.mo4747bindText(1, dBOsaResult.getSsoid());
            }
            sQLiteStatement.mo4745bindLong(2, dBOsaResult.getDate());
            sQLiteStatement.mo4745bindLong(3, dBOsaResult.getVersion());
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        @NonNull
        public String createQuery() {
            return "DELETE FROM `DBOsaResult` WHERE `ssoid` = ? AND `date` = ? AND `version` = ?";
        }
    }

    public class c extends EntityDeleteOrUpdateAdapter<DBOsaResult> {
        public c() {
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull SQLiteStatement sQLiteStatement, DBOsaResult dBOsaResult) {
            if (dBOsaResult.getSsoid() == null) {
                sQLiteStatement.mo4746bindNull(1);
            } else {
                sQLiteStatement.mo4747bindText(1, dBOsaResult.getSsoid());
            }
            sQLiteStatement.mo4745bindLong(2, dBOsaResult.getDate());
            if (dBOsaResult.getTimezone() == null) {
                sQLiteStatement.mo4746bindNull(3);
            } else {
                sQLiteStatement.mo4747bindText(3, dBOsaResult.getTimezone());
            }
            sQLiteStatement.mo4745bindLong(4, dBOsaResult.getFirstSleepTime());
            sQLiteStatement.mo4745bindLong(5, dBOsaResult.getLastSleepTime());
            sQLiteStatement.mo4745bindLong(6, dBOsaResult.getFirstSpo2Time());
            sQLiteStatement.mo4745bindLong(7, dBOsaResult.getLastSpo2Time());
            sQLiteStatement.mo4745bindLong(8, dBOsaResult.getFirstHrvTime());
            sQLiteStatement.mo4745bindLong(9, dBOsaResult.getLastHrvTime());
            sQLiteStatement.mo4745bindLong(10, dBOsaResult.getFirstSnoreInfoTime());
            sQLiteStatement.mo4745bindLong(11, dBOsaResult.getLastSnoreInfoTime());
            if (dBOsaResult.getRecordTimeInterval() == null) {
                sQLiteStatement.mo4746bindNull(12);
            } else {
                sQLiteStatement.mo4747bindText(12, dBOsaResult.getRecordTimeInterval());
            }
            sQLiteStatement.mo4745bindLong(13, dBOsaResult.getOsaLevel());
            if (dBOsaResult.getSnoreResultBean() == null) {
                sQLiteStatement.mo4746bindNull(14);
            } else {
                sQLiteStatement.mo4747bindText(14, dBOsaResult.getSnoreResultBean());
            }
            if (dBOsaResult.getTypicalFragmentBeanList() == null) {
                sQLiteStatement.mo4746bindNull(15);
            } else {
                sQLiteStatement.mo4747bindText(15, dBOsaResult.getTypicalFragmentBeanList());
            }
            sQLiteStatement.mo4745bindLong(16, dBOsaResult.getTypicalFragmentNum());
            if (dBOsaResult.getOsaFeature() == null) {
                sQLiteStatement.mo4746bindNull(17);
            } else {
                sQLiteStatement.mo4747bindText(17, dBOsaResult.getOsaFeature());
            }
            sQLiteStatement.mo4745bindLong(18, dBOsaResult.getSleepBreathType());
            sQLiteStatement.mo4745bindLong(19, dBOsaResult.getInvalidSpo2Ratio());
            sQLiteStatement.mo4745bindLong(20, dBOsaResult.getSnoreRatio());
            if (dBOsaResult.getExtension() == null) {
                sQLiteStatement.mo4746bindNull(21);
            } else {
                sQLiteStatement.mo4747bindText(21, dBOsaResult.getExtension());
            }
            sQLiteStatement.mo4745bindLong(22, dBOsaResult.getSyncStatus());
            sQLiteStatement.mo4745bindLong(23, dBOsaResult.getModifiedTimestamp());
            sQLiteStatement.mo4745bindLong(24, dBOsaResult.getUpdated());
            sQLiteStatement.mo4745bindLong(25, dBOsaResult.getVersion());
            if (dBOsaResult.getSnoreFileDataIdList() == null) {
                sQLiteStatement.mo4746bindNull(26);
            } else {
                sQLiteStatement.mo4747bindText(26, dBOsaResult.getSnoreFileDataIdList());
            }
            if (dBOsaResult.getAhi() == null) {
                sQLiteStatement.mo4746bindNull(27);
            } else {
                sQLiteStatement.mo4744bindDouble(27, dBOsaResult.getAhi().floatValue());
            }
            sQLiteStatement.mo4745bindLong(28, dBOsaResult.getFromType());
            sQLiteStatement.mo4745bindLong(29, dBOsaResult.getSilencedRatio());
            sQLiteStatement.mo4745bindLong(30, dBOsaResult.getSilencedTime());
            if (dBOsaResult.getSsoid() == null) {
                sQLiteStatement.mo4746bindNull(31);
            } else {
                sQLiteStatement.mo4747bindText(31, dBOsaResult.getSsoid());
            }
            sQLiteStatement.mo4745bindLong(32, dBOsaResult.getDate());
            sQLiteStatement.mo4745bindLong(33, dBOsaResult.getVersion());
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        @NonNull
        public String createQuery() {
            return "UPDATE OR ABORT `DBOsaResult` SET `ssoid` = ?,`date` = ?,`timezone` = ?,`first_sleep_time` = ?,`last_sleep_time` = ?,`first_spo2_time` = ?,`last_spo2_time` = ?,`first_hrv_time` = ?,`last_hrv_time` = ?,`first_snore_info_time` = ?,`last_snore_info_time` = ?,`record_time_interval` = ?,`osa_level` = ?,`snore_result_bean` = ?,`typical_fragment` = ?,`typical_fragment_num` = ?,`osa_feature` = ?,`sleep_breath_type` = ?,`invalid_spo2_ratio` = ?,`snore_ratio` = ?,`extension` = ?,`sync_status` = ?,`modified_timestamp` = ?,`updated` = ?,`version` = ?,`snore_file_id_list` = ?,`ahi` = ?,`from_type` = ?,`silenced_ratio` = ?,`silenced_time` = ? WHERE `ssoid` = ? AND `date` = ? AND `version` = ?";
        }
    }

    public sqd(@NonNull RoomDatabase roomDatabase) {
        this.a = roomDatabase;
    }

    public static /* synthetic */ Integer A(String str, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("delete from DBOsaResult where ssoid = ?");
        try {
            if (str == null) {
                sQLiteStatementPrepare.mo4746bindNull(1);
            } else {
                sQLiteStatementPrepare.mo4747bindText(1, str);
            }
            sQLiteStatementPrepare.step();
            Integer numValueOf = Integer.valueOf(SQLiteConnectionUtil.getTotalChangedRows(sQLiteConnection));
            sQLiteStatementPrepare.close();
            return numValueOf;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static /* synthetic */ DBOsaResult D(String str, int i, int i2, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select * from DBOsaResult where ssoid = ? and date = ? and version = ?");
        try {
            if (str == null) {
                sQLiteStatementPrepare.mo4746bindNull(1);
            } else {
                sQLiteStatementPrepare.mo4747bindText(1, str);
            }
            sQLiteStatementPrepare.mo4745bindLong(2, i);
            sQLiteStatementPrepare.mo4745bindLong(3, i2);
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "ssoid");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "date");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "timezone");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "first_sleep_time");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "last_sleep_time");
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "first_spo2_time");
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "last_spo2_time");
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "first_hrv_time");
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "last_hrv_time");
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "first_snore_info_time");
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "last_snore_info_time");
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "record_time_interval");
            int columnIndexOrThrow13 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "osa_level");
            int columnIndexOrThrow14 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "snore_result_bean");
            int columnIndexOrThrow15 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "typical_fragment");
            int columnIndexOrThrow16 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "typical_fragment_num");
            int columnIndexOrThrow17 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "osa_feature");
            int columnIndexOrThrow18 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sleep_breath_type");
            int columnIndexOrThrow19 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "invalid_spo2_ratio");
            int columnIndexOrThrow20 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "snore_ratio");
            int columnIndexOrThrow21 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "extension");
            int columnIndexOrThrow22 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sync_status");
            int columnIndexOrThrow23 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "modified_timestamp");
            int columnIndexOrThrow24 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "updated");
            int columnIndexOrThrow25 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "version");
            int columnIndexOrThrow26 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "snore_file_id_list");
            int columnIndexOrThrow27 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "ahi");
            int columnIndexOrThrow28 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "from_type");
            int columnIndexOrThrow29 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBSnoreOsaSummarize.SILENCED_RATIO);
            int columnIndexOrThrow30 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBSnoreOsaSummarize.SILENCED_TIME);
            DBOsaResult dBOsaResult = null;
            if (sQLiteStatementPrepare.step()) {
                DBOsaResult dBOsaResult2 = new DBOsaResult();
                dBOsaResult2.setSsoid(sQLiteStatementPrepare.isNull(columnIndexOrThrow) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow));
                dBOsaResult2.setDate((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow2));
                dBOsaResult2.setTimezone(sQLiteStatementPrepare.isNull(columnIndexOrThrow3) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow3));
                dBOsaResult2.setFirstSleepTime(sQLiteStatementPrepare.getLong(columnIndexOrThrow4));
                dBOsaResult2.setLastSleepTime(sQLiteStatementPrepare.getLong(columnIndexOrThrow5));
                dBOsaResult2.setFirstSpo2Time(sQLiteStatementPrepare.getLong(columnIndexOrThrow6));
                dBOsaResult2.setLastSpo2Time(sQLiteStatementPrepare.getLong(columnIndexOrThrow7));
                dBOsaResult2.setFirstHrvTime(sQLiteStatementPrepare.getLong(columnIndexOrThrow8));
                dBOsaResult2.setLastHrvTime(sQLiteStatementPrepare.getLong(columnIndexOrThrow9));
                dBOsaResult2.setFirstSnoreInfoTime(sQLiteStatementPrepare.getLong(columnIndexOrThrow10));
                dBOsaResult2.setLastSnoreInfoTime(sQLiteStatementPrepare.getLong(columnIndexOrThrow11));
                dBOsaResult2.setRecordTimeInterval(sQLiteStatementPrepare.isNull(columnIndexOrThrow12) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow12));
                dBOsaResult2.setOsaLevel((byte) sQLiteStatementPrepare.getLong(columnIndexOrThrow13));
                dBOsaResult2.setSnoreResultBean(sQLiteStatementPrepare.isNull(columnIndexOrThrow14) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow14));
                dBOsaResult2.setTypicalFragmentBeanList(sQLiteStatementPrepare.isNull(columnIndexOrThrow15) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow15));
                dBOsaResult2.setTypicalFragmentNum((byte) sQLiteStatementPrepare.getLong(columnIndexOrThrow16));
                dBOsaResult2.setOsaFeature(sQLiteStatementPrepare.isNull(columnIndexOrThrow17) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow17));
                dBOsaResult2.setSleepBreathType((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow18));
                dBOsaResult2.setInvalidSpo2Ratio((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow19));
                dBOsaResult2.setSnoreRatio((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow20));
                dBOsaResult2.setExtension(sQLiteStatementPrepare.isNull(columnIndexOrThrow21) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow21));
                dBOsaResult2.setSyncStatus((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow22));
                dBOsaResult2.setModifiedTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow23));
                dBOsaResult2.setUpdated((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow24));
                dBOsaResult2.setVersion((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow25));
                dBOsaResult2.setSnoreFileDataIdList(sQLiteStatementPrepare.isNull(columnIndexOrThrow26) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow26));
                dBOsaResult2.setAhi(sQLiteStatementPrepare.isNull(columnIndexOrThrow27) ? null : Float.valueOf((float) sQLiteStatementPrepare.getDouble(columnIndexOrThrow27)));
                dBOsaResult2.setFromType((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow28));
                dBOsaResult2.setSilencedRatio((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow29));
                dBOsaResult2.setSilencedTime((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow30));
                dBOsaResult = dBOsaResult2;
            }
            sQLiteStatementPrepare.close();
            return dBOsaResult;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static /* synthetic */ List E(String str, int i, int i2, SQLiteConnection sQLiteConnection) {
        int i3;
        String text;
        int i4;
        String text2;
        int i5;
        int i6;
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select * from DBOsaResult where ssoid = ? and date between ? and ? order by date desc");
        try {
            if (str == null) {
                sQLiteStatementPrepare.mo4746bindNull(1);
            } else {
                sQLiteStatementPrepare.mo4747bindText(1, str);
            }
            sQLiteStatementPrepare.mo4745bindLong(2, i);
            sQLiteStatementPrepare.mo4745bindLong(3, i2);
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "ssoid");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "date");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "timezone");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "first_sleep_time");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "last_sleep_time");
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "first_spo2_time");
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "last_spo2_time");
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "first_hrv_time");
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "last_hrv_time");
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "first_snore_info_time");
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "last_snore_info_time");
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "record_time_interval");
            int columnIndexOrThrow13 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "osa_level");
            int columnIndexOrThrow14 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "snore_result_bean");
            int columnIndexOrThrow15 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "typical_fragment");
            int columnIndexOrThrow16 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "typical_fragment_num");
            int columnIndexOrThrow17 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "osa_feature");
            int columnIndexOrThrow18 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sleep_breath_type");
            int columnIndexOrThrow19 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "invalid_spo2_ratio");
            int columnIndexOrThrow20 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "snore_ratio");
            int columnIndexOrThrow21 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "extension");
            int columnIndexOrThrow22 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sync_status");
            int columnIndexOrThrow23 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "modified_timestamp");
            int columnIndexOrThrow24 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "updated");
            int columnIndexOrThrow25 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "version");
            int columnIndexOrThrow26 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "snore_file_id_list");
            int columnIndexOrThrow27 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "ahi");
            int columnIndexOrThrow28 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "from_type");
            int columnIndexOrThrow29 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBSnoreOsaSummarize.SILENCED_RATIO);
            int columnIndexOrThrow30 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBSnoreOsaSummarize.SILENCED_TIME);
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                ArrayList arrayList2 = arrayList;
                DBOsaResult dBOsaResult = new DBOsaResult();
                Float fValueOf = null;
                if (sQLiteStatementPrepare.isNull(columnIndexOrThrow)) {
                    i3 = columnIndexOrThrow;
                    text = null;
                } else {
                    i3 = columnIndexOrThrow;
                    text = sQLiteStatementPrepare.getText(columnIndexOrThrow);
                }
                dBOsaResult.setSsoid(text);
                int i7 = columnIndexOrThrow13;
                int i8 = columnIndexOrThrow14;
                dBOsaResult.setDate((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow2));
                dBOsaResult.setTimezone(sQLiteStatementPrepare.isNull(columnIndexOrThrow3) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow3));
                dBOsaResult.setFirstSleepTime(sQLiteStatementPrepare.getLong(columnIndexOrThrow4));
                dBOsaResult.setLastSleepTime(sQLiteStatementPrepare.getLong(columnIndexOrThrow5));
                dBOsaResult.setFirstSpo2Time(sQLiteStatementPrepare.getLong(columnIndexOrThrow6));
                dBOsaResult.setLastSpo2Time(sQLiteStatementPrepare.getLong(columnIndexOrThrow7));
                dBOsaResult.setFirstHrvTime(sQLiteStatementPrepare.getLong(columnIndexOrThrow8));
                dBOsaResult.setLastHrvTime(sQLiteStatementPrepare.getLong(columnIndexOrThrow9));
                dBOsaResult.setFirstSnoreInfoTime(sQLiteStatementPrepare.getLong(columnIndexOrThrow10));
                dBOsaResult.setLastSnoreInfoTime(sQLiteStatementPrepare.getLong(columnIndexOrThrow11));
                dBOsaResult.setRecordTimeInterval(sQLiteStatementPrepare.isNull(columnIndexOrThrow12) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow12));
                dBOsaResult.setOsaLevel((byte) sQLiteStatementPrepare.getLong(i7));
                dBOsaResult.setSnoreResultBean(sQLiteStatementPrepare.isNull(i8) ? null : sQLiteStatementPrepare.getText(i8));
                int i9 = columnIndexOrThrow15;
                if (sQLiteStatementPrepare.isNull(i9)) {
                    i4 = i7;
                    text2 = null;
                } else {
                    i4 = i7;
                    text2 = sQLiteStatementPrepare.getText(i9);
                }
                dBOsaResult.setTypicalFragmentBeanList(text2);
                int i10 = columnIndexOrThrow16;
                int i11 = columnIndexOrThrow2;
                int i12 = columnIndexOrThrow3;
                dBOsaResult.setTypicalFragmentNum((byte) sQLiteStatementPrepare.getLong(i10));
                int i13 = columnIndexOrThrow17;
                dBOsaResult.setOsaFeature(sQLiteStatementPrepare.isNull(i13) ? null : sQLiteStatementPrepare.getText(i13));
                int i14 = columnIndexOrThrow18;
                int i15 = columnIndexOrThrow4;
                int i16 = columnIndexOrThrow5;
                dBOsaResult.setSleepBreathType((int) sQLiteStatementPrepare.getLong(i14));
                int i17 = columnIndexOrThrow19;
                dBOsaResult.setInvalidSpo2Ratio((int) sQLiteStatementPrepare.getLong(i17));
                int i18 = columnIndexOrThrow20;
                dBOsaResult.setSnoreRatio((int) sQLiteStatementPrepare.getLong(i18));
                int i19 = columnIndexOrThrow21;
                dBOsaResult.setExtension(sQLiteStatementPrepare.isNull(i19) ? null : sQLiteStatementPrepare.getText(i19));
                int i20 = columnIndexOrThrow22;
                dBOsaResult.setSyncStatus((int) sQLiteStatementPrepare.getLong(i20));
                int i21 = columnIndexOrThrow23;
                dBOsaResult.setModifiedTimestamp(sQLiteStatementPrepare.getLong(i21));
                int i22 = columnIndexOrThrow24;
                dBOsaResult.setUpdated((int) sQLiteStatementPrepare.getLong(i22));
                int i23 = columnIndexOrThrow25;
                dBOsaResult.setVersion((int) sQLiteStatementPrepare.getLong(i23));
                int i24 = columnIndexOrThrow26;
                dBOsaResult.setSnoreFileDataIdList(sQLiteStatementPrepare.isNull(i24) ? null : sQLiteStatementPrepare.getText(i24));
                int i25 = columnIndexOrThrow27;
                if (sQLiteStatementPrepare.isNull(i25)) {
                    i5 = i23;
                    i6 = i21;
                } else {
                    i5 = i23;
                    i6 = i21;
                    fValueOf = Float.valueOf((float) sQLiteStatementPrepare.getDouble(i25));
                }
                dBOsaResult.setAhi(fValueOf);
                int i26 = columnIndexOrThrow28;
                dBOsaResult.setFromType((int) sQLiteStatementPrepare.getLong(i26));
                int i27 = columnIndexOrThrow29;
                dBOsaResult.setSilencedRatio((int) sQLiteStatementPrepare.getLong(i27));
                int i28 = columnIndexOrThrow30;
                dBOsaResult.setSilencedTime((int) sQLiteStatementPrepare.getLong(i28));
                arrayList2.add(dBOsaResult);
                columnIndexOrThrow13 = i4;
                columnIndexOrThrow15 = i9;
                columnIndexOrThrow14 = i8;
                columnIndexOrThrow5 = i16;
                arrayList = arrayList2;
                columnIndexOrThrow18 = i14;
                columnIndexOrThrow19 = i17;
                columnIndexOrThrow20 = i18;
                columnIndexOrThrow21 = i19;
                columnIndexOrThrow22 = i20;
                columnIndexOrThrow23 = i6;
                columnIndexOrThrow27 = i25;
                columnIndexOrThrow28 = i26;
                columnIndexOrThrow4 = i15;
                columnIndexOrThrow29 = i27;
                columnIndexOrThrow17 = i13;
                columnIndexOrThrow24 = i22;
                columnIndexOrThrow25 = i5;
                columnIndexOrThrow26 = i24;
                columnIndexOrThrow2 = i11;
                columnIndexOrThrow16 = i10;
                columnIndexOrThrow30 = i28;
                columnIndexOrThrow3 = i12;
                columnIndexOrThrow = i3;
            }
            ArrayList arrayList3 = arrayList;
            sQLiteStatementPrepare.close();
            return arrayList3;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static /* synthetic */ List F(String str, int i, int i2, int i3, int i4, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select '' as ssoid, date, timezone, first_sleep_time, last_sleep_time, first_spo2_time, last_spo2_time, first_hrv_time, last_hrv_time, first_snore_info_time, last_snore_info_time, record_time_interval, osa_level, snore_result_bean, typical_fragment, typical_fragment_num, osa_feature, sleep_breath_type, invalid_spo2_ratio, snore_ratio, extension, sync_status, updated, modified_timestamp, updated, version, snore_file_id_list, ahi, from_type, silenced_ratio, silenced_time from DBOsaResult where ssoid = ? and (sync_status = 0 or updated = 1) and first_sleep_time > 0 and date between ? and ? order by case when ? = 1 then date end desc, case when ? = 0 then date end asc limit ? ");
        try {
            if (str == null) {
                sQLiteStatementPrepare.mo4746bindNull(1);
            } else {
                sQLiteStatementPrepare.mo4747bindText(1, str);
            }
            sQLiteStatementPrepare.mo4745bindLong(2, i);
            sQLiteStatementPrepare.mo4745bindLong(3, i2);
            long j = i3;
            sQLiteStatementPrepare.mo4745bindLong(4, j);
            sQLiteStatementPrepare.mo4745bindLong(5, j);
            sQLiteStatementPrepare.mo4745bindLong(6, i4);
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                DBOsaResult dBOsaResult = new DBOsaResult();
                Float fValueOf = null;
                dBOsaResult.setSsoid(sQLiteStatementPrepare.isNull(0) ? null : sQLiteStatementPrepare.getText(0));
                dBOsaResult.setDate((int) sQLiteStatementPrepare.getLong(1));
                dBOsaResult.setTimezone(sQLiteStatementPrepare.isNull(2) ? null : sQLiteStatementPrepare.getText(2));
                dBOsaResult.setFirstSleepTime(sQLiteStatementPrepare.getLong(3));
                dBOsaResult.setLastSleepTime(sQLiteStatementPrepare.getLong(4));
                dBOsaResult.setFirstSpo2Time(sQLiteStatementPrepare.getLong(5));
                dBOsaResult.setLastSpo2Time(sQLiteStatementPrepare.getLong(6));
                dBOsaResult.setFirstHrvTime(sQLiteStatementPrepare.getLong(7));
                dBOsaResult.setLastHrvTime(sQLiteStatementPrepare.getLong(8));
                dBOsaResult.setFirstSnoreInfoTime(sQLiteStatementPrepare.getLong(9));
                dBOsaResult.setLastSnoreInfoTime(sQLiteStatementPrepare.getLong(10));
                dBOsaResult.setRecordTimeInterval(sQLiteStatementPrepare.isNull(11) ? null : sQLiteStatementPrepare.getText(11));
                dBOsaResult.setOsaLevel((byte) sQLiteStatementPrepare.getLong(12));
                dBOsaResult.setSnoreResultBean(sQLiteStatementPrepare.isNull(13) ? null : sQLiteStatementPrepare.getText(13));
                dBOsaResult.setTypicalFragmentBeanList(sQLiteStatementPrepare.isNull(14) ? null : sQLiteStatementPrepare.getText(14));
                dBOsaResult.setTypicalFragmentNum((byte) sQLiteStatementPrepare.getLong(15));
                dBOsaResult.setOsaFeature(sQLiteStatementPrepare.isNull(16) ? null : sQLiteStatementPrepare.getText(16));
                dBOsaResult.setSleepBreathType((int) sQLiteStatementPrepare.getLong(17));
                dBOsaResult.setInvalidSpo2Ratio((int) sQLiteStatementPrepare.getLong(18));
                dBOsaResult.setSnoreRatio((int) sQLiteStatementPrepare.getLong(19));
                dBOsaResult.setExtension(sQLiteStatementPrepare.isNull(20) ? null : sQLiteStatementPrepare.getText(20));
                dBOsaResult.setSyncStatus((int) sQLiteStatementPrepare.getLong(21));
                dBOsaResult.setUpdated((int) sQLiteStatementPrepare.getLong(22));
                dBOsaResult.setModifiedTimestamp(sQLiteStatementPrepare.getLong(23));
                dBOsaResult.setVersion((int) sQLiteStatementPrepare.getLong(25));
                dBOsaResult.setSnoreFileDataIdList(sQLiteStatementPrepare.isNull(26) ? null : sQLiteStatementPrepare.getText(26));
                if (!sQLiteStatementPrepare.isNull(27)) {
                    fValueOf = Float.valueOf((float) sQLiteStatementPrepare.getDouble(27));
                }
                dBOsaResult.setAhi(fValueOf);
                dBOsaResult.setFromType((int) sQLiteStatementPrepare.getLong(28));
                dBOsaResult.setSilencedRatio((int) sQLiteStatementPrepare.getLong(29));
                dBOsaResult.setSilencedTime((int) sQLiteStatementPrepare.getLong(30));
                arrayList.add(dBOsaResult);
            }
            sQLiteStatementPrepare.close();
            return arrayList;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static /* synthetic */ List H(String str, int i, int i2, int i3, int i4, SQLiteConnection sQLiteConnection) {
        int i5;
        String text;
        int i6;
        String text2;
        int i7;
        int i8;
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select * from DBOsaResult where ssoid = ? and date between ? and ? order by case when ? = 1 then date end desc, case when ? = 0 then date end asc limit ?");
        try {
            if (str == null) {
                sQLiteStatementPrepare.mo4746bindNull(1);
            } else {
                sQLiteStatementPrepare.mo4747bindText(1, str);
            }
            sQLiteStatementPrepare.mo4745bindLong(2, i);
            sQLiteStatementPrepare.mo4745bindLong(3, i2);
            long j = i3;
            sQLiteStatementPrepare.mo4745bindLong(4, j);
            sQLiteStatementPrepare.mo4745bindLong(5, j);
            sQLiteStatementPrepare.mo4745bindLong(6, i4);
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "ssoid");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "date");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "timezone");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "first_sleep_time");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "last_sleep_time");
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "first_spo2_time");
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "last_spo2_time");
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "first_hrv_time");
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "last_hrv_time");
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "first_snore_info_time");
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "last_snore_info_time");
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "record_time_interval");
            int columnIndexOrThrow13 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "osa_level");
            int columnIndexOrThrow14 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "snore_result_bean");
            int columnIndexOrThrow15 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "typical_fragment");
            int columnIndexOrThrow16 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "typical_fragment_num");
            int columnIndexOrThrow17 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "osa_feature");
            int columnIndexOrThrow18 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sleep_breath_type");
            int columnIndexOrThrow19 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "invalid_spo2_ratio");
            int columnIndexOrThrow20 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "snore_ratio");
            int columnIndexOrThrow21 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "extension");
            int columnIndexOrThrow22 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sync_status");
            int columnIndexOrThrow23 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "modified_timestamp");
            int columnIndexOrThrow24 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "updated");
            int columnIndexOrThrow25 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "version");
            int columnIndexOrThrow26 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "snore_file_id_list");
            int columnIndexOrThrow27 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "ahi");
            int columnIndexOrThrow28 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "from_type");
            int columnIndexOrThrow29 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBSnoreOsaSummarize.SILENCED_RATIO);
            int columnIndexOrThrow30 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBSnoreOsaSummarize.SILENCED_TIME);
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                ArrayList arrayList2 = arrayList;
                DBOsaResult dBOsaResult = new DBOsaResult();
                Float fValueOf = null;
                if (sQLiteStatementPrepare.isNull(columnIndexOrThrow)) {
                    i5 = columnIndexOrThrow;
                    text = null;
                } else {
                    i5 = columnIndexOrThrow;
                    text = sQLiteStatementPrepare.getText(columnIndexOrThrow);
                }
                dBOsaResult.setSsoid(text);
                int i9 = columnIndexOrThrow13;
                int i10 = columnIndexOrThrow14;
                dBOsaResult.setDate((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow2));
                dBOsaResult.setTimezone(sQLiteStatementPrepare.isNull(columnIndexOrThrow3) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow3));
                dBOsaResult.setFirstSleepTime(sQLiteStatementPrepare.getLong(columnIndexOrThrow4));
                dBOsaResult.setLastSleepTime(sQLiteStatementPrepare.getLong(columnIndexOrThrow5));
                dBOsaResult.setFirstSpo2Time(sQLiteStatementPrepare.getLong(columnIndexOrThrow6));
                dBOsaResult.setLastSpo2Time(sQLiteStatementPrepare.getLong(columnIndexOrThrow7));
                dBOsaResult.setFirstHrvTime(sQLiteStatementPrepare.getLong(columnIndexOrThrow8));
                dBOsaResult.setLastHrvTime(sQLiteStatementPrepare.getLong(columnIndexOrThrow9));
                dBOsaResult.setFirstSnoreInfoTime(sQLiteStatementPrepare.getLong(columnIndexOrThrow10));
                dBOsaResult.setLastSnoreInfoTime(sQLiteStatementPrepare.getLong(columnIndexOrThrow11));
                dBOsaResult.setRecordTimeInterval(sQLiteStatementPrepare.isNull(columnIndexOrThrow12) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow12));
                dBOsaResult.setOsaLevel((byte) sQLiteStatementPrepare.getLong(i9));
                dBOsaResult.setSnoreResultBean(sQLiteStatementPrepare.isNull(i10) ? null : sQLiteStatementPrepare.getText(i10));
                int i11 = columnIndexOrThrow15;
                if (sQLiteStatementPrepare.isNull(i11)) {
                    i6 = i9;
                    text2 = null;
                } else {
                    i6 = i9;
                    text2 = sQLiteStatementPrepare.getText(i11);
                }
                dBOsaResult.setTypicalFragmentBeanList(text2);
                int i12 = columnIndexOrThrow16;
                int i13 = columnIndexOrThrow2;
                int i14 = columnIndexOrThrow3;
                dBOsaResult.setTypicalFragmentNum((byte) sQLiteStatementPrepare.getLong(i12));
                int i15 = columnIndexOrThrow17;
                dBOsaResult.setOsaFeature(sQLiteStatementPrepare.isNull(i15) ? null : sQLiteStatementPrepare.getText(i15));
                int i16 = columnIndexOrThrow18;
                int i17 = columnIndexOrThrow4;
                int i18 = columnIndexOrThrow5;
                dBOsaResult.setSleepBreathType((int) sQLiteStatementPrepare.getLong(i16));
                int i19 = columnIndexOrThrow19;
                dBOsaResult.setInvalidSpo2Ratio((int) sQLiteStatementPrepare.getLong(i19));
                int i20 = columnIndexOrThrow20;
                dBOsaResult.setSnoreRatio((int) sQLiteStatementPrepare.getLong(i20));
                int i21 = columnIndexOrThrow21;
                dBOsaResult.setExtension(sQLiteStatementPrepare.isNull(i21) ? null : sQLiteStatementPrepare.getText(i21));
                int i22 = columnIndexOrThrow22;
                dBOsaResult.setSyncStatus((int) sQLiteStatementPrepare.getLong(i22));
                int i23 = columnIndexOrThrow23;
                dBOsaResult.setModifiedTimestamp(sQLiteStatementPrepare.getLong(i23));
                int i24 = columnIndexOrThrow24;
                dBOsaResult.setUpdated((int) sQLiteStatementPrepare.getLong(i24));
                int i25 = columnIndexOrThrow25;
                dBOsaResult.setVersion((int) sQLiteStatementPrepare.getLong(i25));
                int i26 = columnIndexOrThrow26;
                dBOsaResult.setSnoreFileDataIdList(sQLiteStatementPrepare.isNull(i26) ? null : sQLiteStatementPrepare.getText(i26));
                int i27 = columnIndexOrThrow27;
                if (sQLiteStatementPrepare.isNull(i27)) {
                    i7 = i25;
                    i8 = i23;
                } else {
                    i7 = i25;
                    i8 = i23;
                    fValueOf = Float.valueOf((float) sQLiteStatementPrepare.getDouble(i27));
                }
                dBOsaResult.setAhi(fValueOf);
                int i28 = columnIndexOrThrow28;
                dBOsaResult.setFromType((int) sQLiteStatementPrepare.getLong(i28));
                int i29 = columnIndexOrThrow29;
                dBOsaResult.setSilencedRatio((int) sQLiteStatementPrepare.getLong(i29));
                int i30 = columnIndexOrThrow30;
                dBOsaResult.setSilencedTime((int) sQLiteStatementPrepare.getLong(i30));
                arrayList2.add(dBOsaResult);
                columnIndexOrThrow13 = i6;
                columnIndexOrThrow15 = i11;
                columnIndexOrThrow14 = i10;
                columnIndexOrThrow5 = i18;
                columnIndexOrThrow18 = i16;
                columnIndexOrThrow19 = i19;
                arrayList = arrayList2;
                columnIndexOrThrow20 = i20;
                columnIndexOrThrow21 = i21;
                columnIndexOrThrow22 = i22;
                columnIndexOrThrow23 = i8;
                columnIndexOrThrow27 = i27;
                columnIndexOrThrow28 = i28;
                columnIndexOrThrow4 = i17;
                columnIndexOrThrow29 = i29;
                columnIndexOrThrow17 = i15;
                columnIndexOrThrow24 = i24;
                columnIndexOrThrow25 = i7;
                columnIndexOrThrow26 = i26;
                columnIndexOrThrow2 = i13;
                columnIndexOrThrow16 = i12;
                columnIndexOrThrow30 = i30;
                columnIndexOrThrow3 = i14;
                columnIndexOrThrow = i5;
            }
            ArrayList arrayList3 = arrayList;
            sQLiteStatementPrepare.close();
            return arrayList3;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    @NonNull
    public static List<Class<?>> J() {
        return Collections.EMPTY_LIST;
    }

    public static /* synthetic */ List t(String str, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select snore_file_id_list from DBOsaResult where ssoid = ? and date not in (select date from DBSnoreDbFileInfo where ssoid = ? group by date) and length(snore_file_id_list) > 32");
        try {
            if (str == null) {
                sQLiteStatementPrepare.mo4746bindNull(1);
            } else {
                sQLiteStatementPrepare.mo4747bindText(1, str);
            }
            if (str == null) {
                sQLiteStatementPrepare.mo4746bindNull(2);
            } else {
                sQLiteStatementPrepare.mo4747bindText(2, str);
            }
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                arrayList.add(sQLiteStatementPrepare.isNull(0) ? null : sQLiteStatementPrepare.getText(0));
            }
            sQLiteStatementPrepare.close();
            return arrayList;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static /* synthetic */ List v(String str, String str2, List list, SQLiteConnection sQLiteConnection) {
        int i;
        String text;
        int i2;
        String text2;
        int i3;
        int i4;
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare(str);
        try {
            if (str2 == null) {
                sQLiteStatementPrepare.mo4746bindNull(1);
            } else {
                sQLiteStatementPrepare.mo4747bindText(1, str2);
            }
            int i5 = 2;
            if (list == null) {
                sQLiteStatementPrepare.mo4746bindNull(2);
            } else {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    if (((Integer) it.next()) == null) {
                        sQLiteStatementPrepare.mo4746bindNull(i5);
                    } else {
                        sQLiteStatementPrepare.mo4745bindLong(i5, r3.intValue());
                    }
                    i5++;
                }
            }
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "ssoid");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "date");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "timezone");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "first_sleep_time");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "last_sleep_time");
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "first_spo2_time");
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "last_spo2_time");
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "first_hrv_time");
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "last_hrv_time");
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "first_snore_info_time");
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "last_snore_info_time");
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "record_time_interval");
            int columnIndexOrThrow13 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "osa_level");
            int columnIndexOrThrow14 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "snore_result_bean");
            int columnIndexOrThrow15 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "typical_fragment");
            int columnIndexOrThrow16 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "typical_fragment_num");
            int columnIndexOrThrow17 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "osa_feature");
            int columnIndexOrThrow18 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sleep_breath_type");
            int columnIndexOrThrow19 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "invalid_spo2_ratio");
            int columnIndexOrThrow20 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "snore_ratio");
            int columnIndexOrThrow21 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "extension");
            int columnIndexOrThrow22 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sync_status");
            int columnIndexOrThrow23 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "modified_timestamp");
            int columnIndexOrThrow24 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "updated");
            int columnIndexOrThrow25 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "version");
            int columnIndexOrThrow26 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "snore_file_id_list");
            int columnIndexOrThrow27 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "ahi");
            int columnIndexOrThrow28 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "from_type");
            int columnIndexOrThrow29 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBSnoreOsaSummarize.SILENCED_RATIO);
            int columnIndexOrThrow30 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBSnoreOsaSummarize.SILENCED_TIME);
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                ArrayList arrayList2 = arrayList;
                DBOsaResult dBOsaResult = new DBOsaResult();
                Float fValueOf = null;
                if (sQLiteStatementPrepare.isNull(columnIndexOrThrow)) {
                    i = columnIndexOrThrow;
                    text = null;
                } else {
                    i = columnIndexOrThrow;
                    text = sQLiteStatementPrepare.getText(columnIndexOrThrow);
                }
                dBOsaResult.setSsoid(text);
                int i6 = columnIndexOrThrow13;
                int i7 = columnIndexOrThrow14;
                dBOsaResult.setDate((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow2));
                dBOsaResult.setTimezone(sQLiteStatementPrepare.isNull(columnIndexOrThrow3) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow3));
                dBOsaResult.setFirstSleepTime(sQLiteStatementPrepare.getLong(columnIndexOrThrow4));
                dBOsaResult.setLastSleepTime(sQLiteStatementPrepare.getLong(columnIndexOrThrow5));
                dBOsaResult.setFirstSpo2Time(sQLiteStatementPrepare.getLong(columnIndexOrThrow6));
                dBOsaResult.setLastSpo2Time(sQLiteStatementPrepare.getLong(columnIndexOrThrow7));
                dBOsaResult.setFirstHrvTime(sQLiteStatementPrepare.getLong(columnIndexOrThrow8));
                dBOsaResult.setLastHrvTime(sQLiteStatementPrepare.getLong(columnIndexOrThrow9));
                dBOsaResult.setFirstSnoreInfoTime(sQLiteStatementPrepare.getLong(columnIndexOrThrow10));
                dBOsaResult.setLastSnoreInfoTime(sQLiteStatementPrepare.getLong(columnIndexOrThrow11));
                dBOsaResult.setRecordTimeInterval(sQLiteStatementPrepare.isNull(columnIndexOrThrow12) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow12));
                dBOsaResult.setOsaLevel((byte) sQLiteStatementPrepare.getLong(i6));
                dBOsaResult.setSnoreResultBean(sQLiteStatementPrepare.isNull(i7) ? null : sQLiteStatementPrepare.getText(i7));
                int i8 = columnIndexOrThrow15;
                if (sQLiteStatementPrepare.isNull(i8)) {
                    i2 = i6;
                    text2 = null;
                } else {
                    i2 = i6;
                    text2 = sQLiteStatementPrepare.getText(i8);
                }
                dBOsaResult.setTypicalFragmentBeanList(text2);
                int i9 = columnIndexOrThrow16;
                int i10 = columnIndexOrThrow2;
                int i11 = columnIndexOrThrow3;
                dBOsaResult.setTypicalFragmentNum((byte) sQLiteStatementPrepare.getLong(i9));
                int i12 = columnIndexOrThrow17;
                dBOsaResult.setOsaFeature(sQLiteStatementPrepare.isNull(i12) ? null : sQLiteStatementPrepare.getText(i12));
                int i13 = columnIndexOrThrow18;
                int i14 = columnIndexOrThrow4;
                int i15 = columnIndexOrThrow5;
                dBOsaResult.setSleepBreathType((int) sQLiteStatementPrepare.getLong(i13));
                int i16 = columnIndexOrThrow19;
                dBOsaResult.setInvalidSpo2Ratio((int) sQLiteStatementPrepare.getLong(i16));
                int i17 = columnIndexOrThrow20;
                dBOsaResult.setSnoreRatio((int) sQLiteStatementPrepare.getLong(i17));
                int i18 = columnIndexOrThrow21;
                dBOsaResult.setExtension(sQLiteStatementPrepare.isNull(i18) ? null : sQLiteStatementPrepare.getText(i18));
                int i19 = columnIndexOrThrow22;
                dBOsaResult.setSyncStatus((int) sQLiteStatementPrepare.getLong(i19));
                int i20 = columnIndexOrThrow23;
                dBOsaResult.setModifiedTimestamp(sQLiteStatementPrepare.getLong(i20));
                int i21 = columnIndexOrThrow24;
                dBOsaResult.setUpdated((int) sQLiteStatementPrepare.getLong(i21));
                int i22 = columnIndexOrThrow25;
                dBOsaResult.setVersion((int) sQLiteStatementPrepare.getLong(i22));
                int i23 = columnIndexOrThrow26;
                dBOsaResult.setSnoreFileDataIdList(sQLiteStatementPrepare.isNull(i23) ? null : sQLiteStatementPrepare.getText(i23));
                int i24 = columnIndexOrThrow27;
                if (sQLiteStatementPrepare.isNull(i24)) {
                    i3 = i22;
                    i4 = i20;
                } else {
                    i3 = i22;
                    i4 = i20;
                    fValueOf = Float.valueOf((float) sQLiteStatementPrepare.getDouble(i24));
                }
                dBOsaResult.setAhi(fValueOf);
                int i25 = columnIndexOrThrow28;
                dBOsaResult.setFromType((int) sQLiteStatementPrepare.getLong(i25));
                int i26 = columnIndexOrThrow29;
                dBOsaResult.setSilencedRatio((int) sQLiteStatementPrepare.getLong(i26));
                int i27 = columnIndexOrThrow30;
                dBOsaResult.setSilencedTime((int) sQLiteStatementPrepare.getLong(i27));
                arrayList2.add(dBOsaResult);
                columnIndexOrThrow13 = i2;
                columnIndexOrThrow15 = i8;
                columnIndexOrThrow14 = i7;
                columnIndexOrThrow5 = i15;
                arrayList = arrayList2;
                columnIndexOrThrow18 = i13;
                columnIndexOrThrow19 = i16;
                columnIndexOrThrow20 = i17;
                columnIndexOrThrow21 = i18;
                columnIndexOrThrow22 = i19;
                columnIndexOrThrow23 = i4;
                columnIndexOrThrow27 = i24;
                columnIndexOrThrow28 = i25;
                columnIndexOrThrow4 = i14;
                columnIndexOrThrow29 = i26;
                columnIndexOrThrow17 = i12;
                columnIndexOrThrow24 = i21;
                columnIndexOrThrow25 = i3;
                columnIndexOrThrow26 = i23;
                columnIndexOrThrow2 = i10;
                columnIndexOrThrow16 = i9;
                columnIndexOrThrow30 = i27;
                columnIndexOrThrow3 = i11;
                columnIndexOrThrow = i;
            }
            ArrayList arrayList3 = arrayList;
            sQLiteStatementPrepare.close();
            return arrayList3;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static /* synthetic */ List w(String str, String str2, int[] iArr, int i, int i2, int i3, int i4, int i5, SQLiteConnection sQLiteConnection) {
        int i6;
        String text;
        int i7;
        String text2;
        int i8;
        int i9;
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare(str);
        try {
            if (str2 == null) {
                sQLiteStatementPrepare.mo4746bindNull(1);
            } else {
                sQLiteStatementPrepare.mo4747bindText(1, str2);
            }
            int i10 = 2;
            if (iArr == null) {
                sQLiteStatementPrepare.mo4746bindNull(2);
            } else {
                for (int i11 : iArr) {
                    sQLiteStatementPrepare.mo4745bindLong(i10, i11);
                    i10++;
                }
            }
            sQLiteStatementPrepare.mo4745bindLong(i + 2, i2);
            sQLiteStatementPrepare.mo4745bindLong(i + 3, i3);
            long j = i4;
            sQLiteStatementPrepare.mo4745bindLong(i + 4, j);
            sQLiteStatementPrepare.mo4745bindLong(i + 5, j);
            sQLiteStatementPrepare.mo4745bindLong(i + 6, i5);
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "ssoid");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "date");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "timezone");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "first_sleep_time");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "last_sleep_time");
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "first_spo2_time");
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "last_spo2_time");
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "first_hrv_time");
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "last_hrv_time");
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "first_snore_info_time");
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "last_snore_info_time");
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "record_time_interval");
            int columnIndexOrThrow13 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "osa_level");
            int columnIndexOrThrow14 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "snore_result_bean");
            int columnIndexOrThrow15 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "typical_fragment");
            int columnIndexOrThrow16 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "typical_fragment_num");
            int columnIndexOrThrow17 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "osa_feature");
            int columnIndexOrThrow18 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sleep_breath_type");
            int columnIndexOrThrow19 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "invalid_spo2_ratio");
            int columnIndexOrThrow20 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "snore_ratio");
            int columnIndexOrThrow21 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "extension");
            int columnIndexOrThrow22 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sync_status");
            int columnIndexOrThrow23 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "modified_timestamp");
            int columnIndexOrThrow24 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "updated");
            int columnIndexOrThrow25 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "version");
            int columnIndexOrThrow26 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "snore_file_id_list");
            int columnIndexOrThrow27 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "ahi");
            int columnIndexOrThrow28 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "from_type");
            int columnIndexOrThrow29 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBSnoreOsaSummarize.SILENCED_RATIO);
            int columnIndexOrThrow30 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBSnoreOsaSummarize.SILENCED_TIME);
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                ArrayList arrayList2 = arrayList;
                DBOsaResult dBOsaResult = new DBOsaResult();
                Float fValueOf = null;
                if (sQLiteStatementPrepare.isNull(columnIndexOrThrow)) {
                    i6 = columnIndexOrThrow;
                    text = null;
                } else {
                    i6 = columnIndexOrThrow;
                    text = sQLiteStatementPrepare.getText(columnIndexOrThrow);
                }
                dBOsaResult.setSsoid(text);
                int i12 = columnIndexOrThrow13;
                int i13 = columnIndexOrThrow14;
                dBOsaResult.setDate((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow2));
                dBOsaResult.setTimezone(sQLiteStatementPrepare.isNull(columnIndexOrThrow3) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow3));
                dBOsaResult.setFirstSleepTime(sQLiteStatementPrepare.getLong(columnIndexOrThrow4));
                dBOsaResult.setLastSleepTime(sQLiteStatementPrepare.getLong(columnIndexOrThrow5));
                dBOsaResult.setFirstSpo2Time(sQLiteStatementPrepare.getLong(columnIndexOrThrow6));
                dBOsaResult.setLastSpo2Time(sQLiteStatementPrepare.getLong(columnIndexOrThrow7));
                dBOsaResult.setFirstHrvTime(sQLiteStatementPrepare.getLong(columnIndexOrThrow8));
                dBOsaResult.setLastHrvTime(sQLiteStatementPrepare.getLong(columnIndexOrThrow9));
                dBOsaResult.setFirstSnoreInfoTime(sQLiteStatementPrepare.getLong(columnIndexOrThrow10));
                dBOsaResult.setLastSnoreInfoTime(sQLiteStatementPrepare.getLong(columnIndexOrThrow11));
                dBOsaResult.setRecordTimeInterval(sQLiteStatementPrepare.isNull(columnIndexOrThrow12) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow12));
                dBOsaResult.setOsaLevel((byte) sQLiteStatementPrepare.getLong(i12));
                dBOsaResult.setSnoreResultBean(sQLiteStatementPrepare.isNull(i13) ? null : sQLiteStatementPrepare.getText(i13));
                int i14 = columnIndexOrThrow15;
                if (sQLiteStatementPrepare.isNull(i14)) {
                    i7 = i12;
                    text2 = null;
                } else {
                    i7 = i12;
                    text2 = sQLiteStatementPrepare.getText(i14);
                }
                dBOsaResult.setTypicalFragmentBeanList(text2);
                int i15 = columnIndexOrThrow16;
                int i16 = columnIndexOrThrow3;
                int i17 = columnIndexOrThrow4;
                dBOsaResult.setTypicalFragmentNum((byte) sQLiteStatementPrepare.getLong(i15));
                int i18 = columnIndexOrThrow17;
                dBOsaResult.setOsaFeature(sQLiteStatementPrepare.isNull(i18) ? null : sQLiteStatementPrepare.getText(i18));
                int i19 = columnIndexOrThrow18;
                int i20 = columnIndexOrThrow2;
                dBOsaResult.setSleepBreathType((int) sQLiteStatementPrepare.getLong(i19));
                int i21 = columnIndexOrThrow19;
                dBOsaResult.setInvalidSpo2Ratio((int) sQLiteStatementPrepare.getLong(i21));
                int i22 = columnIndexOrThrow20;
                dBOsaResult.setSnoreRatio((int) sQLiteStatementPrepare.getLong(i22));
                int i23 = columnIndexOrThrow21;
                dBOsaResult.setExtension(sQLiteStatementPrepare.isNull(i23) ? null : sQLiteStatementPrepare.getText(i23));
                int i24 = columnIndexOrThrow22;
                dBOsaResult.setSyncStatus((int) sQLiteStatementPrepare.getLong(i24));
                int i25 = columnIndexOrThrow23;
                dBOsaResult.setModifiedTimestamp(sQLiteStatementPrepare.getLong(i25));
                int i26 = columnIndexOrThrow24;
                dBOsaResult.setUpdated((int) sQLiteStatementPrepare.getLong(i26));
                int i27 = columnIndexOrThrow25;
                dBOsaResult.setVersion((int) sQLiteStatementPrepare.getLong(i27));
                int i28 = columnIndexOrThrow26;
                dBOsaResult.setSnoreFileDataIdList(sQLiteStatementPrepare.isNull(i28) ? null : sQLiteStatementPrepare.getText(i28));
                int i29 = columnIndexOrThrow27;
                if (sQLiteStatementPrepare.isNull(i29)) {
                    i8 = i27;
                    i9 = i26;
                } else {
                    i8 = i27;
                    i9 = i26;
                    fValueOf = Float.valueOf((float) sQLiteStatementPrepare.getDouble(i29));
                }
                dBOsaResult.setAhi(fValueOf);
                int i30 = columnIndexOrThrow28;
                dBOsaResult.setFromType((int) sQLiteStatementPrepare.getLong(i30));
                int i31 = columnIndexOrThrow29;
                dBOsaResult.setSilencedRatio((int) sQLiteStatementPrepare.getLong(i31));
                int i32 = columnIndexOrThrow30;
                dBOsaResult.setSilencedTime((int) sQLiteStatementPrepare.getLong(i32));
                arrayList2.add(dBOsaResult);
                columnIndexOrThrow13 = i7;
                columnIndexOrThrow15 = i14;
                columnIndexOrThrow14 = i13;
                columnIndexOrThrow2 = i20;
                columnIndexOrThrow17 = i18;
                columnIndexOrThrow20 = i22;
                arrayList = arrayList2;
                columnIndexOrThrow21 = i23;
                columnIndexOrThrow24 = i9;
                columnIndexOrThrow27 = i29;
                columnIndexOrThrow28 = i30;
                columnIndexOrThrow = i6;
                columnIndexOrThrow30 = i32;
                columnIndexOrThrow3 = i16;
                columnIndexOrThrow16 = i15;
                columnIndexOrThrow18 = i19;
                columnIndexOrThrow19 = i21;
                columnIndexOrThrow22 = i24;
                columnIndexOrThrow23 = i25;
                columnIndexOrThrow25 = i8;
                columnIndexOrThrow26 = i28;
                columnIndexOrThrow29 = i31;
                columnIndexOrThrow4 = i17;
            }
            ArrayList arrayList3 = arrayList;
            sQLiteStatementPrepare.close();
            return arrayList3;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static /* synthetic */ List x(String str, String str2, int[] iArr, int i, int i2, int i3, SQLiteConnection sQLiteConnection) {
        int i4;
        String text;
        int i5;
        String text2;
        int i6;
        int i7;
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare(str);
        try {
            if (str2 == null) {
                sQLiteStatementPrepare.mo4746bindNull(1);
            } else {
                sQLiteStatementPrepare.mo4747bindText(1, str2);
            }
            int i8 = 2;
            if (iArr == null) {
                sQLiteStatementPrepare.mo4746bindNull(2);
            } else {
                for (int i9 : iArr) {
                    sQLiteStatementPrepare.mo4745bindLong(i8, i9);
                    i8++;
                }
            }
            sQLiteStatementPrepare.mo4745bindLong(i + 2, i2);
            sQLiteStatementPrepare.mo4745bindLong(i + 3, i3);
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "ssoid");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "date");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "timezone");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "first_sleep_time");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "last_sleep_time");
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "first_spo2_time");
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "last_spo2_time");
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "first_hrv_time");
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "last_hrv_time");
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "first_snore_info_time");
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "last_snore_info_time");
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "record_time_interval");
            int columnIndexOrThrow13 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "osa_level");
            int columnIndexOrThrow14 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "snore_result_bean");
            int columnIndexOrThrow15 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "typical_fragment");
            int columnIndexOrThrow16 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "typical_fragment_num");
            int columnIndexOrThrow17 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "osa_feature");
            int columnIndexOrThrow18 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sleep_breath_type");
            int columnIndexOrThrow19 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "invalid_spo2_ratio");
            int columnIndexOrThrow20 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "snore_ratio");
            int columnIndexOrThrow21 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "extension");
            int columnIndexOrThrow22 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sync_status");
            int columnIndexOrThrow23 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "modified_timestamp");
            int columnIndexOrThrow24 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "updated");
            int columnIndexOrThrow25 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "version");
            int columnIndexOrThrow26 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "snore_file_id_list");
            int columnIndexOrThrow27 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "ahi");
            int columnIndexOrThrow28 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "from_type");
            int columnIndexOrThrow29 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBSnoreOsaSummarize.SILENCED_RATIO);
            int columnIndexOrThrow30 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBSnoreOsaSummarize.SILENCED_TIME);
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                ArrayList arrayList2 = arrayList;
                DBOsaResult dBOsaResult = new DBOsaResult();
                Float fValueOf = null;
                if (sQLiteStatementPrepare.isNull(columnIndexOrThrow)) {
                    i4 = columnIndexOrThrow;
                    text = null;
                } else {
                    i4 = columnIndexOrThrow;
                    text = sQLiteStatementPrepare.getText(columnIndexOrThrow);
                }
                dBOsaResult.setSsoid(text);
                int i10 = columnIndexOrThrow13;
                int i11 = columnIndexOrThrow14;
                dBOsaResult.setDate((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow2));
                dBOsaResult.setTimezone(sQLiteStatementPrepare.isNull(columnIndexOrThrow3) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow3));
                dBOsaResult.setFirstSleepTime(sQLiteStatementPrepare.getLong(columnIndexOrThrow4));
                dBOsaResult.setLastSleepTime(sQLiteStatementPrepare.getLong(columnIndexOrThrow5));
                dBOsaResult.setFirstSpo2Time(sQLiteStatementPrepare.getLong(columnIndexOrThrow6));
                dBOsaResult.setLastSpo2Time(sQLiteStatementPrepare.getLong(columnIndexOrThrow7));
                dBOsaResult.setFirstHrvTime(sQLiteStatementPrepare.getLong(columnIndexOrThrow8));
                dBOsaResult.setLastHrvTime(sQLiteStatementPrepare.getLong(columnIndexOrThrow9));
                dBOsaResult.setFirstSnoreInfoTime(sQLiteStatementPrepare.getLong(columnIndexOrThrow10));
                dBOsaResult.setLastSnoreInfoTime(sQLiteStatementPrepare.getLong(columnIndexOrThrow11));
                dBOsaResult.setRecordTimeInterval(sQLiteStatementPrepare.isNull(columnIndexOrThrow12) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow12));
                dBOsaResult.setOsaLevel((byte) sQLiteStatementPrepare.getLong(i10));
                dBOsaResult.setSnoreResultBean(sQLiteStatementPrepare.isNull(i11) ? null : sQLiteStatementPrepare.getText(i11));
                int i12 = columnIndexOrThrow15;
                if (sQLiteStatementPrepare.isNull(i12)) {
                    i5 = i10;
                    text2 = null;
                } else {
                    i5 = i10;
                    text2 = sQLiteStatementPrepare.getText(i12);
                }
                dBOsaResult.setTypicalFragmentBeanList(text2);
                int i13 = columnIndexOrThrow16;
                int i14 = columnIndexOrThrow3;
                int i15 = columnIndexOrThrow4;
                dBOsaResult.setTypicalFragmentNum((byte) sQLiteStatementPrepare.getLong(i13));
                int i16 = columnIndexOrThrow17;
                dBOsaResult.setOsaFeature(sQLiteStatementPrepare.isNull(i16) ? null : sQLiteStatementPrepare.getText(i16));
                int i17 = columnIndexOrThrow18;
                int i18 = columnIndexOrThrow2;
                dBOsaResult.setSleepBreathType((int) sQLiteStatementPrepare.getLong(i17));
                int i19 = columnIndexOrThrow19;
                dBOsaResult.setInvalidSpo2Ratio((int) sQLiteStatementPrepare.getLong(i19));
                int i20 = columnIndexOrThrow20;
                dBOsaResult.setSnoreRatio((int) sQLiteStatementPrepare.getLong(i20));
                int i21 = columnIndexOrThrow21;
                dBOsaResult.setExtension(sQLiteStatementPrepare.isNull(i21) ? null : sQLiteStatementPrepare.getText(i21));
                int i22 = columnIndexOrThrow22;
                dBOsaResult.setSyncStatus((int) sQLiteStatementPrepare.getLong(i22));
                int i23 = columnIndexOrThrow23;
                dBOsaResult.setModifiedTimestamp(sQLiteStatementPrepare.getLong(i23));
                int i24 = columnIndexOrThrow24;
                dBOsaResult.setUpdated((int) sQLiteStatementPrepare.getLong(i24));
                int i25 = columnIndexOrThrow25;
                dBOsaResult.setVersion((int) sQLiteStatementPrepare.getLong(i25));
                int i26 = columnIndexOrThrow26;
                dBOsaResult.setSnoreFileDataIdList(sQLiteStatementPrepare.isNull(i26) ? null : sQLiteStatementPrepare.getText(i26));
                int i27 = columnIndexOrThrow27;
                if (sQLiteStatementPrepare.isNull(i27)) {
                    i6 = i25;
                    i7 = i24;
                } else {
                    i6 = i25;
                    i7 = i24;
                    fValueOf = Float.valueOf((float) sQLiteStatementPrepare.getDouble(i27));
                }
                dBOsaResult.setAhi(fValueOf);
                int i28 = columnIndexOrThrow28;
                dBOsaResult.setFromType((int) sQLiteStatementPrepare.getLong(i28));
                int i29 = columnIndexOrThrow29;
                dBOsaResult.setSilencedRatio((int) sQLiteStatementPrepare.getLong(i29));
                int i30 = columnIndexOrThrow30;
                dBOsaResult.setSilencedTime((int) sQLiteStatementPrepare.getLong(i30));
                arrayList2.add(dBOsaResult);
                columnIndexOrThrow13 = i5;
                columnIndexOrThrow15 = i12;
                columnIndexOrThrow14 = i11;
                columnIndexOrThrow3 = i14;
                columnIndexOrThrow16 = i13;
                columnIndexOrThrow18 = i17;
                columnIndexOrThrow19 = i19;
                columnIndexOrThrow21 = i21;
                columnIndexOrThrow24 = i7;
                columnIndexOrThrow27 = i27;
                columnIndexOrThrow28 = i28;
                columnIndexOrThrow30 = i30;
                columnIndexOrThrow2 = i18;
                columnIndexOrThrow17 = i16;
                arrayList = arrayList2;
                columnIndexOrThrow20 = i20;
                columnIndexOrThrow22 = i22;
                columnIndexOrThrow23 = i23;
                columnIndexOrThrow25 = i6;
                columnIndexOrThrow26 = i26;
                columnIndexOrThrow = i4;
                columnIndexOrThrow29 = i29;
                columnIndexOrThrow4 = i15;
            }
            ArrayList arrayList3 = arrayList;
            sQLiteStatementPrepare.close();
            return arrayList3;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static /* synthetic */ DBOsaResult y(String str, int i, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select * from DBOsaResult where ssoid = ? and date = ?");
        try {
            if (str == null) {
                sQLiteStatementPrepare.mo4746bindNull(1);
            } else {
                sQLiteStatementPrepare.mo4747bindText(1, str);
            }
            sQLiteStatementPrepare.mo4745bindLong(2, i);
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "ssoid");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "date");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "timezone");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "first_sleep_time");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "last_sleep_time");
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "first_spo2_time");
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "last_spo2_time");
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "first_hrv_time");
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "last_hrv_time");
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "first_snore_info_time");
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "last_snore_info_time");
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "record_time_interval");
            int columnIndexOrThrow13 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "osa_level");
            int columnIndexOrThrow14 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "snore_result_bean");
            int columnIndexOrThrow15 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "typical_fragment");
            int columnIndexOrThrow16 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "typical_fragment_num");
            int columnIndexOrThrow17 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "osa_feature");
            int columnIndexOrThrow18 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sleep_breath_type");
            int columnIndexOrThrow19 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "invalid_spo2_ratio");
            int columnIndexOrThrow20 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "snore_ratio");
            int columnIndexOrThrow21 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "extension");
            int columnIndexOrThrow22 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sync_status");
            int columnIndexOrThrow23 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "modified_timestamp");
            int columnIndexOrThrow24 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "updated");
            int columnIndexOrThrow25 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "version");
            int columnIndexOrThrow26 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "snore_file_id_list");
            int columnIndexOrThrow27 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "ahi");
            int columnIndexOrThrow28 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "from_type");
            int columnIndexOrThrow29 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBSnoreOsaSummarize.SILENCED_RATIO);
            int columnIndexOrThrow30 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBSnoreOsaSummarize.SILENCED_TIME);
            DBOsaResult dBOsaResult = null;
            if (sQLiteStatementPrepare.step()) {
                DBOsaResult dBOsaResult2 = new DBOsaResult();
                dBOsaResult2.setSsoid(sQLiteStatementPrepare.isNull(columnIndexOrThrow) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow));
                dBOsaResult2.setDate((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow2));
                dBOsaResult2.setTimezone(sQLiteStatementPrepare.isNull(columnIndexOrThrow3) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow3));
                dBOsaResult2.setFirstSleepTime(sQLiteStatementPrepare.getLong(columnIndexOrThrow4));
                dBOsaResult2.setLastSleepTime(sQLiteStatementPrepare.getLong(columnIndexOrThrow5));
                dBOsaResult2.setFirstSpo2Time(sQLiteStatementPrepare.getLong(columnIndexOrThrow6));
                dBOsaResult2.setLastSpo2Time(sQLiteStatementPrepare.getLong(columnIndexOrThrow7));
                dBOsaResult2.setFirstHrvTime(sQLiteStatementPrepare.getLong(columnIndexOrThrow8));
                dBOsaResult2.setLastHrvTime(sQLiteStatementPrepare.getLong(columnIndexOrThrow9));
                dBOsaResult2.setFirstSnoreInfoTime(sQLiteStatementPrepare.getLong(columnIndexOrThrow10));
                dBOsaResult2.setLastSnoreInfoTime(sQLiteStatementPrepare.getLong(columnIndexOrThrow11));
                dBOsaResult2.setRecordTimeInterval(sQLiteStatementPrepare.isNull(columnIndexOrThrow12) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow12));
                dBOsaResult2.setOsaLevel((byte) sQLiteStatementPrepare.getLong(columnIndexOrThrow13));
                dBOsaResult2.setSnoreResultBean(sQLiteStatementPrepare.isNull(columnIndexOrThrow14) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow14));
                dBOsaResult2.setTypicalFragmentBeanList(sQLiteStatementPrepare.isNull(columnIndexOrThrow15) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow15));
                dBOsaResult2.setTypicalFragmentNum((byte) sQLiteStatementPrepare.getLong(columnIndexOrThrow16));
                dBOsaResult2.setOsaFeature(sQLiteStatementPrepare.isNull(columnIndexOrThrow17) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow17));
                dBOsaResult2.setSleepBreathType((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow18));
                dBOsaResult2.setInvalidSpo2Ratio((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow19));
                dBOsaResult2.setSnoreRatio((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow20));
                dBOsaResult2.setExtension(sQLiteStatementPrepare.isNull(columnIndexOrThrow21) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow21));
                dBOsaResult2.setSyncStatus((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow22));
                dBOsaResult2.setModifiedTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow23));
                dBOsaResult2.setUpdated((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow24));
                dBOsaResult2.setVersion((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow25));
                dBOsaResult2.setSnoreFileDataIdList(sQLiteStatementPrepare.isNull(columnIndexOrThrow26) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow26));
                dBOsaResult2.setAhi(sQLiteStatementPrepare.isNull(columnIndexOrThrow27) ? null : Float.valueOf((float) sQLiteStatementPrepare.getDouble(columnIndexOrThrow27)));
                dBOsaResult2.setFromType((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow28));
                dBOsaResult2.setSilencedRatio((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow29));
                dBOsaResult2.setSilencedTime((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow30));
                dBOsaResult = dBOsaResult2;
            }
            sQLiteStatementPrepare.close();
            return dBOsaResult;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static /* synthetic */ Long z(String str, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select max(modified_timestamp) from DBOsaResult where ssoid = ?");
        try {
            if (str == null) {
                sQLiteStatementPrepare.mo4746bindNull(1);
            } else {
                sQLiteStatementPrepare.mo4747bindText(1, str);
            }
            Long lValueOf = Long.valueOf(sQLiteStatementPrepare.step() ? sQLiteStatementPrepare.getLong(0) : 0L);
            sQLiteStatementPrepare.close();
            return lValueOf;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public final DBOsaResult I(@NonNull SQLiteStatement sQLiteStatement) {
        int columnIndex = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "ssoid");
        int columnIndex2 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "date");
        int columnIndex3 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "timezone");
        int columnIndex4 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "first_sleep_time");
        int columnIndex5 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "last_sleep_time");
        int columnIndex6 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "first_spo2_time");
        int columnIndex7 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "last_spo2_time");
        int columnIndex8 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "first_hrv_time");
        int columnIndex9 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "last_hrv_time");
        int columnIndex10 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "first_snore_info_time");
        int columnIndex11 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "last_snore_info_time");
        int columnIndex12 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "record_time_interval");
        int columnIndex13 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "osa_level");
        int columnIndex14 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "snore_result_bean");
        int columnIndex15 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "typical_fragment");
        int columnIndex16 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "typical_fragment_num");
        int columnIndex17 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "osa_feature");
        int columnIndex18 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "sleep_breath_type");
        int columnIndex19 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "invalid_spo2_ratio");
        int columnIndex20 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "snore_ratio");
        int columnIndex21 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "extension");
        int columnIndex22 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "sync_status");
        int columnIndex23 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "modified_timestamp");
        int columnIndex24 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "updated");
        int columnIndex25 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "version");
        int columnIndex26 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "snore_file_id_list");
        int columnIndex27 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "ahi");
        int columnIndex28 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "from_type");
        int columnIndex29 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, DBSnoreOsaSummarize.SILENCED_RATIO);
        int columnIndex30 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, DBSnoreOsaSummarize.SILENCED_TIME);
        DBOsaResult dBOsaResult = new DBOsaResult();
        if (columnIndex != -1) {
            dBOsaResult.setSsoid(sQLiteStatement.isNull(columnIndex) ? null : sQLiteStatement.getText(columnIndex));
        }
        if (columnIndex2 != -1) {
            dBOsaResult.setDate((int) sQLiteStatement.getLong(columnIndex2));
        }
        if (columnIndex3 != -1) {
            dBOsaResult.setTimezone(sQLiteStatement.isNull(columnIndex3) ? null : sQLiteStatement.getText(columnIndex3));
        }
        if (columnIndex4 != -1) {
            dBOsaResult.setFirstSleepTime(sQLiteStatement.getLong(columnIndex4));
        }
        if (columnIndex5 != -1) {
            dBOsaResult.setLastSleepTime(sQLiteStatement.getLong(columnIndex5));
        }
        if (columnIndex6 != -1) {
            dBOsaResult.setFirstSpo2Time(sQLiteStatement.getLong(columnIndex6));
        }
        if (columnIndex7 != -1) {
            dBOsaResult.setLastSpo2Time(sQLiteStatement.getLong(columnIndex7));
        }
        if (columnIndex8 != -1) {
            dBOsaResult.setFirstHrvTime(sQLiteStatement.getLong(columnIndex8));
        }
        if (columnIndex9 != -1) {
            dBOsaResult.setLastHrvTime(sQLiteStatement.getLong(columnIndex9));
        }
        if (columnIndex10 != -1) {
            dBOsaResult.setFirstSnoreInfoTime(sQLiteStatement.getLong(columnIndex10));
        }
        if (columnIndex11 != -1) {
            dBOsaResult.setLastSnoreInfoTime(sQLiteStatement.getLong(columnIndex11));
        }
        if (columnIndex12 != -1) {
            dBOsaResult.setRecordTimeInterval(sQLiteStatement.isNull(columnIndex12) ? null : sQLiteStatement.getText(columnIndex12));
        }
        if (columnIndex13 != -1) {
            dBOsaResult.setOsaLevel((byte) sQLiteStatement.getLong(columnIndex13));
        }
        if (columnIndex14 != -1) {
            dBOsaResult.setSnoreResultBean(sQLiteStatement.isNull(columnIndex14) ? null : sQLiteStatement.getText(columnIndex14));
        }
        if (columnIndex15 != -1) {
            dBOsaResult.setTypicalFragmentBeanList(sQLiteStatement.isNull(columnIndex15) ? null : sQLiteStatement.getText(columnIndex15));
        }
        if (columnIndex16 != -1) {
            dBOsaResult.setTypicalFragmentNum((byte) sQLiteStatement.getLong(columnIndex16));
        }
        if (columnIndex17 != -1) {
            dBOsaResult.setOsaFeature(sQLiteStatement.isNull(columnIndex17) ? null : sQLiteStatement.getText(columnIndex17));
        }
        if (columnIndex18 != -1) {
            dBOsaResult.setSleepBreathType((int) sQLiteStatement.getLong(columnIndex18));
        }
        if (columnIndex19 != -1) {
            dBOsaResult.setInvalidSpo2Ratio((int) sQLiteStatement.getLong(columnIndex19));
        }
        if (columnIndex20 != -1) {
            dBOsaResult.setSnoreRatio((int) sQLiteStatement.getLong(columnIndex20));
        }
        if (columnIndex21 != -1) {
            dBOsaResult.setExtension(sQLiteStatement.isNull(columnIndex21) ? null : sQLiteStatement.getText(columnIndex21));
        }
        if (columnIndex22 != -1) {
            dBOsaResult.setSyncStatus((int) sQLiteStatement.getLong(columnIndex22));
        }
        if (columnIndex23 != -1) {
            dBOsaResult.setModifiedTimestamp(sQLiteStatement.getLong(columnIndex23));
        }
        if (columnIndex24 != -1) {
            dBOsaResult.setUpdated((int) sQLiteStatement.getLong(columnIndex24));
        }
        if (columnIndex25 != -1) {
            dBOsaResult.setVersion((int) sQLiteStatement.getLong(columnIndex25));
        }
        if (columnIndex26 != -1) {
            dBOsaResult.setSnoreFileDataIdList(sQLiteStatement.isNull(columnIndex26) ? null : sQLiteStatement.getText(columnIndex26));
        }
        if (columnIndex27 != -1) {
            dBOsaResult.setAhi(sQLiteStatement.isNull(columnIndex27) ? null : Float.valueOf((float) sQLiteStatement.getDouble(columnIndex27)));
        }
        if (columnIndex28 != -1) {
            dBOsaResult.setFromType((int) sQLiteStatement.getLong(columnIndex28));
        }
        if (columnIndex29 != -1) {
            dBOsaResult.setSilencedRatio((int) sQLiteStatement.getLong(columnIndex29));
        }
        if (columnIndex30 != -1) {
            dBOsaResult.setSilencedTime((int) sQLiteStatement.getLong(columnIndex30));
        }
        return dBOsaResult;
    }

    public final /* synthetic */ Integer K(List list, SQLiteConnection sQLiteConnection) {
        return Integer.valueOf(this.c.handleMultiple(sQLiteConnection, list));
    }

    public final /* synthetic */ Long L(DBOsaResult dBOsaResult, SQLiteConnection sQLiteConnection) {
        return Long.valueOf(this.b.insertAndReturnId(sQLiteConnection, dBOsaResult));
    }

    public final /* synthetic */ List M(List list, SQLiteConnection sQLiteConnection) {
        return this.b.insertAndReturnIdsList(sQLiteConnection, list);
    }

    public final /* synthetic */ List N(String str, RoomRawQuery roomRawQuery, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare(str);
        try {
            roomRawQuery.getBindingFunction().invoke(sQLiteStatementPrepare);
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                arrayList.add(I(sQLiteStatementPrepare));
            }
            return arrayList;
        } finally {
            sQLiteStatementPrepare.close();
        }
    }

    public final /* synthetic */ Integer O(DBOsaResult dBOsaResult, SQLiteConnection sQLiteConnection) {
        return Integer.valueOf(this.d.handle(sQLiteConnection, dBOsaResult));
    }

    public final /* synthetic */ Integer P(List list, SQLiteConnection sQLiteConnection) {
        return Integer.valueOf(this.d.handleMultiple(sQLiteConnection, list));
    }

    @Override // com.oplus.aiunit.vision.aqd
    public List<Long> a(final List<DBOsaResult> list) {
        return (List) DBUtil.performBlocking(this.a, false, true, new Function1() { // from class: com.oplus.aiunit.vision.rqd
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.i.M(list, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.aqd
    public int b(final List<DBOsaResult> list) {
        return ((Integer) DBUtil.performBlocking(this.a, false, true, new Function1() { // from class: com.oplus.aiunit.vision.iqd
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.i.P(list, (SQLiteConnection) obj);
            }
        })).intValue();
    }

    @Override // com.oplus.aiunit.vision.aqd
    public long c(final String str) {
        return ((Long) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.hqd
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return sqd.z(str, (SQLiteConnection) obj);
            }
        })).longValue();
    }

    @Override // com.oplus.aiunit.vision.aqd
    public DBOsaResult d(final String str, final int i) {
        return (DBOsaResult) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.pqd
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return sqd.y(str, i, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.aqd
    public List<DBOsaResult> e(final String str, final int i, final int i2) {
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.nqd
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return sqd.E(str, i, i2, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.aqd
    public List<DBOsaResult> f(final int i, final int i2, final int i3, final int i4, final String str) {
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.eqd
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return sqd.F(str, i, i2, i4, i3, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.aqd
    public int g(final String str) {
        return ((Integer) DBUtil.performBlocking(this.a, false, true, new Function1() { // from class: com.oplus.aiunit.vision.lqd
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return sqd.A(str, (SQLiteConnection) obj);
            }
        })).intValue();
    }

    @Override // com.oplus.aiunit.vision.aqd
    public List<DBOsaResult> h(final List<Integer> list, final String str) {
        StringBuilder sb = new StringBuilder();
        sb.append("select * from DBOsaResult where ssoid = ");
        sb.append("?");
        sb.append(" and date in (");
        StringUtil.appendPlaceholders(sb, list == null ? 1 : list.size());
        sb.append(") and (sync_status = 0 or updated = 1)");
        final String string = sb.toString();
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.gqd
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return sqd.v(string, str, list, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.aqd
    public List<DBOsaResult> i(final String str, final int i, final int i2, final int i3, final int i4) {
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.jqd
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return sqd.H(str, i, i2, i3, i4, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.aqd
    public int j(final List<DBOsaResult> list) {
        return ((Integer) DBUtil.performBlocking(this.a, false, true, new Function1() { // from class: com.oplus.aiunit.vision.dqd
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.i.K(list, (SQLiteConnection) obj);
            }
        })).intValue();
    }

    @Override // com.oplus.aiunit.vision.aqd
    public List<String> k(final String str) {
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.fqd
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return sqd.t(str, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.aqd
    public DBOsaResult l(final String str, final int i, final int i2) {
        return (DBOsaResult) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.oqd
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return sqd.D(str, i, i2, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.aqd
    public int m(final DBOsaResult dBOsaResult) {
        return ((Integer) DBUtil.performBlocking(this.a, false, true, new Function1() { // from class: com.oplus.aiunit.vision.qqd
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.i.O(dBOsaResult, (SQLiteConnection) obj);
            }
        })).intValue();
    }

    @Override // com.oplus.aiunit.vision.aqd
    public List<DBOsaResult> n(final String str, final int[] iArr, final int i, final int i2) {
        StringBuilder sb = new StringBuilder();
        sb.append("select * from DBOsaResult where ssoid = ");
        sb.append("?");
        sb.append(" and version in (");
        final int length = iArr == null ? 1 : iArr.length;
        StringUtil.appendPlaceholders(sb, length);
        sb.append(") and date between ");
        sb.append("?");
        sb.append(" and ");
        sb.append("?");
        final String string = sb.toString();
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.bqd
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return sqd.x(string, str, iArr, length, i, i2, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.aqd
    public Long o(final DBOsaResult dBOsaResult) {
        return (Long) DBUtil.performBlocking(this.a, false, true, new Function1() { // from class: com.oplus.aiunit.vision.cqd
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.i.L(dBOsaResult, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.aqd
    public List<DBOsaResult> p(SupportSQLiteQuery supportSQLiteQuery) {
        final RoomRawQuery roomRawQuery = RoomSQLiteQuery.copyFrom(supportSQLiteQuery).toRoomRawQuery();
        final String sql = roomRawQuery.getSql();
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.mqd
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.i.N(sql, roomRawQuery, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.aqd
    public List<DBOsaResult> q(final String str, final int[] iArr, final int i, final int i2, final int i3, final int i4) {
        StringBuilder sb = new StringBuilder();
        sb.append("select * from DBOsaResult where ssoid = ");
        sb.append("?");
        sb.append(" and version in (");
        final int length = iArr == null ? 1 : iArr.length;
        StringUtil.appendPlaceholders(sb, length);
        sb.append(") and date between ");
        sb.append("?");
        sb.append(" and ");
        sb.append("?");
        sb.append(" order by case when ");
        sb.append("?");
        sb.append(" = 1 then date end desc, case when ");
        sb.append("?");
        sb.append(" = 0 then date end asc limit ");
        sb.append("?");
        final String string = sb.toString();
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.kqd
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return sqd.w(string, str, iArr, length, i, i2, i3, i4, (SQLiteConnection) obj);
            }
        });
    }
}
