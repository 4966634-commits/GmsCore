package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;
import androidx.room.EntityDeleteOrUpdateAdapter;
import androidx.room.EntityInsertAdapter;
import androidx.room.RoomDatabase;
import androidx.room.util.DBUtil;
import androidx.room.util.SQLiteStatementUtil;
import androidx.room.util.StringUtil;
import androidx.sqlite.SQLiteConnection;
import androidx.sqlite.SQLiteStatement;
import com.heytap.accessory.pair.seeker.IDeviceEvent;
import com.heytap.databaseengineservice.db.table.DBDeviceInfo;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* loaded from: classes8.dex */
public final class iw5 implements bw5 {
    public final RoomDatabase a;
    public final EntityInsertAdapter<DBDeviceInfo> b = new a();
    public final EntityDeleteOrUpdateAdapter<DBDeviceInfo> c = new b();
    public final EntityDeleteOrUpdateAdapter<DBDeviceInfo> d = new c();

    public class a extends EntityInsertAdapter<DBDeviceInfo> {
        public a() {
        }

        @Override // androidx.room.EntityInsertAdapter
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull SQLiteStatement sQLiteStatement, DBDeviceInfo dBDeviceInfo) {
            sQLiteStatement.mo4745bindLong(1, dBDeviceInfo.getDeviceInfoId());
            if (dBDeviceInfo.getDeviceName() == null) {
                sQLiteStatement.mo4746bindNull(2);
            } else {
                sQLiteStatement.mo4747bindText(2, dBDeviceInfo.getDeviceName());
            }
            sQLiteStatement.mo4745bindLong(3, dBDeviceInfo.getDeviceType());
            if (dBDeviceInfo.getDeviceUniqueId() == null) {
                sQLiteStatement.mo4746bindNull(4);
            } else {
                sQLiteStatement.mo4747bindText(4, dBDeviceInfo.getDeviceUniqueId());
            }
            if (dBDeviceInfo.getFirmwareVersion() == null) {
                sQLiteStatement.mo4746bindNull(5);
            } else {
                sQLiteStatement.mo4747bindText(5, dBDeviceInfo.getFirmwareVersion());
            }
            if (dBDeviceInfo.getHardwareVersion() == null) {
                sQLiteStatement.mo4746bindNull(6);
            } else {
                sQLiteStatement.mo4747bindText(6, dBDeviceInfo.getHardwareVersion());
            }
            if (dBDeviceInfo.getManufacturer() == null) {
                sQLiteStatement.mo4746bindNull(7);
            } else {
                sQLiteStatement.mo4747bindText(7, dBDeviceInfo.getManufacturer());
            }
            if (dBDeviceInfo.getModel() == null) {
                sQLiteStatement.mo4746bindNull(8);
            } else {
                sQLiteStatement.mo4747bindText(8, dBDeviceInfo.getModel());
            }
            if (dBDeviceInfo.getDeviceSn() == null) {
                sQLiteStatement.mo4746bindNull(9);
            } else {
                sQLiteStatement.mo4747bindText(9, dBDeviceInfo.getDeviceSn());
            }
            if (dBDeviceInfo.getMac() == null) {
                sQLiteStatement.mo4746bindNull(10);
            } else {
                sQLiteStatement.mo4747bindText(10, dBDeviceInfo.getMac());
            }
            if (dBDeviceInfo.getMicroMac() == null) {
                sQLiteStatement.mo4746bindNull(11);
            } else {
                sQLiteStatement.mo4747bindText(11, dBDeviceInfo.getMicroMac());
            }
            if (dBDeviceInfo.getBleSecretMetadata() == null) {
                sQLiteStatement.mo4746bindNull(12);
            } else {
                sQLiteStatement.mo4747bindText(12, dBDeviceInfo.getBleSecretMetadata());
            }
            if (dBDeviceInfo.getSku() == null) {
                sQLiteStatement.mo4746bindNull(13);
            } else {
                sQLiteStatement.mo4747bindText(13, dBDeviceInfo.getSku());
            }
            if (dBDeviceInfo.getSkuCode() == null) {
                sQLiteStatement.mo4746bindNull(14);
            } else {
                sQLiteStatement.mo4747bindText(14, dBDeviceInfo.getSkuCode());
            }
            if (dBDeviceInfo.getDeviceMarketName() == null) {
                sQLiteStatement.mo4746bindNull(15);
            } else {
                sQLiteStatement.mo4747bindText(15, dBDeviceInfo.getDeviceMarketName());
            }
            if (dBDeviceInfo.getSkuMarketName() == null) {
                sQLiteStatement.mo4746bindNull(16);
            } else {
                sQLiteStatement.mo4747bindText(16, dBDeviceInfo.getSkuMarketName());
            }
            if (dBDeviceInfo.getVaid() == null) {
                sQLiteStatement.mo4746bindNull(17);
            } else {
                sQLiteStatement.mo4747bindText(17, dBDeviceInfo.getVaid());
            }
            if (dBDeviceInfo.getPictureIdImage() == null) {
                sQLiteStatement.mo4746bindNull(18);
            } else {
                sQLiteStatement.mo4747bindText(18, dBDeviceInfo.getPictureIdImage());
            }
            if (dBDeviceInfo.getNodeId() == null) {
                sQLiteStatement.mo4746bindNull(19);
            } else {
                sQLiteStatement.mo4747bindText(19, dBDeviceInfo.getNodeId());
            }
            if (dBDeviceInfo.getProjectId() == null) {
                sQLiteStatement.mo4746bindNull(20);
            } else {
                sQLiteStatement.mo4747bindText(20, dBDeviceInfo.getProjectId());
            }
            if (dBDeviceInfo.getBoardId() == null) {
                sQLiteStatement.mo4746bindNull(21);
            } else {
                sQLiteStatement.mo4747bindText(21, dBDeviceInfo.getBoardId());
            }
            if (dBDeviceInfo.getOtaVersion() == null) {
                sQLiteStatement.mo4746bindNull(22);
            } else {
                sQLiteStatement.mo4747bindText(22, dBDeviceInfo.getOtaVersion());
            }
            if (dBDeviceInfo.getAppTerminalId() == null) {
                sQLiteStatement.mo4746bindNull(23);
            } else {
                sQLiteStatement.mo4747bindText(23, dBDeviceInfo.getAppTerminalId());
            }
            sQLiteStatement.mo4745bindLong(24, dBDeviceInfo.getCreateTime());
            sQLiteStatement.mo4745bindLong(25, dBDeviceInfo.getSyncStatus());
            if (dBDeviceInfo.getGuid() == null) {
                sQLiteStatement.mo4746bindNull(26);
            } else {
                sQLiteStatement.mo4747bindText(26, dBDeviceInfo.getGuid());
            }
        }

