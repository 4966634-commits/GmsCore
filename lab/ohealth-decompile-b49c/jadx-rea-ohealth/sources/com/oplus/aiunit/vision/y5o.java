package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;
import androidx.room.EntityDeleteOrUpdateAdapter;
import androidx.room.EntityInsertAdapter;
import androidx.room.RoomDatabase;
import androidx.room.util.DBUtil;
import androidx.room.util.SQLiteConnectionUtil;
import androidx.room.util.SQLiteStatementUtil;
import androidx.sqlite.SQLiteConnection;
import androidx.sqlite.SQLiteStatement;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import com.heytap.databaseengineservice.db.table.DBUserBoundDevice;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* loaded from: classes8.dex */
public final class y5o implements u5o {
    public final RoomDatabase a;
    public final EntityInsertAdapter<DBUserBoundDevice> b = new a();
    public final EntityDeleteOrUpdateAdapter<DBUserBoundDevice> c = new b();
    public final EntityDeleteOrUpdateAdapter<DBUserBoundDevice> d = new c();

    public class a extends EntityInsertAdapter<DBUserBoundDevice> {
        public a() {
        }

        @Override // androidx.room.EntityInsertAdapter
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull SQLiteStatement sQLiteStatement, DBUserBoundDevice dBUserBoundDevice) {
            sQLiteStatement.mo4745bindLong(1, dBUserBoundDevice.getUserBoundDeviceId());
            if (dBUserBoundDevice.getSsoid() == null) {
                sQLiteStatement.mo4746bindNull(2);
            } else {
                sQLiteStatement.mo4747bindText(2, dBUserBoundDevice.getSsoid());
            }
            if (dBUserBoundDevice.getDeviceUniqueId() == null) {
                sQLiteStatement.mo4746bindNull(3);
            } else {
                sQLiteStatement.mo4747bindText(3, dBUserBoundDevice.getDeviceUniqueId());
            }
            if (dBUserBoundDevice.getDeviceName() == null) {
                sQLiteStatement.mo4746bindNull(4);
            } else {
                sQLiteStatement.mo4747bindText(4, dBUserBoundDevice.getDeviceName());
            }
            if (dBUserBoundDevice.getModel() == null) {
                sQLiteStatement.mo4746bindNull(5);
            } else {
                sQLiteStatement.mo4747bindText(5, dBUserBoundDevice.getModel());
            }
            if (dBUserBoundDevice.getOsVersion() == null) {
                sQLiteStatement.mo4746bindNull(6);
            } else {
                sQLiteStatement.mo4747bindText(6, dBUserBoundDevice.getOsVersion());
            }
            if (dBUserBoundDevice.getVersionNumber() == null) {
                sQLiteStatement.mo4746bindNull(7);
            } else {
                sQLiteStatement.mo4747bindText(7, dBUserBoundDevice.getVersionNumber());
            }
            if (dBUserBoundDevice.getKernelVersion() == null) {
                sQLiteStatement.mo4746bindNull(8);
            } else {
                sQLiteStatement.mo4747bindText(8, dBUserBoundDevice.getKernelVersion());
            }
            if (dBUserBoundDevice.getAndroidVersion() == null) {
                sQLiteStatement.mo4746bindNull(9);
            } else {
                sQLiteStatement.mo4747bindText(9, dBUserBoundDevice.getAndroidVersion());
            }
            if (dBUserBoundDevice.getBasebandVersion() == null) {
                sQLiteStatement.mo4746bindNull(10);
            } else {
                sQLiteStatement.mo4747bindText(10, dBUserBoundDevice.getBasebandVersion());
            }
            if (dBUserBoundDevice.getRom() == null) {
                sQLiteStatement.mo4746bindNull(11);
            } else {
                sQLiteStatement.mo4747bindText(11, dBUserBoundDevice.getRom());
            }
            if (dBUserBoundDevice.getOperator() == null) {
                sQLiteStatement.mo4746bindNull(12);
            } else {
                sQLiteStatement.mo4747bindText(12, dBUserBoundDevice.getOperator());
            }
            if (dBUserBoundDevice.getRm() == null) {
                sQLiteStatement.mo4746bindNull(13);
            } else {
                sQLiteStatement.mo4747bindText(13, dBUserBoundDevice.getRm());
            }
            if (dBUserBoundDevice.getEid() == null) {
                sQLiteStatement.mo4746bindNull(14);
            } else {
                sQLiteStatement.mo4747bindText(14, dBUserBoundDevice.getEid());
            }
            if (dBUserBoundDevice.getSerialNumber() == null) {
                sQLiteStatement.mo4746bindNull(15);
            } else {
                sQLiteStatement.mo4747bindText(15, dBUserBoundDevice.getSerialNumber());
            }
            if (dBUserBoundDevice.getWirelessLanAddress() == null) {
                sQLiteStatement.mo4746bindNull(16);
            } else {
                sQLiteStatement.mo4747bindText(16, dBUserBoundDevice.getWirelessLanAddress());
            }
            if (dBUserBoundDevice.getBluetoothAddress() == null) {
                sQLiteStatement.mo4746bindNull(17);
            } else {
                sQLiteStatement.mo4747bindText(17, dBUserBoundDevice.getBluetoothAddress());
            }
            if (dBUserBoundDevice.getNodeId() == null) {
                sQLiteStatement.mo4746bindNull(18);
            } else {
                sQLiteStatement.mo4747bindText(18, dBUserBoundDevice.getNodeId());
            }
            if (dBUserBoundDevice.getProjectId() == null) {
                sQLiteStatement.mo4746bindNull(19);
            } else {
                sQLiteStatement.mo4747bindText(19, dBUserBoundDevice.getProjectId());
            }
            if (dBUserBoundDevice.getBoardId() == null) {
                sQLiteStatement.mo4746bindNull(20);
            } else {
                sQLiteStatement.mo4747bindText(20, dBUserBoundDevice.getBoardId());
            }
            if (dBUserBoundDevice.getDeviceMarketName() == null) {
                sQLiteStatement.mo4746bindNull(21);
            } else {
                sQLiteStatement.mo4747bindText(21, dBUserBoundDevice.getDeviceMarketName());
            }
            if (dBUserBoundDevice.getSkuMarketName() == null) {
                sQLiteStatement.mo4746bindNull(22);
            } else {
                sQLiteStatement.mo4747bindText(22, dBUserBoundDevice.getSkuMarketName());
            }
            if (dBUserBoundDevice.getVaid() == null) {
                sQLiteStatement.mo4746bindNull(23);
            } else {
                sQLiteStatement.mo4747bindText(23, dBUserBoundDevice.getVaid());
            }
            if (dBUserBoundDevice.getOtaVersion() == null) {
                sQLiteStatement.mo4746bindNull(24);
            } else {
                sQLiteStatement.mo4747bindText(24, dBUserBoundDevice.getOtaVersion());
            }
            if (dBUserBoundDevice.getAppTerminalId() == null) {
                sQLiteStatement.mo4746bindNull(25);
            } else {
                sQLiteStatement.mo4747bindText(25, dBUserBoundDevice.getAppTerminalId());
            }
            sQLiteStatement.mo4745bindLong(26, dBUserBoundDevice.getBindTime());
            sQLiteStatement.mo4745bindLong(27, dBUserBoundDevice.getCreateTime());
            if (dBUserBoundDevice.getGuid() == null) {
                sQLiteStatement.mo4746bindNull(28);
            } else {
                sQLiteStatement.mo4747bindText(28, dBUserBoundDevice.getGuid());
            }
        }

