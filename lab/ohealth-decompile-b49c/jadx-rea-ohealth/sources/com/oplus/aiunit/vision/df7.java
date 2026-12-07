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
import com.heytap.databaseengineservice.db.table.weight.DBFamilyMemberInfo;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* loaded from: classes8.dex */
public final class df7 implements xe7 {
    public final RoomDatabase a;
    public final EntityInsertAdapter<DBFamilyMemberInfo> b = new a();
    public final EntityDeleteOrUpdateAdapter<DBFamilyMemberInfo> c = new b();
    public final EntityDeleteOrUpdateAdapter<DBFamilyMemberInfo> d = new c();

    public class a extends EntityInsertAdapter<DBFamilyMemberInfo> {
        public a() {
        }

        @Override // androidx.room.EntityInsertAdapter
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull SQLiteStatement sQLiteStatement, DBFamilyMemberInfo dBFamilyMemberInfo) {
            if (dBFamilyMemberInfo.getSsoid() == null) {
                sQLiteStatement.mo4746bindNull(1);
            } else {
                sQLiteStatement.mo4747bindText(1, dBFamilyMemberInfo.getSsoid());
            }
            if (dBFamilyMemberInfo.getUserName() == null) {
                sQLiteStatement.mo4746bindNull(2);
            } else {
                sQLiteStatement.mo4747bindText(2, dBFamilyMemberInfo.getUserName());
            }
            sQLiteStatement.mo4745bindLong(3, dBFamilyMemberInfo.getSubAccount());
            if (dBFamilyMemberInfo.getUserTagId() == null) {
                sQLiteStatement.mo4746bindNull(4);
            } else {
                sQLiteStatement.mo4747bindText(4, dBFamilyMemberInfo.getUserTagId());
            }
            sQLiteStatement.mo4745bindLong(5, dBFamilyMemberInfo.getDeleted());
            if (dBFamilyMemberInfo.getSex() == null) {
                sQLiteStatement.mo4746bindNull(6);
            } else {
                sQLiteStatement.mo4747bindText(6, dBFamilyMemberInfo.getSex());
            }
            if (dBFamilyMemberInfo.getHeight() == null) {
                sQLiteStatement.mo4746bindNull(7);
            } else {
                sQLiteStatement.mo4747bindText(7, dBFamilyMemberInfo.getHeight());
            }
            if (dBFamilyMemberInfo.getBirthday() == null) {
                sQLiteStatement.mo4746bindNull(8);
            } else {
                sQLiteStatement.mo4747bindText(8, dBFamilyMemberInfo.getBirthday());
            }
            if (dBFamilyMemberInfo.getAvatar() == null) {
                sQLiteStatement.mo4746bindNull(9);
            } else {
                sQLiteStatement.mo4747bindText(9, dBFamilyMemberInfo.getAvatar());
            }
            sQLiteStatement.mo4745bindLong(10, dBFamilyMemberInfo.getLastWeight());
            sQLiteStatement.mo4745bindLong(11, dBFamilyMemberInfo.getCreateTimestamp());
            sQLiteStatement.mo4745bindLong(12, dBFamilyMemberInfo.getModifiedTimestamp());
        }