        @Override // androidx.room.EntityInsertAdapter
        @NonNull
        public String createQuery() {
            return "INSERT OR REPLACE INTO `DBDeviceInfo` (`_id`,`device_name`,`device_type`,`device_unique_id`,`firmware_version`,`hardware_version`,`manufacturer`,`model`,`device_sn`,`mac`,`micro_mac`,`ble_secret_metadata`,`sku`,`sku_code`,`market_name`,`sku_market_name`,`vaid`,`picture_id_image`,`node_id`,`project_id`,`board_id`,`ota_version`,`app_terminal_id`,`create_time`,`sync_status`,`guid`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
        }
    }

    public class b extends EntityDeleteOrUpdateAdapter<DBDeviceInfo> {
        public b() {
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull SQLiteStatement sQLiteStatement, DBDeviceInfo dBDeviceInfo) {
            sQLiteStatement.mo4745bindLong(1, dBDeviceInfo.getDeviceInfoId());
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        @NonNull
        public String createQuery() {
            return "DELETE FROM `DBDeviceInfo` WHERE `_id` = ?";
        }
    }

    public class c extends EntityDeleteOrUpdateAdapter<DBDeviceInfo> {
        public c() {
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull SQLiteStatement sQLiteStatement, DBDeviceInfo dBDeviceInfo) {
            sQLiteStatement.mo4745bindLong(1, dBDeviceInfo.getDeviceInfoId());
            if (dBDeviceInfo.getDeviceName() == null) {
                sQLiteStatement.mo4746bindNull(2);
            } else {
                sQLiteStatement.mo4747bindText(2, dBDeviceInfo.getDeviceName());
            }
            sQLiteStatement.mo4745bindLong(3, dBDeviceInfo.getDeviceType());
            if (dBDeviceInfo.getDeviceUniqueId() == null) {
                sQLiteStatement.mo4746bindNull(4);
            } else {
                sQLiteStatement.mo4747bindText(4, dBDeviceInfo.getDeviceUniqueId());
            }
            if (dBDeviceInfo.getFirmwareVersion() == null) {
                sQLiteStatement.mo4746bindNull(5);
            } else {
                sQLiteStatement.mo4747bindText(5, dBDeviceInfo.getFirmwareVersion());
            }
            if (dBDeviceInfo.getHardwareVersion() == null) {
                sQLiteStatement.mo4746bindNull(6);
            } else {
                sQLiteStatement.mo4747bindText(6, dBDeviceInfo.getHardwareVersion());
            }
            if (dBDeviceInfo.getManufacturer() == null) {
                sQLiteStatement.mo4746bindNull(7);
            } else {
                sQLiteStatement.mo4747bindText(7, dBDeviceInfo.getManufacturer());
            }
            if (dBDeviceInfo.getModel() == null) {
                sQLiteStatement.mo4746bindNull(8);
            } else {
                sQLiteStatement.mo4747bindText(8, dBDeviceInfo.getModel());
            }
            if (dBDeviceInfo.getDeviceSn() == null) {
                sQLiteStatement.mo4746bindNull(9);
            } else {
                sQLiteStatement.mo4747bindText(9, dBDeviceInfo.getDeviceSn());
            }
            if (dBDeviceInfo.getMac() == null) {
                sQLiteStatement.mo4746bindNull(10);
            } else {
                sQLiteStatement.mo4747bindText(10, dBDeviceInfo.getMac());
            }
            if (dBDeviceInfo.getMicroMac() == null) {
                sQLiteStatement.mo4746bindNull(11);
            } else {
                sQLiteStatement.mo4747bindText(11, dBDeviceInfo.getMicroMac());
            }
            if (dBDeviceInfo.getBleSecretMetadata() == null) {
                sQLiteStatement.mo4746bindNull(12);
            } else {
                sQLiteStatement.mo4747bindText(12, dBDeviceInfo.getBleSecretMetadata());
            }
            if (dBDeviceInfo.getSku() == null) {
                sQLiteStatement.mo4746bindNull(13);
            } else {
                sQLiteStatement.mo4747bindText(13, dBDeviceInfo.getSku());
            }
            if (dBDeviceInfo.getSkuCode() == null) {
                sQLiteStatement.mo4746bindNull(14);
            } else {
                sQLiteStatement.mo4747bindText(14, dBDeviceInfo.getSkuCode());
            }
            if (dBDeviceInfo.getDeviceMarketName() == null) {
                sQLiteStatement.mo4746bindNull(15);
            } else {
                sQLiteStatement.mo4747bindText(15, dBDeviceInfo.getDeviceMarketName());
            }
            if (dBDeviceInfo.getSkuMarketName() == null) {
                sQLiteStatement.mo4746bindNull(16);
            } else {
                sQLiteStatement.mo4747bindText(16, dBDeviceInfo.getSkuMarketName());
            }
            if (dBDeviceInfo.getVaid() == null) {
                sQLiteStatement.mo4746bindNull(17);
            } else {
                sQLiteStatement.mo4747bindText(17, dBDeviceInfo.getVaid());
            }
            if (dBDeviceInfo.getPictureIdImage() == null) {
                sQLiteStatement.mo4746bindNull(18);
            } else {
                sQLiteStatement.mo4747bindText(18, dBDeviceInfo.getPictureIdImage());
            }
            if (dBDeviceInfo.getNodeId() == null) {
                sQLiteStatement.mo4746bindNull(19);
            } else {
                sQLiteStatement.mo4747bindText(19, dBDeviceInfo.getNodeId());
            }
            if (dBDeviceInfo.getProjectId() == null) {
                sQLiteStatement.mo4746bindNull(20);
            } else {
                sQLiteStatement.mo4747bindText(20, dBDeviceInfo.getProjectId());
            }
            if (dBDeviceInfo.getBoardId() == null) {
                sQLiteStatement.mo4746bindNull(21);
            } else {
                sQLiteStatement.mo4747bindText(21, dBDeviceInfo.getBoardId());
            }
            if (dBDeviceInfo.getOtaVersion() == null) {
                sQLiteStatement.mo4746bindNull(22);
            } else {
                sQLiteStatement.mo4747bindText(22, dBDeviceInfo.getOtaVersion());
            }
            if (dBDeviceInfo.getAppTerminalId() == null) {
                sQLiteStatement.mo4746bindNull(23);
            } else {
                sQLiteStatement.mo4747bindText(23, dBDeviceInfo.getAppTerminalId());
            }
            sQLiteStatement.mo4745bindLong(24, dBDeviceInfo.getCreateTime());
            sQLiteStatement.mo4745bindLong(25, dBDeviceInfo.getSyncStatus());
            if (dBDeviceInfo.getGuid() == null) {
                sQLiteStatement.mo4746bindNull(26);
            } else {
                sQLiteStatement.mo4747bindText(26, dBDeviceInfo.getGuid());
            }
            sQLiteStatement.mo4745bindLong(27, dBDeviceInfo.getDeviceInfoId());
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        @NonNull
        public String createQuery() {
            return "UPDATE OR ABORT `DBDeviceInfo` SET `_id` = ?,`device_name` = ?,`device_type` = ?,`device_unique_id` = ?,`firmware_version` = ?,`hardware_version` = ?,`manufacturer` = ?,`model` = ?,`device_sn` = ?,`mac` = ?,`micro_mac` = ?,`ble_secret_metadata` = ?,`sku` = ?,`sku_code` = ?,`market_name` = ?,`sku_market_name` = ?,`vaid` = ?,`picture_id_image` = ?,`node_id` = ?,`project_id` = ?,`board_id` = ?,`ota_version` = ?,`app_terminal_id` = ?,`create_time` = ?,`sync_status` = ?,`guid` = ? WHERE `_id` = ?";
        }
    }

    public iw5(@NonNull RoomDatabase roomDatabase) {
        this.a = roomDatabase;
    }

    public static /* synthetic */ List b(String str, List list, int i, SQLiteConnection sQLiteConnection) {
        int i2;
        String str2;
        String text;
        String text2;
        String text3;
        String text4;
        int i3;
        String text5;
        String text6;
        String text7;
        String text8;
        String text9;
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare(str);
        try {
            if (list == null) {
                sQLiteStatementPrepare.mo4746bindNull(1);
            } else {
                Iterator it = list.iterator();
                int i4 = 1;
                while (it.hasNext()) {
                    String str3 = (String) it.next();
                    if (str3 == null) {
                        sQLiteStatementPrepare.mo4746bindNull(i4);
                    } else {
                        sQLiteStatementPrepare.mo4747bindText(i4, str3);
                    }
                    i4++;
                }
            }
            int i5 = i + 1;
            if (list == null) {
                sQLiteStatementPrepare.mo4746bindNull(i5);
            } else {
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    String str4 = (String) it2.next();
                    if (str4 == null) {
                        sQLiteStatementPrepare.mo4746bindNull(i5);
                    } else {
                        sQLiteStatementPrepare.mo4747bindText(i5, str4);
                    }
                    i5++;
                }
            }
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "_id");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "device_name");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "device_type");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "device_unique_id");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "firmware_version");
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "hardware_version");
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.BloodPressure.MANUFACTURER);
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "model");
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "device_sn");
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, IDeviceEvent.FLAG_MAC);
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "micro_mac");
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "ble_secret_metadata");
            int columnIndexOrThrow13 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sku");
            int columnIndexOrThrow14 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sku_code");
            int columnIndexOrThrow15 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "market_name");
            int columnIndexOrThrow16 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sku_market_name");
            int columnIndexOrThrow17 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "vaid");
            int columnIndexOrThrow18 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "picture_id_image");
            int columnIndexOrThrow19 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "node_id");
            int columnIndexOrThrow20 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "project_id");
            int columnIndexOrThrow21 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "board_id");
            int columnIndexOrThrow22 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "ota_version");
            int columnIndexOrThrow23 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "app_terminal_id");
            int columnIndexOrThrow24 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "create_time");
            int columnIndexOrThrow25 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sync_status");
            int columnIndexOrThrow26 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.UserBoundDeviceTable.guid);
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                ArrayList arrayList2 = arrayList;
                DBDeviceInfo dBDeviceInfo = new DBDeviceInfo();
                int i6 = columnIndexOrThrow13;
                int i7 = columnIndexOrThrow14;
                dBDeviceInfo.setDeviceInfoId(sQLiteStatementPrepare.getLong(columnIndexOrThrow));
                dBDeviceInfo.setDeviceName(sQLiteStatementPrepare.isNull(columnIndexOrThrow2) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow2));
                dBDeviceInfo.setDeviceType((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow3));
                dBDeviceInfo.setDeviceUniqueId(sQLiteStatementPrepare.isNull(columnIndexOrThrow4) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow4));
                dBDeviceInfo.setFirmwareVersion(sQLiteStatementPrepare.isNull(columnIndexOrThrow5) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow5));
                dBDeviceInfo.setHardwareVersion(sQLiteStatementPrepare.isNull(columnIndexOrThrow6) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow6));
                dBDeviceInfo.setManufacturer(sQLiteStatementPrepare.isNull(columnIndexOrThrow7) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow7));
                dBDeviceInfo.setModel(sQLiteStatementPrepare.isNull(columnIndexOrThrow8) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow8));
                dBDeviceInfo.setDeviceSn(sQLiteStatementPrepare.isNull(columnIndexOrThrow9) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow9));
                dBDeviceInfo.setMac(sQLiteStatementPrepare.isNull(columnIndexOrThrow10) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow10));
                dBDeviceInfo.setMicroMac(sQLiteStatementPrepare.isNull(columnIndexOrThrow11) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow11));
                dBDeviceInfo.setBleSecretMetadata(sQLiteStatementPrepare.isNull(columnIndexOrThrow12) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow12));
                dBDeviceInfo.setSku(sQLiteStatementPrepare.isNull(i6) ? null : sQLiteStatementPrepare.getText(i6));
                if (sQLiteStatementPrepare.isNull(i7)) {
                    i2 = columnIndexOrThrow;
                    str2 = null;
                } else {
                    String text10 = sQLiteStatementPrepare.getText(i7);
                    i2 = columnIndexOrThrow;
                    str2 = text10;
                }
                dBDeviceInfo.setSkuCode(str2);
                int i8 = columnIndexOrThrow15;
                if (sQLiteStatementPrepare.isNull(i8)) {
                    columnIndexOrThrow15 = i8;
                    text = null;
                } else {
                    columnIndexOrThrow15 = i8;
                    text = sQLiteStatementPrepare.getText(i8);
                }
                dBDeviceInfo.setDeviceMarketName(text);
                int i9 = columnIndexOrThrow16;
                if (sQLiteStatementPrepare.isNull(i9)) {
                    columnIndexOrThrow16 = i9;
                    text2 = null;
                } else {
                    columnIndexOrThrow16 = i9;
                    text2 = sQLiteStatementPrepare.getText(i9);
                }
                dBDeviceInfo.setSkuMarketName(text2);
                int i10 = columnIndexOrThrow17;
                if (sQLiteStatementPrepare.isNull(i10)) {
                    columnIndexOrThrow17 = i10;
                    text3 = null;
                } else {
                    columnIndexOrThrow17 = i10;
                    text3 = sQLiteStatementPrepare.getText(i10);
                }
                dBDeviceInfo.setVaid(text3);
                int i11 = columnIndexOrThrow18;
                if (sQLiteStatementPrepare.isNull(i11)) {
                    columnIndexOrThrow18 = i11;
                    text4 = null;
                } else {
                    columnIndexOrThrow18 = i11;
                    text4 = sQLiteStatementPrepare.getText(i11);
                }
                dBDeviceInfo.setPictureIdImage(text4);
                int i12 = columnIndexOrThrow19;
                if (sQLiteStatementPrepare.isNull(i12)) {
                    i3 = i12;
                    text5 = null;
                } else {
                    i3 = i12;
                    text5 = sQLiteStatementPrepare.getText(i12);
                }
                dBDeviceInfo.setNodeId(text5);
                int i13 = columnIndexOrThrow20;
                if (sQLiteStatementPrepare.isNull(i13)) {
                    columnIndexOrThrow20 = i13;
                    text6 = null;
                } else {
                    columnIndexOrThrow20 = i13;
                    text6 = sQLiteStatementPrepare.getText(i13);
                }
                dBDeviceInfo.setProjectId(text6);
                int i14 = columnIndexOrThrow21;
                if (sQLiteStatementPrepare.isNull(i14)) {
                    columnIndexOrThrow21 = i14;
                    text7 = null;
                } else {
                    columnIndexOrThrow21 = i14;
                    text7 = sQLiteStatementPrepare.getText(i14);
                }
                dBDeviceInfo.setBoardId(text7);
                int i15 = columnIndexOrThrow22;
                if (sQLiteStatementPrepare.isNull(i15)) {
                    columnIndexOrThrow22 = i15;
                    text8 = null;
                } else {
                    columnIndexOrThrow22 = i15;
                    text8 = sQLiteStatementPrepare.getText(i15);
                }
                dBDeviceInfo.setOtaVersion(text8);
                int i16 = columnIndexOrThrow23;
                if (sQLiteStatementPrepare.isNull(i16)) {
                    columnIndexOrThrow23 = i16;
                    text9 = null;
                } else {
                    columnIndexOrThrow23 = i16;
                    text9 = sQLiteStatementPrepare.getText(i16);
                }
                dBDeviceInfo.setAppTerminalId(text9);
                int i17 = columnIndexOrThrow2;
                int i18 = columnIndexOrThrow24;
                int i19 = columnIndexOrThrow3;
                dBDeviceInfo.setCreateTime(sQLiteStatementPrepare.getLong(i18));
                int i20 = columnIndexOrThrow25;
                int i21 = columnIndexOrThrow4;
                dBDeviceInfo.setSyncStatus((int) sQLiteStatementPrepare.getLong(i20));
                int i22 = columnIndexOrThrow26;
                dBDeviceInfo.setGuid(sQLiteStatementPrepare.isNull(i22) ? null : sQLiteStatementPrepare.getText(i22));
                arrayList2.add(dBDeviceInfo);
                columnIndexOrThrow26 = i22;
                columnIndexOrThrow13 = i6;
                columnIndexOrThrow14 = i7;
                columnIndexOrThrow3 = i19;
                columnIndexOrThrow24 = i18;
                arrayList = arrayList2;
                columnIndexOrThrow4 = i21;
                columnIndexOrThrow = i2;
                columnIndexOrThrow25 = i20;
                columnIndexOrThrow2 = i17;
                columnIndexOrThrow19 = i3;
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
    public static List<Class<?>> e() {
        return Collections.EMPTY_LIST;
    }

    @Override // com.oplus.aiunit.vision.bw5
    public List<DBDeviceInfo> c(final List<String> list) {
        StringBuilder sb = new StringBuilder();
        sb.append("select * from DBDeviceInfo where device_unique_id in (");
        final int size = list == null ? 1 : list.size();
        StringUtil.appendPlaceholders(sb, size);
        sb.append(") or mac in (");
        StringUtil.appendPlaceholders(sb, list == null ? 1 : list.size());
        sb.append(")");
        final String string = sb.toString();
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.dw5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return iw5.b(string, list, size, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.bw5
    public Long d(final DBDeviceInfo dBDeviceInfo) {
        return (Long) DBUtil.performBlocking(this.a, false, true, new Function1() { // from class: com.oplus.aiunit.vision.fw5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.i.f(dBDeviceInfo, (SQLiteConnection) obj);
            }
        });
    }

    public final /* synthetic */ Long f(DBDeviceInfo dBDeviceInfo, SQLiteConnection sQLiteConnection) {
        return Long.valueOf(this.b.insertAndReturnId(sQLiteConnection, dBDeviceInfo));
    }
}
