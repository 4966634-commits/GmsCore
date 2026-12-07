package com.oplus.aiunit.vision;

import android.annotation.SuppressLint;
import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.text.TextUtils;
import com.lifesense.plugin.ble.data.LSDeviceInfo;
import com.lifesense.plugin.ble.data.LSDeviceType;
import com.lifesense.plugin.ble.data.LSErrorCode;
import com.lifesense.plugin.ble.data.LSProtocolType;
import com.lifesense.plugin.ble.data.LSUpgradeState;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;

@SuppressLint({"UseSparseArrays"})
/* loaded from: classes7.dex */
public final class n6q extends p9q implements d6q {
    public static n6q Y;

    public static n6q o() {
        n6q n6qVar = Y;
        if (n6qVar != null) {
            return n6qVar;
        }
        n6q n6qVar2 = new n6q();
        Y = n6qVar2;
        return n6qVar2;
    }

    public static List r(Map map) {
        if (map != null && map.size() != 0) {
            try {
                ArrayList arrayList = new ArrayList();
                Iterator it = map.entrySet().iterator();
                while (it.hasNext()) {
                    LSDeviceInfo lSDeviceInfo = (LSDeviceInfo) ((Map.Entry) it.next()).getValue();
                    if (lSDeviceInfo != null) {
                        String protocolType = lSDeviceInfo.getProtocolType();
                        if (!TextUtils.isEmpty(protocolType) && (LSProtocolType.A5.toString().equalsIgnoreCase(protocolType) || LSProtocolType.WechatCallAT.toString().equalsIgnoreCase(protocolType) || LSProtocolType.WechatActivityTracker.toString().equalsIgnoreCase(protocolType))) {
                            arrayList.add(lSDeviceInfo);
                        }
                    }
                }
            } catch (Exception unused) {
            }
        }
        return null;
    }

    public static boolean v(String str) {
        if (str == null || str.length() == 0) {
            return false;
        }
        return str.equals(LSProtocolType.A4.toString()) || str.equals(LSProtocolType.WechatActivityTracker.toString()) || str.equals(LSProtocolType.A5.toString()) || str.equals(LSProtocolType.WechatCallAT.toString()) || str.equals(LSProtocolType.WechatScale.toString()) || str.equals(LSProtocolType.UpgradeOfApollo.toString()) || str.equals(LSProtocolType.Upgrade.toString()) || str.equals(LSProtocolType.A6.toString()) || str.equals(LSProtocolType.OP.toString()) || str.equals(LSProtocolType.WechatGlucoseMeter.toString()) || str.equalsIgnoreCase(LSProtocolType.Standard.toString());
    }

    public static boolean z(Map map) {
        if (map != null && map.size() != 0) {
            try {
                Iterator it = map.entrySet().iterator();
                while (it.hasNext()) {
                    if (!o().s((LSDeviceInfo) ((Map.Entry) it.next()).getValue())) {
                        return true;
                    }
                }
            } catch (Exception unused) {
            }
        }
        return false;
    }

    public List A(Map map) {
        Map map2;
        if (map == null || map.size() == 0 || (map2 = p9q.X) == null || map2.values() == null) {
            return null;
        }
        ArrayList<LSProtocolType> arrayList = new ArrayList(p9q.X.values());
        ArrayList arrayList2 = new ArrayList();
        Iterator it = map.entrySet().iterator();
        while (it.hasNext()) {
            LSDeviceInfo lSDeviceInfo = (LSDeviceInfo) ((Map.Entry) it.next()).getValue();
            for (LSProtocolType lSProtocolType : arrayList) {
                if (lSDeviceInfo != null && lSProtocolType.toString().equalsIgnoreCase(lSDeviceInfo.getProtocolType())) {
                    arrayList2.add(lSDeviceInfo);
                }
            }
        }
        return arrayList2;
    }

    public boolean B(String str) {
        if (str == null || str.length() <= 0) {
            return false;
        }
        return p9q.U.containsKey(str);
    }

    public String C(String str) {
        return (str == null || !p9q.W.containsKey(str)) ? "00" : (String) p9q.W.get(str);
    }

    public List D(String str) {
        if (str == null || !p9q.V.containsKey(str)) {
            return null;
        }
        return (List) p9q.V.get(str);
    }

    public void b() {
        lr9 lr9Var = new lr9();
        LSDeviceType lSDeviceType = LSDeviceType.ActivityTracker;
        lr9Var.d(lSDeviceType);
        lr9Var.e(LSProtocolType.A5);
        lr9Var.f(p9q.t);
        t(lr9Var);
        lr9 lr9Var2 = new lr9();
        lr9Var2.d(lSDeviceType);
        LSProtocolType lSProtocolType = LSProtocolType.OP;
        lr9Var2.e(lSProtocolType);
        lr9Var2.f(p9q.P);
        lr9 lr9Var3 = new lr9();
        lr9Var3.d(lSDeviceType);
        lr9Var3.e(lSProtocolType);
        lr9Var3.f(p9q.O);
    }