        @Override // androidx.room.EntityInsertAdapter
        @NonNull
        public String createQuery() {
            return "INSERT OR REPLACE INTO `DBUserBoundDevice` (`_id`,`ssoid`,`device_unique_id`,`device_name`,`model`,`os_version`,`version_number`,`kernel_version`,`android_version`,`baseband_version`,`rom`,`operator`,`imei`,`eid`,`serial_number`,`wirelessLan_address`,`bluetooth_address`,`node_id`,`project_id`,`board_id`,`market_name`,`sku_market_name`,`vaid`,`ota_version`,`app_terminal_id`,`bind_time`,`create_time`,`guid`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
        }
    }

    public class b extends EntityDeleteOrUpdateAdapter<DBUserBoundDevice> {
        public b() {
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull SQLiteStatement sQLiteStatement, DBUserBoundDevice dBUserBoundDevice) {
            sQLiteStatement.mo4745bindLong(1, dBUserBoundDevice.getUserBoundDeviceId());
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        @NonNull
        public String createQuery() {
            return "DELETE FROM `DBUserBoundDevice` WHERE `_id` = ?";
        }
    }

    public class c extends EntityDeleteOrUpdateAdapter<DBUserBoundDevice> {
        public c() {
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull SQLiteStatement sQLiteStatement, DBUserBoundDevice dBUserBoundDevice) {
            sQLiteStatement.mo4745bindLong(1, dBUserBoundDevice.getUserBoundDeviceId());
            if (dBUserBoundDevice.getSsoid() == null) {
                sQLiteStatement.mo4746bindNull(2);
            } else {
                sQLiteStatement.mo4747bindText(2, dBUserBoundDevice.getSsoid());
            }
            if (dBUserBoundDevice.getDeviceUniqueId() == null) {
                sQLiteStatement.mo4746bindNull(3);
            } else {
                sQLiteStatement.mo4747bindText(3, dBUserBoundDevice.getDeviceUniqueId());
            }
            if (dBUserBoundDevice.getDeviceName() == null) {
                sQLiteStatement.mo4746bindNull(4);
            } else {
                sQLiteStatement.mo4747bindText(4, dBUserBoundDevice.getDeviceName());
            }
            if (dBUserBoundDevice.getModel() == null) {
                sQLiteStatement.mo4746bindNull(5);
            } else {
                sQLiteStatement.mo4747bindText(5, dBUserBoundDevice.getModel());
            }
            if (dBUserBoundDevice.getOsVersion() == null) {
                sQLiteStatement.mo4746bindNull(6);
            } else {
                sQLiteStatement.mo4747bindText(6, dBUserBoundDevice.getOsVersion());
            }
            if (dBUserBoundDevice.getVersionNumber() == null) {
                sQLiteStatement.mo4746bindNull(7);
            } else {
                sQLiteStatement.mo4747bindText(7, dBUserBoundDevice.getVersionNumber());
            }
            if (dBUserBoundDevice.getKernelVersion() == null) {
                sQLiteStatement.mo4746bindNull(8);
            } else {
                sQLiteStatement.mo4747bindText(8, dBUserBoundDevice.getKernelVersion());
            }
            if (dBUserBoundDevice.getAndroidVersion() == null) {
                sQLiteStatement.mo4746bindNull(9);
            } else {
                sQLiteStatement.mo4747bindText(9, dBUserBoundDevice.getAndroidVersion());
            }
            if (dBUserBoundDevice.getBasebandVersion() == null) {
                sQLiteStatement.mo4746bindNull(10);
            } else {
                sQLiteStatement.mo4747bindText(10, dBUserBoundDevice.getBasebandVersion());
            }
            if (dBUserBoundDevice.getRom() == null) {
                sQLiteStatement.mo4746bindNull(11);
            } else {
                sQLiteStatement.mo4747bindText(11, dBUserBoundDevice.getRom());
            }
            if (dBUserBoundDevice.getOperator() == null) {
                sQLiteStatement.mo4746bindNull(12);
            } else {
                sQLiteStatement.mo4747bindText(12, dBUserBoundDevice.getOperator());
            }
            if (dBUserBoundDevice.getRm() == null) {
                sQLiteStatement.mo4746bindNull(13);
            } else {
                sQLiteStatement.mo4747bindText(13, dBUserBoundDevice.getRm());
            }
            if (dBUserBoundDevice.getEid() == null) {
                sQLiteStatement.mo4746bindNull(14);
            } else {
                sQLiteStatement.mo4747bindText(14, dBUserBoundDevice.getEid());
            }
            if (dBUserBoundDevice.getSerialNumber() == null) {
                sQLiteStatement.mo4746bindNull(15);
            } else {
                sQLiteStatement.mo4747bindText(15, dBUserBoundDevice.getSerialNumber());
            }
            if (dBUserBoundDevice.getWirelessLanAddress() == null) {
                sQLiteStatement.mo4746bindNull(16);
            } else {
                sQLiteStatement.mo4747bindText(16, dBUserBoundDevice.getWirelessLanAddress());
            }
            if (dBUserBoundDevice.getBluetoothAddress() == null) {
                sQLiteStatement.mo4746bindNull(17);
            } else {
                sQLiteStatement.mo4747bindText(17, dBUserBoundDevice.getBluetoothAddress());
            }
            if (dBUserBoundDevice.getNodeId() == null) {
                sQLiteStatement.mo4746bindNull(18);
            } else {
                sQLiteStatement.mo4747bindText(18, dBUserBoundDevice.getNodeId());
            }
            if (dBUserBoundDevice.getProjectId() == null) {
                sQLiteStatement.mo4746bindNull(19);
            } else {
                sQLiteStatement.mo4747bindText(19, dBUserBoundDevice.getProjectId());
            }
            if (dBUserBoundDevice.getBoardId() == null) {
                sQLiteStatement.mo4746bindNull(20);
            } else {
                sQLiteStatement.mo4747bindText(20, dBUserBoundDevice.getBoardId());
            }
            if (dBUserBoundDevice.getDeviceMarketName() == null) {
                sQLiteStatement.mo4746bindNull(21);
            } else {
                sQLiteStatement.mo4747bindText(21, dBUserBoundDevice.getDeviceMarketName());
            }
            if (dBUserBoundDevice.getSkuMarketName() == null) {
                sQLiteStatement.mo4746bindNull(22);
            } else {
                sQLiteStatement.mo4747bindText(22, dBUserBoundDevice.getSkuMarketName());
            }
            if (dBUserBoundDevice.getVaid() == null) {
                sQLiteStatement.mo4746bindNull(23);
            } else {
                sQLiteStatement.mo4747bindText(23, dBUserBoundDevice.getVaid());
            }
            if (dBUserBoundDevice.getOtaVersion() == null) {
                sQLiteStatement.mo4746bindNull(24);
            } else {
                sQLiteStatement.mo4747bindText(24, dBUserBoundDevice.getOtaVersion());
            }
            if (dBUserBoundDevice.getAppTerminalId() == null) {
                sQLiteStatement.mo4746bindNull(25);
            } else {
                sQLiteStatement.mo4747bindText(25, dBUserBoundDevice.getAppTerminalId());
            }
            sQLiteStatement.mo4745bindLong(26, dBUserBoundDevice.getBindTime());
            sQLiteStatement.mo4745bindLong(27, dBUserBoundDevice.getCreateTime());
            if (dBUserBoundDevice.getGuid() == null) {
                sQLiteStatement.mo4746bindNull(28);
            } else {
                sQLiteStatement.mo4747bindText(28, dBUserBoundDevice.getGuid());
            }
            sQLiteStatement.mo4745bindLong(29, dBUserBoundDevice.getUserBoundDeviceId());
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        @NonNull
        public String createQuery() {
            return "UPDATE OR ABORT `DBUserBoundDevice` SET `_id` = ?,`ssoid` = ?,`device_unique_id` = ?,`device_name` = ?,`model` = ?,`os_version` = ?,`version_number` = ?,`kernel_version` = ?,`android_version` = ?,`baseband_version` = ?,`rom` = ?,`operator` = ?,`imei` = ?,`eid` = ?,`serial_number` = ?,`wirelessLan_address` = ?,`bluetooth_address` = ?,`node_id` = ?,`project_id` = ?,`board_id` = ?,`market_name` = ?,`sku_market_name` = ?,`vaid` = ?,`ota_version` = ?,`app_terminal_id` = ?,`bind_time` = ?,`create_time` = ?,`guid` = ? WHERE `_id` = ?";
        }
    }

    public y5o(@NonNull RoomDatabase roomDatabase) {
        this.a = roomDatabase;
    }

    public static /* synthetic */ Integer c(String str, String str2, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("delete from DBUserBoundDevice where ssoid = ? and device_unique_id = ?");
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
            Integer numValueOf = Integer.valueOf(SQLiteConnectionUtil.getTotalChangedRows(sQLiteConnection));
            sQLiteStatementPrepare.close();
            return numValueOf;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static /* synthetic */ Integer d(String str, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("update DBUserBoundDevice set ssoid = ? where ssoid != ?");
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
            sQLiteStatementPrepare.step();
            Integer numValueOf = Integer.valueOf(SQLiteConnectionUtil.getTotalChangedRows(sQLiteConnection));
            sQLiteStatementPrepare.close();
            return numValueOf;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static /* synthetic */ List e(String str, SQLiteConnection sQLiteConnection) {
        int i;
        String text;
        String text2;
        String text3;
        int i2;
        String text4;
        String text5;
        String text6;
        String text7;
        String text8;
        String text9;
        String text10;
        String text11;
        String text12;
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select * from DBUserBoundDevice where ssoid = ?");
        try {
            if (str == null) {
                sQLiteStatementPrepare.mo4746bindNull(1);
            } else {
                sQLiteStatementPrepare.mo4747bindText(1, str);
            }
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "_id");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "ssoid");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "device_unique_id");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "device_name");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "model");
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.UserBoundDeviceTable.OS_VERSION);
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.UserBoundDeviceTable.VERSION_NUMBER);
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.UserBoundDeviceTable.KERNEL_VERSION);
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.UserBoundDeviceTable.ANDROID_VERSION);
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.UserBoundDeviceTable.BASEBAND_VERSION);
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.UserBoundDeviceTable.ROM);
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.UserBoundDeviceTable.OPERATOR);
            int columnIndexOrThrow13 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.UserBoundDeviceTable.IMEI);
            int columnIndexOrThrow14 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "eid");
            int columnIndexOrThrow15 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.UserBoundDeviceTable.SERIAL_NUMBER);
            int columnIndexOrThrow16 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.UserBoundDeviceTable.WIRELESSLAN_ADDRESS);
            int columnIndexOrThrow17 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.UserBoundDeviceTable.BLUETOOTH_ADDRESS);
            int columnIndexOrThrow18 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "node_id");
            int columnIndexOrThrow19 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "project_id");
            int columnIndexOrThrow20 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "board_id");
            int columnIndexOrThrow21 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "market_name");
            int columnIndexOrThrow22 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sku_market_name");
            int columnIndexOrThrow23 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "vaid");
            int columnIndexOrThrow24 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "ota_version");
            int columnIndexOrThrow25 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "app_terminal_id");
            int columnIndexOrThrow26 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.UserBoundDeviceTable.BIND_TIME);
            int columnIndexOrThrow27 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "create_time");
            int columnIndexOrThrow28 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.UserBoundDeviceTable.guid);
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                ArrayList arrayList2 = arrayList;
                DBUserBoundDevice dBUserBoundDevice = new DBUserBoundDevice();
                int i3 = columnIndexOrThrow13;
                int i4 = columnIndexOrThrow14;
                dBUserBoundDevice.setUserBoundDeviceId(sQLiteStatementPrepare.getLong(columnIndexOrThrow));
                dBUserBoundDevice.setSsoid(sQLiteStatementPrepare.isNull(columnIndexOrThrow2) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow2));
                dBUserBoundDevice.setDeviceUniqueId(sQLiteStatementPrepare.isNull(columnIndexOrThrow3) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow3));
                dBUserBoundDevice.setDeviceName(sQLiteStatementPrepare.isNull(columnIndexOrThrow4) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow4));
                dBUserBoundDevice.setModel(sQLiteStatementPrepare.isNull(columnIndexOrThrow5) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow5));
                dBUserBoundDevice.setOsVersion(sQLiteStatementPrepare.isNull(columnIndexOrThrow6) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow6));
                dBUserBoundDevice.setVersionNumber(sQLiteStatementPrepare.isNull(columnIndexOrThrow7) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow7));
                dBUserBoundDevice.setKernelVersion(sQLiteStatementPrepare.isNull(columnIndexOrThrow8) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow8));
                dBUserBoundDevice.setAndroidVersion(sQLiteStatementPrepare.isNull(columnIndexOrThrow9) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow9));
                dBUserBoundDevice.setBasebandVersion(sQLiteStatementPrepare.isNull(columnIndexOrThrow10) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow10));
                dBUserBoundDevice.setRom(sQLiteStatementPrepare.isNull(columnIndexOrThrow11) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow11));
                dBUserBoundDevice.setOperator(sQLiteStatementPrepare.isNull(columnIndexOrThrow12) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow12));
                columnIndexOrThrow13 = i3;
                dBUserBoundDevice.setRm(sQLiteStatementPrepare.isNull(columnIndexOrThrow13) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow13));
                columnIndexOrThrow14 = i4;
                if (sQLiteStatementPrepare.isNull(columnIndexOrThrow14)) {
                    i = columnIndexOrThrow;
                    text = null;
                } else {
                    i = columnIndexOrThrow;
                    text = sQLiteStatementPrepare.getText(columnIndexOrThrow14);
                }
                dBUserBoundDevice.setEid(text);
                int i5 = columnIndexOrThrow15;
                if (sQLiteStatementPrepare.isNull(i5)) {
                    columnIndexOrThrow15 = i5;
                    text2 = null;
                } else {
                    columnIndexOrThrow15 = i5;
                    text2 = sQLiteStatementPrepare.getText(i5);
                }
                dBUserBoundDevice.setSerialNumber(text2);
                int i6 = columnIndexOrThrow16;
                if (sQLiteStatementPrepare.isNull(i6)) {
                    columnIndexOrThrow16 = i6;
                    text3 = null;
                } else {
                    columnIndexOrThrow16 = i6;
                    text3 = sQLiteStatementPrepare.getText(i6);
                }
                dBUserBoundDevice.setWirelessLanAddress(text3);
                int i7 = columnIndexOrThrow17;
                if (sQLiteStatementPrepare.isNull(i7)) {
                    i2 = i7;
                    text4 = null;
                } else {
                    i2 = i7;
                    text4 = sQLiteStatementPrepare.getText(i7);
                }
                dBUserBoundDevice.setBluetoothAddress(text4);
                int i8 = columnIndexOrThrow18;
                if (sQLiteStatementPrepare.isNull(i8)) {
                    columnIndexOrThrow18 = i8;
                    text5 = null;
                } else {
                    columnIndexOrThrow18 = i8;
                    text5 = sQLiteStatementPrepare.getText(i8);
                }
                dBUserBoundDevice.setNodeId(text5);
                int i9 = columnIndexOrThrow19;
                if (sQLiteStatementPrepare.isNull(i9)) {
                    columnIndexOrThrow19 = i9;
                    text6 = null;
                } else {
                    columnIndexOrThrow19 = i9;
                    text6 = sQLiteStatementPrepare.getText(i9);
                }
                dBUserBoundDevice.setProjectId(text6);
                int i10 = columnIndexOrThrow20;
                if (sQLiteStatementPrepare.isNull(i10)) {
                    columnIndexOrThrow20 = i10;
                    text7 = null;
                } else {
                    columnIndexOrThrow20 = i10;
                    text7 = sQLiteStatementPrepare.getText(i10);
                }
                dBUserBoundDevice.setBoardId(text7);
                int i11 = columnIndexOrThrow21;
                if (sQLiteStatementPrepare.isNull(i11)) {
                    columnIndexOrThrow21 = i11;
                    text8 = null;
                } else {
                    columnIndexOrThrow21 = i11;
                    text8 = sQLiteStatementPrepare.getText(i11);
                }
                dBUserBoundDevice.setDeviceMarketName(text8);
                int i12 = columnIndexOrThrow22;
                if (sQLiteStatementPrepare.isNull(i12)) {
                    columnIndexOrThrow22 = i12;
                    text9 = null;
                } else {
                    columnIndexOrThrow22 = i12;
                    text9 = sQLiteStatementPrepare.getText(i12);
                }
                dBUserBoundDevice.setSkuMarketName(text9);
                int i13 = columnIndexOrThrow23;
                if (sQLiteStatementPrepare.isNull(i13)) {
                    columnIndexOrThrow23 = i13;
                    text10 = null;
                } else {
                    columnIndexOrThrow23 = i13;
                    text10 = sQLiteStatementPrepare.getText(i13);
                }
                dBUserBoundDevice.setVaid(text10);
                int i14 = columnIndexOrThrow24;
                if (sQLiteStatementPrepare.isNull(i14)) {
                    columnIndexOrThrow24 = i14;
                    text11 = null;
                } else {
                    columnIndexOrThrow24 = i14;
                    text11 = sQLiteStatementPrepare.getText(i14);
                }
                dBUserBoundDevice.setOtaVersion(text11);
                int i15 = columnIndexOrThrow25;
                if (sQLiteStatementPrepare.isNull(i15)) {
                    columnIndexOrThrow25 = i15;
                    text12 = null;
                } else {
                    columnIndexOrThrow25 = i15;
                    text12 = sQLiteStatementPrepare.getText(i15);
                }
                dBUserBoundDevice.setAppTerminalId(text12);
                int i16 = columnIndexOrThrow2;
                int i17 = columnIndexOrThrow26;
                int i18 = columnIndexOrThrow3;
                dBUserBoundDevice.setBindTime(sQLiteStatementPrepare.getLong(i17));
                int i19 = columnIndexOrThrow27;
                int i20 = columnIndexOrThrow4;
                dBUserBoundDevice.setCreateTime(sQLiteStatementPrepare.getLong(i19));
                int i21 = columnIndexOrThrow28;
                dBUserBoundDevice.setGuid(sQLiteStatementPrepare.isNull(i21) ? null : sQLiteStatementPrepare.getText(i21));
                arrayList2.add(dBUserBoundDevice);
                columnIndexOrThrow28 = i21;
                arrayList = arrayList2;
                columnIndexOrThrow3 = i18;
                columnIndexOrThrow4 = i20;
                columnIndexOrThrow26 = i17;
                columnIndexOrThrow27 = i19;
                columnIndexOrThrow2 = i16;
                columnIndexOrThrow17 = i2;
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

    @NonNull
    public static List<Class<?>> f() {
        return Collections.EMPTY_LIST;
    }

    @Override // com.oplus.aiunit.vision.u5o
    public int a(final String str) {
        return ((Integer) DBUtil.performBlocking(this.a, false, true, new Function1() { // from class: com.oplus.aiunit.vision.v5o
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return y5o.d(str, (SQLiteConnection) obj);
            }
        })).intValue();
    }

    @Override // com.oplus.aiunit.vision.u5o
    public int b(final String str, final String str2) {
        return ((Integer) DBUtil.performBlocking(this.a, false, true, new Function1() { // from class: com.oplus.aiunit.vision.w5o
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return y5o.c(str, str2, (SQLiteConnection) obj);
            }
        })).intValue();
    }

    @Override // com.oplus.aiunit.vision.u5o
    public List<DBUserBoundDevice> query(final String str) {
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.x5o
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return y5o.e(str, (SQLiteConnection) obj);
            }
        });
    }
}
