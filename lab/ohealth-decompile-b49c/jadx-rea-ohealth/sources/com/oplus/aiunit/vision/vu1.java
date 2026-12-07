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
import com.heytap.databaseengineservice.db.table.bloodpressure.DBBloodPressureStat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* loaded from: classes8.dex */
public final class vu1 implements ju1 {
    public final RoomDatabase a;
    public final EntityInsertAdapter<DBBloodPressureStat> b = new a();
    public final EntityDeleteOrUpdateAdapter<DBBloodPressureStat> c = new b();
    public final EntityDeleteOrUpdateAdapter<DBBloodPressureStat> d = new c();

    public class a extends EntityInsertAdapter<DBBloodPressureStat> {
        public a() {
        }

        @Override // androidx.room.EntityInsertAdapter
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull SQLiteStatement sQLiteStatement, DBBloodPressureStat dBBloodPressureStat) {
            if (dBBloodPressureStat.getSsoid() == null) {
                sQLiteStatement.mo4746bindNull(1);
            } else {
                sQLiteStatement.mo4747bindText(1, dBBloodPressureStat.getSsoid());
            }
            sQLiteStatement.mo4745bindLong(2, dBBloodPressureStat.getDate());
            sQLiteStatement.mo4745bindLong(3, dBBloodPressureStat.getBpType());
            sQLiteStatement.mo4745bindLong(4, dBBloodPressureStat.getMaxSystolic());
            sQLiteStatement.mo4745bindLong(5, dBBloodPressureStat.getMinSystolic());
            sQLiteStatement.mo4745bindLong(6, dBBloodPressureStat.getAvgSystolic());
            sQLiteStatement.mo4745bindLong(7, dBBloodPressureStat.getMaxDiastolic());
            sQLiteStatement.mo4745bindLong(8, dBBloodPressureStat.getMinDiastolic());
            sQLiteStatement.mo4745bindLong(9, dBBloodPressureStat.getAvgDiastolic());
            sQLiteStatement.mo4745bindLong(10, dBBloodPressureStat.getNormalTimes());
            sQLiteStatement.mo4745bindLong(11, dBBloodPressureStat.getHighNormalTimes());
            sQLiteStatement.mo4745bindLong(12, dBBloodPressureStat.getMildHypertensionTimes());
            sQLiteStatement.mo4745bindLong(13, dBBloodPressureStat.getModerateHypertensionTimes());
            sQLiteStatement.mo4745bindLong(14, dBBloodPressureStat.getSevereHypertensionTimes());
            sQLiteStatement.mo4745bindLong(15, dBBloodPressureStat.getHighTimes());
            sQLiteStatement.mo4745bindLong(16, dBBloodPressureStat.getLowTimes());
            sQLiteStatement.mo4745bindLong(17, dBBloodPressureStat.getSyncStatus());
            sQLiteStatement.mo4745bindLong(18, dBBloodPressureStat.getModifiedTimestamp());
            sQLiteStatement.mo4745bindLong(19, dBBloodPressureStat.getUpdated());
        }

