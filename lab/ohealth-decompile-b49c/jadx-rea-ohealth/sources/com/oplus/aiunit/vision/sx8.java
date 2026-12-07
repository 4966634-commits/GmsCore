package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;
import androidx.room.EntityDeleteOrUpdateAdapter;
import androidx.room.EntityInsertAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomRawQuery;
import androidx.room.RoomSQLiteQuery;
import androidx.room.util.DBUtil;
import androidx.room.util.SQLiteStatementUtil;
import androidx.sqlite.SQLiteConnection;
import androidx.sqlite.SQLiteStatement;
import androidx.sqlite.db.SupportSQLiteQuery;
import com.heytap.databaseengineservice.db.table.healtharchives.DBHealthIndicatorStat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* loaded from: classes8.dex */
public final class sx8 implements lx8 {
    public final RoomDatabase a;
    public final EntityInsertAdapter<DBHealthIndicatorStat> b = new a();
    public final EntityDeleteOrUpdateAdapter<DBHealthIndicatorStat> c = new b();
    public final EntityDeleteOrUpdateAdapter<DBHealthIndicatorStat> d = new c();

    public class a extends EntityInsertAdapter<DBHealthIndicatorStat> {
        public a() {
        }

        @Override // androidx.room.EntityInsertAdapter
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull SQLiteStatement sQLiteStatement, @NonNull DBHealthIndicatorStat dBHealthIndicatorStat) {
            if (dBHealthIndicatorStat.getSsoid() == null) {
                sQLiteStatement.mo4746bindNull(1);
            } else {
                sQLiteStatement.mo4747bindText(1, dBHealthIndicatorStat.getSsoid());
            }
            if (dBHealthIndicatorStat.getIndicatorName() == null) {
                sQLiteStatement.mo4746bindNull(2);
            } else {
                sQLiteStatement.mo4747bindText(2, dBHealthIndicatorStat.getIndicatorName());
            }
            if (dBHealthIndicatorStat.getType() == null) {
                sQLiteStatement.mo4746bindNull(3);
            } else {
                sQLiteStatement.mo4747bindText(3, dBHealthIndicatorStat.getType());
            }
            if (dBHealthIndicatorStat.getBodySystem() == null) {
                sQLiteStatement.mo4746bindNull(4);
            } else {
                sQLiteStatement.mo4747bindText(4, dBHealthIndicatorStat.getBodySystem());
            }
            if (dBHealthIndicatorStat.getCategory() == null) {
                sQLiteStatement.mo4746bindNull(5);
            } else {
                sQLiteStatement.mo4747bindText(5, dBHealthIndicatorStat.getCategory());
            }
            if (dBHealthIndicatorStat.getTrendList() == null) {
                sQLiteStatement.mo4746bindNull(6);
            } else {
                sQLiteStatement.mo4747bindText(6, dBHealthIndicatorStat.getTrendList());
            }
            if (dBHealthIndicatorStat.getOwner() == null) {
                sQLiteStatement.mo4746bindNull(7);
            } else {
                sQLiteStatement.mo4747bindText(7, dBHealthIndicatorStat.getOwner());
            }
            sQLiteStatement.mo4745bindLong(8, dBHealthIndicatorStat.getState());
            if (dBHealthIndicatorStat.getUniformValueType() == null) {
                sQLiteStatement.mo4746bindNull(9);
            } else {
                sQLiteStatement.mo4747bindText(9, dBHealthIndicatorStat.getUniformValueType());
            }
            sQLiteStatement.mo4745bindLong(10, dBHealthIndicatorStat.getTag());
            if (dBHealthIndicatorStat.getTrendTag() == null) {
                sQLiteStatement.mo4746bindNull(11);
            } else {
                sQLiteStatement.mo4747bindText(11, dBHealthIndicatorStat.getTrendTag());
            }
            if (dBHealthIndicatorStat.getAnalysis() == null) {
                sQLiteStatement.mo4746bindNull(12);
            } else {
                sQLiteStatement.mo4747bindText(12, dBHealthIndicatorStat.getAnalysis());
            }
            sQLiteStatement.mo4745bindLong(13, dBHealthIndicatorStat.getAnalysisTimestamp());
            if (dBHealthIndicatorStat.getSuggestion() == null) {
                sQLiteStatement.mo4746bindNull(14);
            } else {
                sQLiteStatement.mo4747bindText(14, dBHealthIndicatorStat.getSuggestion());
            }
            if (dBHealthIndicatorStat.getGuessQuestions() == null) {
                sQLiteStatement.mo4746bindNull(15);
            } else {
                sQLiteStatement.mo4747bindText(15, dBHealthIndicatorStat.getGuessQuestions());
            }
            if (dBHealthIndicatorStat.getExplain() == null) {
                sQLiteStatement.mo4746bindNull(16);
            } else {
                sQLiteStatement.mo4747bindText(16, dBHealthIndicatorStat.getExplain());
            }
            sQLiteStatement.mo4745bindLong(17, dBHealthIndicatorStat.getDataUpdateTime());
            if (dBHealthIndicatorStat.getDataExtends() == null) {
                sQLiteStatement.mo4746bindNull(18);
            } else {
                sQLiteStatement.mo4747bindText(18, dBHealthIndicatorStat.getDataExtends());
            }
            sQLiteStatement.mo4745bindLong(19, dBHealthIndicatorStat.getSyncStatus());
            sQLiteStatement.mo4745bindLong(20, dBHealthIndicatorStat.getUpdated());
            sQLiteStatement.mo4745bindLong(21, dBHealthIndicatorStat.getDeleted());
            sQLiteStatement.mo4745bindLong(22, dBHealthIndicatorStat.getModifiedTimestamp());
        }

