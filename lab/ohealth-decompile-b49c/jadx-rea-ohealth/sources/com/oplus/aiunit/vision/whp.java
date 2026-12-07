package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;
import androidx.room.EntityDeleteOrUpdateAdapter;
import androidx.room.EntityInsertAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomRawQuery;
import androidx.room.RoomSQLiteQuery;
import androidx.room.util.DBUtil;
import androidx.room.util.SQLiteStatementUtil;
import androidx.room.util.StringUtil;
import androidx.sqlite.SQLiteConnection;
import androidx.sqlite.SQLiteStatement;
import androidx.sqlite.db.SupportSQLiteQuery;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import com.heytap.databaseengineservice.db.table.weight.DBWeightBodyFat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* loaded from: classes8.dex */
public final class whp implements dhp {
    public final RoomDatabase a;
    public final EntityInsertAdapter<DBWeightBodyFat> b = new a();
    public final EntityDeleteOrUpdateAdapter<DBWeightBodyFat> c = new b();
    public final EntityDeleteOrUpdateAdapter<DBWeightBodyFat> d = new c();

    public class a extends EntityInsertAdapter<DBWeightBodyFat> {
        public a() {
        }

        @Override // androidx.room.EntityInsertAdapter
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull SQLiteStatement sQLiteStatement, DBWeightBodyFat dBWeightBodyFat) {
            if (dBWeightBodyFat.getSsoid() == null) {
                sQLiteStatement.mo4746bindNull(1);
            } else {
                sQLiteStatement.mo4747bindText(1, dBWeightBodyFat.getSsoid());
            }
            if (dBWeightBodyFat.getDeviceUniqueId() == null) {
                sQLiteStatement.mo4746bindNull(2);
            } else {
                sQLiteStatement.mo4747bindText(2, dBWeightBodyFat.getDeviceUniqueId());
            }
            if (dBWeightBodyFat.getSn() == null) {
                sQLiteStatement.mo4746bindNull(3);
            } else {
                sQLiteStatement.mo4747bindText(3, dBWeightBodyFat.getSn());
            }
            if (dBWeightBodyFat.getOpenId() == null) {
                sQLiteStatement.mo4746bindNull(4);
            } else {
                sQLiteStatement.mo4747bindText(4, dBWeightBodyFat.getOpenId());
            }
            sQLiteStatement.mo4745bindLong(5, dBWeightBodyFat.getBindChannel());
            if (dBWeightBodyFat.getResistance() == null) {
                sQLiteStatement.mo4746bindNull(6);
            } else {
                sQLiteStatement.mo4747bindText(6, dBWeightBodyFat.getResistance());
            }
            sQLiteStatement.mo4745bindLong(7, dBWeightBodyFat.getMeasurementTime());
            sQLiteStatement.mo4745bindLong(8, dBWeightBodyFat.getSubAccount());
            if (dBWeightBodyFat.getUserTagId() == null) {
                sQLiteStatement.mo4746bindNull(9);
            } else {
                sQLiteStatement.mo4747bindText(9, dBWeightBodyFat.getUserTagId());
            }
            if (dBWeightBodyFat.getOldUserTagId() == null) {
                sQLiteStatement.mo4746bindNull(10);
            } else {
                sQLiteStatement.mo4747bindText(10, dBWeightBodyFat.getOldUserTagId());
            }
            sQLiteStatement.mo4745bindLong(11, dBWeightBodyFat.getDeleted());
            if (dBWeightBodyFat.getWeight() == null) {
                sQLiteStatement.mo4746bindNull(12);
            } else {
                sQLiteStatement.mo4747bindText(12, dBWeightBodyFat.getWeight());
            }
            if (dBWeightBodyFat.getWeightId() == null) {
                sQLiteStatement.mo4746bindNull(13);
            } else {
                sQLiteStatement.mo4747bindText(13, dBWeightBodyFat.getWeightId());
            }
            if (dBWeightBodyFat.getBmi() == null) {
                sQLiteStatement.mo4746bindNull(14);
            } else {
                sQLiteStatement.mo4747bindText(14, dBWeightBodyFat.getBmi());
            }
            sQLiteStatement.mo4745bindLong(15, dBWeightBodyFat.getWeightStatus());
            if (dBWeightBodyFat.getBodyStyleText() == null) {
                sQLiteStatement.mo4746bindNull(16);
            } else {
                sQLiteStatement.mo4747bindText(16, dBWeightBodyFat.getBodyStyleText());
            }
            if (dBWeightBodyFat.getBodyAdviceText() == null) {
                sQLiteStatement.mo4746bindNull(17);
            } else {
                sQLiteStatement.mo4747bindText(17, dBWeightBodyFat.getBodyAdviceText());
            }
            if (dBWeightBodyFat.getMetadata() == null) {
                sQLiteStatement.mo4746bindNull(18);
            } else {
                sQLiteStatement.mo4747bindText(18, dBWeightBodyFat.getMetadata());
            }
            sQLiteStatement.mo4745bindLong(19, dBWeightBodyFat.getModifiedTime());
        }