    public LSProtocolType n(List list) {
        if (list == null || list.size() == 0) {
            return LSProtocolType.Unknown;
        }
        Set<String> setKeySet = p9q.X.keySet();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            UUID uuid = (UUID) it.next();
            for (String str : setKeySet) {
                if (str.equalsIgnoreCase(uuid.toString())) {
                    return (LSProtocolType) p9q.X.get(str);
                }
            }
        }
        return LSProtocolType.Unknown;
    }

    public String p(LSDeviceType lSDeviceType) {
        return lSDeviceType.getValue();
    }

    public List q(List list, Set set) {
        n6q n6qVar;
        com.lifesense.plugin.ble.b.a.a aVar;
        String str;
        boolean z;
        String str2;
        String str3;
        if (list == null || list.size() == 0) {
            n6qVar = this;
            aVar = com.lifesense.plugin.ble.b.a.a.Warning_Message;
            str = null;
            z = true;
            str2 = null;
            str3 = "failed to check connected devices,no devices";
        } else {
            List<BluetoothDevice> listU = p6q.p().U();
            if (listU == null || listU.size() == 0) {
                n6qVar = this;
                n6qVar.m(j(null, "no connected gatt devices.", com.lifesense.plugin.ble.b.a.a.Warning_Message, null, true));
                if (set != null && set.size() > 0) {
                    listU = new ArrayList(set);
                }
            } else {
                n6qVar = this;
            }
            if (listU != null && listU.size() != 0) {
                ArrayList arrayList = new ArrayList();
                for (BluetoothDevice bluetoothDevice : listU) {
                    if (bluetoothDevice != null && !TextUtils.isEmpty(bluetoothDevice.getAddress())) {
                        String address = bluetoothDevice.getAddress();
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            LSDeviceInfo lSDeviceInfo = (LSDeviceInfo) it.next();
                            if (lSDeviceInfo.getMacAddress() != null && address.equalsIgnoreCase(lSDeviceInfo.getMacAddress())) {
                                flc flcVar = new flc();
                                flcVar.c(bluetoothDevice);
                                flcVar.d(lSDeviceInfo);
                                arrayList.add(flcVar);
                            }
                        }
                    }
                }
                return arrayList;
            }
            str3 = "failed to check connected devices,no bond devices." + set;
            aVar = com.lifesense.plugin.ble.b.a.a.Warning_Message;
            str = null;
            z = true;
            str2 = null;
        }
        n6qVar.m(n6qVar.j(str2, str3, aVar, str, z));
        return null;
    }

    public boolean s(LSDeviceInfo lSDeviceInfo) {
        return (lSDeviceInfo == null || TextUtils.isEmpty(lSDeviceInfo.getProtocolType()) || (!LSProtocolType.A5.toString().equalsIgnoreCase(lSDeviceInfo.getProtocolType()) && !LSProtocolType.WechatCallAT.toString().equalsIgnoreCase(lSDeviceInfo.getProtocolType()) && !LSProtocolType.WechatActivityTracker.toString().equalsIgnoreCase(lSDeviceInfo.getProtocolType()) && !LSProtocolType.WechatScale.toString().equalsIgnoreCase(lSDeviceInfo.getProtocolType()) && !LSProtocolType.A6.toString().equalsIgnoreCase(lSDeviceInfo.getProtocolType()) && !LSProtocolType.Standard.toString().equalsIgnoreCase(lSDeviceInfo.getProtocolType()))) ? false : true;
    }

    public boolean t(lr9 lr9Var) {
        if (lr9Var == null || lr9Var.c() == null || lr9Var.c().toString() == null || lr9Var.b() == null || lr9Var.b() == LSProtocolType.Unknown || lr9Var.a() == null || lr9Var.a() == LSDeviceType.Unknown) {
            return false;
        }
        p9q.U.put(lr9Var.c().toString(), lr9Var.a());
        p9q.X.put(lr9Var.c().toString(), lr9Var.b());
        String value = lr9Var.a().getValue();
        List arrayList = (List) p9q.V.get(value);
        if (arrayList == null) {
            arrayList = new ArrayList();
        }
        arrayList.add(lr9Var.c().toString());
        p9q.W.put(lr9Var.c().toString(), value);
        p9q.V.put(value, arrayList);
        return true;
    }

    @SuppressLint({"DefaultLocale"})
    public boolean u(File file) {
        return (file == null || file.getName() == null || file.getName().length() == 0 || !file.getName().toUpperCase().endsWith(".LSF")) ? false : true;
    }

    @SuppressLint({"DefaultLocale"})
    public boolean w(String str, File file, vgd vgdVar) {
        if (!BluetoothAdapter.checkBluetoothAddress(str)) {
            m(j(null, "failed to send upgrade request,mac address is invalid..." + str, com.lifesense.plugin.ble.b.a.a.Upgrade_Message, null, false));
            if (vgdVar != null) {
                vgdVar.a(str, LSUpgradeState.UpgradeFailure, LSErrorCode.ParameterError.getCode());
            }
            return false;
        }
        if (file == null || !file.isFile() || !file.exists()) {
            m(j(null, "failed to send upgrade request,upgrade file is invalid...", com.lifesense.plugin.ble.b.a.a.Upgrade_Message, null, false));
            if (vgdVar != null) {
                vgdVar.a(str, LSUpgradeState.UpgradeFailure, LSErrorCode.FileFormatError.getCode());
            }
            return false;
        }
        String upperCase = file.getName().toUpperCase();
        for (String str2 : d6q.b) {
            if (upperCase.endsWith(str2)) {
                return true;
            }
        }
        m(j(null, "failed to send upgrade request,file name is invalid..." + upperCase, com.lifesense.plugin.ble.b.a.a.Upgrade_Message, null, false));
        if (vgdVar != null) {
            vgdVar.a(str, LSUpgradeState.UpgradeFailure, LSErrorCode.FileFormatError.getCode());
        }
        return false;
    }

    public boolean x(UUID uuid) {
        if (uuid != null) {
            return o().B(uuid.toString());
        }
        return false;
    }

    public String y(String str) {
        if (str == null || !p9q.S.containsKey(str)) {
            return null;
        }
        return (String) p9q.S.get(str);
    }
}