        @Override // androidx.room.EntityInsertAdapter
        @NonNull
        public String createQuery() {
            return "INSERT OR REPLACE INTO `DBFamilyMemberInfoTable` (`ssoid`,`user_name`,`sub_account`,`user_tag_id`,`deleted`,`sex`,`height`,`birthday`,`avatar`,`last_weight`,`created_timestamp`,`modified_timestamp`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?)";
        }
    }

    public class b extends EntityDeleteOrUpdateAdapter<DBFamilyMemberInfo> {
        public b() {
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull SQLiteStatement sQLiteStatement, DBFamilyMemberInfo dBFamilyMemberInfo) {
            if (dBFamilyMemberInfo.getSsoid() == null) {
                sQLiteStatement.mo4746bindNull(1);
            } else {
                sQLiteStatement.mo4747bindText(1, dBFamilyMemberInfo.getSsoid());
            }
            if (dBFamilyMemberInfo.getUserTagId() == null) {
                sQLiteStatement.mo4746bindNull(2);
            } else {
                sQLiteStatement.mo4747bindText(2, dBFamilyMemberInfo.getUserTagId());
            }
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        @NonNull
        public String createQuery() {
            return "DELETE FROM `DBFamilyMemberInfoTable` WHERE `ssoid` = ? AND `user_tag_id` = ?";
        }
    }

    public class c extends EntityDeleteOrUpdateAdapter<DBFamilyMemberInfo> {
        public c() {
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull SQLiteStatement sQLiteStatement, DBFamilyMemberInfo dBFamilyMemberInfo) {
            if (dBFamilyMemberInfo.getSsoid() == null) {
                sQLiteStatement.mo4746bindNull(1);
            } else {
                sQLiteStatement.mo4747bindText(1, dBFamilyMemberInfo.getSsoid());
            }
            if (dBFamilyMemberInfo.getUserName() == null) {
                sQLiteStatement.mo4746bindNull(2);
            } else {
                sQLiteStatement.mo4747bindText(2, dBFamilyMemberInfo.getUserName());
            }
            sQLiteStatement.mo4745bindLong(3, dBFamilyMemberInfo.getSubAccount());
            if (dBFamilyMemberInfo.getUserTagId() == null) {
                sQLiteStatement.mo4746bindNull(4);
            } else {
                sQLiteStatement.mo4747bindText(4, dBFamilyMemberInfo.getUserTagId());
            }
            sQLiteStatement.mo4745bindLong(5, dBFamilyMemberInfo.getDeleted());
            if (dBFamilyMemberInfo.getSex() == null) {
                sQLiteStatement.mo4746bindNull(6);
            } else {
                sQLiteStatement.mo4747bindText(6, dBFamilyMemberInfo.getSex());
            }
            if (dBFamilyMemberInfo.getHeight() == null) {
                sQLiteStatement.mo4746bindNull(7);
            } else {
                sQLiteStatement.mo4747bindText(7, dBFamilyMemberInfo.getHeight());
            }
            if (dBFamilyMemberInfo.getBirthday() == null) {
                sQLiteStatement.mo4746bindNull(8);
            } else {
                sQLiteStatement.mo4747bindText(8, dBFamilyMemberInfo.getBirthday());
            }
            if (dBFamilyMemberInfo.getAvatar() == null) {
                sQLiteStatement.mo4746bindNull(9);
            } else {
                sQLiteStatement.mo4747bindText(9, dBFamilyMemberInfo.getAvatar());
            }
            sQLiteStatement.mo4745bindLong(10, dBFamilyMemberInfo.getLastWeight());
            sQLiteStatement.mo4745bindLong(11, dBFamilyMemberInfo.getCreateTimestamp());
            sQLiteStatement.mo4745bindLong(12, dBFamilyMemberInfo.getModifiedTimestamp());
            if (dBFamilyMemberInfo.getSsoid() == null) {
                sQLiteStatement.mo4746bindNull(13);
            } else {
                sQLiteStatement.mo4747bindText(13, dBFamilyMemberInfo.getSsoid());
            }
            if (dBFamilyMemberInfo.getUserTagId() == null) {
                sQLiteStatement.mo4746bindNull(14);
            } else {
                sQLiteStatement.mo4747bindText(14, dBFamilyMemberInfo.getUserTagId());
            }
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        @NonNull
        public String createQuery() {
            return "UPDATE OR ABORT `DBFamilyMemberInfoTable` SET `ssoid` = ?,`user_name` = ?,`sub_account` = ?,`user_tag_id` = ?,`deleted` = ?,`sex` = ?,`height` = ?,`birthday` = ?,`avatar` = ?,`last_weight` = ?,`created_timestamp` = ?,`modified_timestamp` = ? WHERE `ssoid` = ? AND `user_tag_id` = ?";
        }
    }

    public df7(@NonNull RoomDatabase roomDatabase) {
        this.a = roomDatabase;
    }

    public static /* synthetic */ DBFamilyMemberInfo d(String str, String str2, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select * from DBFamilyMemberInfoTable where ssoid = ? and user_tag_id = ? and deleted != 1");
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
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "ssoid");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBFamilyMemberInfoTable.USER_NAME);
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sub_account");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "user_tag_id");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "deleted");
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBFamilyMemberInfoTable.SEX);
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBFamilyMemberInfoTable.HEIGHT);
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBFamilyMemberInfoTable.BIRTHDAY);
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBFamilyMemberInfoTable.AVATAR);
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBFamilyMemberInfoTable.LAST_WEIGHT);
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBFamilyMemberInfoTable.CREATED_TIMESTAMP);
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "modified_timestamp");
            DBFamilyMemberInfo dBFamilyMemberInfo = null;
            String text = null;
            if (sQLiteStatementPrepare.step()) {
                DBFamilyMemberInfo dBFamilyMemberInfo2 = new DBFamilyMemberInfo();
                dBFamilyMemberInfo2.setSsoid(sQLiteStatementPrepare.isNull(columnIndexOrThrow) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow));
                dBFamilyMemberInfo2.setUserName(sQLiteStatementPrepare.isNull(columnIndexOrThrow2) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow2));
                dBFamilyMemberInfo2.setSubAccount((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow3));
                dBFamilyMemberInfo2.setUserTagId(sQLiteStatementPrepare.isNull(columnIndexOrThrow4) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow4));
                dBFamilyMemberInfo2.setDeleted((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow5));
                dBFamilyMemberInfo2.setSex(sQLiteStatementPrepare.isNull(columnIndexOrThrow6) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow6));
                dBFamilyMemberInfo2.setHeight(sQLiteStatementPrepare.isNull(columnIndexOrThrow7) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow7));
                dBFamilyMemberInfo2.setBirthday(sQLiteStatementPrepare.isNull(columnIndexOrThrow8) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow8));
                if (!sQLiteStatementPrepare.isNull(columnIndexOrThrow9)) {
                    text = sQLiteStatementPrepare.getText(columnIndexOrThrow9);
                }
                dBFamilyMemberInfo2.setAvatar(text);
                dBFamilyMemberInfo2.setLastWeight((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow10));
                dBFamilyMemberInfo2.setCreateTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow11));
                dBFamilyMemberInfo2.setModifiedTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow12));
                dBFamilyMemberInfo = dBFamilyMemberInfo2;
            }
            sQLiteStatementPrepare.close();
            return dBFamilyMemberInfo;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static /* synthetic */ List f(String str, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select * from DBFamilyMemberInfoTable where ssoid = ? and deleted != 1 order by created_timestamp asc");
        try {
            if (str == null) {
                sQLiteStatementPrepare.mo4746bindNull(1);
            } else {
                sQLiteStatementPrepare.mo4747bindText(1, str);
            }
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "ssoid");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBFamilyMemberInfoTable.USER_NAME);
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sub_account");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "user_tag_id");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "deleted");
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBFamilyMemberInfoTable.SEX);
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBFamilyMemberInfoTable.HEIGHT);
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBFamilyMemberInfoTable.BIRTHDAY);
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBFamilyMemberInfoTable.AVATAR);
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBFamilyMemberInfoTable.LAST_WEIGHT);
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBFamilyMemberInfoTable.CREATED_TIMESTAMP);
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "modified_timestamp");
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                DBFamilyMemberInfo dBFamilyMemberInfo = new DBFamilyMemberInfo();
                dBFamilyMemberInfo.setSsoid(sQLiteStatementPrepare.isNull(columnIndexOrThrow) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow));
                dBFamilyMemberInfo.setUserName(sQLiteStatementPrepare.isNull(columnIndexOrThrow2) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow2));
                int i = columnIndexOrThrow12;
                ArrayList arrayList2 = arrayList;
                dBFamilyMemberInfo.setSubAccount((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow3));
                dBFamilyMemberInfo.setUserTagId(sQLiteStatementPrepare.isNull(columnIndexOrThrow4) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow4));
                dBFamilyMemberInfo.setDeleted((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow5));
                dBFamilyMemberInfo.setSex(sQLiteStatementPrepare.isNull(columnIndexOrThrow6) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow6));
                dBFamilyMemberInfo.setHeight(sQLiteStatementPrepare.isNull(columnIndexOrThrow7) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow7));
                dBFamilyMemberInfo.setBirthday(sQLiteStatementPrepare.isNull(columnIndexOrThrow8) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow8));
                dBFamilyMemberInfo.setAvatar(sQLiteStatementPrepare.isNull(columnIndexOrThrow9) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow9));
                dBFamilyMemberInfo.setLastWeight((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow10));
                dBFamilyMemberInfo.setCreateTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow11));
                columnIndexOrThrow12 = i;
                int i2 = columnIndexOrThrow2;
                int i3 = columnIndexOrThrow3;
                dBFamilyMemberInfo.setModifiedTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow12));
                arrayList2.add(dBFamilyMemberInfo);
                columnIndexOrThrow3 = i3;
                arrayList = arrayList2;
                columnIndexOrThrow2 = i2;
            }
            ArrayList arrayList3 = arrayList;
            sQLiteStatementPrepare.close();
            return arrayList3;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static /* synthetic */ DBFamilyMemberInfo g(String str, int i, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select * from DBFamilyMemberInfoTable where ssoid = ? and sub_account = ? and deleted != 1");
        try {
            if (str == null) {
                sQLiteStatementPrepare.mo4746bindNull(1);
            } else {
                sQLiteStatementPrepare.mo4747bindText(1, str);
            }
            sQLiteStatementPrepare.mo4745bindLong(2, i);
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "ssoid");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBFamilyMemberInfoTable.USER_NAME);
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sub_account");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "user_tag_id");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "deleted");
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBFamilyMemberInfoTable.SEX);
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBFamilyMemberInfoTable.HEIGHT);
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBFamilyMemberInfoTable.BIRTHDAY);
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBFamilyMemberInfoTable.AVATAR);
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBFamilyMemberInfoTable.LAST_WEIGHT);
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBFamilyMemberInfoTable.CREATED_TIMESTAMP);
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "modified_timestamp");
            DBFamilyMemberInfo dBFamilyMemberInfo = null;
            String text = null;
            if (sQLiteStatementPrepare.step()) {
                DBFamilyMemberInfo dBFamilyMemberInfo2 = new DBFamilyMemberInfo();
                dBFamilyMemberInfo2.setSsoid(sQLiteStatementPrepare.isNull(columnIndexOrThrow) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow));
                dBFamilyMemberInfo2.setUserName(sQLiteStatementPrepare.isNull(columnIndexOrThrow2) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow2));
                dBFamilyMemberInfo2.setSubAccount((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow3));
                dBFamilyMemberInfo2.setUserTagId(sQLiteStatementPrepare.isNull(columnIndexOrThrow4) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow4));
                dBFamilyMemberInfo2.setDeleted((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow5));
                dBFamilyMemberInfo2.setSex(sQLiteStatementPrepare.isNull(columnIndexOrThrow6) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow6));
                dBFamilyMemberInfo2.setHeight(sQLiteStatementPrepare.isNull(columnIndexOrThrow7) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow7));
                dBFamilyMemberInfo2.setBirthday(sQLiteStatementPrepare.isNull(columnIndexOrThrow8) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow8));
                if (!sQLiteStatementPrepare.isNull(columnIndexOrThrow9)) {
                    text = sQLiteStatementPrepare.getText(columnIndexOrThrow9);
                }
                dBFamilyMemberInfo2.setAvatar(text);
                dBFamilyMemberInfo2.setLastWeight((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow10));
                dBFamilyMemberInfo2.setCreateTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow11));
                dBFamilyMemberInfo2.setModifiedTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow12));
                dBFamilyMemberInfo = dBFamilyMemberInfo2;
            }
            sQLiteStatementPrepare.close();
            return dBFamilyMemberInfo;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    @NonNull
    public static List<Class<?>> j() {
        return Collections.EMPTY_LIST;
    }

    @Override // com.oplus.aiunit.vision.xe7
    public List<Long> a(final List<DBFamilyMemberInfo> list) {
        return (List) DBUtil.performBlocking(this.a, false, true, new Function1() { // from class: com.oplus.aiunit.vision.ye7
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.i.l(list, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.xe7
    public DBFamilyMemberInfo b(final String str, final int i) {
        return (DBFamilyMemberInfo) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.bf7
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return df7.g(str, i, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.xe7
    public Long c(final DBFamilyMemberInfo dBFamilyMemberInfo) {
        return (Long) DBUtil.performBlocking(this.a, false, true, new Function1() { // from class: com.oplus.aiunit.vision.cf7
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.i.k(dBFamilyMemberInfo, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.xe7
    public DBFamilyMemberInfo e(final String str, final String str2) {
        return (DBFamilyMemberInfo) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.af7
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return df7.d(str, str2, (SQLiteConnection) obj);
            }
        });
    }

    public final /* synthetic */ Long k(DBFamilyMemberInfo dBFamilyMemberInfo, SQLiteConnection sQLiteConnection) {
        return Long.valueOf(this.b.insertAndReturnId(sQLiteConnection, dBFamilyMemberInfo));
    }

    public final /* synthetic */ List l(List list, SQLiteConnection sQLiteConnection) {
        return this.b.insertAndReturnIdsList(sQLiteConnection, list);
    }

    @Override // com.oplus.aiunit.vision.xe7
    public List<DBFamilyMemberInfo> query(final String str) {
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.ze7
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return df7.f(str, (SQLiteConnection) obj);
            }
        });
    }
}
