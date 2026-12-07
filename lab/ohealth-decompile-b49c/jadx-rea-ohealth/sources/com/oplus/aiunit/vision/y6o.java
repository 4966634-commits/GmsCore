package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;
import androidx.room.EntityDeleteOrUpdateAdapter;
import androidx.room.EntityInsertAdapter;
import androidx.room.RoomDatabase;
import androidx.room.util.DBUtil;
import androidx.room.util.SQLiteStatementUtil;
import androidx.sqlite.SQLiteConnection;
import androidx.sqlite.SQLiteStatement;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import com.heytap.databaseengineservice.db.table.DBUserInfo;
import com.oplus.accountsdk.open.core.web.executor.AcOpenGetTokenExecutor;
import java.util.Collections;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* loaded from: classes8.dex */
public final class y6o implements u6o {
    public final RoomDatabase a;
    public final EntityInsertAdapter<DBUserInfo> b = new a();
    public final EntityDeleteOrUpdateAdapter<DBUserInfo> c = new b();
    public final EntityDeleteOrUpdateAdapter<DBUserInfo> d = new c();

    public class a extends EntityInsertAdapter<DBUserInfo> {
        public a() {
        }

        @Override // androidx.room.EntityInsertAdapter
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull SQLiteStatement sQLiteStatement, DBUserInfo dBUserInfo) {
            sQLiteStatement.mo4745bindLong(1, dBUserInfo.getUserInfoId());
            if (dBUserInfo.getSsoid() == null) {
                sQLiteStatement.mo4746bindNull(2);
            } else {
                sQLiteStatement.mo4747bindText(2, dBUserInfo.getSsoid());
            }
            if (dBUserInfo.getUserId() == null) {
                sQLiteStatement.mo4746bindNull(3);
            } else {
                sQLiteStatement.mo4747bindText(3, dBUserInfo.getUserId());
            }
            if (dBUserInfo.getUserName() == null) {
                sQLiteStatement.mo4746bindNull(4);
            } else {
                sQLiteStatement.mo4747bindText(4, dBUserInfo.getUserName());
            }
            if (dBUserInfo.getAccountName() == null) {
                sQLiteStatement.mo4746bindNull(5);
            } else {
                sQLiteStatement.mo4747bindText(5, dBUserInfo.getAccountName());
            }
            sQLiteStatement.mo4745bindLong(6, dBUserInfo.isUserNameNeedModify() ? 1L : 0L);
            if (dBUserInfo.getCountry() == null) {
                sQLiteStatement.mo4746bindNull(7);
            } else {
                sQLiteStatement.mo4747bindText(7, dBUserInfo.getCountry());
            }
            if (dBUserInfo.getStatus() == null) {
                sQLiteStatement.mo4746bindNull(8);
            } else {
                sQLiteStatement.mo4747bindText(8, dBUserInfo.getStatus());
            }
            if (dBUserInfo.getBirthday() == null) {
                sQLiteStatement.mo4746bindNull(9);
            } else {
                sQLiteStatement.mo4747bindText(9, dBUserInfo.getBirthday());
            }
            if (dBUserInfo.getSex() == null) {
                sQLiteStatement.mo4746bindNull(10);
            } else {
                sQLiteStatement.mo4747bindText(10, dBUserInfo.getSex());
            }
            sQLiteStatement.mo4745bindLong(11, dBUserInfo.isUploadAvatar() ? 1L : 0L);
            if (dBUserInfo.getAvatar() == null) {
                sQLiteStatement.mo4746bindNull(12);
            } else {
                sQLiteStatement.mo4747bindText(12, dBUserInfo.getAvatar());
            }
            if (dBUserInfo.getHeight() == null) {
                sQLiteStatement.mo4746bindNull(13);
            } else {
                sQLiteStatement.mo4747bindText(13, dBUserInfo.getHeight());
            }
            if (dBUserInfo.getWeight() == null) {
                sQLiteStatement.mo4746bindNull(14);
            } else {
                sQLiteStatement.mo4747bindText(14, dBUserInfo.getWeight());
            }
            sQLiteStatement.mo4745bindLong(15, dBUserInfo.getCreateTime());
            sQLiteStatement.mo4745bindLong(16, dBUserInfo.getSyncStatus());
            sQLiteStatement.mo4745bindLong(17, dBUserInfo.getModifiedTime());
            sQLiteStatement.mo4745bindLong(18, dBUserInfo.getGuideStatus());
            sQLiteStatement.mo4745bindLong(19, dBUserInfo.getAge());
            sQLiteStatement.mo4745bindLong(20, dBUserInfo.getBloodPressureType());
        }

