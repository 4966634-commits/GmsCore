package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;
import androidx.room.EntityDeleteOrUpdateAdapter;
import androidx.room.EntityInsertAdapter;
import androidx.room.RoomDatabase;
import androidx.room.util.DBUtil;
import androidx.room.util.SQLiteStatementUtil;
import androidx.sqlite.SQLiteConnection;
import androidx.sqlite.SQLiteStatement;
import com.heytap.databaseengineservice.db.table.healtharchives.DBIndicatorStat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* loaded from: classes8.dex */
public final class bx8 implements vw8 {
    public final RoomDatabase a;
    public final EntityInsertAdapter<DBIndicatorStat> b = new a();
    public final EntityDeleteOrUpdateAdapter<DBIndicatorStat> c = new b();
    public final EntityDeleteOrUpdateAdapter<DBIndicatorStat> d = new c();

    public class a extends EntityInsertAdapter<DBIndicatorStat> {
        public a() {
        }

        @Override // androidx.room.EntityInsertAdapter
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull SQLiteStatement sQLiteStatement, @NonNull DBIndicatorStat dBIndicatorStat) {
            sQLiteStatement.mo4745bindLong(1, dBIndicatorStat.getDataId());
            if (dBIndicatorStat.getSsoid() == null) {
                sQLiteStatement.mo4746bindNull(2);
            } else {
                sQLiteStatement.mo4747bindText(2, dBIndicatorStat.getSsoid());
            }
            if (dBIndicatorStat.getDocId() == null) {
                sQLiteStatement.mo4746bindNull(3);
            } else {
                sQLiteStatement.mo4747bindText(3, dBIndicatorStat.getDocId());
            }
            sQLiteStatement.mo4745bindLong(4, dBIndicatorStat.getFileIndex());
            if (dBIndicatorStat.getBodySystem() == null) {
                sQLiteStatement.mo4746bindNull(5);
            } else {
                sQLiteStatement.mo4747bindText(5, dBIndicatorStat.getBodySystem());
            }
            if (dBIndicatorStat.getCategory() == null) {
                sQLiteStatement.mo4746bindNull(6);
            } else {
                sQLiteStatement.mo4747bindText(6, dBIndicatorStat.getCategory());
            }
            if (dBIndicatorStat.getOwner() == null) {
                sQLiteStatement.mo4746bindNull(7);
            } else {
                sQLiteStatement.mo4747bindText(7, dBIndicatorStat.getOwner());
            }
            if (dBIndicatorStat.getInstitute() == null) {
                sQLiteStatement.mo4746bindNull(8);
            } else {
                sQLiteStatement.mo4747bindText(8, dBIndicatorStat.getInstitute());
            }
            if (dBIndicatorStat.getName() == null) {
                sQLiteStatement.mo4746bindNull(9);
            } else {
                sQLiteStatement.mo4747bindText(9, dBIndicatorStat.getName());
            }
            if (dBIndicatorStat.getUniformName() == null) {
                sQLiteStatement.mo4746bindNull(10);
            } else {
                sQLiteStatement.mo4747bindText(10, dBIndicatorStat.getUniformName());
            }
            if (dBIndicatorStat.getValue() == null) {
                sQLiteStatement.mo4746bindNull(11);
            } else {
                sQLiteStatement.mo4747bindText(11, dBIndicatorStat.getValue());
            }
            if (dBIndicatorStat.getUniformValue() == null) {
                sQLiteStatement.mo4746bindNull(12);
            } else {
                sQLiteStatement.mo4747bindText(12, dBIndicatorStat.getUniformValue());
            }
            if (dBIndicatorStat.getUnit() == null) {
                sQLiteStatement.mo4746bindNull(13);
            } else {
                sQLiteStatement.mo4747bindText(13, dBIndicatorStat.getUnit());
            }
            if (dBIndicatorStat.getUniformUnit() == null) {
                sQLiteStatement.mo4746bindNull(14);
            } else {
                sQLiteStatement.mo4747bindText(14, dBIndicatorStat.getUniformUnit());
            }
            if (dBIndicatorStat.getRefer() == null) {
                sQLiteStatement.mo4746bindNull(15);
            } else {
                sQLiteStatement.mo4747bindText(15, dBIndicatorStat.getRefer());
            }
            if (dBIndicatorStat.getUniformReferMan() == null) {
                sQLiteStatement.mo4746bindNull(16);
            } else {
                sQLiteStatement.mo4747bindText(16, dBIndicatorStat.getUniformReferMan());
            }
            if (dBIndicatorStat.getUniformReferWoman() == null) {
                sQLiteStatement.mo4746bindNull(17);
            } else {
                sQLiteStatement.mo4747bindText(17, dBIndicatorStat.getUniformReferWoman());
            }
            if (dBIndicatorStat.getRemind() == null) {
                sQLiteStatement.mo4746bindNull(18);
            } else {
                sQLiteStatement.mo4747bindText(18, dBIndicatorStat.getRemind());
            }
            if (dBIndicatorStat.getUniformRemind() == null) {
                sQLiteStatement.mo4746bindNull(19);
            } else {
                sQLiteStatement.mo4747bindText(19, dBIndicatorStat.getUniformRemind());
            }
            sQLiteStatement.mo4745bindLong(20, dBIndicatorStat.getValueState());
            if (dBIndicatorStat.getType() == null) {
                sQLiteStatement.mo4746bindNull(21);
            } else {
                sQLiteStatement.mo4747bindText(21, dBIndicatorStat.getType());
            }
            sQLiteStatement.mo4745bindLong(22, dBIndicatorStat.getDataCreatedTimestamp());
            if (dBIndicatorStat.getDescription() == null) {
                sQLiteStatement.mo4746bindNull(23);
            } else {
                sQLiteStatement.mo4747bindText(23, dBIndicatorStat.getDescription());
            }
            sQLiteStatement.mo4745bindLong(24, dBIndicatorStat.getSort());
            if (dBIndicatorStat.getUniformValueType() == null) {
                sQLiteStatement.mo4746bindNull(25);
            } else {
                sQLiteStatement.mo4747bindText(25, dBIndicatorStat.getUniformValueType());
            }
            sQLiteStatement.mo4745bindLong(26, dBIndicatorStat.isUniform() ? 1L : 0L);
            sQLiteStatement.mo4745bindLong(27, dBIndicatorStat.getRiskRank());
            if (dBIndicatorStat.getExplain() == null) {
                sQLiteStatement.mo4746bindNull(28);
            } else {
                sQLiteStatement.mo4747bindText(28, dBIndicatorStat.getExplain());
            }
            if (dBIndicatorStat.getDataExtends() == null) {
                sQLiteStatement.mo4746bindNull(29);
            } else {
                sQLiteStatement.mo4747bindText(29, dBIndicatorStat.getDataExtends());
            }
            sQLiteStatement.mo4745bindLong(30, dBIndicatorStat.getSyncStatus());
            sQLiteStatement.mo4745bindLong(31, dBIndicatorStat.getUpdated());
            sQLiteStatement.mo4745bindLong(32, dBIndicatorStat.getDeleted());
            sQLiteStatement.mo4745bindLong(33, dBIndicatorStat.getModifiedTimestamp());
        }

