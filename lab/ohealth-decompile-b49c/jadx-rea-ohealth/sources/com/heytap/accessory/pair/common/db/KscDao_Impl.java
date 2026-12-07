package com.heytap.accessory.pair.common.db;

import androidx.annotation.NonNull;
import androidx.room.EntityDeleteOrUpdateAdapter;
import androidx.room.EntityInsertAdapter;
import androidx.room.RoomDatabase;
import androidx.room.util.DBUtil;
import androidx.room.util.SQLiteStatementUtil;
import androidx.sqlite.SQLiteConnection;
import androidx.sqlite.SQLiteStatement;
import com.heytap.accessory.pair.common.db.KscDao_Impl;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* loaded from: classes8.dex */
public final class KscDao_Impl implements KscDao {
    private final RoomDatabase __db;
    private final EntityInsertAdapter<EncryptedKscInfo> __insertAdapterOfEncryptedKscInfo = new EntityInsertAdapter<EncryptedKscInfo>() { // from class: com.heytap.accessory.pair.common.db.KscDao_Impl.1
        @Override // androidx.room.EntityInsertAdapter
        @NonNull
        public String createQuery() {
            return "INSERT OR REPLACE INTO `ksc_info` (`deviceId`,`alias`,`autoId`,`ksc`,`iv`,`date`) VALUES (?,?,nullif(?, 0),?,?,?)";
        }

        @Override // androidx.room.EntityInsertAdapter
        public void bind(@NonNull SQLiteStatement sQLiteStatement, EncryptedKscInfo encryptedKscInfo) {
            String str = encryptedKscInfo.deviceId;
            if (str == null) {
                sQLiteStatement.mo4746bindNull(1);
            } else {
                sQLiteStatement.mo4747bindText(1, str);
            }
            String str2 = encryptedKscInfo.alias;
            if (str2 == null) {
                sQLiteStatement.mo4746bindNull(2);
            } else {
                sQLiteStatement.mo4747bindText(2, str2);
            }
            sQLiteStatement.mo4745bindLong(3, encryptedKscInfo.autoId);
            String str3 = encryptedKscInfo.encryptedKsc;
            if (str3 == null) {
                sQLiteStatement.mo4746bindNull(4);
            } else {
                sQLiteStatement.mo4747bindText(4, str3);
            }
            String str4 = encryptedKscInfo.iv;
            if (str4 == null) {
                sQLiteStatement.mo4746bindNull(5);
            } else {
                sQLiteStatement.mo4747bindText(5, str4);
            }
            sQLiteStatement.mo4745bindLong(6, encryptedKscInfo.date);
        }
    };
    private final EntityDeleteOrUpdateAdapter<EncryptedKscInfo> __updateAdapterOfEncryptedKscInfo = new EntityDeleteOrUpdateAdapter<EncryptedKscInfo>() { // from class: com.heytap.accessory.pair.common.db.KscDao_Impl.2
        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        @NonNull
        public String createQuery() {
            return "UPDATE OR ABORT `ksc_info` SET `deviceId` = ?,`alias` = ?,`autoId` = ?,`ksc` = ?,`iv` = ?,`date` = ? WHERE `autoId` = ?";
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        public void bind(@NonNull SQLiteStatement sQLiteStatement, EncryptedKscInfo encryptedKscInfo) {
            String str = encryptedKscInfo.deviceId;
            if (str == null) {
                sQLiteStatement.mo4746bindNull(1);
            } else {
                sQLiteStatement.mo4747bindText(1, str);
            }
            String str2 = encryptedKscInfo.alias;
            if (str2 == null) {
                sQLiteStatement.mo4746bindNull(2);
            } else {
                sQLiteStatement.mo4747bindText(2, str2);
            }
            sQLiteStatement.mo4745bindLong(3, encryptedKscInfo.autoId);
            String str3 = encryptedKscInfo.encryptedKsc;
            if (str3 == null) {
                sQLiteStatement.mo4746bindNull(4);
            } else {
                sQLiteStatement.mo4747bindText(4, str3);
            }
            String str4 = encryptedKscInfo.iv;
            if (str4 == null) {
                sQLiteStatement.mo4746bindNull(5);
            } else {
                sQLiteStatement.mo4747bindText(5, str4);
            }
            sQLiteStatement.mo4745bindLong(6, encryptedKscInfo.date);
            sQLiteStatement.mo4745bindLong(7, encryptedKscInfo.autoId);
        }
    };

    public KscDao_Impl(@NonNull RoomDatabase roomDatabase) {
        this.__db = roomDatabase;
    }

    public static /* synthetic */ Object a(String str, String str2, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("DELETE FROM ksc_info WHERE deviceId = ? AND alias = ?");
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
            sQLiteStatementPrepare.step();
            sQLiteStatementPrepare.close();
            return null;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static /* synthetic */ List b(SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("SELECT * FROM ksc_info ORDER BY date");
        try {
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "deviceId");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "alias");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "autoId");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "ksc");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "iv");
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "date");
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                EncryptedKscInfo encryptedKscInfo = new EncryptedKscInfo();
                if (sQLiteStatementPrepare.isNull(columnIndexOrThrow)) {
                    encryptedKscInfo.deviceId = null;
                } else {
                    encryptedKscInfo.deviceId = sQLiteStatementPrepare.getText(columnIndexOrThrow);
                }
                if (sQLiteStatementPrepare.isNull(columnIndexOrThrow2)) {
                    encryptedKscInfo.alias = null;
                } else {
                    encryptedKscInfo.alias = sQLiteStatementPrepare.getText(columnIndexOrThrow2);
                }
                encryptedKscInfo.autoId = (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow3);
                if (sQLiteStatementPrepare.isNull(columnIndexOrThrow4)) {
                    encryptedKscInfo.encryptedKsc = null;
                } else {
                    encryptedKscInfo.encryptedKsc = sQLiteStatementPrepare.getText(columnIndexOrThrow4);
                }
                if (sQLiteStatementPrepare.isNull(columnIndexOrThrow5)) {
                    encryptedKscInfo.iv = null;
                } else {
                    encryptedKscInfo.iv = sQLiteStatementPrepare.getText(columnIndexOrThrow5);
                }
                encryptedKscInfo.date = sQLiteStatementPrepare.getLong(columnIndexOrThrow6);
                arrayList.add(encryptedKscInfo);
            }
            sQLiteStatementPrepare.close();
            return arrayList;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static /* synthetic */ List d(String str, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("SELECT * FROM ksc_info WHERE deviceId = ?");
        try {
            if (str == null) {
                sQLiteStatementPrepare.mo4746bindNull(1);
            } else {
                sQLiteStatementPrepare.mo4747bindText(1, str);
            }
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "deviceId");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "alias");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "autoId");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "ksc");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "iv");
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "date");
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                EncryptedKscInfo encryptedKscInfo = new EncryptedKscInfo();
                if (sQLiteStatementPrepare.isNull(columnIndexOrThrow)) {
                    encryptedKscInfo.deviceId = null;
                } else {
                    encryptedKscInfo.deviceId = sQLiteStatementPrepare.getText(columnIndexOrThrow);
                }
                if (sQLiteStatementPrepare.isNull(columnIndexOrThrow2)) {
                    encryptedKscInfo.alias = null;
                } else {
                    encryptedKscInfo.alias = sQLiteStatementPrepare.getText(columnIndexOrThrow2);
                }
                encryptedKscInfo.autoId = (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow3);
                if (sQLiteStatementPrepare.isNull(columnIndexOrThrow4)) {
                    encryptedKscInfo.encryptedKsc = null;
                } else {
                    encryptedKscInfo.encryptedKsc = sQLiteStatementPrepare.getText(columnIndexOrThrow4);
                }
                if (sQLiteStatementPrepare.isNull(columnIndexOrThrow5)) {
                    encryptedKscInfo.iv = null;
                } else {
                    encryptedKscInfo.iv = sQLiteStatementPrepare.getText(columnIndexOrThrow5);
                }
                encryptedKscInfo.date = sQLiteStatementPrepare.getLong(columnIndexOrThrow6);
                arrayList.add(encryptedKscInfo);
            }
            sQLiteStatementPrepare.close();
            return arrayList;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static /* synthetic */ List f(String str, String str2, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("SELECT * FROM ksc_info WHERE deviceId = ? AND alias = ?");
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
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "deviceId");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "alias");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "autoId");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "ksc");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "iv");
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "date");
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                EncryptedKscInfo encryptedKscInfo = new EncryptedKscInfo();
                if (sQLiteStatementPrepare.isNull(columnIndexOrThrow)) {
                    encryptedKscInfo.deviceId = null;
                } else {
                    encryptedKscInfo.deviceId = sQLiteStatementPrepare.getText(columnIndexOrThrow);
                }
                if (sQLiteStatementPrepare.isNull(columnIndexOrThrow2)) {
                    encryptedKscInfo.alias = null;
                } else {
                    encryptedKscInfo.alias = sQLiteStatementPrepare.getText(columnIndexOrThrow2);
                }
                encryptedKscInfo.autoId = (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow3);
                if (sQLiteStatementPrepare.isNull(columnIndexOrThrow4)) {
                    encryptedKscInfo.encryptedKsc = null;
                } else {
                    encryptedKscInfo.encryptedKsc = sQLiteStatementPrepare.getText(columnIndexOrThrow4);
                }
                if (sQLiteStatementPrepare.isNull(columnIndexOrThrow5)) {
                    encryptedKscInfo.iv = null;
                } else {
                    encryptedKscInfo.iv = sQLiteStatementPrepare.getText(columnIndexOrThrow5);
                }
                encryptedKscInfo.date = sQLiteStatementPrepare.getLong(columnIndexOrThrow6);
                arrayList.add(encryptedKscInfo);
            }
            sQLiteStatementPrepare.close();
            return arrayList;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    @NonNull
    public static List<Class<?>> getRequiredConverters() {
        return Collections.EMPTY_LIST;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object lambda$insert$0(EncryptedKscInfo encryptedKscInfo, SQLiteConnection sQLiteConnection) throws Exception {
        this.__insertAdapterOfEncryptedKscInfo.insert(sQLiteConnection, (SQLiteConnection) encryptedKscInfo);
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object lambda$update$1(EncryptedKscInfo encryptedKscInfo, SQLiteConnection sQLiteConnection) throws Exception {
        this.__updateAdapterOfEncryptedKscInfo.handle(sQLiteConnection, encryptedKscInfo);
        return null;
    }

    @Override // com.heytap.accessory.pair.common.db.KscDao
    public void delete(final String str, final String str2) {
        DBUtil.performBlocking(this.__db, false, true, new Function1() { // from class: com.oplus.aiunit.vision.ama
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return KscDao_Impl.a(str, str2, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.heytap.accessory.pair.common.db.KscDao
    public List<EncryptedKscInfo> getAllKscInfos() {
        return (List) DBUtil.performBlocking(this.__db, true, false, new Function1() { // from class: com.oplus.aiunit.vision.fma
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return KscDao_Impl.b((SQLiteConnection) obj);
            }
        });
    }

    @Override // com.heytap.accessory.pair.common.db.KscDao
    public List<EncryptedKscInfo> getKscInfo(final String str, final String str2) {
        return (List) DBUtil.performBlocking(this.__db, true, false, new Function1() { // from class: com.oplus.aiunit.vision.cma
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return KscDao_Impl.f(str, str2, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.heytap.accessory.pair.common.db.KscDao
    public void insert(final EncryptedKscInfo encryptedKscInfo) {
        DBUtil.performBlocking(this.__db, false, true, new Function1() { // from class: com.oplus.aiunit.vision.ema
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.i.lambda$insert$0(encryptedKscInfo, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.heytap.accessory.pair.common.db.KscDao
    public void update(final EncryptedKscInfo encryptedKscInfo) {
        DBUtil.performBlocking(this.__db, false, true, new Function1() { // from class: com.oplus.aiunit.vision.bma
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.i.lambda$update$1(encryptedKscInfo, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.heytap.accessory.pair.common.db.KscDao
    public List<EncryptedKscInfo> getKscInfo(final String str) {
        return (List) DBUtil.performBlocking(this.__db, true, false, new Function1() { // from class: com.oplus.aiunit.vision.dma
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return KscDao_Impl.d(str, (SQLiteConnection) obj);
            }
        });
    }
}