        @Override // androidx.room.EntityInsertAdapter
        @NonNull
        public String createQuery() {
            return "INSERT OR REPLACE INTO `DBUserInfo` (`_id`,`ssoid`,`user_id`,`user_name`,`account_name`,`user_name_need_modify`,`country`,`status`,`birthday`,`sex`,`upload_avatar`,`avatar`,`height`,`weight`,`create_time`,`sync_status`,`modified_time`,`guide_status`,`age`,`bloodPressureType`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
        }
    }

    public class b extends EntityDeleteOrUpdateAdapter<DBUserInfo> {
        public b() {
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull SQLiteStatement sQLiteStatement, DBUserInfo dBUserInfo) {
            sQLiteStatement.mo4745bindLong(1, dBUserInfo.getUserInfoId());
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        @NonNull
        public String createQuery() {
            return "DELETE FROM `DBUserInfo` WHERE `_id` = ?";
        }
    }

    public class c extends EntityDeleteOrUpdateAdapter<DBUserInfo> {
        public c() {
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull SQLiteStatement sQLiteStatement, DBUserInfo dBUserInfo) {
            sQLiteStatement.mo4745bindLong(1, dBUserInfo.getUserInfoId());
            if (dBUserInfo.getSsoid() == null) {
                sQLiteStatement.mo4746bindNull(2);
            } else {
                sQLiteStatement.mo4747bindText(2, dBUserInfo.getSsoid());
            }
            if (dBUserInfo.getUserId() == null) {
                sQLiteStatement.mo4746bindNull(3);
            } else {
                sQLiteStatement.mo4747bindText(3, dBUserInfo.getUserId());
            }
            if (dBUserInfo.getUserName() == null) {
                sQLiteStatement.mo4746bindNull(4);
            } else {
                sQLiteStatement.mo4747bindText(4, dBUserInfo.getUserName());
            }
            if (dBUserInfo.getAccountName() == null) {
                sQLiteStatement.mo4746bindNull(5);
            } else {
                sQLiteStatement.mo4747bindText(5, dBUserInfo.getAccountName());
            }
            sQLiteStatement.mo4745bindLong(6, dBUserInfo.isUserNameNeedModify() ? 1L : 0L);
            if (dBUserInfo.getCountry() == null) {
                sQLiteStatement.mo4746bindNull(7);
            } else {
                sQLiteStatement.mo4747bindText(7, dBUserInfo.getCountry());
            }
            if (dBUserInfo.getStatus() == null) {
                sQLiteStatement.mo4746bindNull(8);
            } else {
                sQLiteStatement.mo4747bindText(8, dBUserInfo.getStatus());
            }
            if (dBUserInfo.getBirthday() == null) {
                sQLiteStatement.mo4746bindNull(9);
            } else {
                sQLiteStatement.mo4747bindText(9, dBUserInfo.getBirthday());
            }
            if (dBUserInfo.getSex() == null) {
                sQLiteStatement.mo4746bindNull(10);
            } else {
                sQLiteStatement.mo4747bindText(10, dBUserInfo.getSex());
            }
            sQLiteStatement.mo4745bindLong(11, dBUserInfo.isUploadAvatar() ? 1L : 0L);
            if (dBUserInfo.getAvatar() == null) {
                sQLiteStatement.mo4746bindNull(12);
            } else {
                sQLiteStatement.mo4747bindText(12, dBUserInfo.getAvatar());
            }
            if (dBUserInfo.getHeight() == null) {
                sQLiteStatement.mo4746bindNull(13);
            } else {
                sQLiteStatement.mo4747bindText(13, dBUserInfo.getHeight());
            }
            if (dBUserInfo.getWeight() == null) {
                sQLiteStatement.mo4746bindNull(14);
            } else {
                sQLiteStatement.mo4747bindText(14, dBUserInfo.getWeight());
            }
            sQLiteStatement.mo4745bindLong(15, dBUserInfo.getCreateTime());
            sQLiteStatement.mo4745bindLong(16, dBUserInfo.getSyncStatus());
            sQLiteStatement.mo4745bindLong(17, dBUserInfo.getModifiedTime());
            sQLiteStatement.mo4745bindLong(18, dBUserInfo.getGuideStatus());
            sQLiteStatement.mo4745bindLong(19, dBUserInfo.getAge());
            sQLiteStatement.mo4745bindLong(20, dBUserInfo.getBloodPressureType());
            sQLiteStatement.mo4745bindLong(21, dBUserInfo.getUserInfoId());
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        @NonNull
        public String createQuery() {
            return "UPDATE OR ABORT `DBUserInfo` SET `_id` = ?,`ssoid` = ?,`user_id` = ?,`user_name` = ?,`account_name` = ?,`user_name_need_modify` = ?,`country` = ?,`status` = ?,`birthday` = ?,`sex` = ?,`upload_avatar` = ?,`avatar` = ?,`height` = ?,`weight` = ?,`create_time` = ?,`sync_status` = ?,`modified_time` = ?,`guide_status` = ?,`age` = ?,`bloodPressureType` = ? WHERE `_id` = ?";
        }
    }

    public y6o(@NonNull RoomDatabase roomDatabase) {
        this.a = roomDatabase;
    }

    public static /* synthetic */ DBUserInfo d(String str, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select * from DBUserInfo where ssoid = ?");
        try {
            if (str == null) {
                sQLiteStatementPrepare.mo4746bindNull(1);
            } else {
                sQLiteStatementPrepare.mo4747bindText(1, str);
            }
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "_id");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "ssoid");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "user_id");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBFamilyMemberInfoTable.USER_NAME);
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "account_name");
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "user_name_need_modify");
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, AcOpenGetTokenExecutor.COUNTRY_KEY);
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "status");
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBFamilyMemberInfoTable.BIRTHDAY);
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBFamilyMemberInfoTable.SEX);
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "upload_avatar");
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBFamilyMemberInfoTable.AVATAR);
            int columnIndexOrThrow13 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBFamilyMemberInfoTable.HEIGHT);
            int columnIndexOrThrow14 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "weight");
            int columnIndexOrThrow15 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "create_time");
            int columnIndexOrThrow16 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sync_status");
            int columnIndexOrThrow17 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "modified_time");
            int columnIndexOrThrow18 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "guide_status");
            int columnIndexOrThrow19 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "age");
            int columnIndexOrThrow20 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "bloodPressureType");
            DBUserInfo dBUserInfo = null;
            if (sQLiteStatementPrepare.step()) {
                DBUserInfo dBUserInfo2 = new DBUserInfo();
                dBUserInfo2.setUserInfoId(sQLiteStatementPrepare.getLong(columnIndexOrThrow));
                dBUserInfo2.setSsoid(sQLiteStatementPrepare.isNull(columnIndexOrThrow2) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow2));
                dBUserInfo2.setUserId(sQLiteStatementPrepare.isNull(columnIndexOrThrow3) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow3));
                dBUserInfo2.setUserName(sQLiteStatementPrepare.isNull(columnIndexOrThrow4) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow4));
                dBUserInfo2.setAccountName(sQLiteStatementPrepare.isNull(columnIndexOrThrow5) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow5));
                dBUserInfo2.setUserNameNeedModify(((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow6)) != 0);
                dBUserInfo2.setCountry(sQLiteStatementPrepare.isNull(columnIndexOrThrow7) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow7));
                dBUserInfo2.setStatus(sQLiteStatementPrepare.isNull(columnIndexOrThrow8) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow8));
                dBUserInfo2.setBirthday(sQLiteStatementPrepare.isNull(columnIndexOrThrow9) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow9));
                dBUserInfo2.setSex(sQLiteStatementPrepare.isNull(columnIndexOrThrow10) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow10));
                dBUserInfo2.setUploadAvatar(((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow11)) != 0);
                dBUserInfo2.setAvatar(sQLiteStatementPrepare.isNull(columnIndexOrThrow12) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow12));
                dBUserInfo2.setHeight(sQLiteStatementPrepare.isNull(columnIndexOrThrow13) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow13));
                dBUserInfo2.setWeight(sQLiteStatementPrepare.isNull(columnIndexOrThrow14) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow14));
                dBUserInfo2.setCreateTime(sQLiteStatementPrepare.getLong(columnIndexOrThrow15));
                dBUserInfo2.setSyncStatus((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow16));
                dBUserInfo2.setModifiedTime(sQLiteStatementPrepare.getLong(columnIndexOrThrow17));
                dBUserInfo2.setGuideStatus((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow18));
                dBUserInfo2.setAge((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow19));
                dBUserInfo2.setBloodPressureType((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow20));
                dBUserInfo = dBUserInfo2;
            }
            sQLiteStatementPrepare.close();
            return dBUserInfo;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    @NonNull
    public static List<Class<?>> f() {
        return Collections.EMPTY_LIST;
    }

    @Override // com.oplus.aiunit.vision.u6o
    public int a(final DBUserInfo dBUserInfo) {
        return ((Integer) DBUtil.performBlocking(this.a, false, true, new Function1() { // from class: com.oplus.aiunit.vision.x6o
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.i.h(dBUserInfo, (SQLiteConnection) obj);
            }
        })).intValue();
    }

    @Override // com.oplus.aiunit.vision.u6o
    public Long b(final DBUserInfo dBUserInfo) {
        return (Long) DBUtil.performBlocking(this.a, false, true, new Function1() { // from class: com.oplus.aiunit.vision.v6o
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.i.g(dBUserInfo, (SQLiteConnection) obj);
            }
        });
    }

    public final /* synthetic */ Long g(DBUserInfo dBUserInfo, SQLiteConnection sQLiteConnection) {
        return Long.valueOf(this.b.insertAndReturnId(sQLiteConnection, dBUserInfo));
    }

    public final /* synthetic */ Integer h(DBUserInfo dBUserInfo, SQLiteConnection sQLiteConnection) {
        return Integer.valueOf(this.d.handle(sQLiteConnection, dBUserInfo));
    }

    @Override // com.oplus.aiunit.vision.u6o
    public DBUserInfo query(final String str) {
        return (DBUserInfo) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.w6o
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return y6o.d(str, (SQLiteConnection) obj);
            }
        });
    }
}