        @Override // androidx.room.EntityInsertAdapter
        @NonNull
        public String createQuery() {
            return "INSERT OR REPLACE INTO `DBHealthIndicatorDetail` (`data_id`,`ssoid`,`doc_id`,`file_index`,`body_system`,`category`,`owner`,`institute`,`name`,`uniform_name`,`value`,`uniform_value`,`unit`,`uniform_unit`,`refer`,`uniform_refer_man`,`uniform_refer_woman`,`remind`,`uniform_remind`,`value_state`,`type`,`data_created_timestamp`,`description_url`,`sort`,`uniform_value_type`,`is_uniform`,`risk_rank`,`explain`,`data_extends`,`sync_status`,`updated`,`deleted`,`modified_timestamp`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
        }
    }

    public class b extends EntityDeleteOrUpdateAdapter<DBIndicatorStat> {
        public b() {
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull SQLiteStatement sQLiteStatement, @NonNull DBIndicatorStat dBIndicatorStat) {
            sQLiteStatement.mo4745bindLong(1, dBIndicatorStat.getDataId());
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        @NonNull
        public String createQuery() {
            return "DELETE FROM `DBHealthIndicatorDetail` WHERE `data_id` = ?";
        }
    }

    public class c extends EntityDeleteOrUpdateAdapter<DBIndicatorStat> {
        public c() {
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull SQLiteStatement sQLiteStatement, @NonNull DBIndicatorStat dBIndicatorStat) {
            sQLiteStatement.mo4745bindLong(1, dBIndicatorStat.getDataId());
            if (dBIndicatorStat.getSsoid() == null) {
                sQLiteStatement.mo4746bindNull(2);
            } else {
                sQLiteStatement.mo4747bindText(2, dBIndicatorStat.getSsoid());
            }
            if (dBIndicatorStat.getDocId() == null) {
                sQLiteStatement.mo4746bindNull(3);
            } else {
                sQLiteStatement.mo4747bindText(3, dBIndicatorStat.getDocId());
            }
            sQLiteStatement.mo4745bindLong(4, dBIndicatorStat.getFileIndex());
            if (dBIndicatorStat.getBodySystem() == null) {
                sQLiteStatement.mo4746bindNull(5);
            } else {
                sQLiteStatement.mo4747bindText(5, dBIndicatorStat.getBodySystem());
            }
            if (dBIndicatorStat.getCategory() == null) {
                sQLiteStatement.mo4746bindNull(6);
            } else {
                sQLiteStatement.mo4747bindText(6, dBIndicatorStat.getCategory());
            }
            if (dBIndicatorStat.getOwner() == null) {
                sQLiteStatement.mo4746bindNull(7);
            } else {
                sQLiteStatement.mo4747bindText(7, dBIndicatorStat.getOwner());
            }
            if (dBIndicatorStat.getInstitute() == null) {
                sQLiteStatement.mo4746bindNull(8);
            } else {
                sQLiteStatement.mo4747bindText(8, dBIndicatorStat.getInstitute());
            }
            if (dBIndicatorStat.getName() == null) {
                sQLiteStatement.mo4746bindNull(9);
            } else {
                sQLiteStatement.mo4747bindText(9, dBIndicatorStat.getName());
            }
            if (dBIndicatorStat.getUniformName() == null) {
                sQLiteStatement.mo4746bindNull(10);
            } else {
                sQLiteStatement.mo4747bindText(10, dBIndicatorStat.getUniformName());
            }
            if (dBIndicatorStat.getValue() == null) {
                sQLiteStatement.mo4746bindNull(11);
            } else {
                sQLiteStatement.mo4747bindText(11, dBIndicatorStat.getValue());
            }
            if (dBIndicatorStat.getUniformValue() == null) {
                sQLiteStatement.mo4746bindNull(12);
            } else {
                sQLiteStatement.mo4747bindText(12, dBIndicatorStat.getUniformValue());
            }
            if (dBIndicatorStat.getUnit() == null) {
                sQLiteStatement.mo4746bindNull(13);
            } else {
                sQLiteStatement.mo4747bindText(13, dBIndicatorStat.getUnit());
            }
            if (dBIndicatorStat.getUniformUnit() == null) {
                sQLiteStatement.mo4746bindNull(14);
            } else {
                sQLiteStatement.mo4747bindText(14, dBIndicatorStat.getUniformUnit());
            }
            if (dBIndicatorStat.getRefer() == null) {
                sQLiteStatement.mo4746bindNull(15);
            } else {
                sQLiteStatement.mo4747bindText(15, dBIndicatorStat.getRefer());
            }
            if (dBIndicatorStat.getUniformReferMan() == null) {
                sQLiteStatement.mo4746bindNull(16);
            } else {
                sQLiteStatement.mo4747bindText(16, dBIndicatorStat.getUniformReferMan());
            }
            if (dBIndicatorStat.getUniformReferWoman() == null) {
                sQLiteStatement.mo4746bindNull(17);
            } else {
                sQLiteStatement.mo4747bindText(17, dBIndicatorStat.getUniformReferWoman());
            }
            if (dBIndicatorStat.getRemind() == null) {
                sQLiteStatement.mo4746bindNull(18);
            } else {
                sQLiteStatement.mo4747bindText(18, dBIndicatorStat.getRemind());
            }
            if (dBIndicatorStat.getUniformRemind() == null) {
                sQLiteStatement.mo4746bindNull(19);
            } else {
                sQLiteStatement.mo4747bindText(19, dBIndicatorStat.getUniformRemind());
            }
            sQLiteStatement.mo4745bindLong(20, dBIndicatorStat.getValueState());
            if (dBIndicatorStat.getType() == null) {
                sQLiteStatement.mo4746bindNull(21);
            } else {
                sQLiteStatement.mo4747bindText(21, dBIndicatorStat.getType());
            }
            sQLiteStatement.mo4745bindLong(22, dBIndicatorStat.getDataCreatedTimestamp());
            if (dBIndicatorStat.getDescription() == null) {
                sQLiteStatement.mo4746bindNull(23);
            } else {
                sQLiteStatement.mo4747bindText(23, dBIndicatorStat.getDescription());
            }
            sQLiteStatement.mo4745bindLong(24, dBIndicatorStat.getSort());
            if (dBIndicatorStat.getUniformValueType() == null) {
                sQLiteStatement.mo4746bindNull(25);
            } else {
                sQLiteStatement.mo4747bindText(25, dBIndicatorStat.getUniformValueType());
            }
            sQLiteStatement.mo4745bindLong(26, dBIndicatorStat.isUniform() ? 1L : 0L);
            sQLiteStatement.mo4745bindLong(27, dBIndicatorStat.getRiskRank());
            if (dBIndicatorStat.getExplain() == null) {
                sQLiteStatement.mo4746bindNull(28);
            } else {
                sQLiteStatement.mo4747bindText(28, dBIndicatorStat.getExplain());
            }
            if (dBIndicatorStat.getDataExtends() == null) {
                sQLiteStatement.mo4746bindNull(29);
            } else {
                sQLiteStatement.mo4747bindText(29, dBIndicatorStat.getDataExtends());
            }
            sQLiteStatement.mo4745bindLong(30, dBIndicatorStat.getSyncStatus());
            sQLiteStatement.mo4745bindLong(31, dBIndicatorStat.getUpdated());
            sQLiteStatement.mo4745bindLong(32, dBIndicatorStat.getDeleted());
            sQLiteStatement.mo4745bindLong(33, dBIndicatorStat.getModifiedTimestamp());
            sQLiteStatement.mo4745bindLong(34, dBIndicatorStat.getDataId());
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        @NonNull
        public String createQuery() {
            return "UPDATE OR ABORT `DBHealthIndicatorDetail` SET `data_id` = ?,`ssoid` = ?,`doc_id` = ?,`file_index` = ?,`body_system` = ?,`category` = ?,`owner` = ?,`institute` = ?,`name` = ?,`uniform_name` = ?,`value` = ?,`uniform_value` = ?,`unit` = ?,`uniform_unit` = ?,`refer` = ?,`uniform_refer_man` = ?,`uniform_refer_woman` = ?,`remind` = ?,`uniform_remind` = ?,`value_state` = ?,`type` = ?,`data_created_timestamp` = ?,`description_url` = ?,`sort` = ?,`uniform_value_type` = ?,`is_uniform` = ?,`risk_rank` = ?,`explain` = ?,`data_extends` = ?,`sync_status` = ?,`updated` = ?,`deleted` = ?,`modified_timestamp` = ? WHERE `data_id` = ?";
        }
    }

    public bx8(@NonNull RoomDatabase roomDatabase) {
        this.a = roomDatabase;
    }

    public static /* synthetic */ List h(String str, String str2, String str3, Integer num, String str4, String str5, Integer num2, Boolean bool, SQLiteConnection sQLiteConnection) {
        String text;
        int i;
        int i2;
        int i3;
        int i4;
        String text2;
        String text3;
        int i5;
        String text4;
        int i6;
        int i7;
        String text5;
        int i8;
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("\n        SELECT * FROM DBHealthIndicatorDetail \n        WHERE ssoid = ? \n        AND (? IS NULL OR doc_id = ?)\n        AND (? IS NULL OR body_system = ?) \n        AND (? IS NULL OR value_state = ?) \n        AND (? IS NULL OR type = ?) \n        AND (? IS NULL OR owner = ?) \n        AND (? IS NULL OR file_index = ?) \n        AND (? IS NULL OR is_uniform = ?) \n        AND deleted = 0 \n        ORDER BY sort ASC\n    ");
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
            if (str4 == null) {
                sQLiteStatementPrepare.mo4746bindNull(8);
            } else {
                sQLiteStatementPrepare.mo4747bindText(8, str4);
            }
            if (str4 == null) {
                sQLiteStatementPrepare.mo4746bindNull(9);
            } else {
                sQLiteStatementPrepare.mo4747bindText(9, str4);
            }
            if (str5 == null) {
                sQLiteStatementPrepare.mo4746bindNull(10);
            } else {
                sQLiteStatementPrepare.mo4747bindText(10, str5);
            }
            if (str5 == null) {
                sQLiteStatementPrepare.mo4746bindNull(11);
            } else {
                sQLiteStatementPrepare.mo4747bindText(11, str5);
            }
            if (num2 == null) {
                sQLiteStatementPrepare.mo4746bindNull(12);
            } else {
                sQLiteStatementPrepare.mo4745bindLong(12, num2.intValue());
            }
            if (num2 == null) {
                sQLiteStatementPrepare.mo4746bindNull(13);
            } else {
                sQLiteStatementPrepare.mo4745bindLong(13, num2.intValue());
            }
            if ((bool == null ? null : Integer.valueOf(bool.booleanValue() ? 1 : 0)) == null) {
                sQLiteStatementPrepare.mo4746bindNull(14);
            } else {
                sQLiteStatementPrepare.mo4745bindLong(14, r1.intValue());
            }
            if ((bool == null ? null : Integer.valueOf(bool.booleanValue() ? 1 : 0)) == null) {
                sQLiteStatementPrepare.mo4746bindNull(15);
            } else {
                sQLiteStatementPrepare.mo4745bindLong(15, r1.intValue());
            }
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "data_id");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "ssoid");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "doc_id");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "file_index");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "body_system");
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "category");
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "owner");
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "institute");
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "name");
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBIndicatorStat.UNIFORM_NAME);
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "value");
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBIndicatorStat.UNIFORM_VALUE);
            int columnIndexOrThrow13 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBIndicatorStat.UNIT);
            int columnIndexOrThrow14 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBIndicatorStat.UNIFORM_UNIT);
            int columnIndexOrThrow15 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBIndicatorStat.REFER);
            int columnIndexOrThrow16 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBIndicatorStat.UNIFORM_REFER_MAN);
            int columnIndexOrThrow17 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBIndicatorStat.UNIFORM_REFER_WOMAN);
            int columnIndexOrThrow18 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBIndicatorStat.REMIND);
            int columnIndexOrThrow19 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBIndicatorStat.UNIFORM_REMIND);
            int columnIndexOrThrow20 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBIndicatorStat.VALUE_STATE);
            int columnIndexOrThrow21 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "type");
            int columnIndexOrThrow22 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "data_created_timestamp");
            int columnIndexOrThrow23 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBIndicatorStat.DESCRIPTION_URL);
            int columnIndexOrThrow24 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBIndicatorStat.SORT);
            int columnIndexOrThrow25 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "uniform_value_type");
            int columnIndexOrThrow26 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBIndicatorStat.IS_UNIFORM);
            int columnIndexOrThrow27 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "risk_rank");
            int columnIndexOrThrow28 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "explain");
            int columnIndexOrThrow29 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "data_extends");
            int columnIndexOrThrow30 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sync_status");
            int columnIndexOrThrow31 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "updated");
            int columnIndexOrThrow32 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "deleted");
            int columnIndexOrThrow33 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "modified_timestamp");
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                long j = sQLiteStatementPrepare.getLong(columnIndexOrThrow);
                String text6 = sQLiteStatementPrepare.isNull(columnIndexOrThrow2) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow2);
                if (sQLiteStatementPrepare.isNull(columnIndexOrThrow3)) {
                    text = null;
                    i2 = columnIndexOrThrow;
                    i = columnIndexOrThrow2;
                } else {
                    text = sQLiteStatementPrepare.getText(columnIndexOrThrow3);
                    i = columnIndexOrThrow2;
                    i2 = columnIndexOrThrow;
                }
                int i9 = (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow4);
                String text7 = sQLiteStatementPrepare.isNull(columnIndexOrThrow5) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow5);
                String text8 = sQLiteStatementPrepare.isNull(columnIndexOrThrow6) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow6);
                String text9 = sQLiteStatementPrepare.isNull(columnIndexOrThrow7) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow7);
                String text10 = sQLiteStatementPrepare.isNull(columnIndexOrThrow8) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow8);
                String text11 = sQLiteStatementPrepare.isNull(columnIndexOrThrow9) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow9);
                String text12 = sQLiteStatementPrepare.isNull(columnIndexOrThrow10) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow10);
                String text13 = sQLiteStatementPrepare.isNull(columnIndexOrThrow11) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow11);
                String text14 = sQLiteStatementPrepare.isNull(columnIndexOrThrow12) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow12);
                String text15 = sQLiteStatementPrepare.isNull(columnIndexOrThrow13) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow13);
                String text16 = sQLiteStatementPrepare.isNull(columnIndexOrThrow14) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow14);
                int i10 = columnIndexOrThrow15;
                String text17 = sQLiteStatementPrepare.isNull(i10) ? null : sQLiteStatementPrepare.getText(i10);
                int i11 = columnIndexOrThrow14;
                int i12 = columnIndexOrThrow16;
                String text18 = sQLiteStatementPrepare.isNull(i12) ? null : sQLiteStatementPrepare.getText(i12);
                columnIndexOrThrow16 = i12;
                int i13 = columnIndexOrThrow17;
                String text19 = sQLiteStatementPrepare.isNull(i13) ? null : sQLiteStatementPrepare.getText(i13);
                columnIndexOrThrow17 = i13;
                int i14 = columnIndexOrThrow18;
                String text20 = sQLiteStatementPrepare.isNull(i14) ? null : sQLiteStatementPrepare.getText(i14);
                columnIndexOrThrow18 = i14;
                int i15 = columnIndexOrThrow19;
                String text21 = sQLiteStatementPrepare.isNull(i15) ? null : sQLiteStatementPrepare.getText(i15);
                columnIndexOrThrow19 = i15;
                int i16 = columnIndexOrThrow20;
                int i17 = (int) sQLiteStatementPrepare.getLong(i16);
                int i18 = columnIndexOrThrow21;
                if (sQLiteStatementPrepare.isNull(i18)) {
                    int i19 = columnIndexOrThrow22;
                    i3 = i16;
                    i4 = i19;
                    text2 = null;
                } else {
                    int i20 = columnIndexOrThrow22;
                    i3 = i16;
                    i4 = i20;
                    text2 = sQLiteStatementPrepare.getText(i18);
                }
                long j2 = sQLiteStatementPrepare.getLong(i4);
                int i21 = i4;
                int i22 = columnIndexOrThrow23;
                if (sQLiteStatementPrepare.isNull(i22)) {
                    text3 = null;
                    columnIndexOrThrow23 = i22;
                    i5 = i17;
                } else {
                    text3 = sQLiteStatementPrepare.getText(i22);
                    i5 = i17;
                    columnIndexOrThrow23 = i22;
                }
                int i23 = columnIndexOrThrow24;
                int i24 = (int) sQLiteStatementPrepare.getLong(i23);
                int i25 = columnIndexOrThrow25;
                if (sQLiteStatementPrepare.isNull(i25)) {
                    text4 = null;
                    i7 = i23;
                    i6 = i24;
                } else {
                    text4 = sQLiteStatementPrepare.getText(i25);
                    i6 = i24;
                    i7 = i23;
                }
                int i26 = columnIndexOrThrow26;
                boolean z = ((int) sQLiteStatementPrepare.getLong(i26)) != 0;
                int i27 = columnIndexOrThrow27;
                int i28 = columnIndexOrThrow3;
                int i29 = (int) sQLiteStatementPrepare.getLong(i27);
                int i30 = columnIndexOrThrow28;
                String text22 = sQLiteStatementPrepare.isNull(i30) ? null : sQLiteStatementPrepare.getText(i30);
                int i31 = columnIndexOrThrow29;
                if (sQLiteStatementPrepare.isNull(i31)) {
                    text5 = null;
                    columnIndexOrThrow29 = i31;
                    i8 = i29;
                } else {
                    text5 = sQLiteStatementPrepare.getText(i31);
                    i8 = i29;
                    columnIndexOrThrow29 = i31;
                }
                int i32 = columnIndexOrThrow30;
                int i33 = columnIndexOrThrow31;
                int i34 = columnIndexOrThrow32;
                int i35 = columnIndexOrThrow33;
                arrayList.add(new DBIndicatorStat(j, text6, text, i9, text7, text8, text9, text10, text11, text12, text13, text14, text15, text16, text17, text18, text19, text20, text21, i5, text2, j2, text3, i6, text4, z, i8, text22, text5, (int) sQLiteStatementPrepare.getLong(i32), (int) sQLiteStatementPrepare.getLong(i33), (int) sQLiteStatementPrepare.getLong(i34), sQLiteStatementPrepare.getLong(i35)));
                columnIndexOrThrow14 = i11;
                columnIndexOrThrow15 = i10;
                columnIndexOrThrow33 = i35;
                columnIndexOrThrow20 = i3;
                columnIndexOrThrow3 = i28;
                columnIndexOrThrow27 = i27;
                columnIndexOrThrow30 = i32;
                columnIndexOrThrow2 = i;
                columnIndexOrThrow31 = i33;
                columnIndexOrThrow22 = i21;
                columnIndexOrThrow21 = i18;
                columnIndexOrThrow24 = i7;
                columnIndexOrThrow25 = i25;
                columnIndexOrThrow26 = i26;
                columnIndexOrThrow28 = i30;
                columnIndexOrThrow32 = i34;
                columnIndexOrThrow = i2;
            }
            sQLiteStatementPrepare.close();
            return arrayList;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static /* synthetic */ List i(String str, String str2, String str3, Integer num, String str4, String str5, Integer num2, Boolean bool, long j, long j2, SQLiteConnection sQLiteConnection) {
        String text;
        int i;
        int i2;
        String text2;
        int i3;
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("\n        SELECT * FROM DBHealthIndicatorDetail \n        WHERE ssoid = ? \n        AND (? IS NULL OR doc_id = ?)\n        AND (? IS NULL OR body_system = ?) \n        AND (? IS NULL OR value_state = ?) \n        AND (? IS NULL OR type = ?) \n        AND (? IS NULL OR owner = ?) \n        AND (? IS NULL OR file_index = ?) \n        AND (? IS NULL OR is_uniform = ?) \n        AND data_created_timestamp BETWEEN ? AND ?\n        AND deleted = 0 \n        ORDER BY sort ASC\n    ");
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
            if (str4 == null) {
                sQLiteStatementPrepare.mo4746bindNull(8);
            } else {
                sQLiteStatementPrepare.mo4747bindText(8, str4);
            }
            if (str4 == null) {
                sQLiteStatementPrepare.mo4746bindNull(9);
            } else {
                sQLiteStatementPrepare.mo4747bindText(9, str4);
            }
            if (str5 == null) {
                sQLiteStatementPrepare.mo4746bindNull(10);
            } else {
                sQLiteStatementPrepare.mo4747bindText(10, str5);
            }
            if (str5 == null) {
                sQLiteStatementPrepare.mo4746bindNull(11);
            } else {
                sQLiteStatementPrepare.mo4747bindText(11, str5);
            }
            if (num2 == null) {
                sQLiteStatementPrepare.mo4746bindNull(12);
            } else {
                sQLiteStatementPrepare.mo4745bindLong(12, num2.intValue());
            }
            if (num2 == null) {
                sQLiteStatementPrepare.mo4746bindNull(13);
            } else {
                sQLiteStatementPrepare.mo4745bindLong(13, num2.intValue());
            }
            if ((bool == null ? null : Integer.valueOf(bool.booleanValue() ? 1 : 0)) == null) {
                sQLiteStatementPrepare.mo4746bindNull(14);
            } else {
                sQLiteStatementPrepare.mo4745bindLong(14, r1.intValue());
            }
            if ((bool == null ? null : Integer.valueOf(bool.booleanValue() ? 1 : 0)) == null) {
                sQLiteStatementPrepare.mo4746bindNull(15);
            } else {
                sQLiteStatementPrepare.mo4745bindLong(15, r1.intValue());
            }
            sQLiteStatementPrepare.mo4745bindLong(16, j);
            sQLiteStatementPrepare.mo4745bindLong(17, j2);
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "data_id");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "ssoid");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "doc_id");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "file_index");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "body_system");
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "category");
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "owner");
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "institute");
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "name");
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBIndicatorStat.UNIFORM_NAME);
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "value");
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBIndicatorStat.UNIFORM_VALUE);
            int columnIndexOrThrow13 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBIndicatorStat.UNIT);
            int columnIndexOrThrow14 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBIndicatorStat.UNIFORM_UNIT);
            int columnIndexOrThrow15 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBIndicatorStat.REFER);
            int columnIndexOrThrow16 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBIndicatorStat.UNIFORM_REFER_MAN);
            int columnIndexOrThrow17 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBIndicatorStat.UNIFORM_REFER_WOMAN);
            int columnIndexOrThrow18 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBIndicatorStat.REMIND);
            int columnIndexOrThrow19 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBIndicatorStat.UNIFORM_REMIND);
            int columnIndexOrThrow20 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBIndicatorStat.VALUE_STATE);
            int columnIndexOrThrow21 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "type");
            int columnIndexOrThrow22 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "data_created_timestamp");
            int columnIndexOrThrow23 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBIndicatorStat.DESCRIPTION_URL);
            int columnIndexOrThrow24 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBIndicatorStat.SORT);
            int columnIndexOrThrow25 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "uniform_value_type");
            int columnIndexOrThrow26 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBIndicatorStat.IS_UNIFORM);
            int columnIndexOrThrow27 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "risk_rank");
            int columnIndexOrThrow28 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "explain");
            int columnIndexOrThrow29 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "data_extends");
            int columnIndexOrThrow30 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sync_status");
            int columnIndexOrThrow31 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "updated");
            int columnIndexOrThrow32 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "deleted");
            int columnIndexOrThrow33 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "modified_timestamp");
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                long j3 = sQLiteStatementPrepare.getLong(columnIndexOrThrow);
                String text3 = sQLiteStatementPrepare.isNull(columnIndexOrThrow2) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow2);
                if (sQLiteStatementPrepare.isNull(columnIndexOrThrow3)) {
                    text = null;
                    i2 = columnIndexOrThrow;
                    i = columnIndexOrThrow2;
                } else {
                    text = sQLiteStatementPrepare.getText(columnIndexOrThrow3);
                    i = columnIndexOrThrow2;
                    i2 = columnIndexOrThrow;
                }
                int i4 = (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow4);
                String text4 = sQLiteStatementPrepare.isNull(columnIndexOrThrow5) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow5);
                String text5 = sQLiteStatementPrepare.isNull(columnIndexOrThrow6) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow6);
                String text6 = sQLiteStatementPrepare.isNull(columnIndexOrThrow7) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow7);
                String text7 = sQLiteStatementPrepare.isNull(columnIndexOrThrow8) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow8);
                String text8 = sQLiteStatementPrepare.isNull(columnIndexOrThrow9) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow9);
                String text9 = sQLiteStatementPrepare.isNull(columnIndexOrThrow10) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow10);
                String text10 = sQLiteStatementPrepare.isNull(columnIndexOrThrow11) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow11);
                String text11 = sQLiteStatementPrepare.isNull(columnIndexOrThrow12) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow12);
                String text12 = sQLiteStatementPrepare.isNull(columnIndexOrThrow13) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow13);
                String text13 = sQLiteStatementPrepare.isNull(columnIndexOrThrow14) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow14);
                int i5 = columnIndexOrThrow15;
                String text14 = sQLiteStatementPrepare.isNull(i5) ? null : sQLiteStatementPrepare.getText(i5);
                int i6 = columnIndexOrThrow14;
                int i7 = columnIndexOrThrow16;
                String text15 = sQLiteStatementPrepare.isNull(i7) ? null : sQLiteStatementPrepare.getText(i7);
                columnIndexOrThrow16 = i7;
                int i8 = columnIndexOrThrow17;
                String text16 = sQLiteStatementPrepare.isNull(i8) ? null : sQLiteStatementPrepare.getText(i8);
                columnIndexOrThrow17 = i8;
                int i9 = columnIndexOrThrow18;
                String text17 = sQLiteStatementPrepare.isNull(i9) ? null : sQLiteStatementPrepare.getText(i9);
                columnIndexOrThrow18 = i9;
                int i10 = columnIndexOrThrow19;
                String text18 = sQLiteStatementPrepare.isNull(i10) ? null : sQLiteStatementPrepare.getText(i10);
                columnIndexOrThrow19 = i10;
                int i11 = columnIndexOrThrow20;
                int i12 = (int) sQLiteStatementPrepare.getLong(i11);
                int i13 = columnIndexOrThrow21;
                String text19 = sQLiteStatementPrepare.isNull(i13) ? null : sQLiteStatementPrepare.getText(i13);
                int i14 = columnIndexOrThrow22;
                long j4 = sQLiteStatementPrepare.getLong(i14);
                columnIndexOrThrow22 = i14;
                int i15 = columnIndexOrThrow23;
                String text20 = sQLiteStatementPrepare.isNull(i15) ? null : sQLiteStatementPrepare.getText(i15);
                columnIndexOrThrow23 = i15;
                int i16 = columnIndexOrThrow24;
                int i17 = (int) sQLiteStatementPrepare.getLong(i16);
                int i18 = columnIndexOrThrow25;
                String text21 = sQLiteStatementPrepare.isNull(i18) ? null : sQLiteStatementPrepare.getText(i18);
                int i19 = columnIndexOrThrow26;
                columnIndexOrThrow25 = i18;
                boolean z = ((int) sQLiteStatementPrepare.getLong(i19)) != 0;
                int i20 = columnIndexOrThrow27;
                int i21 = columnIndexOrThrow3;
                int i22 = (int) sQLiteStatementPrepare.getLong(i20);
                int i23 = columnIndexOrThrow28;
                String text22 = sQLiteStatementPrepare.isNull(i23) ? null : sQLiteStatementPrepare.getText(i23);
                int i24 = columnIndexOrThrow29;
                if (sQLiteStatementPrepare.isNull(i24)) {
                    text2 = null;
                    columnIndexOrThrow29 = i24;
                    i3 = i22;
                } else {
                    text2 = sQLiteStatementPrepare.getText(i24);
                    i3 = i22;
                    columnIndexOrThrow29 = i24;
                }
                int i25 = columnIndexOrThrow30;
                int i26 = columnIndexOrThrow31;
                int i27 = columnIndexOrThrow32;
                int i28 = columnIndexOrThrow33;
                arrayList.add(new DBIndicatorStat(j3, text3, text, i4, text4, text5, text6, text7, text8, text9, text10, text11, text12, text13, text14, text15, text16, text17, text18, i12, text19, j4, text20, i17, text21, z, i3, text22, text2, (int) sQLiteStatementPrepare.getLong(i25), (int) sQLiteStatementPrepare.getLong(i26), (int) sQLiteStatementPrepare.getLong(i27), sQLiteStatementPrepare.getLong(i28)));
                columnIndexOrThrow14 = i6;
                columnIndexOrThrow15 = i5;
                columnIndexOrThrow20 = i11;
                columnIndexOrThrow21 = i13;
                columnIndexOrThrow33 = i28;
                columnIndexOrThrow24 = i16;
                columnIndexOrThrow3 = i21;
                columnIndexOrThrow26 = i19;
                columnIndexOrThrow27 = i20;
                columnIndexOrThrow30 = i25;
                columnIndexOrThrow28 = i23;
                columnIndexOrThrow2 = i;
                columnIndexOrThrow31 = i26;
                columnIndexOrThrow32 = i27;
                columnIndexOrThrow = i2;
            }
            sQLiteStatementPrepare.close();
            return arrayList;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static /* synthetic */ Long k(String str, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select MAX(modified_timestamp) from DBHealthIndicatorDetail where ssoid = ?");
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
    public static List<Class<?>> l() {
        return Collections.EMPTY_LIST;
    }

    @Override // com.oplus.aiunit.vision.vw8
    public List<DBIndicatorStat> a(final String str, final String str2, final String str3, final String str4, final Integer num, final Boolean bool, final String str5, final Integer num2) {
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.zw8
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return bx8.h(str, str2, str3, num, str4, str5, num2, bool, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.vw8
    public List<Long> b(final List<DBIndicatorStat> list) {
        list.getClass();
        return (List) DBUtil.performBlocking(this.a, false, true, new Function1() { // from class: com.oplus.aiunit.vision.ww8
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.i.m(list, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.vw8
    public long c(final String str) {
        return ((Long) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.yw8
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return bx8.k(str, (SQLiteConnection) obj);
            }
        })).longValue();
    }

    @Override // com.oplus.aiunit.vision.vw8
    public List<DBIndicatorStat> d(final String str, final String str2, final String str3, final String str4, final Integer num, final Boolean bool, final String str5, final Integer num2, final long j, final long j2) {
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.xw8
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return bx8.i(str, str2, str3, num, str4, str5, num2, bool, j, j2, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.vw8
    public int e(final List<DBIndicatorStat> list) {
        list.getClass();
        return ((Integer) DBUtil.performBlocking(this.a, false, true, new Function1() { // from class: com.oplus.aiunit.vision.ax8
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.i.n(list, (SQLiteConnection) obj);
            }
        })).intValue();
    }

    public final /* synthetic */ List m(List list, SQLiteConnection sQLiteConnection) {
        return this.b.insertAndReturnIdsList(sQLiteConnection, list);
    }

    public final /* synthetic */ Integer n(List list, SQLiteConnection sQLiteConnection) {
        return Integer.valueOf(this.d.handleMultiple(sQLiteConnection, list));
    }
}