        @Override // androidx.room.EntityInsertAdapter
        @NonNull
        public String createQuery() {
            return "INSERT OR REPLACE INTO `DBBloodPressureStat` (`ssoid`,`date`,`bp_type`,`max_systolic`,`min_systolic`,`avg_systolic`,`max_diastolic`,`min_diastolic`,`avg_diastolic`,`normal_times`,`high_normal_times`,`mild_hypertension_times`,`moderate_hypertension_times`,`severe_hypertension_times`,`high_times`,`low_times`,`sync_status`,`modified_timestamp`,`updated`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
        }
    }

    public class b extends EntityDeleteOrUpdateAdapter<DBBloodPressureStat> {
        public b() {
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull SQLiteStatement sQLiteStatement, DBBloodPressureStat dBBloodPressureStat) {
            if (dBBloodPressureStat.getSsoid() == null) {
                sQLiteStatement.mo4746bindNull(1);
            } else {
                sQLiteStatement.mo4747bindText(1, dBBloodPressureStat.getSsoid());
            }
            sQLiteStatement.mo4745bindLong(2, dBBloodPressureStat.getDate());
            sQLiteStatement.mo4745bindLong(3, dBBloodPressureStat.getBpType());
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        @NonNull
        public String createQuery() {
            return "DELETE FROM `DBBloodPressureStat` WHERE `ssoid` = ? AND `date` = ? AND `bp_type` = ?";
        }
    }

    public class c extends EntityDeleteOrUpdateAdapter<DBBloodPressureStat> {
        public c() {
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull SQLiteStatement sQLiteStatement, DBBloodPressureStat dBBloodPressureStat) {
            if (dBBloodPressureStat.getSsoid() == null) {
                sQLiteStatement.mo4746bindNull(1);
            } else {
                sQLiteStatement.mo4747bindText(1, dBBloodPressureStat.getSsoid());
            }
            sQLiteStatement.mo4745bindLong(2, dBBloodPressureStat.getDate());
            sQLiteStatement.mo4745bindLong(3, dBBloodPressureStat.getBpType());
            sQLiteStatement.mo4745bindLong(4, dBBloodPressureStat.getMaxSystolic());
            sQLiteStatement.mo4745bindLong(5, dBBloodPressureStat.getMinSystolic());
            sQLiteStatement.mo4745bindLong(6, dBBloodPressureStat.getAvgSystolic());
            sQLiteStatement.mo4745bindLong(7, dBBloodPressureStat.getMaxDiastolic());
            sQLiteStatement.mo4745bindLong(8, dBBloodPressureStat.getMinDiastolic());
            sQLiteStatement.mo4745bindLong(9, dBBloodPressureStat.getAvgDiastolic());
            sQLiteStatement.mo4745bindLong(10, dBBloodPressureStat.getNormalTimes());
            sQLiteStatement.mo4745bindLong(11, dBBloodPressureStat.getHighNormalTimes());
            sQLiteStatement.mo4745bindLong(12, dBBloodPressureStat.getMildHypertensionTimes());
            sQLiteStatement.mo4745bindLong(13, dBBloodPressureStat.getModerateHypertensionTimes());
            sQLiteStatement.mo4745bindLong(14, dBBloodPressureStat.getSevereHypertensionTimes());
            sQLiteStatement.mo4745bindLong(15, dBBloodPressureStat.getHighTimes());
            sQLiteStatement.mo4745bindLong(16, dBBloodPressureStat.getLowTimes());
            sQLiteStatement.mo4745bindLong(17, dBBloodPressureStat.getSyncStatus());
            sQLiteStatement.mo4745bindLong(18, dBBloodPressureStat.getModifiedTimestamp());
            sQLiteStatement.mo4745bindLong(19, dBBloodPressureStat.getUpdated());
            if (dBBloodPressureStat.getSsoid() == null) {
                sQLiteStatement.mo4746bindNull(20);
            } else {
                sQLiteStatement.mo4747bindText(20, dBBloodPressureStat.getSsoid());
            }
            sQLiteStatement.mo4745bindLong(21, dBBloodPressureStat.getDate());
            sQLiteStatement.mo4745bindLong(22, dBBloodPressureStat.getBpType());
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        @NonNull
        public String createQuery() {
            return "UPDATE OR ABORT `DBBloodPressureStat` SET `ssoid` = ?,`date` = ?,`bp_type` = ?,`max_systolic` = ?,`min_systolic` = ?,`avg_systolic` = ?,`max_diastolic` = ?,`min_diastolic` = ?,`avg_diastolic` = ?,`normal_times` = ?,`high_normal_times` = ?,`mild_hypertension_times` = ?,`moderate_hypertension_times` = ?,`severe_hypertension_times` = ?,`high_times` = ?,`low_times` = ?,`sync_status` = ?,`modified_timestamp` = ?,`updated` = ? WHERE `ssoid` = ? AND `date` = ? AND `bp_type` = ?";
        }
    }

    public vu1(@NonNull RoomDatabase roomDatabase) {
        this.a = roomDatabase;
    }

    public static /* synthetic */ List d(String str, int i, int i2, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select * from DBBloodPressureStat where ssoid = ? and date between ? and ?");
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
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.BloodPressure.BP_TYPE);
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.BloodPressure.MAX_SYSTOLIC);
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.BloodPressure.MIN_SYSTOLIC);
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.BloodPressure.AVG_SYSTOLIC);
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.BloodPressure.MAX_DIASTOLIC);
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.BloodPressure.MIN_DIASTOLIC);
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.BloodPressure.AVG_DIASTOLIC);
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.BloodPressure.NORMAL_TIMES);
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.BloodPressure.HIGH_NORMAL_TIMES);
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.BloodPressure.MILD_HYPERTENSION_TIMES);
            int columnIndexOrThrow13 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.BloodPressure.MODERATE_HYPERTENSION_TIMES);
            int columnIndexOrThrow14 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.BloodPressure.SEVERE_HYPERTENSION_TIMES);
            int columnIndexOrThrow15 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.BloodPressure.HIGH_TIMES);
            int columnIndexOrThrow16 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.BloodPressure.LOW_TIMES);
            int columnIndexOrThrow17 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sync_status");
            int columnIndexOrThrow18 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "modified_timestamp");
            int columnIndexOrThrow19 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "updated");
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                ArrayList arrayList2 = arrayList;
                DBBloodPressureStat dBBloodPressureStat = new DBBloodPressureStat();
                int i3 = columnIndexOrThrow;
                dBBloodPressureStat.setSsoid(sQLiteStatementPrepare.isNull(columnIndexOrThrow) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow));
                int i4 = columnIndexOrThrow13;
                int i5 = columnIndexOrThrow14;
                dBBloodPressureStat.setDate((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow2));
                dBBloodPressureStat.setBpType((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow3));
                dBBloodPressureStat.setMaxSystolic((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow4));
                dBBloodPressureStat.setMinSystolic((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow5));
                dBBloodPressureStat.setAvgSystolic((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow6));
                dBBloodPressureStat.setMaxDiastolic((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow7));
                dBBloodPressureStat.setMinDiastolic((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow8));
                dBBloodPressureStat.setAvgDiastolic((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow9));
                dBBloodPressureStat.setNormalTimes((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow10));
                dBBloodPressureStat.setHighNormalTimes((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow11));
                dBBloodPressureStat.setMildHypertensionTimes((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow12));
                dBBloodPressureStat.setModerateHypertensionTimes((int) sQLiteStatementPrepare.getLong(i4));
                int i6 = columnIndexOrThrow2;
                int i7 = columnIndexOrThrow3;
                dBBloodPressureStat.setSevereHypertensionTimes((int) sQLiteStatementPrepare.getLong(i5));
                int i8 = columnIndexOrThrow15;
                int i9 = columnIndexOrThrow4;
                dBBloodPressureStat.setHighTimes((int) sQLiteStatementPrepare.getLong(i8));
                int i10 = columnIndexOrThrow16;
                int i11 = columnIndexOrThrow5;
                dBBloodPressureStat.setLowTimes((int) sQLiteStatementPrepare.getLong(i10));
                int i12 = columnIndexOrThrow17;
                dBBloodPressureStat.setSyncStatus((int) sQLiteStatementPrepare.getLong(i12));
                int i13 = columnIndexOrThrow18;
                dBBloodPressureStat.setModifiedTimestamp(sQLiteStatementPrepare.getLong(i13));
                int i14 = columnIndexOrThrow19;
                dBBloodPressureStat.setUpdated((int) sQLiteStatementPrepare.getLong(i14));
                arrayList2.add(dBBloodPressureStat);
                columnIndexOrThrow5 = i11;
                columnIndexOrThrow16 = i10;
                columnIndexOrThrow17 = i12;
                columnIndexOrThrow18 = i13;
                arrayList = arrayList2;
                columnIndexOrThrow2 = i6;
                columnIndexOrThrow4 = i9;
                columnIndexOrThrow14 = i5;
                columnIndexOrThrow15 = i8;
                columnIndexOrThrow13 = i4;
                columnIndexOrThrow19 = i14;
                columnIndexOrThrow3 = i7;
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

    public static /* synthetic */ Integer p(String str, int i, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select min(date) from DBBloodPressureStat where ssoid = ? and date >= ?");
        try {
            if (str == null) {
                sQLiteStatementPrepare.mo4746bindNull(1);
            } else {
                sQLiteStatementPrepare.mo4747bindText(1, str);
            }
            sQLiteStatementPrepare.mo4745bindLong(2, i);
            Integer numValueOf = Integer.valueOf(sQLiteStatementPrepare.step() ? (int) sQLiteStatementPrepare.getLong(0) : 0);
            sQLiteStatementPrepare.close();
            return numValueOf;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static /* synthetic */ Integer q(String str, int i, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select MAX(date) from DBBloodPressureStat where ssoid = ? and date <= ?");
        try {
            if (str == null) {
                sQLiteStatementPrepare.mo4746bindNull(1);
            } else {
                sQLiteStatementPrepare.mo4747bindText(1, str);
            }
            sQLiteStatementPrepare.mo4745bindLong(2, i);
            Integer numValueOf = Integer.valueOf(sQLiteStatementPrepare.step() ? (int) sQLiteStatementPrepare.getLong(0) : 0);
            sQLiteStatementPrepare.close();
            return numValueOf;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static /* synthetic */ Long r(String str, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select MAX(modified_Timestamp) from DBBloodPressureStat where ssoid = ?");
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

    public static /* synthetic */ List s(String str, String str2, List list, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare(str);
        try {
            if (str2 == null) {
                sQLiteStatementPrepare.mo4746bindNull(1);
            } else {
                sQLiteStatementPrepare.mo4747bindText(1, str2);
            }
            int i = 2;
            if (list == null) {
                sQLiteStatementPrepare.mo4746bindNull(2);
            } else {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    if (((Integer) it.next()) == null) {
                        sQLiteStatementPrepare.mo4746bindNull(i);
                    } else {
                        sQLiteStatementPrepare.mo4745bindLong(i, r3.intValue());
                    }
                    i++;
                }
            }
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "ssoid");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "date");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.BloodPressure.BP_TYPE);
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.BloodPressure.MAX_SYSTOLIC);
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.BloodPressure.MIN_SYSTOLIC);
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.BloodPressure.AVG_SYSTOLIC);
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.BloodPressure.MAX_DIASTOLIC);
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.BloodPressure.MIN_DIASTOLIC);
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.BloodPressure.AVG_DIASTOLIC);
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.BloodPressure.NORMAL_TIMES);
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.BloodPressure.HIGH_NORMAL_TIMES);
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.BloodPressure.MILD_HYPERTENSION_TIMES);
            int columnIndexOrThrow13 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.BloodPressure.MODERATE_HYPERTENSION_TIMES);
            int columnIndexOrThrow14 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.BloodPressure.SEVERE_HYPERTENSION_TIMES);
            int columnIndexOrThrow15 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.BloodPressure.HIGH_TIMES);
            int columnIndexOrThrow16 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.BloodPressure.LOW_TIMES);
            int columnIndexOrThrow17 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sync_status");
            int columnIndexOrThrow18 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "modified_timestamp");
            int columnIndexOrThrow19 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "updated");
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                ArrayList arrayList2 = arrayList;
                DBBloodPressureStat dBBloodPressureStat = new DBBloodPressureStat();
                int i2 = columnIndexOrThrow;
                dBBloodPressureStat.setSsoid(sQLiteStatementPrepare.isNull(columnIndexOrThrow) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow));
                int i3 = columnIndexOrThrow13;
                int i4 = columnIndexOrThrow14;
                dBBloodPressureStat.setDate((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow2));
                dBBloodPressureStat.setBpType((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow3));
                dBBloodPressureStat.setMaxSystolic((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow4));
                dBBloodPressureStat.setMinSystolic((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow5));
                dBBloodPressureStat.setAvgSystolic((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow6));
                dBBloodPressureStat.setMaxDiastolic((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow7));
                dBBloodPressureStat.setMinDiastolic((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow8));
                dBBloodPressureStat.setAvgDiastolic((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow9));
                dBBloodPressureStat.setNormalTimes((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow10));
                dBBloodPressureStat.setHighNormalTimes((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow11));
                dBBloodPressureStat.setMildHypertensionTimes((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow12));
                dBBloodPressureStat.setModerateHypertensionTimes((int) sQLiteStatementPrepare.getLong(i3));
                int i5 = columnIndexOrThrow2;
                int i6 = columnIndexOrThrow3;
                dBBloodPressureStat.setSevereHypertensionTimes((int) sQLiteStatementPrepare.getLong(i4));
                int i7 = columnIndexOrThrow15;
                int i8 = columnIndexOrThrow4;
                dBBloodPressureStat.setHighTimes((int) sQLiteStatementPrepare.getLong(i7));
                int i9 = columnIndexOrThrow16;
                int i10 = columnIndexOrThrow5;
                dBBloodPressureStat.setLowTimes((int) sQLiteStatementPrepare.getLong(i9));
                int i11 = columnIndexOrThrow17;
                dBBloodPressureStat.setSyncStatus((int) sQLiteStatementPrepare.getLong(i11));
                int i12 = columnIndexOrThrow18;
                dBBloodPressureStat.setModifiedTimestamp(sQLiteStatementPrepare.getLong(i12));
                int i13 = columnIndexOrThrow19;
                dBBloodPressureStat.setUpdated((int) sQLiteStatementPrepare.getLong(i13));
                arrayList2.add(dBBloodPressureStat);
                columnIndexOrThrow5 = i10;
                columnIndexOrThrow16 = i9;
                columnIndexOrThrow17 = i11;
                columnIndexOrThrow18 = i12;
                arrayList = arrayList2;
                columnIndexOrThrow2 = i5;
                columnIndexOrThrow4 = i8;
                columnIndexOrThrow14 = i4;
                columnIndexOrThrow15 = i7;
                columnIndexOrThrow13 = i3;
                columnIndexOrThrow19 = i13;
                columnIndexOrThrow3 = i6;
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

    public static /* synthetic */ DBBloodPressureStat t(String str, int i, int i2, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select * from DBBloodPressureStat where ssoid = ? and date = ? and bp_type = ?");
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
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.BloodPressure.BP_TYPE);
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.BloodPressure.MAX_SYSTOLIC);
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.BloodPressure.MIN_SYSTOLIC);
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.BloodPressure.AVG_SYSTOLIC);
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.BloodPressure.MAX_DIASTOLIC);
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.BloodPressure.MIN_DIASTOLIC);
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.BloodPressure.AVG_DIASTOLIC);
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.BloodPressure.NORMAL_TIMES);
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.BloodPressure.HIGH_NORMAL_TIMES);
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.BloodPressure.MILD_HYPERTENSION_TIMES);
            int columnIndexOrThrow13 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.BloodPressure.MODERATE_HYPERTENSION_TIMES);
            int columnIndexOrThrow14 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.BloodPressure.SEVERE_HYPERTENSION_TIMES);
            int columnIndexOrThrow15 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.BloodPressure.HIGH_TIMES);
            int columnIndexOrThrow16 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.BloodPressure.LOW_TIMES);
            int columnIndexOrThrow17 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sync_status");
            int columnIndexOrThrow18 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "modified_timestamp");
            int columnIndexOrThrow19 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "updated");
            DBBloodPressureStat dBBloodPressureStat = null;
            if (sQLiteStatementPrepare.step()) {
                DBBloodPressureStat dBBloodPressureStat2 = new DBBloodPressureStat();
                dBBloodPressureStat2.setSsoid(sQLiteStatementPrepare.isNull(columnIndexOrThrow) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow));
                dBBloodPressureStat2.setDate((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow2));
                dBBloodPressureStat2.setBpType((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow3));
                dBBloodPressureStat2.setMaxSystolic((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow4));
                dBBloodPressureStat2.setMinSystolic((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow5));
                dBBloodPressureStat2.setAvgSystolic((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow6));
                dBBloodPressureStat2.setMaxDiastolic((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow7));
                dBBloodPressureStat2.setMinDiastolic((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow8));
                dBBloodPressureStat2.setAvgDiastolic((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow9));
                dBBloodPressureStat2.setNormalTimes((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow10));
                dBBloodPressureStat2.setHighNormalTimes((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow11));
                dBBloodPressureStat2.setMildHypertensionTimes((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow12));
                dBBloodPressureStat2.setModerateHypertensionTimes((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow13));
                dBBloodPressureStat2.setSevereHypertensionTimes((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow14));
                dBBloodPressureStat2.setHighTimes((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow15));
                dBBloodPressureStat2.setLowTimes((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow16));
                dBBloodPressureStat2.setSyncStatus((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow17));
                dBBloodPressureStat2.setModifiedTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow18));
                dBBloodPressureStat2.setUpdated((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow19));
                dBBloodPressureStat = dBBloodPressureStat2;
            }
            sQLiteStatementPrepare.close();
            return dBBloodPressureStat;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static /* synthetic */ List u(String str, int i, int i2, int i3, int i4, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select '' as ssoid, date, bp_type, max_systolic, min_systolic, avg_systolic, max_diastolic, min_diastolic, avg_diastolic, normal_times, high_normal_times, mild_hypertension_times, moderate_hypertension_times, severe_hypertension_times, high_times, low_times, sync_status, modified_timestamp, updated from DBBloodPressureStat where ssoid = ? and (sync_status = 0 or updated = 1) and date between ? and ?  order by case when ? = 1 then date end desc, case when ? = 0 then date end asc limit ?");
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
                DBBloodPressureStat dBBloodPressureStat = new DBBloodPressureStat();
                dBBloodPressureStat.setSsoid(sQLiteStatementPrepare.isNull(0) ? null : sQLiteStatementPrepare.getText(0));
                dBBloodPressureStat.setDate((int) sQLiteStatementPrepare.getLong(1));
                dBBloodPressureStat.setBpType((int) sQLiteStatementPrepare.getLong(2));
                dBBloodPressureStat.setMaxSystolic((int) sQLiteStatementPrepare.getLong(3));
                dBBloodPressureStat.setMinSystolic((int) sQLiteStatementPrepare.getLong(4));
                dBBloodPressureStat.setAvgSystolic((int) sQLiteStatementPrepare.getLong(5));
                dBBloodPressureStat.setMaxDiastolic((int) sQLiteStatementPrepare.getLong(6));
                dBBloodPressureStat.setMinDiastolic((int) sQLiteStatementPrepare.getLong(7));
                dBBloodPressureStat.setAvgDiastolic((int) sQLiteStatementPrepare.getLong(8));
                dBBloodPressureStat.setNormalTimes((int) sQLiteStatementPrepare.getLong(9));
                dBBloodPressureStat.setHighNormalTimes((int) sQLiteStatementPrepare.getLong(10));
                dBBloodPressureStat.setMildHypertensionTimes((int) sQLiteStatementPrepare.getLong(11));
                dBBloodPressureStat.setModerateHypertensionTimes((int) sQLiteStatementPrepare.getLong(12));
                dBBloodPressureStat.setSevereHypertensionTimes((int) sQLiteStatementPrepare.getLong(13));
                dBBloodPressureStat.setHighTimes((int) sQLiteStatementPrepare.getLong(14));
                dBBloodPressureStat.setLowTimes((int) sQLiteStatementPrepare.getLong(15));
                dBBloodPressureStat.setSyncStatus((int) sQLiteStatementPrepare.getLong(16));
                dBBloodPressureStat.setModifiedTimestamp(sQLiteStatementPrepare.getLong(17));
                dBBloodPressureStat.setUpdated((int) sQLiteStatementPrepare.getLong(18));
                arrayList.add(dBBloodPressureStat);
            }
            sQLiteStatementPrepare.close();
            return arrayList;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    @NonNull
    public static List<Class<?>> x() {
        return Collections.EMPTY_LIST;
    }

    public final /* synthetic */ Integer A(DBBloodPressureStat dBBloodPressureStat, SQLiteConnection sQLiteConnection) {
        return Integer.valueOf(this.d.handle(sQLiteConnection, dBBloodPressureStat));
    }

    public final /* synthetic */ Integer B(List list, SQLiteConnection sQLiteConnection) {
        return Integer.valueOf(this.d.handleMultiple(sQLiteConnection, list));
    }

    @Override // com.oplus.aiunit.vision.ju1
    public int b(final List<DBBloodPressureStat> list) {
        return ((Integer) DBUtil.performBlocking(this.a, false, true, new Function1() { // from class: com.oplus.aiunit.vision.uu1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.i.B(list, (SQLiteConnection) obj);
            }
        })).intValue();
    }

    @Override // com.oplus.aiunit.vision.ju1
    public long c(final String str) {
        return ((Long) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.lu1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return vu1.r(str, (SQLiteConnection) obj);
            }
        })).longValue();
    }

    @Override // com.oplus.aiunit.vision.ju1
    public List<DBBloodPressureStat> e(final String str, final int i, final int i2) {
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.mu1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return vu1.d(str, i, i2, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.ju1
    public List<DBBloodPressureStat> f(final int i, final int i2, final int i3, final int i4, final String str) {
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.su1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return vu1.u(str, i, i2, i4, i3, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.ju1
    public List<DBBloodPressureStat> h(final List<Integer> list, final String str) {
        StringBuilder sb = new StringBuilder();
        sb.append("select * from DBBloodPressureStat where ssoid = ");
        sb.append("?");
        sb.append(" and date in (");
        StringUtil.appendPlaceholders(sb, list == null ? 1 : list.size());
        sb.append(") and (sync_status = 0 or updated = 1)");
        final String string = sb.toString();
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.tu1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return vu1.s(string, str, list, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.ju1
    public int i(final String str, final int i) {
        return ((Integer) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.ru1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return vu1.p(str, i, (SQLiteConnection) obj);
            }
        })).intValue();
    }

    @Override // com.oplus.aiunit.vision.ju1
    public DBBloodPressureStat j(final String str, final int i, final int i2) {
        return (DBBloodPressureStat) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.pu1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return vu1.t(str, i, i2, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.ju1
    public int k(final String str, final int i) {
        return ((Integer) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.nu1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return vu1.q(str, i, (SQLiteConnection) obj);
            }
        })).intValue();
    }

    @Override // com.oplus.aiunit.vision.ju1
    public int l(final DBBloodPressureStat dBBloodPressureStat) {
        return ((Integer) DBUtil.performBlocking(this.a, false, true, new Function1() { // from class: com.oplus.aiunit.vision.qu1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.i.A(dBBloodPressureStat, (SQLiteConnection) obj);
            }
        })).intValue();
    }

    @Override // com.oplus.aiunit.vision.ju1
    public List<DBBloodPressureStat> m(SupportSQLiteQuery supportSQLiteQuery) {
        final RoomRawQuery roomRawQuery = RoomSQLiteQuery.copyFrom(supportSQLiteQuery).toRoomRawQuery();
        final String sql = roomRawQuery.getSql();
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.ku1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.i.y(sql, roomRawQuery, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.ju1
    public Long n(final DBBloodPressureStat dBBloodPressureStat) {
        return (Long) DBUtil.performBlocking(this.a, false, true, new Function1() { // from class: com.oplus.aiunit.vision.ou1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.i.z(dBBloodPressureStat, (SQLiteConnection) obj);
            }
        });
    }

    public final DBBloodPressureStat w(@NonNull SQLiteStatement sQLiteStatement) {
        int columnIndex = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "ssoid");
        int columnIndex2 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "date");
        int columnIndex3 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, DBTableConstants.BloodPressure.BP_TYPE);
        int columnIndex4 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, DBTableConstants.BloodPressure.MAX_SYSTOLIC);
        int columnIndex5 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, DBTableConstants.BloodPressure.MIN_SYSTOLIC);
        int columnIndex6 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, DBTableConstants.BloodPressure.AVG_SYSTOLIC);
        int columnIndex7 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, DBTableConstants.BloodPressure.MAX_DIASTOLIC);
        int columnIndex8 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, DBTableConstants.BloodPressure.MIN_DIASTOLIC);
        int columnIndex9 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, DBTableConstants.BloodPressure.AVG_DIASTOLIC);
        int columnIndex10 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, DBTableConstants.BloodPressure.NORMAL_TIMES);
        int columnIndex11 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, DBTableConstants.BloodPressure.HIGH_NORMAL_TIMES);
        int columnIndex12 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, DBTableConstants.BloodPressure.MILD_HYPERTENSION_TIMES);
        int columnIndex13 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, DBTableConstants.BloodPressure.MODERATE_HYPERTENSION_TIMES);
        int columnIndex14 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, DBTableConstants.BloodPressure.SEVERE_HYPERTENSION_TIMES);
        int columnIndex15 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, DBTableConstants.BloodPressure.HIGH_TIMES);
        int columnIndex16 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, DBTableConstants.BloodPressure.LOW_TIMES);
        int columnIndex17 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "sync_status");
        int columnIndex18 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "modified_timestamp");
        int columnIndex19 = SQLiteStatementUtil.getColumnIndex(sQLiteStatement, "updated");
        DBBloodPressureStat dBBloodPressureStat = new DBBloodPressureStat();
        if (columnIndex != -1) {
            dBBloodPressureStat.setSsoid(sQLiteStatement.isNull(columnIndex) ? null : sQLiteStatement.getText(columnIndex));
        }
        if (columnIndex2 != -1) {
            dBBloodPressureStat.setDate((int) sQLiteStatement.getLong(columnIndex2));
        }
        if (columnIndex3 != -1) {
            dBBloodPressureStat.setBpType((int) sQLiteStatement.getLong(columnIndex3));
        }
        if (columnIndex4 != -1) {
            dBBloodPressureStat.setMaxSystolic((int) sQLiteStatement.getLong(columnIndex4));
        }
        if (columnIndex5 != -1) {
            dBBloodPressureStat.setMinSystolic((int) sQLiteStatement.getLong(columnIndex5));
        }
        if (columnIndex6 != -1) {
            dBBloodPressureStat.setAvgSystolic((int) sQLiteStatement.getLong(columnIndex6));
        }
        if (columnIndex7 != -1) {
            dBBloodPressureStat.setMaxDiastolic((int) sQLiteStatement.getLong(columnIndex7));
        }
        if (columnIndex8 != -1) {
            dBBloodPressureStat.setMinDiastolic((int) sQLiteStatement.getLong(columnIndex8));
        }
        if (columnIndex9 != -1) {
            dBBloodPressureStat.setAvgDiastolic((int) sQLiteStatement.getLong(columnIndex9));
        }
        if (columnIndex10 != -1) {
            dBBloodPressureStat.setNormalTimes((int) sQLiteStatement.getLong(columnIndex10));
        }
        if (columnIndex11 != -1) {
            dBBloodPressureStat.setHighNormalTimes((int) sQLiteStatement.getLong(columnIndex11));
        }
        if (columnIndex12 != -1) {
            dBBloodPressureStat.setMildHypertensionTimes((int) sQLiteStatement.getLong(columnIndex12));
        }
        if (columnIndex13 != -1) {
            dBBloodPressureStat.setModerateHypertensionTimes((int) sQLiteStatement.getLong(columnIndex13));
        }
        if (columnIndex14 != -1) {
            dBBloodPressureStat.setSevereHypertensionTimes((int) sQLiteStatement.getLong(columnIndex14));
        }
        if (columnIndex15 != -1) {
            dBBloodPressureStat.setHighTimes((int) sQLiteStatement.getLong(columnIndex15));
        }
        if (columnIndex16 != -1) {
            dBBloodPressureStat.setLowTimes((int) sQLiteStatement.getLong(columnIndex16));
        }
        if (columnIndex17 != -1) {
            dBBloodPressureStat.setSyncStatus((int) sQLiteStatement.getLong(columnIndex17));
        }
        if (columnIndex18 != -1) {
            dBBloodPressureStat.setModifiedTimestamp(sQLiteStatement.getLong(columnIndex18));
        }
        if (columnIndex19 != -1) {
            dBBloodPressureStat.setUpdated((int) sQLiteStatement.getLong(columnIndex19));
        }
        return dBBloodPressureStat;
    }

    public final /* synthetic */ List y(String str, RoomRawQuery roomRawQuery, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare(str);
        try {
            roomRawQuery.getBindingFunction().invoke(sQLiteStatementPrepare);
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                arrayList.add(w(sQLiteStatementPrepare));
            }
            return arrayList;
        } finally {
            sQLiteStatementPrepare.close();
        }
    }

    public final /* synthetic */ Long z(DBBloodPressureStat dBBloodPressureStat, SQLiteConnection sQLiteConnection) {
        return Long.valueOf(this.b.insertAndReturnId(sQLiteConnection, dBBloodPressureStat));
    }
}