        @Override // androidx.room.EntityInsertAdapter
        @NonNull
        public String createQuery() {
            return "INSERT OR REPLACE INTO `DBHealthIndicatorStat` (`ssoid`,`indicator_name`,`type`,`body_system`,`category`,`trend_list`,`owner`,`state`,`uniform_value_type`,`tag`,`trend_tag`,`analysis`,`analysis_timestamp`,`suggestion`,`guess_questions`,`explain`,`data_update_time`,`data_extends`,`sync_status`,`updated`,`deleted`,`modified_timestamp`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
        }
    }

    public class b extends EntityDeleteOrUpdateAdapter<DBHealthIndicatorStat> {
        public b() {
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull SQLiteStatement sQLiteStatement, @NonNull DBHealthIndicatorStat dBHealthIndicatorStat) {
            if (dBHealthIndicatorStat.getSsoid() == null) {
                sQLiteStatement.mo4746bindNull(1);
            } else {
                sQLiteStatement.mo4747bindText(1, dBHealthIndicatorStat.getSsoid());
            }
            if (dBHealthIndicatorStat.getIndicatorName() == null) {
                sQLiteStatement.mo4746bindNull(2);
            } else {
                sQLiteStatement.mo4747bindText(2, dBHealthIndicatorStat.getIndicatorName());
            }
            if (dBHealthIndicatorStat.getOwner() == null) {
                sQLiteStatement.mo4746bindNull(3);
            } else {
                sQLiteStatement.mo4747bindText(3, dBHealthIndicatorStat.getOwner());
            }
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        @NonNull
        public String createQuery() {
            return "DELETE FROM `DBHealthIndicatorStat` WHERE `ssoid` = ? AND `indicator_name` = ? AND `owner` = ?";
        }
    }

    public class c extends EntityDeleteOrUpdateAdapter<DBHealthIndicatorStat> {
        public c() {
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull SQLiteStatement sQLiteStatement, @NonNull DBHealthIndicatorStat dBHealthIndicatorStat) {
            if (dBHealthIndicatorStat.getSsoid() == null) {
                sQLiteStatement.mo4746bindNull(1);
            } else {
                sQLiteStatement.mo4747bindText(1, dBHealthIndicatorStat.getSsoid());
            }
            if (dBHealthIndicatorStat.getIndicatorName() == null) {
                sQLiteStatement.mo4746bindNull(2);
            } else {
                sQLiteStatement.mo4747bindText(2, dBHealthIndicatorStat.getIndicatorName());
            }
            if (dBHealthIndicatorStat.getType() == null) {
                sQLiteStatement.mo4746bindNull(3);
            } else {
                sQLiteStatement.mo4747bindText(3, dBHealthIndicatorStat.getType());
            }
            if (dBHealthIndicatorStat.getBodySystem() == null) {
                sQLiteStatement.mo4746bindNull(4);
            } else {
                sQLiteStatement.mo4747bindText(4, dBHealthIndicatorStat.getBodySystem());
            }
            if (dBHealthIndicatorStat.getCategory() == null) {
                sQLiteStatement.mo4746bindNull(5);
            } else {
                sQLiteStatement.mo4747bindText(5, dBHealthIndicatorStat.getCategory());
            }
            if (dBHealthIndicatorStat.getTrendList() == null) {
                sQLiteStatement.mo4746bindNull(6);
            } else {
                sQLiteStatement.mo4747bindText(6, dBHealthIndicatorStat.getTrendList());
            }
            if (dBHealthIndicatorStat.getOwner() == null) {
                sQLiteStatement.mo4746bindNull(7);
            } else {
                sQLiteStatement.mo4747bindText(7, dBHealthIndicatorStat.getOwner());
            }
            sQLiteStatement.mo4745bindLong(8, dBHealthIndicatorStat.getState());
            if (dBHealthIndicatorStat.getUniformValueType() == null) {
                sQLiteStatement.mo4746bindNull(9);
            } else {
                sQLiteStatement.mo4747bindText(9, dBHealthIndicatorStat.getUniformValueType());
            }
            sQLiteStatement.mo4745bindLong(10, dBHealthIndicatorStat.getTag());
            if (dBHealthIndicatorStat.getTrendTag() == null) {
                sQLiteStatement.mo4746bindNull(11);
            } else {
                sQLiteStatement.mo4747bindText(11, dBHealthIndicatorStat.getTrendTag());
            }
            if (dBHealthIndicatorStat.getAnalysis() == null) {
                sQLiteStatement.mo4746bindNull(12);
            } else {
                sQLiteStatement.mo4747bindText(12, dBHealthIndicatorStat.getAnalysis());
            }
            sQLiteStatement.mo4745bindLong(13, dBHealthIndicatorStat.getAnalysisTimestamp());
            if (dBHealthIndicatorStat.getSuggestion() == null) {
                sQLiteStatement.mo4746bindNull(14);
            } else {
                sQLiteStatement.mo4747bindText(14, dBHealthIndicatorStat.getSuggestion());
            }
            if (dBHealthIndicatorStat.getGuessQuestions() == null) {
                sQLiteStatement.mo4746bindNull(15);
            } else {
                sQLiteStatement.mo4747bindText(15, dBHealthIndicatorStat.getGuessQuestions());
            }
            if (dBHealthIndicatorStat.getExplain() == null) {
                sQLiteStatement.mo4746bindNull(16);
            } else {
                sQLiteStatement.mo4747bindText(16, dBHealthIndicatorStat.getExplain());
            }
            sQLiteStatement.mo4745bindLong(17, dBHealthIndicatorStat.getDataUpdateTime());
            if (dBHealthIndicatorStat.getDataExtends() == null) {
                sQLiteStatement.mo4746bindNull(18);
            } else {
                sQLiteStatement.mo4747bindText(18, dBHealthIndicatorStat.getDataExtends());
            }
            sQLiteStatement.mo4745bindLong(19, dBHealthIndicatorStat.getSyncStatus());
            sQLiteStatement.mo4745bindLong(20, dBHealthIndicatorStat.getUpdated());
            sQLiteStatement.mo4745bindLong(21, dBHealthIndicatorStat.getDeleted());
            sQLiteStatement.mo4745bindLong(22, dBHealthIndicatorStat.getModifiedTimestamp());
            if (dBHealthIndicatorStat.getSsoid() == null) {
                sQLiteStatement.mo4746bindNull(23);
            } else {
                sQLiteStatement.mo4747bindText(23, dBHealthIndicatorStat.getSsoid());
            }
            if (dBHealthIndicatorStat.getIndicatorName() == null) {
                sQLiteStatement.mo4746bindNull(24);
            } else {
                sQLiteStatement.mo4747bindText(24, dBHealthIndicatorStat.getIndicatorName());
            }
            if (dBHealthIndicatorStat.getOwner() == null) {
                sQLiteStatement.mo4746bindNull(25);
            } else {
                sQLiteStatement.mo4747bindText(25, dBHealthIndicatorStat.getOwner());
            }
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        @NonNull
        public String createQuery() {
            return "UPDATE OR ABORT `DBHealthIndicatorStat` SET `ssoid` = ?,`indicator_name` = ?,`type` = ?,`body_system` = ?,`category` = ?,`trend_list` = ?,`owner` = ?,`state` = ?,`uniform_value_type` = ?,`tag` = ?,`trend_tag` = ?,`analysis` = ?,`analysis_timestamp` = ?,`suggestion` = ?,`guess_questions` = ?,`explain` = ?,`data_update_time` = ?,`data_extends` = ?,`sync_status` = ?,`updated` = ?,`deleted` = ?,`modified_timestamp` = ? WHERE `ssoid` = ? AND `indicator_name` = ? AND `owner` = ?";
        }
    }

    public sx8(@NonNull RoomDatabase roomDatabase) {
        this.a = roomDatabase;
    }

    public static /* synthetic */ List h(String str, String str2, String str3, Integer num, Integer num2, Integer num3, SQLiteConnection sQLiteConnection) {
        String text;
        int i;
        int i2;
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("\n        SELECT * FROM DBHealthIndicatorStat\n    WHERE ssoid = ? \n    AND (? IS NULL OR indicator_name = ?) \n    AND (? IS NULL OR owner = ?) \n    AND (? IS NULL OR state = ?) \n    AND (? IS NULL OR tag = ?) \n    AND (? IS NULL OR deleted = ?)\n    ORDER BY tag DESC, state DESC, data_update_time DESC, modified_timestamp DESC");
        try {
            if (str == null) {
                sQLiteStatementPrepare.mo4746bindNull(1);
            } else {
                sQLiteStatementPrepare.mo4747bindText(1, str);
            }
            if (str2 == null) {
                sQLiteStatementPrepare.mo4746bindNull(2);
            } else {
                sQLiteStatementPrepare.mo4747bindText(2, str2);
            }
            if (str2 == null) {
                sQLiteStatementPrepare.mo4746bindNull(3);
            } else {
                sQLiteStatementPrepare.mo4747bindText(3, str2);
            }
            if (str3 == null) {
                sQLiteStatementPrepare.mo4746bindNull(4);
            } else {
                sQLiteStatementPrepare.mo4747bindText(4, str3);
            }
            if (str3 == null) {
                sQLiteStatementPrepare.mo4746bindNull(5);
            } else {
                sQLiteStatementPrepare.mo4747bindText(5, str3);
            }
            if (num == null) {
                sQLiteStatementPrepare.mo4746bindNull(6);
            } else {
                sQLiteStatementPrepare.mo4745bindLong(6, num.intValue());
            }
            if (num == null) {
                sQLiteStatementPrepare.mo4746bindNull(7);
            } else {
                sQLiteStatementPrepare.mo4745bindLong(7, num.intValue());
            }
            if (num2 == null) {
                sQLiteStatementPrepare.mo4746bindNull(8);
            } else {
                sQLiteStatementPrepare.mo4745bindLong(8, num2.intValue());
            }
            if (num2 == null) {
                sQLiteStatementPrepare.mo4746bindNull(9);
            } else {
                sQLiteStatementPrepare.mo4745bindLong(9, num2.intValue());
            }
            if (num3 == null) {
                sQLiteStatementPrepare.mo4746bindNull(10);
            } else {
                sQLiteStatementPrepare.mo4745bindLong(10, num3.intValue());
            }
            if (num3 == null) {
                sQLiteStatementPrepare.mo4746bindNull(11);
            } else {
                sQLiteStatementPrepare.mo4745bindLong(11, num3.intValue());
            }
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "ssoid");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "indicator_name");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "type");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "body_system");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "category");
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "trend_list");
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "owner");
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "state");
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "uniform_value_type");
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "tag");
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBHealthIndicatorStat.TREND_TAG);
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "analysis");
            int columnIndexOrThrow13 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "analysis_timestamp");
            int columnIndexOrThrow14 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "suggestion");
            int columnIndexOrThrow15 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "guess_questions");
            int columnIndexOrThrow16 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "explain");
            int columnIndexOrThrow17 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBHealthIndicatorStat.DATA_UPDATE_TIME);
            int columnIndexOrThrow18 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "data_extends");
            int columnIndexOrThrow19 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sync_status");
            int columnIndexOrThrow20 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "updated");
            int columnIndexOrThrow21 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "deleted");
            int columnIndexOrThrow22 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "modified_timestamp");
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                String text2 = sQLiteStatementPrepare.isNull(columnIndexOrThrow) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow);
                String text3 = sQLiteStatementPrepare.isNull(columnIndexOrThrow2) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow2);
                String text4 = sQLiteStatementPrepare.isNull(columnIndexOrThrow3) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow3);
                String text5 = sQLiteStatementPrepare.isNull(columnIndexOrThrow4) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow4);
                String text6 = sQLiteStatementPrepare.isNull(columnIndexOrThrow5) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow5);
                String text7 = sQLiteStatementPrepare.isNull(columnIndexOrThrow6) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow6);
                if (sQLiteStatementPrepare.isNull(columnIndexOrThrow7)) {
                    text = null;
                    i2 = columnIndexOrThrow;
                    i = columnIndexOrThrow2;
                } else {
                    text = sQLiteStatementPrepare.getText(columnIndexOrThrow7);
                    i = columnIndexOrThrow2;
                    i2 = columnIndexOrThrow;
                }
                int i3 = (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow8);
                String text8 = sQLiteStatementPrepare.isNull(columnIndexOrThrow9) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow9);
                int i4 = (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow10);
                String text9 = sQLiteStatementPrepare.isNull(columnIndexOrThrow11) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow11);
                String text10 = sQLiteStatementPrepare.isNull(columnIndexOrThrow12) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow12);
                long j = sQLiteStatementPrepare.getLong(columnIndexOrThrow13);
                String text11 = sQLiteStatementPrepare.isNull(columnIndexOrThrow14) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow14);
                int i5 = columnIndexOrThrow15;
                String text12 = sQLiteStatementPrepare.isNull(i5) ? null : sQLiteStatementPrepare.getText(i5);
                int i6 = columnIndexOrThrow16;
                String text13 = sQLiteStatementPrepare.isNull(i6) ? null : sQLiteStatementPrepare.getText(i6);
                columnIndexOrThrow16 = i6;
                int i7 = columnIndexOrThrow17;
                long j2 = sQLiteStatementPrepare.getLong(i7);
                columnIndexOrThrow17 = i7;
                int i8 = columnIndexOrThrow18;
                columnIndexOrThrow18 = i8;
                int i9 = columnIndexOrThrow3;
                String text14 = sQLiteStatementPrepare.isNull(i8) ? null : sQLiteStatementPrepare.getText(i8);
                int i10 = columnIndexOrThrow19;
                int i11 = columnIndexOrThrow20;
                columnIndexOrThrow19 = i10;
                int i12 = columnIndexOrThrow21;
                int i13 = columnIndexOrThrow4;
                int i14 = columnIndexOrThrow5;
                int i15 = columnIndexOrThrow22;
                arrayList.add(new DBHealthIndicatorStat(text2, text3, text4, text5, text6, text7, text, i3, text8, i4, text9, text10, j, text11, text12, text13, j2, text14, (int) sQLiteStatementPrepare.getLong(i10), (int) sQLiteStatementPrepare.getLong(i11), (int) sQLiteStatementPrepare.getLong(i12), sQLiteStatementPrepare.getLong(i15)));
                columnIndexOrThrow4 = i13;
                columnIndexOrThrow20 = i11;
                columnIndexOrThrow22 = i15;
                columnIndexOrThrow = i2;
                columnIndexOrThrow3 = i9;
                columnIndexOrThrow5 = i14;
                columnIndexOrThrow21 = i12;
                columnIndexOrThrow15 = i5;
                columnIndexOrThrow2 = i;
            }
            sQLiteStatementPrepare.close();
            return arrayList;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static /* synthetic */ List i(String str, int i, int i2, SQLiteConnection sQLiteConnection) {
        String text;
        int i3;
        int i4;
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("SELECT * FROM DBHealthIndicatorStat WHERE ssoid= ? AND (updated=1 OR sync_status=0) limit ? OFFSET ?");
        try {
            if (str == null) {
                sQLiteStatementPrepare.mo4746bindNull(1);
            } else {
                sQLiteStatementPrepare.mo4747bindText(1, str);
            }
            sQLiteStatementPrepare.mo4745bindLong(2, i);
            sQLiteStatementPrepare.mo4745bindLong(3, i2);
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "ssoid");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "indicator_name");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "type");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "body_system");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "category");
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "trend_list");
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "owner");
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "state");
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "uniform_value_type");
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "tag");
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBHealthIndicatorStat.TREND_TAG);
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "analysis");
            int columnIndexOrThrow13 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "analysis_timestamp");
            int columnIndexOrThrow14 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "suggestion");
            int columnIndexOrThrow15 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "guess_questions");
            int columnIndexOrThrow16 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "explain");
            int columnIndexOrThrow17 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBHealthIndicatorStat.DATA_UPDATE_TIME);
            int columnIndexOrThrow18 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "data_extends");
            int columnIndexOrThrow19 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sync_status");
            int columnIndexOrThrow20 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "updated");
            int columnIndexOrThrow21 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "deleted");
            int columnIndexOrThrow22 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "modified_timestamp");
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                String text2 = sQLiteStatementPrepare.isNull(columnIndexOrThrow) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow);
                String text3 = sQLiteStatementPrepare.isNull(columnIndexOrThrow2) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow2);
                String text4 = sQLiteStatementPrepare.isNull(columnIndexOrThrow3) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow3);
                String text5 = sQLiteStatementPrepare.isNull(columnIndexOrThrow4) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow4);
                String text6 = sQLiteStatementPrepare.isNull(columnIndexOrThrow5) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow5);
                String text7 = sQLiteStatementPrepare.isNull(columnIndexOrThrow6) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow6);
                if (sQLiteStatementPrepare.isNull(columnIndexOrThrow7)) {
                    text = null;
                    i4 = columnIndexOrThrow2;
                    i3 = columnIndexOrThrow3;
                } else {
                    text = sQLiteStatementPrepare.getText(columnIndexOrThrow7);
                    i3 = columnIndexOrThrow3;
                    i4 = columnIndexOrThrow2;
                }
                int i5 = (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow8);
                String text8 = sQLiteStatementPrepare.isNull(columnIndexOrThrow9) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow9);
                int i6 = (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow10);
                String text9 = sQLiteStatementPrepare.isNull(columnIndexOrThrow11) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow11);
                String text10 = sQLiteStatementPrepare.isNull(columnIndexOrThrow12) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow12);
                long j = sQLiteStatementPrepare.getLong(columnIndexOrThrow13);
                String text11 = sQLiteStatementPrepare.isNull(columnIndexOrThrow14) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow14);
                int i7 = columnIndexOrThrow15;
                String text12 = sQLiteStatementPrepare.isNull(i7) ? null : sQLiteStatementPrepare.getText(i7);
                int i8 = columnIndexOrThrow;
                int i9 = columnIndexOrThrow16;
                String text13 = sQLiteStatementPrepare.isNull(i9) ? null : sQLiteStatementPrepare.getText(i9);
                columnIndexOrThrow16 = i9;
                int i10 = columnIndexOrThrow17;
                long j2 = sQLiteStatementPrepare.getLong(i10);
                columnIndexOrThrow17 = i10;
                int i11 = columnIndexOrThrow18;
                String text14 = sQLiteStatementPrepare.isNull(i11) ? null : sQLiteStatementPrepare.getText(i11);
                columnIndexOrThrow18 = i11;
                int i12 = columnIndexOrThrow19;
                String str2 = text14;
                int i13 = columnIndexOrThrow5;
                int i14 = columnIndexOrThrow20;
                int i15 = columnIndexOrThrow4;
                int i16 = columnIndexOrThrow21;
                int i17 = columnIndexOrThrow22;
                arrayList.add(new DBHealthIndicatorStat(text2, text3, text4, text5, text6, text7, text, i5, text8, i6, text9, text10, j, text11, text12, text13, j2, str2, (int) sQLiteStatementPrepare.getLong(i12), (int) sQLiteStatementPrepare.getLong(i14), (int) sQLiteStatementPrepare.getLong(i16), sQLiteStatementPrepare.getLong(i17)));
                columnIndexOrThrow = i8;
                columnIndexOrThrow15 = i7;
                columnIndexOrThrow19 = i12;
                columnIndexOrThrow22 = i17;
                columnIndexOrThrow4 = i15;
                columnIndexOrThrow20 = i14;
                columnIndexOrThrow2 = i4;
                columnIndexOrThrow3 = i3;
                columnIndexOrThrow21 = i16;
                columnIndexOrThrow5 = i13;
            }
            sQLiteStatementPrepare.close();
            return arrayList;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static /* synthetic */ Long k(String str, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select MAX(modified_timestamp) from DBHealthIndicatorStat where ssoid = ? ");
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

    @NonNull
    public static List<Class<?>> o() {
        return Collections.EMPTY_LIST;
    }

    @Override // com.oplus.aiunit.vision.lx8
    public List<DBHealthIndicatorStat> a(final String str, final String str2, final String str3, final Integer num, final Integer num2, final Integer num3) {
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.ox8
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return sx8.h(str, str2, str3, num2, num, num3, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.lx8
    public int b(final List<DBHealthIndicatorStat> list) {
        list.getClass();
        return ((Integer) DBUtil.performBlocking(this.a, false, true, new Function1() { // from class: com.oplus.aiunit.vision.rx8
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.i.r(list, (SQLiteConnection) obj);
            }
        })).intValue();
    }

    @Override // com.oplus.aiunit.vision.lx8
    public long c(final String str) {
        return ((Long) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.mx8
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return sx8.k(str, (SQLiteConnection) obj);
            }
        })).longValue();
    }

    @Override // com.oplus.aiunit.vision.lx8
    public List<DBHealthIndicatorStat> d(SupportSQLiteQuery supportSQLiteQuery) {
        final RoomRawQuery roomRawQuery = RoomSQLiteQuery.copyFrom(supportSQLiteQuery).toRoomRawQuery();
        final String sql = roomRawQuery.getSql();
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.nx8
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.i.q(sql, roomRawQuery, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.lx8
    public List<DBHealthIndicatorStat> e(final String str, final int i, final int i2) {
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.px8
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return sx8.i(str, i, i2, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.lx8
    public List<Long> f(final List<DBHealthIndicatorStat> list) {
        list.getClass();
        return (List) DBUtil.performBlocking(this.a, false, true, new Function1() { // from class: com.oplus.aiunit.vision.qx8
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.i.p(list, (SQLiteConnection) obj);
            }
        });
    }

    public final DBHealthIndicatorStat n(@NonNull SQLiteStatement sQLiteStatement) {
        String text;
        int i;
        String text2;
        int i2;
        String text3;
        int i3;
        int columnIndex = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "ssoid");
        int columnIndex2 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "indicator_name");
        int columnIndex3 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "type");
        int columnIndex4 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "body_system");
        int columnIndex5 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "category");
        int columnIndex6 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "trend_list");
        int columnIndex7 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "owner");
        int columnIndex8 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "state");
        int columnIndex9 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "uniform_value_type");
        int columnIndex10 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "tag");
        int columnIndex11 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, DBHealthIndicatorStat.TREND_TAG);
        int columnIndex12 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "analysis");
        int columnIndex13 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "analysis_timestamp");
        int columnIndex14 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "suggestion");
        int columnIndex15 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "guess_questions");
        int columnIndex16 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "explain");
        int columnIndex17 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, DBHealthIndicatorStat.DATA_UPDATE_TIME);
        int columnIndex18 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "data_extends");
        int columnIndex19 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "sync_status");
        int columnIndex20 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "updated");
        int columnIndex21 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "deleted");
        int columnIndex22 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "modified_timestamp");
        String text4 = null;
        String text5 = (columnIndex == -1 || sQLiteStatement.isNull(columnIndex)) ? null : sQLiteStatement.getText(columnIndex);
        String text6 = (columnIndex2 == -1 || sQLiteStatement.isNull(columnIndex2)) ? null : sQLiteStatement.getText(columnIndex2);
        String text7 = (columnIndex3 == -1 || sQLiteStatement.isNull(columnIndex3)) ? null : sQLiteStatement.getText(columnIndex3);
        String text8 = (columnIndex4 == -1 || sQLiteStatement.isNull(columnIndex4)) ? null : sQLiteStatement.getText(columnIndex4);
        String text9 = (columnIndex5 == -1 || sQLiteStatement.isNull(columnIndex5)) ? null : sQLiteStatement.getText(columnIndex5);
        String text10 = (columnIndex6 == -1 || sQLiteStatement.isNull(columnIndex6)) ? null : sQLiteStatement.getText(columnIndex6);
        String text11 = (columnIndex7 == -1 || sQLiteStatement.isNull(columnIndex7)) ? null : sQLiteStatement.getText(columnIndex7);
        int i4 = columnIndex8 == -1 ? 0 : (int) sQLiteStatement.getLong(columnIndex8);
        String text12 = (columnIndex9 == -1 || sQLiteStatement.isNull(columnIndex9)) ? null : sQLiteStatement.getText(columnIndex9);
        int i5 = columnIndex10 == -1 ? 0 : (int) sQLiteStatement.getLong(columnIndex10);
        String text13 = (columnIndex11 == -1 || sQLiteStatement.isNull(columnIndex11)) ? null : sQLiteStatement.getText(columnIndex11);
        String text14 = (columnIndex12 == -1 || sQLiteStatement.isNull(columnIndex12)) ? null : sQLiteStatement.getText(columnIndex12);
        long j = columnIndex13 == -1 ? 0L : sQLiteStatement.getLong(columnIndex13);
        if (columnIndex14 == -1 || sQLiteStatement.isNull(columnIndex14)) {
            i = columnIndex15;
            text = null;
        } else {
            text = sQLiteStatement.getText(columnIndex14);
            i = columnIndex15;
        }
        if (i == -1 || sQLiteStatement.isNull(i)) {
            i2 = columnIndex16;
            text2 = null;
        } else {
            text2 = sQLiteStatement.getText(i);
            i2 = columnIndex16;
        }
        if (i2 == -1 || sQLiteStatement.isNull(i2)) {
            i3 = columnIndex17;
            text3 = null;
        } else {
            text3 = sQLiteStatement.getText(i2);
            i3 = columnIndex17;
        }
        long j2 = i3 == -1 ? 0L : sQLiteStatement.getLong(i3);
        if (columnIndex18 != -1 && !sQLiteStatement.isNull(columnIndex18)) {
            text4 = sQLiteStatement.getText(columnIndex18);
        }
        return new DBHealthIndicatorStat(text5, text6, text7, text8, text9, text10, text11, i4, text12, i5, text13, text14, j, text, text2, text3, j2, text4, columnIndex19 == -1 ? 0 : (int) sQLiteStatement.getLong(columnIndex19), columnIndex20 == -1 ? 0 : (int) sQLiteStatement.getLong(columnIndex20), columnIndex21 != -1 ? (int) sQLiteStatement.getLong(columnIndex21) : 0, columnIndex22 != -1 ? sQLiteStatement.getLong(columnIndex22) : 0L);
    }

    public final /* synthetic */ List p(List list, SQLiteConnection sQLiteConnection) {
        return this.b.insertAndReturnIdsList(sQLiteConnection, list);
    }

    public final /* synthetic */ List q(String str, RoomRawQuery roomRawQuery, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare(str);
        try {
            roomRawQuery.getBindingFunction().invoke(sQLiteStatementPrepare);
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                arrayList.add(n(sQLiteStatementPrepare));
            }
            return arrayList;
        } finally {
            sQLiteStatementPrepare.close();
        }
    }

    public final /* synthetic */ Integer r(List list, SQLiteConnection sQLiteConnection) {
        return Integer.valueOf(this.d.handleMultiple(sQLiteConnection, list));
    }
}