        @Override // androidx.room.EntityInsertAdapter
        @NonNull
        public String createQuery() {
            return "INSERT OR REPLACE INTO `DBWeightBodyFatTable` (`ssoid`,`device_unique_id`,`sn`,`open_id`,`bind_channel`,`resistance`,`measurement_timestamp`,`sub_account`,`user_tag_id`,`old_user_tag_id`,`deleted`,`weight`,`weight_id`,`bmi`,`weight_status`,`body_style_text`,`body_advice_text`,`metadata`,`modified_timestamp`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
        }
    }

    public class b extends EntityDeleteOrUpdateAdapter<DBWeightBodyFat> {
        public b() {
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull SQLiteStatement sQLiteStatement, DBWeightBodyFat dBWeightBodyFat) {
            if (dBWeightBodyFat.getSsoid() == null) {
                sQLiteStatement.mo4746bindNull(1);
            } else {
                sQLiteStatement.mo4747bindText(1, dBWeightBodyFat.getSsoid());
            }
            if (dBWeightBodyFat.getUserTagId() == null) {
                sQLiteStatement.mo4746bindNull(2);
            } else {
                sQLiteStatement.mo4747bindText(2, dBWeightBodyFat.getUserTagId());
            }
            if (dBWeightBodyFat.getWeightId() == null) {
                sQLiteStatement.mo4746bindNull(3);
            } else {
                sQLiteStatement.mo4747bindText(3, dBWeightBodyFat.getWeightId());
            }
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        @NonNull
        public String createQuery() {
            return "DELETE FROM `DBWeightBodyFatTable` WHERE `ssoid` = ? AND `user_tag_id` = ? AND `weight_id` = ?";
        }
    }

    public class c extends EntityDeleteOrUpdateAdapter<DBWeightBodyFat> {
        public c() {
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull SQLiteStatement sQLiteStatement, DBWeightBodyFat dBWeightBodyFat) {
            if (dBWeightBodyFat.getSsoid() == null) {
                sQLiteStatement.mo4746bindNull(1);
            } else {
                sQLiteStatement.mo4747bindText(1, dBWeightBodyFat.getSsoid());
            }
            if (dBWeightBodyFat.getDeviceUniqueId() == null) {
                sQLiteStatement.mo4746bindNull(2);
            } else {
                sQLiteStatement.mo4747bindText(2, dBWeightBodyFat.getDeviceUniqueId());
            }
            if (dBWeightBodyFat.getSn() == null) {
                sQLiteStatement.mo4746bindNull(3);
            } else {
                sQLiteStatement.mo4747bindText(3, dBWeightBodyFat.getSn());
            }
            if (dBWeightBodyFat.getOpenId() == null) {
                sQLiteStatement.mo4746bindNull(4);
            } else {
                sQLiteStatement.mo4747bindText(4, dBWeightBodyFat.getOpenId());
            }
            sQLiteStatement.mo4745bindLong(5, dBWeightBodyFat.getBindChannel());
            if (dBWeightBodyFat.getResistance() == null) {
                sQLiteStatement.mo4746bindNull(6);
            } else {
                sQLiteStatement.mo4747bindText(6, dBWeightBodyFat.getResistance());
            }
            sQLiteStatement.mo4745bindLong(7, dBWeightBodyFat.getMeasurementTime());
            sQLiteStatement.mo4745bindLong(8, dBWeightBodyFat.getSubAccount());
            if (dBWeightBodyFat.getUserTagId() == null) {
                sQLiteStatement.mo4746bindNull(9);
            } else {
                sQLiteStatement.mo4747bindText(9, dBWeightBodyFat.getUserTagId());
            }
            if (dBWeightBodyFat.getOldUserTagId() == null) {
                sQLiteStatement.mo4746bindNull(10);
            } else {
                sQLiteStatement.mo4747bindText(10, dBWeightBodyFat.getOldUserTagId());
            }
            sQLiteStatement.mo4745bindLong(11, dBWeightBodyFat.getDeleted());
            if (dBWeightBodyFat.getWeight() == null) {
                sQLiteStatement.mo4746bindNull(12);
            } else {
                sQLiteStatement.mo4747bindText(12, dBWeightBodyFat.getWeight());
            }
            if (dBWeightBodyFat.getWeightId() == null) {
                sQLiteStatement.mo4746bindNull(13);
            } else {
                sQLiteStatement.mo4747bindText(13, dBWeightBodyFat.getWeightId());
            }
            if (dBWeightBodyFat.getBmi() == null) {
                sQLiteStatement.mo4746bindNull(14);
            } else {
                sQLiteStatement.mo4747bindText(14, dBWeightBodyFat.getBmi());
            }
            sQLiteStatement.mo4745bindLong(15, dBWeightBodyFat.getWeightStatus());
            if (dBWeightBodyFat.getBodyStyleText() == null) {
                sQLiteStatement.mo4746bindNull(16);
            } else {
                sQLiteStatement.mo4747bindText(16, dBWeightBodyFat.getBodyStyleText());
            }
            if (dBWeightBodyFat.getBodyAdviceText() == null) {
                sQLiteStatement.mo4746bindNull(17);
            } else {
                sQLiteStatement.mo4747bindText(17, dBWeightBodyFat.getBodyAdviceText());
            }
            if (dBWeightBodyFat.getMetadata() == null) {
                sQLiteStatement.mo4746bindNull(18);
            } else {
                sQLiteStatement.mo4747bindText(18, dBWeightBodyFat.getMetadata());
            }
            sQLiteStatement.mo4745bindLong(19, dBWeightBodyFat.getModifiedTime());
            if (dBWeightBodyFat.getSsoid() == null) {
                sQLiteStatement.mo4746bindNull(20);
            } else {
                sQLiteStatement.mo4747bindText(20, dBWeightBodyFat.getSsoid());
            }
            if (dBWeightBodyFat.getUserTagId() == null) {
                sQLiteStatement.mo4746bindNull(21);
            } else {
                sQLiteStatement.mo4747bindText(21, dBWeightBodyFat.getUserTagId());
            }
            if (dBWeightBodyFat.getWeightId() == null) {
                sQLiteStatement.mo4746bindNull(22);
            } else {
                sQLiteStatement.mo4747bindText(22, dBWeightBodyFat.getWeightId());
            }
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        @NonNull
        public String createQuery() {
            return "UPDATE OR ABORT `DBWeightBodyFatTable` SET `ssoid` = ?,`device_unique_id` = ?,`sn` = ?,`open_id` = ?,`bind_channel` = ?,`resistance` = ?,`measurement_timestamp` = ?,`sub_account` = ?,`user_tag_id` = ?,`old_user_tag_id` = ?,`deleted` = ?,`weight` = ?,`weight_id` = ?,`bmi` = ?,`weight_status` = ?,`body_style_text` = ?,`body_advice_text` = ?,`metadata` = ?,`modified_timestamp` = ? WHERE `ssoid` = ? AND `user_tag_id` = ? AND `weight_id` = ?";
        }
    }

    public whp(@NonNull RoomDatabase roomDatabase) {
        this.a = roomDatabase;
    }

    public static /* synthetic */ List A(String str, int i, SQLiteConnection sQLiteConnection) {
        int i2;
        String text;
        int i3;
        String text2;
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select * from DBWeightBodyFatTable where user_tag_id = ? and weight_status = ? and deleted != 1 order by measurement_timestamp ");
        try {
            if (str == null) {
                sQLiteStatementPrepare.mo4746bindNull(1);
            } else {
                sQLiteStatementPrepare.mo4747bindText(1, str);
            }
            sQLiteStatementPrepare.mo4745bindLong(2, i);
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "ssoid");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "device_unique_id");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBWeightBodyFatTable.SN);
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBWeightBodyFatTable.OPEN_ID);
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBWeightBodyFatTable.BIND_CHANNEL);
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBWeightBodyFatTable.RESISTANCE);
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBWeightBodyFatTable.MEASUREMENT_TIMESTAMP);
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sub_account");
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "user_tag_id");
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBWeightBodyFatTable.OLD_USER_TAG_ID);
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "deleted");
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "weight");
            int columnIndexOrThrow13 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBWeightBodyFatTable.WEIGHT_ID);
            int columnIndexOrThrow14 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "bmi");
            int columnIndexOrThrow15 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBWeightBodyFatTable.WEIGHT_STATUS);
            int columnIndexOrThrow16 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "body_style_text");
            int columnIndexOrThrow17 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "body_advice_text");
            int columnIndexOrThrow18 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "metadata");
            int columnIndexOrThrow19 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "modified_timestamp");
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                ArrayList arrayList2 = arrayList;
                DBWeightBodyFat dBWeightBodyFat = new DBWeightBodyFat();
                if (sQLiteStatementPrepare.isNull(columnIndexOrThrow)) {
                    i2 = columnIndexOrThrow;
                    text = null;
                } else {
                    i2 = columnIndexOrThrow;
                    text = sQLiteStatementPrepare.getText(columnIndexOrThrow);
                }
                dBWeightBodyFat.setSsoid(text);
                dBWeightBodyFat.setDeviceUniqueId(sQLiteStatementPrepare.isNull(columnIndexOrThrow2) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow2));
                dBWeightBodyFat.setSn(sQLiteStatementPrepare.isNull(columnIndexOrThrow3) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow3));
                dBWeightBodyFat.setOpenId(sQLiteStatementPrepare.isNull(columnIndexOrThrow4) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow4));
                int i4 = columnIndexOrThrow2;
                int i5 = columnIndexOrThrow3;
                dBWeightBodyFat.setBindChannel((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow5));
                dBWeightBodyFat.setResistance(sQLiteStatementPrepare.isNull(columnIndexOrThrow6) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow6));
                dBWeightBodyFat.setMeasurementTime(sQLiteStatementPrepare.getLong(columnIndexOrThrow7));
                dBWeightBodyFat.setSubAccount((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow8));
                dBWeightBodyFat.setUserTagId(sQLiteStatementPrepare.isNull(columnIndexOrThrow9) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow9));
                dBWeightBodyFat.setOldUserTagId(sQLiteStatementPrepare.isNull(columnIndexOrThrow10) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow10));
                dBWeightBodyFat.setDeleted((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow11));
                dBWeightBodyFat.setWeight(sQLiteStatementPrepare.isNull(columnIndexOrThrow12) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow12));
                dBWeightBodyFat.setWeightId(sQLiteStatementPrepare.isNull(columnIndexOrThrow13) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow13));
                dBWeightBodyFat.setBmi(sQLiteStatementPrepare.isNull(columnIndexOrThrow14) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow14));
                int i6 = columnIndexOrThrow15;
                int i7 = columnIndexOrThrow4;
                dBWeightBodyFat.setWeightStatus((int) sQLiteStatementPrepare.getLong(i6));
                int i8 = columnIndexOrThrow16;
                dBWeightBodyFat.setBodyStyleText(sQLiteStatementPrepare.isNull(i8) ? null : sQLiteStatementPrepare.getText(i8));
                int i9 = columnIndexOrThrow17;
                if (sQLiteStatementPrepare.isNull(i9)) {
                    i3 = i4;
                    text2 = null;
                } else {
                    i3 = i4;
                    text2 = sQLiteStatementPrepare.getText(i9);
                }
                dBWeightBodyFat.setBodyAdviceText(text2);
                int i10 = columnIndexOrThrow18;
                columnIndexOrThrow18 = i10;
                dBWeightBodyFat.setMetadata(sQLiteStatementPrepare.isNull(i10) ? null : sQLiteStatementPrepare.getText(i10));
                int i11 = columnIndexOrThrow19;
                dBWeightBodyFat.setModifiedTime(sQLiteStatementPrepare.getLong(i11));
                arrayList2.add(dBWeightBodyFat);
                arrayList = arrayList2;
                columnIndexOrThrow17 = i9;
                columnIndexOrThrow3 = i5;
                columnIndexOrThrow4 = i7;
                columnIndexOrThrow2 = i3;
                columnIndexOrThrow15 = i6;
                columnIndexOrThrow16 = i8;
                columnIndexOrThrow19 = i11;
                columnIndexOrThrow = i2;
            }
            ArrayList arrayList3 = arrayList;
            sQLiteStatementPrepare.close();
            return arrayList3;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static /* synthetic */ List B(String str, long j, long j2, SQLiteConnection sQLiteConnection) {
        int i;
        String text;
        int i2;
        String text2;
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select * from DBWeightBodyFatTable where user_tag_id = ? and deleted != 1 and measurement_timestamp in (select max(measurement_timestamp) as measurement_timestamp from DBWeightBodyFatTable where measurement_timestamp between ? and ? group by strftime('%Y%m%d', datetime(measurement_timestamp/1000 +0800*36, 'unixepoch'))) order by measurement_timestamp desc");
        try {
            if (str == null) {
                sQLiteStatementPrepare.mo4746bindNull(1);
            } else {
                sQLiteStatementPrepare.mo4747bindText(1, str);
            }
            sQLiteStatementPrepare.mo4745bindLong(2, j);
            sQLiteStatementPrepare.mo4745bindLong(3, j2);
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "ssoid");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "device_unique_id");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBWeightBodyFatTable.SN);
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBWeightBodyFatTable.OPEN_ID);
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBWeightBodyFatTable.BIND_CHANNEL);
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBWeightBodyFatTable.RESISTANCE);
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBWeightBodyFatTable.MEASUREMENT_TIMESTAMP);
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sub_account");
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "user_tag_id");
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBWeightBodyFatTable.OLD_USER_TAG_ID);
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "deleted");
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "weight");
            int columnIndexOrThrow13 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBWeightBodyFatTable.WEIGHT_ID);
            int columnIndexOrThrow14 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "bmi");
            int columnIndexOrThrow15 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBWeightBodyFatTable.WEIGHT_STATUS);
            int columnIndexOrThrow16 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "body_style_text");
            int columnIndexOrThrow17 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "body_advice_text");
            int columnIndexOrThrow18 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "metadata");
            int columnIndexOrThrow19 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "modified_timestamp");
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                ArrayList arrayList2 = arrayList;
                DBWeightBodyFat dBWeightBodyFat = new DBWeightBodyFat();
                if (sQLiteStatementPrepare.isNull(columnIndexOrThrow)) {
                    i = columnIndexOrThrow;
                    text = null;
                } else {
                    i = columnIndexOrThrow;
                    text = sQLiteStatementPrepare.getText(columnIndexOrThrow);
                }
                dBWeightBodyFat.setSsoid(text);
                dBWeightBodyFat.setDeviceUniqueId(sQLiteStatementPrepare.isNull(columnIndexOrThrow2) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow2));
                dBWeightBodyFat.setSn(sQLiteStatementPrepare.isNull(columnIndexOrThrow3) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow3));
                dBWeightBodyFat.setOpenId(sQLiteStatementPrepare.isNull(columnIndexOrThrow4) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow4));
                int i3 = columnIndexOrThrow2;
                int i4 = columnIndexOrThrow3;
                dBWeightBodyFat.setBindChannel((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow5));
                dBWeightBodyFat.setResistance(sQLiteStatementPrepare.isNull(columnIndexOrThrow6) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow6));
                dBWeightBodyFat.setMeasurementTime(sQLiteStatementPrepare.getLong(columnIndexOrThrow7));
                dBWeightBodyFat.setSubAccount((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow8));
                dBWeightBodyFat.setUserTagId(sQLiteStatementPrepare.isNull(columnIndexOrThrow9) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow9));
                dBWeightBodyFat.setOldUserTagId(sQLiteStatementPrepare.isNull(columnIndexOrThrow10) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow10));
                dBWeightBodyFat.setDeleted((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow11));
                dBWeightBodyFat.setWeight(sQLiteStatementPrepare.isNull(columnIndexOrThrow12) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow12));
                dBWeightBodyFat.setWeightId(sQLiteStatementPrepare.isNull(columnIndexOrThrow13) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow13));
                dBWeightBodyFat.setBmi(sQLiteStatementPrepare.isNull(columnIndexOrThrow14) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow14));
                int i5 = columnIndexOrThrow15;
                int i6 = columnIndexOrThrow4;
                dBWeightBodyFat.setWeightStatus((int) sQLiteStatementPrepare.getLong(i5));
                int i7 = columnIndexOrThrow16;
                dBWeightBodyFat.setBodyStyleText(sQLiteStatementPrepare.isNull(i7) ? null : sQLiteStatementPrepare.getText(i7));
                int i8 = columnIndexOrThrow17;
                if (sQLiteStatementPrepare.isNull(i8)) {
                    i2 = i3;
                    text2 = null;
                } else {
                    i2 = i3;
                    text2 = sQLiteStatementPrepare.getText(i8);
                }
                dBWeightBodyFat.setBodyAdviceText(text2);
                int i9 = columnIndexOrThrow18;
                columnIndexOrThrow18 = i9;
                dBWeightBodyFat.setMetadata(sQLiteStatementPrepare.isNull(i9) ? null : sQLiteStatementPrepare.getText(i9));
                int i10 = columnIndexOrThrow19;
                dBWeightBodyFat.setModifiedTime(sQLiteStatementPrepare.getLong(i10));
                arrayList2.add(dBWeightBodyFat);
                columnIndexOrThrow19 = i10;
                arrayList = arrayList2;
                columnIndexOrThrow17 = i8;
                columnIndexOrThrow3 = i4;
                columnIndexOrThrow = i;
                columnIndexOrThrow4 = i6;
                columnIndexOrThrow2 = i2;
                columnIndexOrThrow15 = i5;
                columnIndexOrThrow16 = i7;
            }
            ArrayList arrayList3 = arrayList;
            sQLiteStatementPrepare.close();
            return arrayList3;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static /* synthetic */ DBWeightBodyFat D(String str, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select * from DBWeightBodyFatTable where user_tag_id = ? and deleted != 1 order by measurement_timestamp desc limit 1");
        try {
            if (str == null) {
                sQLiteStatementPrepare.mo4746bindNull(1);
            } else {
                sQLiteStatementPrepare.mo4747bindText(1, str);
            }
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "ssoid");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "device_unique_id");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBWeightBodyFatTable.SN);
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBWeightBodyFatTable.OPEN_ID);
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBWeightBodyFatTable.BIND_CHANNEL);
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBWeightBodyFatTable.RESISTANCE);
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBWeightBodyFatTable.MEASUREMENT_TIMESTAMP);
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sub_account");
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "user_tag_id");
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBWeightBodyFatTable.OLD_USER_TAG_ID);
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "deleted");
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "weight");
            int columnIndexOrThrow13 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBWeightBodyFatTable.WEIGHT_ID);
            int columnIndexOrThrow14 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "bmi");
            int columnIndexOrThrow15 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBWeightBodyFatTable.WEIGHT_STATUS);
            int columnIndexOrThrow16 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "body_style_text");
            int columnIndexOrThrow17 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "body_advice_text");
            int columnIndexOrThrow18 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "metadata");
            int columnIndexOrThrow19 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "modified_timestamp");
            DBWeightBodyFat dBWeightBodyFat = null;
            if (sQLiteStatementPrepare.step()) {
                DBWeightBodyFat dBWeightBodyFat2 = new DBWeightBodyFat();
                dBWeightBodyFat2.setSsoid(sQLiteStatementPrepare.isNull(columnIndexOrThrow) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow));
                dBWeightBodyFat2.setDeviceUniqueId(sQLiteStatementPrepare.isNull(columnIndexOrThrow2) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow2));
                dBWeightBodyFat2.setSn(sQLiteStatementPrepare.isNull(columnIndexOrThrow3) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow3));
                dBWeightBodyFat2.setOpenId(sQLiteStatementPrepare.isNull(columnIndexOrThrow4) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow4));
                dBWeightBodyFat2.setBindChannel((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow5));
                dBWeightBodyFat2.setResistance(sQLiteStatementPrepare.isNull(columnIndexOrThrow6) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow6));
                dBWeightBodyFat2.setMeasurementTime(sQLiteStatementPrepare.getLong(columnIndexOrThrow7));
                dBWeightBodyFat2.setSubAccount((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow8));
                dBWeightBodyFat2.setUserTagId(sQLiteStatementPrepare.isNull(columnIndexOrThrow9) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow9));
                dBWeightBodyFat2.setOldUserTagId(sQLiteStatementPrepare.isNull(columnIndexOrThrow10) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow10));
                dBWeightBodyFat2.setDeleted((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow11));
                dBWeightBodyFat2.setWeight(sQLiteStatementPrepare.isNull(columnIndexOrThrow12) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow12));
                dBWeightBodyFat2.setWeightId(sQLiteStatementPrepare.isNull(columnIndexOrThrow13) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow13));
                dBWeightBodyFat2.setBmi(sQLiteStatementPrepare.isNull(columnIndexOrThrow14) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow14));
                dBWeightBodyFat2.setWeightStatus((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow15));
                dBWeightBodyFat2.setBodyStyleText(sQLiteStatementPrepare.isNull(columnIndexOrThrow16) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow16));
                dBWeightBodyFat2.setBodyAdviceText(sQLiteStatementPrepare.isNull(columnIndexOrThrow17) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow17));
                dBWeightBodyFat2.setMetadata(sQLiteStatementPrepare.isNull(columnIndexOrThrow18) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow18));
                dBWeightBodyFat2.setModifiedTime(sQLiteStatementPrepare.getLong(columnIndexOrThrow19));
                dBWeightBodyFat = dBWeightBodyFat2;
            }
            sQLiteStatementPrepare.close();
            return dBWeightBodyFat;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static /* synthetic */ List E(String str, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select measurement_timestamp from DBWeightBodyFatTable where ssoid = ? and user_tag_id = '' and deleted != 1 order by measurement_timestamp asc");
        try {
            if (str == null) {
                sQLiteStatementPrepare.mo4746bindNull(1);
            } else {
                sQLiteStatementPrepare.mo4747bindText(1, str);
            }
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                arrayList.add(sQLiteStatementPrepare.isNull(0) ? null : Long.valueOf(sQLiteStatementPrepare.getLong(0)));
            }
            sQLiteStatementPrepare.close();
            return arrayList;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static /* synthetic */ Long F(String str, String str2, long j, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select max(modified_timestamp) from DBWeightBodyFatTable where ssoid = ? and user_tag_id = ? and modified_timestamp < ?");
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
            sQLiteStatementPrepare.mo4745bindLong(3, j);
            Long lValueOf = Long.valueOf(sQLiteStatementPrepare.step() ? sQLiteStatementPrepare.getLong(0) : 0L);
            sQLiteStatementPrepare.close();
            return lValueOf;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static /* synthetic */ Long G(String str, long j, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select max(modified_timestamp) from DBWeightBodyFatTable where ssoid = ? and user_tag_id = '' and modified_timestamp < ?");
        try {
            if (str == null) {
                sQLiteStatementPrepare.mo4746bindNull(1);
            } else {
                sQLiteStatementPrepare.mo4747bindText(1, str);
            }
            sQLiteStatementPrepare.mo4745bindLong(2, j);
            Long lValueOf = Long.valueOf(sQLiteStatementPrepare.step() ? sQLiteStatementPrepare.getLong(0) : 0L);
            sQLiteStatementPrepare.close();
            return lValueOf;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static /* synthetic */ List H(String str, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select measurement_timestamp from DBWeightBodyFatTable where user_tag_id = ? and deleted != 1 group by measurement_timestamp");
        try {
            if (str == null) {
                sQLiteStatementPrepare.mo4746bindNull(1);
            } else {
                sQLiteStatementPrepare.mo4747bindText(1, str);
            }
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                arrayList.add(sQLiteStatementPrepare.isNull(0) ? null : Long.valueOf(sQLiteStatementPrepare.getLong(0)));
            }
            sQLiteStatementPrepare.close();
            return arrayList;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static /* synthetic */ List I(String str, SQLiteConnection sQLiteConnection) {
        int i;
        String text;
        int i2;
        String text2;
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select * from DBWeightBodyFatTable where user_tag_id = ? and deleted != 1 group by measurement_timestamp order by measurement_timestamp asc");
        try {
            if (str == null) {
                sQLiteStatementPrepare.mo4746bindNull(1);
            } else {
                sQLiteStatementPrepare.mo4747bindText(1, str);
            }
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "ssoid");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "device_unique_id");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBWeightBodyFatTable.SN);
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBWeightBodyFatTable.OPEN_ID);
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBWeightBodyFatTable.BIND_CHANNEL);
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBWeightBodyFatTable.RESISTANCE);
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBWeightBodyFatTable.MEASUREMENT_TIMESTAMP);
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sub_account");
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "user_tag_id");
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBWeightBodyFatTable.OLD_USER_TAG_ID);
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "deleted");
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "weight");
            int columnIndexOrThrow13 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBWeightBodyFatTable.WEIGHT_ID);
            int columnIndexOrThrow14 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "bmi");
            int columnIndexOrThrow15 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBWeightBodyFatTable.WEIGHT_STATUS);
            int columnIndexOrThrow16 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "body_style_text");
            int columnIndexOrThrow17 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "body_advice_text");
            int columnIndexOrThrow18 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "metadata");
            int columnIndexOrThrow19 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "modified_timestamp");
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                ArrayList arrayList2 = arrayList;
                DBWeightBodyFat dBWeightBodyFat = new DBWeightBodyFat();
                if (sQLiteStatementPrepare.isNull(columnIndexOrThrow)) {
                    i = columnIndexOrThrow;
                    text = null;
                } else {
                    i = columnIndexOrThrow;
                    text = sQLiteStatementPrepare.getText(columnIndexOrThrow);
                }
                dBWeightBodyFat.setSsoid(text);
                dBWeightBodyFat.setDeviceUniqueId(sQLiteStatementPrepare.isNull(columnIndexOrThrow2) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow2));
                dBWeightBodyFat.setSn(sQLiteStatementPrepare.isNull(columnIndexOrThrow3) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow3));
                dBWeightBodyFat.setOpenId(sQLiteStatementPrepare.isNull(columnIndexOrThrow4) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow4));
                int i3 = columnIndexOrThrow2;
                int i4 = columnIndexOrThrow3;
                dBWeightBodyFat.setBindChannel((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow5));
                dBWeightBodyFat.setResistance(sQLiteStatementPrepare.isNull(columnIndexOrThrow6) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow6));
                dBWeightBodyFat.setMeasurementTime(sQLiteStatementPrepare.getLong(columnIndexOrThrow7));
                dBWeightBodyFat.setSubAccount((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow8));
                dBWeightBodyFat.setUserTagId(sQLiteStatementPrepare.isNull(columnIndexOrThrow9) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow9));
                dBWeightBodyFat.setOldUserTagId(sQLiteStatementPrepare.isNull(columnIndexOrThrow10) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow10));
                dBWeightBodyFat.setDeleted((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow11));
                dBWeightBodyFat.setWeight(sQLiteStatementPrepare.isNull(columnIndexOrThrow12) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow12));
                dBWeightBodyFat.setWeightId(sQLiteStatementPrepare.isNull(columnIndexOrThrow13) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow13));
                dBWeightBodyFat.setBmi(sQLiteStatementPrepare.isNull(columnIndexOrThrow14) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow14));
                int i5 = columnIndexOrThrow15;
                int i6 = columnIndexOrThrow4;
                dBWeightBodyFat.setWeightStatus((int) sQLiteStatementPrepare.getLong(i5));
                int i7 = columnIndexOrThrow16;
                dBWeightBodyFat.setBodyStyleText(sQLiteStatementPrepare.isNull(i7) ? null : sQLiteStatementPrepare.getText(i7));
                int i8 = columnIndexOrThrow17;
                if (sQLiteStatementPrepare.isNull(i8)) {
                    i2 = i3;
                    text2 = null;
                } else {
                    i2 = i3;
                    text2 = sQLiteStatementPrepare.getText(i8);
                }
                dBWeightBodyFat.setBodyAdviceText(text2);
                int i9 = columnIndexOrThrow18;
                columnIndexOrThrow18 = i9;
                dBWeightBodyFat.setMetadata(sQLiteStatementPrepare.isNull(i9) ? null : sQLiteStatementPrepare.getText(i9));
                int i10 = columnIndexOrThrow19;
                dBWeightBodyFat.setModifiedTime(sQLiteStatementPrepare.getLong(i10));
                arrayList2.add(dBWeightBodyFat);
                columnIndexOrThrow4 = i6;
                columnIndexOrThrow15 = i5;
                columnIndexOrThrow17 = i8;
                arrayList = arrayList2;
                columnIndexOrThrow3 = i4;
                columnIndexOrThrow2 = i2;
                columnIndexOrThrow16 = i7;
                columnIndexOrThrow19 = i10;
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

    public static /* synthetic */ DBWeightBodyFat J(String str, long j, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select * from DBWeightBodyFatTable where weight_id = ? and measurement_timestamp = ? and deleted != 1");
        try {
            if (str == null) {
                sQLiteStatementPrepare.mo4746bindNull(1);
            } else {
                sQLiteStatementPrepare.mo4747bindText(1, str);
            }
            sQLiteStatementPrepare.mo4745bindLong(2, j);
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "ssoid");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "device_unique_id");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBWeightBodyFatTable.SN);
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBWeightBodyFatTable.OPEN_ID);
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBWeightBodyFatTable.BIND_CHANNEL);
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBWeightBodyFatTable.RESISTANCE);
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBWeightBodyFatTable.MEASUREMENT_TIMESTAMP);
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sub_account");
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "user_tag_id");
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBWeightBodyFatTable.OLD_USER_TAG_ID);
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "deleted");
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "weight");
            int columnIndexOrThrow13 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBWeightBodyFatTable.WEIGHT_ID);
            int columnIndexOrThrow14 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "bmi");
            int columnIndexOrThrow15 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBWeightBodyFatTable.WEIGHT_STATUS);
            int columnIndexOrThrow16 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "body_style_text");
            int columnIndexOrThrow17 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "body_advice_text");
            int columnIndexOrThrow18 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "metadata");
            int columnIndexOrThrow19 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "modified_timestamp");
            DBWeightBodyFat dBWeightBodyFat = null;
            if (sQLiteStatementPrepare.step()) {
                DBWeightBodyFat dBWeightBodyFat2 = new DBWeightBodyFat();
                dBWeightBodyFat2.setSsoid(sQLiteStatementPrepare.isNull(columnIndexOrThrow) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow));
                dBWeightBodyFat2.setDeviceUniqueId(sQLiteStatementPrepare.isNull(columnIndexOrThrow2) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow2));
                dBWeightBodyFat2.setSn(sQLiteStatementPrepare.isNull(columnIndexOrThrow3) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow3));
                dBWeightBodyFat2.setOpenId(sQLiteStatementPrepare.isNull(columnIndexOrThrow4) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow4));
                dBWeightBodyFat2.setBindChannel((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow5));
                dBWeightBodyFat2.setResistance(sQLiteStatementPrepare.isNull(columnIndexOrThrow6) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow6));
                dBWeightBodyFat2.setMeasurementTime(sQLiteStatementPrepare.getLong(columnIndexOrThrow7));
                dBWeightBodyFat2.setSubAccount((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow8));
                dBWeightBodyFat2.setUserTagId(sQLiteStatementPrepare.isNull(columnIndexOrThrow9) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow9));
                dBWeightBodyFat2.setOldUserTagId(sQLiteStatementPrepare.isNull(columnIndexOrThrow10) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow10));
                dBWeightBodyFat2.setDeleted((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow11));
                dBWeightBodyFat2.setWeight(sQLiteStatementPrepare.isNull(columnIndexOrThrow12) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow12));
                dBWeightBodyFat2.setWeightId(sQLiteStatementPrepare.isNull(columnIndexOrThrow13) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow13));
                dBWeightBodyFat2.setBmi(sQLiteStatementPrepare.isNull(columnIndexOrThrow14) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow14));
                dBWeightBodyFat2.setWeightStatus((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow15));
                dBWeightBodyFat2.setBodyStyleText(sQLiteStatementPrepare.isNull(columnIndexOrThrow16) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow16));
                dBWeightBodyFat2.setBodyAdviceText(sQLiteStatementPrepare.isNull(columnIndexOrThrow17) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow17));
                dBWeightBodyFat2.setMetadata(sQLiteStatementPrepare.isNull(columnIndexOrThrow18) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow18));
                dBWeightBodyFat2.setModifiedTime(sQLiteStatementPrepare.getLong(columnIndexOrThrow19));
                dBWeightBodyFat = dBWeightBodyFat2;
            }
            sQLiteStatementPrepare.close();
            return dBWeightBodyFat;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    @NonNull
    public static List<Class<?>> L() {
        return Collections.EMPTY_LIST;
    }

    public static /* synthetic */ List s(String str, long j, int i, SQLiteConnection sQLiteConnection) {
        int i2;
        String text;
        int i3;
        String text2;
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select * from DBWeightBodyFatTable where ssoid = ? and user_tag_id = '' and measurement_timestamp < ? and deleted != 1 order by measurement_timestamp desc limit ?");
        try {
            if (str == null) {
                sQLiteStatementPrepare.mo4746bindNull(1);
            } else {
                sQLiteStatementPrepare.mo4747bindText(1, str);
            }
            sQLiteStatementPrepare.mo4745bindLong(2, j);
            sQLiteStatementPrepare.mo4745bindLong(3, i);
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "ssoid");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "device_unique_id");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBWeightBodyFatTable.SN);
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBWeightBodyFatTable.OPEN_ID);
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBWeightBodyFatTable.BIND_CHANNEL);
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBWeightBodyFatTable.RESISTANCE);
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBWeightBodyFatTable.MEASUREMENT_TIMESTAMP);
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sub_account");
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "user_tag_id");
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBWeightBodyFatTable.OLD_USER_TAG_ID);
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "deleted");
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "weight");
            int columnIndexOrThrow13 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBWeightBodyFatTable.WEIGHT_ID);
            int columnIndexOrThrow14 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "bmi");
            int columnIndexOrThrow15 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBWeightBodyFatTable.WEIGHT_STATUS);
            int columnIndexOrThrow16 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "body_style_text");
            int columnIndexOrThrow17 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "body_advice_text");
            int columnIndexOrThrow18 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "metadata");
            int columnIndexOrThrow19 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "modified_timestamp");
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                ArrayList arrayList2 = arrayList;
                DBWeightBodyFat dBWeightBodyFat = new DBWeightBodyFat();
                if (sQLiteStatementPrepare.isNull(columnIndexOrThrow)) {
                    i2 = columnIndexOrThrow;
                    text = null;
                } else {
                    i2 = columnIndexOrThrow;
                    text = sQLiteStatementPrepare.getText(columnIndexOrThrow);
                }
                dBWeightBodyFat.setSsoid(text);
                dBWeightBodyFat.setDeviceUniqueId(sQLiteStatementPrepare.isNull(columnIndexOrThrow2) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow2));
                dBWeightBodyFat.setSn(sQLiteStatementPrepare.isNull(columnIndexOrThrow3) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow3));
                dBWeightBodyFat.setOpenId(sQLiteStatementPrepare.isNull(columnIndexOrThrow4) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow4));
                int i4 = columnIndexOrThrow2;
                int i5 = columnIndexOrThrow3;
                dBWeightBodyFat.setBindChannel((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow5));
                dBWeightBodyFat.setResistance(sQLiteStatementPrepare.isNull(columnIndexOrThrow6) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow6));
                dBWeightBodyFat.setMeasurementTime(sQLiteStatementPrepare.getLong(columnIndexOrThrow7));
                dBWeightBodyFat.setSubAccount((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow8));
                dBWeightBodyFat.setUserTagId(sQLiteStatementPrepare.isNull(columnIndexOrThrow9) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow9));
                dBWeightBodyFat.setOldUserTagId(sQLiteStatementPrepare.isNull(columnIndexOrThrow10) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow10));
                dBWeightBodyFat.setDeleted((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow11));
                dBWeightBodyFat.setWeight(sQLiteStatementPrepare.isNull(columnIndexOrThrow12) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow12));
                dBWeightBodyFat.setWeightId(sQLiteStatementPrepare.isNull(columnIndexOrThrow13) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow13));
                dBWeightBodyFat.setBmi(sQLiteStatementPrepare.isNull(columnIndexOrThrow14) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow14));
                int i6 = columnIndexOrThrow15;
                int i7 = columnIndexOrThrow4;
                dBWeightBodyFat.setWeightStatus((int) sQLiteStatementPrepare.getLong(i6));
                int i8 = columnIndexOrThrow16;
                dBWeightBodyFat.setBodyStyleText(sQLiteStatementPrepare.isNull(i8) ? null : sQLiteStatementPrepare.getText(i8));
                int i9 = columnIndexOrThrow17;
                if (sQLiteStatementPrepare.isNull(i9)) {
                    i3 = i4;
                    text2 = null;
                } else {
                    i3 = i4;
                    text2 = sQLiteStatementPrepare.getText(i9);
                }
                dBWeightBodyFat.setBodyAdviceText(text2);
                int i10 = columnIndexOrThrow18;
                columnIndexOrThrow18 = i10;
                dBWeightBodyFat.setMetadata(sQLiteStatementPrepare.isNull(i10) ? null : sQLiteStatementPrepare.getText(i10));
                int i11 = columnIndexOrThrow19;
                dBWeightBodyFat.setModifiedTime(sQLiteStatementPrepare.getLong(i11));
                arrayList2.add(dBWeightBodyFat);
                columnIndexOrThrow19 = i11;
                arrayList = arrayList2;
                columnIndexOrThrow17 = i9;
                columnIndexOrThrow3 = i5;
                columnIndexOrThrow = i2;
                columnIndexOrThrow4 = i7;
                columnIndexOrThrow2 = i3;
                columnIndexOrThrow15 = i6;
                columnIndexOrThrow16 = i8;
            }
            ArrayList arrayList3 = arrayList;
            sQLiteStatementPrepare.close();
            return arrayList3;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static /* synthetic */ Long u(String str, long j, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select max(modified_timestamp) from DBWeightBodyFatTable where ssoid = ? and modified_timestamp < ?");
        try {
            if (str == null) {
                sQLiteStatementPrepare.mo4746bindNull(1);
            } else {
                sQLiteStatementPrepare.mo4747bindText(1, str);
            }
            sQLiteStatementPrepare.mo4745bindLong(2, j);
            Long lValueOf = Long.valueOf(sQLiteStatementPrepare.step() ? sQLiteStatementPrepare.getLong(0) : 0L);
            sQLiteStatementPrepare.close();
            return lValueOf;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static /* synthetic */ List w(String str, List list, SQLiteConnection sQLiteConnection) {
        int i;
        String text;
        int i2;
        String text2;
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare(str);
        int i3 = 1;
        try {
            if (list == null) {
                sQLiteStatementPrepare.mo4746bindNull(1);
            } else {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    String str2 = (String) it.next();
                    if (str2 == null) {
                        sQLiteStatementPrepare.mo4746bindNull(i3);
                    } else {
                        sQLiteStatementPrepare.mo4747bindText(i3, str2);
                    }
                    i3++;
                }
            }
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "ssoid");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "device_unique_id");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBWeightBodyFatTable.SN);
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBWeightBodyFatTable.OPEN_ID);
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBWeightBodyFatTable.BIND_CHANNEL);
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBWeightBodyFatTable.RESISTANCE);
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBWeightBodyFatTable.MEASUREMENT_TIMESTAMP);
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sub_account");
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "user_tag_id");
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBWeightBodyFatTable.OLD_USER_TAG_ID);
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "deleted");
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "weight");
            int columnIndexOrThrow13 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBWeightBodyFatTable.WEIGHT_ID);
            int columnIndexOrThrow14 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "bmi");
            int columnIndexOrThrow15 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBWeightBodyFatTable.WEIGHT_STATUS);
            int columnIndexOrThrow16 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "body_style_text");
            int columnIndexOrThrow17 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "body_advice_text");
            int columnIndexOrThrow18 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "metadata");
            int columnIndexOrThrow19 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "modified_timestamp");
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                ArrayList arrayList2 = arrayList;
                DBWeightBodyFat dBWeightBodyFat = new DBWeightBodyFat();
                if (sQLiteStatementPrepare.isNull(columnIndexOrThrow)) {
                    i = columnIndexOrThrow;
                    text = null;
                } else {
                    i = columnIndexOrThrow;
                    text = sQLiteStatementPrepare.getText(columnIndexOrThrow);
                }
                dBWeightBodyFat.setSsoid(text);
                dBWeightBodyFat.setDeviceUniqueId(sQLiteStatementPrepare.isNull(columnIndexOrThrow2) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow2));
                dBWeightBodyFat.setSn(sQLiteStatementPrepare.isNull(columnIndexOrThrow3) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow3));
                dBWeightBodyFat.setOpenId(sQLiteStatementPrepare.isNull(columnIndexOrThrow4) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow4));
                int i4 = columnIndexOrThrow2;
                int i5 = columnIndexOrThrow3;
                dBWeightBodyFat.setBindChannel((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow5));
                dBWeightBodyFat.setResistance(sQLiteStatementPrepare.isNull(columnIndexOrThrow6) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow6));
                dBWeightBodyFat.setMeasurementTime(sQLiteStatementPrepare.getLong(columnIndexOrThrow7));
                dBWeightBodyFat.setSubAccount((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow8));
                dBWeightBodyFat.setUserTagId(sQLiteStatementPrepare.isNull(columnIndexOrThrow9) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow9));
                dBWeightBodyFat.setOldUserTagId(sQLiteStatementPrepare.isNull(columnIndexOrThrow10) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow10));
                dBWeightBodyFat.setDeleted((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow11));
                dBWeightBodyFat.setWeight(sQLiteStatementPrepare.isNull(columnIndexOrThrow12) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow12));
                dBWeightBodyFat.setWeightId(sQLiteStatementPrepare.isNull(columnIndexOrThrow13) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow13));
                dBWeightBodyFat.setBmi(sQLiteStatementPrepare.isNull(columnIndexOrThrow14) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow14));
                int i6 = columnIndexOrThrow15;
                int i7 = columnIndexOrThrow4;
                dBWeightBodyFat.setWeightStatus((int) sQLiteStatementPrepare.getLong(i6));
                int i8 = columnIndexOrThrow16;
                dBWeightBodyFat.setBodyStyleText(sQLiteStatementPrepare.isNull(i8) ? null : sQLiteStatementPrepare.getText(i8));
                int i9 = columnIndexOrThrow17;
                if (sQLiteStatementPrepare.isNull(i9)) {
                    i2 = i4;
                    text2 = null;
                } else {
                    i2 = i4;
                    text2 = sQLiteStatementPrepare.getText(i9);
                }
                dBWeightBodyFat.setBodyAdviceText(text2);
                int i10 = columnIndexOrThrow18;
                columnIndexOrThrow18 = i10;
                dBWeightBodyFat.setMetadata(sQLiteStatementPrepare.isNull(i10) ? null : sQLiteStatementPrepare.getText(i10));
                int i11 = columnIndexOrThrow19;
                dBWeightBodyFat.setModifiedTime(sQLiteStatementPrepare.getLong(i11));
                arrayList2.add(dBWeightBodyFat);
                arrayList = arrayList2;
                columnIndexOrThrow17 = i9;
                columnIndexOrThrow3 = i5;
                columnIndexOrThrow4 = i7;
                columnIndexOrThrow2 = i2;
                columnIndexOrThrow15 = i6;
                columnIndexOrThrow16 = i8;
                columnIndexOrThrow19 = i11;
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

    public static /* synthetic */ List x(String str, String str2, List list, SQLiteConnection sQLiteConnection) {
        int i;
        String text;
        int i2;
        String text2;
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare(str);
        try {
            if (str2 == null) {
                sQLiteStatementPrepare.mo4746bindNull(1);
            } else {
                sQLiteStatementPrepare.mo4747bindText(1, str2);
            }
            int i3 = 2;
            if (list == null) {
                sQLiteStatementPrepare.mo4746bindNull(2);
            } else {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    String str3 = (String) it.next();
                    if (str3 == null) {
                        sQLiteStatementPrepare.mo4746bindNull(i3);
                    } else {
                        sQLiteStatementPrepare.mo4747bindText(i3, str3);
                    }
                    i3++;
                }
            }
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "ssoid");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "device_unique_id");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBWeightBodyFatTable.SN);
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBWeightBodyFatTable.OPEN_ID);
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBWeightBodyFatTable.BIND_CHANNEL);
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBWeightBodyFatTable.RESISTANCE);
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBWeightBodyFatTable.MEASUREMENT_TIMESTAMP);
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sub_account");
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "user_tag_id");
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBWeightBodyFatTable.OLD_USER_TAG_ID);
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "deleted");
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "weight");
            int columnIndexOrThrow13 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBWeightBodyFatTable.WEIGHT_ID);
            int columnIndexOrThrow14 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "bmi");
            int columnIndexOrThrow15 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBWeightBodyFatTable.WEIGHT_STATUS);
            int columnIndexOrThrow16 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "body_style_text");
            int columnIndexOrThrow17 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "body_advice_text");
            int columnIndexOrThrow18 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "metadata");
            int columnIndexOrThrow19 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "modified_timestamp");
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                ArrayList arrayList2 = arrayList;
                DBWeightBodyFat dBWeightBodyFat = new DBWeightBodyFat();
                if (sQLiteStatementPrepare.isNull(columnIndexOrThrow)) {
                    i = columnIndexOrThrow;
                    text = null;
                } else {
                    i = columnIndexOrThrow;
                    text = sQLiteStatementPrepare.getText(columnIndexOrThrow);
                }
                dBWeightBodyFat.setSsoid(text);
                dBWeightBodyFat.setDeviceUniqueId(sQLiteStatementPrepare.isNull(columnIndexOrThrow2) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow2));
                dBWeightBodyFat.setSn(sQLiteStatementPrepare.isNull(columnIndexOrThrow3) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow3));
                dBWeightBodyFat.setOpenId(sQLiteStatementPrepare.isNull(columnIndexOrThrow4) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow4));
                int i4 = columnIndexOrThrow2;
                int i5 = columnIndexOrThrow3;
                dBWeightBodyFat.setBindChannel((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow5));
                dBWeightBodyFat.setResistance(sQLiteStatementPrepare.isNull(columnIndexOrThrow6) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow6));
                dBWeightBodyFat.setMeasurementTime(sQLiteStatementPrepare.getLong(columnIndexOrThrow7));
                dBWeightBodyFat.setSubAccount((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow8));
                dBWeightBodyFat.setUserTagId(sQLiteStatementPrepare.isNull(columnIndexOrThrow9) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow9));
                dBWeightBodyFat.setOldUserTagId(sQLiteStatementPrepare.isNull(columnIndexOrThrow10) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow10));
                dBWeightBodyFat.setDeleted((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow11));
                dBWeightBodyFat.setWeight(sQLiteStatementPrepare.isNull(columnIndexOrThrow12) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow12));
                dBWeightBodyFat.setWeightId(sQLiteStatementPrepare.isNull(columnIndexOrThrow13) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow13));
                dBWeightBodyFat.setBmi(sQLiteStatementPrepare.isNull(columnIndexOrThrow14) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow14));
                int i6 = columnIndexOrThrow15;
                int i7 = columnIndexOrThrow4;
                dBWeightBodyFat.setWeightStatus((int) sQLiteStatementPrepare.getLong(i6));
                int i8 = columnIndexOrThrow16;
                dBWeightBodyFat.setBodyStyleText(sQLiteStatementPrepare.isNull(i8) ? null : sQLiteStatementPrepare.getText(i8));
                int i9 = columnIndexOrThrow17;
                if (sQLiteStatementPrepare.isNull(i9)) {
                    i2 = i4;
                    text2 = null;
                } else {
                    i2 = i4;
                    text2 = sQLiteStatementPrepare.getText(i9);
                }
                dBWeightBodyFat.setBodyAdviceText(text2);
                int i10 = columnIndexOrThrow18;
                columnIndexOrThrow18 = i10;
                dBWeightBodyFat.setMetadata(sQLiteStatementPrepare.isNull(i10) ? null : sQLiteStatementPrepare.getText(i10));
                int i11 = columnIndexOrThrow19;
                dBWeightBodyFat.setModifiedTime(sQLiteStatementPrepare.getLong(i11));
                arrayList2.add(dBWeightBodyFat);
                arrayList = arrayList2;
                columnIndexOrThrow17 = i9;
                columnIndexOrThrow3 = i5;
                columnIndexOrThrow4 = i7;
                columnIndexOrThrow2 = i2;
                columnIndexOrThrow15 = i6;
                columnIndexOrThrow16 = i8;
                columnIndexOrThrow19 = i11;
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

    public static /* synthetic */ List y(String str, SQLiteConnection sQLiteConnection) {
        int i;
        String text;
        int i2;
        String text2;
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select * from DBWeightBodyFatTable where user_tag_id = ? and deleted != 1 order by measurement_timestamp asc");
        try {
            if (str == null) {
                sQLiteStatementPrepare.mo4746bindNull(1);
            } else {
                sQLiteStatementPrepare.mo4747bindText(1, str);
            }
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "ssoid");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "device_unique_id");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBWeightBodyFatTable.SN);
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBWeightBodyFatTable.OPEN_ID);
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBWeightBodyFatTable.BIND_CHANNEL);
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBWeightBodyFatTable.RESISTANCE);
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBWeightBodyFatTable.MEASUREMENT_TIMESTAMP);
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sub_account");
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "user_tag_id");
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBWeightBodyFatTable.OLD_USER_TAG_ID);
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "deleted");
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "weight");
            int columnIndexOrThrow13 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBWeightBodyFatTable.WEIGHT_ID);
            int columnIndexOrThrow14 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "bmi");
            int columnIndexOrThrow15 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBWeightBodyFatTable.WEIGHT_STATUS);
            int columnIndexOrThrow16 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "body_style_text");
            int columnIndexOrThrow17 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "body_advice_text");
            int columnIndexOrThrow18 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "metadata");
            int columnIndexOrThrow19 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "modified_timestamp");
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                ArrayList arrayList2 = arrayList;
                DBWeightBodyFat dBWeightBodyFat = new DBWeightBodyFat();
                if (sQLiteStatementPrepare.isNull(columnIndexOrThrow)) {
                    i = columnIndexOrThrow;
                    text = null;
                } else {
                    i = columnIndexOrThrow;
                    text = sQLiteStatementPrepare.getText(columnIndexOrThrow);
                }
                dBWeightBodyFat.setSsoid(text);
                dBWeightBodyFat.setDeviceUniqueId(sQLiteStatementPrepare.isNull(columnIndexOrThrow2) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow2));
                dBWeightBodyFat.setSn(sQLiteStatementPrepare.isNull(columnIndexOrThrow3) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow3));
                dBWeightBodyFat.setOpenId(sQLiteStatementPrepare.isNull(columnIndexOrThrow4) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow4));
                int i3 = columnIndexOrThrow2;
                int i4 = columnIndexOrThrow3;
                dBWeightBodyFat.setBindChannel((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow5));
                dBWeightBodyFat.setResistance(sQLiteStatementPrepare.isNull(columnIndexOrThrow6) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow6));
                dBWeightBodyFat.setMeasurementTime(sQLiteStatementPrepare.getLong(columnIndexOrThrow7));
                dBWeightBodyFat.setSubAccount((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow8));
                dBWeightBodyFat.setUserTagId(sQLiteStatementPrepare.isNull(columnIndexOrThrow9) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow9));
                dBWeightBodyFat.setOldUserTagId(sQLiteStatementPrepare.isNull(columnIndexOrThrow10) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow10));
                dBWeightBodyFat.setDeleted((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow11));
                dBWeightBodyFat.setWeight(sQLiteStatementPrepare.isNull(columnIndexOrThrow12) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow12));
                dBWeightBodyFat.setWeightId(sQLiteStatementPrepare.isNull(columnIndexOrThrow13) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow13));
                dBWeightBodyFat.setBmi(sQLiteStatementPrepare.isNull(columnIndexOrThrow14) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow14));
                int i5 = columnIndexOrThrow15;
                int i6 = columnIndexOrThrow4;
                dBWeightBodyFat.setWeightStatus((int) sQLiteStatementPrepare.getLong(i5));
                int i7 = columnIndexOrThrow16;
                dBWeightBodyFat.setBodyStyleText(sQLiteStatementPrepare.isNull(i7) ? null : sQLiteStatementPrepare.getText(i7));
                int i8 = columnIndexOrThrow17;
                if (sQLiteStatementPrepare.isNull(i8)) {
                    i2 = i3;
                    text2 = null;
                } else {
                    i2 = i3;
                    text2 = sQLiteStatementPrepare.getText(i8);
                }
                dBWeightBodyFat.setBodyAdviceText(text2);
                int i9 = columnIndexOrThrow18;
                columnIndexOrThrow18 = i9;
                dBWeightBodyFat.setMetadata(sQLiteStatementPrepare.isNull(i9) ? null : sQLiteStatementPrepare.getText(i9));
                int i10 = columnIndexOrThrow19;
                dBWeightBodyFat.setModifiedTime(sQLiteStatementPrepare.getLong(i10));
                arrayList2.add(dBWeightBodyFat);
                columnIndexOrThrow4 = i6;
                columnIndexOrThrow15 = i5;
                columnIndexOrThrow17 = i8;
                arrayList = arrayList2;
                columnIndexOrThrow3 = i4;
                columnIndexOrThrow2 = i2;
                columnIndexOrThrow16 = i7;
                columnIndexOrThrow19 = i10;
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

    public final DBWeightBodyFat K(@NonNull SQLiteStatement sQLiteStatement) {
        int columnIndex = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "ssoid");
        int columnIndex2 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "device_unique_id");
        int columnIndex3 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, DBTableConstants.DBWeightBodyFatTable.SN);
        int columnIndex4 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, DBTableConstants.DBWeightBodyFatTable.OPEN_ID);
        int columnIndex5 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, DBTableConstants.DBWeightBodyFatTable.BIND_CHANNEL);
        int columnIndex6 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, DBTableConstants.DBWeightBodyFatTable.RESISTANCE);
        int columnIndex7 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, DBTableConstants.DBWeightBodyFatTable.MEASUREMENT_TIMESTAMP);
        int columnIndex8 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "sub_account");
        int columnIndex9 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "user_tag_id");
        int columnIndex10 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, DBTableConstants.DBWeightBodyFatTable.OLD_USER_TAG_ID);
        int columnIndex11 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "deleted");
        int columnIndex12 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "weight");
        int columnIndex13 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, DBTableConstants.DBWeightBodyFatTable.WEIGHT_ID);
        int columnIndex14 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "bmi");
        int columnIndex15 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, DBTableConstants.DBWeightBodyFatTable.WEIGHT_STATUS);
        int columnIndex16 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "body_style_text");
        int columnIndex17 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "body_advice_text");
        int columnIndex18 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "metadata");
        int columnIndex19 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "modified_timestamp");
        DBWeightBodyFat dBWeightBodyFat = new DBWeightBodyFat();
        if (columnIndex != -1) {
            dBWeightBodyFat.setSsoid(sQLiteStatement.isNull(columnIndex) ? null : sQLiteStatement.getText(columnIndex));
        }
        if (columnIndex2 != -1) {
            dBWeightBodyFat.setDeviceUniqueId(sQLiteStatement.isNull(columnIndex2) ? null : sQLiteStatement.getText(columnIndex2));
        }
        if (columnIndex3 != -1) {
            dBWeightBodyFat.setSn(sQLiteStatement.isNull(columnIndex3) ? null : sQLiteStatement.getText(columnIndex3));
        }
        if (columnIndex4 != -1) {
            dBWeightBodyFat.setOpenId(sQLiteStatement.isNull(columnIndex4) ? null : sQLiteStatement.getText(columnIndex4));
        }
        if (columnIndex5 != -1) {
            dBWeightBodyFat.setBindChannel((int) sQLiteStatement.getLong(columnIndex5));
        }
        if (columnIndex6 != -1) {
            dBWeightBodyFat.setResistance(sQLiteStatement.isNull(columnIndex6) ? null : sQLiteStatement.getText(columnIndex6));
        }
        if (columnIndex7 != -1) {
            dBWeightBodyFat.setMeasurementTime(sQLiteStatement.getLong(columnIndex7));
        }
        if (columnIndex8 != -1) {
            dBWeightBodyFat.setSubAccount((int) sQLiteStatement.getLong(columnIndex8));
        }
        if (columnIndex9 != -1) {
            dBWeightBodyFat.setUserTagId(sQLiteStatement.isNull(columnIndex9) ? null : sQLiteStatement.getText(columnIndex9));
        }
        if (columnIndex10 != -1) {
            dBWeightBodyFat.setOldUserTagId(sQLiteStatement.isNull(columnIndex10) ? null : sQLiteStatement.getText(columnIndex10));
        }
        if (columnIndex11 != -1) {
            dBWeightBodyFat.setDeleted((int) sQLiteStatement.getLong(columnIndex11));
        }
        if (columnIndex12 != -1) {
            dBWeightBodyFat.setWeight(sQLiteStatement.isNull(columnIndex12) ? null : sQLiteStatement.getText(columnIndex12));
        }
        if (columnIndex13 != -1) {
            dBWeightBodyFat.setWeightId(sQLiteStatement.isNull(columnIndex13) ? null : sQLiteStatement.getText(columnIndex13));
        }
        if (columnIndex14 != -1) {
            dBWeightBodyFat.setBmi(sQLiteStatement.isNull(columnIndex14) ? null : sQLiteStatement.getText(columnIndex14));
        }
        if (columnIndex15 != -1) {
            dBWeightBodyFat.setWeightStatus((int) sQLiteStatement.getLong(columnIndex15));
        }
        if (columnIndex16 != -1) {
            dBWeightBodyFat.setBodyStyleText(sQLiteStatement.isNull(columnIndex16) ? null : sQLiteStatement.getText(columnIndex16));
        }
        if (columnIndex17 != -1) {
            dBWeightBodyFat.setBodyAdviceText(sQLiteStatement.isNull(columnIndex17) ? null : sQLiteStatement.getText(columnIndex17));
        }
        if (columnIndex18 != -1) {
            dBWeightBodyFat.setMetadata(sQLiteStatement.isNull(columnIndex18) ? null : sQLiteStatement.getText(columnIndex18));
        }
        if (columnIndex19 != -1) {
            dBWeightBodyFat.setModifiedTime(sQLiteStatement.getLong(columnIndex19));
        }
        return dBWeightBodyFat;
    }

    public final /* synthetic */ Integer M(DBWeightBodyFat dBWeightBodyFat, SQLiteConnection sQLiteConnection) {
        return Integer.valueOf(this.c.handle(sQLiteConnection, dBWeightBodyFat));
    }

    public final /* synthetic */ Long N(DBWeightBodyFat dBWeightBodyFat, SQLiteConnection sQLiteConnection) {
        return Long.valueOf(this.b.insertAndReturnId(sQLiteConnection, dBWeightBodyFat));
    }

    public final /* synthetic */ List O(List list, SQLiteConnection sQLiteConnection) {
        return this.b.insertAndReturnIdsList(sQLiteConnection, list);
    }

    public final /* synthetic */ List P(String str, RoomRawQuery roomRawQuery, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare(str);
        try {
            roomRawQuery.getBindingFunction().invoke(sQLiteStatementPrepare);
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                arrayList.add(K(sQLiteStatementPrepare));
            }
            return arrayList;
        } finally {
            sQLiteStatementPrepare.close();
        }
    }

    @Override // com.oplus.aiunit.vision.dhp
    public List<Long> a(final List<DBWeightBodyFat> list) {
        return (List) DBUtil.performBlocking(this.a, false, true, new Function1() { // from class: com.oplus.aiunit.vision.vhp
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.i.O(list, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.dhp
    public List<DBWeightBodyFat> b(SupportSQLiteQuery supportSQLiteQuery) {
        final RoomRawQuery roomRawQuery = RoomSQLiteQuery.copyFrom(supportSQLiteQuery).toRoomRawQuery();
        final String sql = roomRawQuery.getSql();
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.thp
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.i.P(sql, roomRawQuery, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.dhp
    public List<DBWeightBodyFat> c(final List<String> list) {
        StringBuilder sb = new StringBuilder();
        sb.append("select * from DBWeightBodyFatTable where weight_id in (");
        StringUtil.appendPlaceholders(sb, list == null ? 1 : list.size());
        sb.append(") and deleted != 1");
        final String string = sb.toString();
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.ghp
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return whp.w(string, list, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.dhp
    public List<DBWeightBodyFat> d(final String str, final List<String> list) {
        StringBuilder sb = new StringBuilder();
        sb.append("select * from DBWeightBodyFatTable where user_tag_id = ");
        sb.append("?");
        sb.append(" and weight_id in (");
        StringUtil.appendPlaceholders(sb, list == null ? 1 : list.size());
        sb.append(") and deleted != 1");
        final String string = sb.toString();
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.khp
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return whp.x(string, str, list, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.dhp
    public DBWeightBodyFat e(final String str) {
        return (DBWeightBodyFat) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.lhp
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return whp.D(str, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.dhp
    public List<DBWeightBodyFat> f(final String str) {
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.mhp
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return whp.y(str, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.dhp
    public DBWeightBodyFat g(final String str, final long j) {
        return (DBWeightBodyFat) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.jhp
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return whp.J(str, j, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.dhp
    public Long h(final DBWeightBodyFat dBWeightBodyFat) {
        return (Long) DBUtil.performBlocking(this.a, false, true, new Function1() { // from class: com.oplus.aiunit.vision.uhp
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.i.N(dBWeightBodyFat, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.dhp
    public int i(final DBWeightBodyFat dBWeightBodyFat) {
        return ((Integer) DBUtil.performBlocking(this.a, false, true, new Function1() { // from class: com.oplus.aiunit.vision.fhp
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.i.M(dBWeightBodyFat, (SQLiteConnection) obj);
            }
        })).intValue();
    }

    @Override // com.oplus.aiunit.vision.dhp
    public List<Long> j(final String str) {
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.shp
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return whp.H(str, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.dhp
    public List<DBWeightBodyFat> k(final String str, final long j, final long j2) {
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.qhp
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return whp.B(str, j, j2, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.dhp
    public long l(final String str, final long j) {
        return ((Long) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.ihp
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return whp.u(str, j, (SQLiteConnection) obj);
            }
        })).longValue();
    }

    @Override // com.oplus.aiunit.vision.dhp
    public List<DBWeightBodyFat> m(final String str) {
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.ohp
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return whp.I(str, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.dhp
    public List<DBWeightBodyFat> n(final String str, final long j, final int i) {
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.rhp
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return whp.s(str, j, i, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.dhp
    public long o(final String str, final long j) {
        return ((Long) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.ehp
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return whp.G(str, j, (SQLiteConnection) obj);
            }
        })).longValue();
    }

    @Override // com.oplus.aiunit.vision.dhp
    public long p(final String str, final String str2, final long j) {
        return ((Long) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.php
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return whp.F(str, str2, j, (SQLiteConnection) obj);
            }
        })).longValue();
    }

    @Override // com.oplus.aiunit.vision.dhp
    public List<Long> q(final String str) {
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.nhp
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return whp.E(str, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.dhp
    public List<DBWeightBodyFat> r(final String str, final int i) {
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.hhp
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return whp.A(str, i, (SQLiteConnection) obj);
            }
        });
    }
}
