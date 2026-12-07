package com.oplus.aiunit.vision;

import android.annotation.SuppressLint;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothGatt;
import android.bluetooth.BluetoothGattCharacteristic;
import android.os.Build;
import android.text.TextUtils;
import com.heytap.sporthealth.blib.Consistents;
import com.lifesense.plugin.ble.data.LSDeviceInfo;
import com.lifesense.plugin.ble.data.LSProtocolType;
import com.lifesense.plugin.ble.data.other.BroadcastNameMatchWay;
import com.lifesense.plugin.ble.data.other.PhoneBrand;
import com.lifesense.plugin.ble.data.other.ScanMode;
import com.lifesense.plugin.ble.data.other.TimePeriod;
import com.lifesense.plugin.ble.data.tracker.ATGattServiceType;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.TimeZone;
import java.util.UUID;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

@SuppressLint({"DefaultLocale", "SimpleDateFormat", "NewApi"})
/* loaded from: classes7.dex */
public class d5q {
    public static final PhoneBrand a = a();
    public static final SimpleDateFormat b = new SimpleDateFormat("yyyy/MM/dd HH:mm:ss");

    public static int A() {
        TimeZone timeZone = TimeZone.getDefault();
        return timeZone.getOffset(Calendar.getInstance(timeZone).getTimeInMillis());
    }

    public static PhoneBrand a() {
        try {
            String str = Build.BRAND;
            for (PhoneBrand phoneBrand : PhoneBrand.values()) {
                if (phoneBrand.toString().equalsIgnoreCase(str)) {
                    return phoneBrand;
                }
            }
            return PhoneBrand.UNKNOWN;
        } catch (Exception unused) {
            return PhoneBrand.UNKNOWN;
        }
    }

    public static String b(long j) {
        if (j <= 0) {
            return AbstractJsonLexerKt.NULL;
        }
        try {
            return b.format(new Date(j));
        } catch (Exception unused) {
            return "exception";
        }
    }

    public static String c(BluetoothDevice bluetoothDevice) {
        if (bluetoothDevice == null) {
            return null;
        }
        try {
            return bluetoothDevice.getName() + "[" + bluetoothDevice.getAddress() + "]";
        } catch (Exception unused) {
            return bluetoothDevice.getAddress();
        }
    }

    public static String d(BluetoothGatt bluetoothGatt) {
        if (bluetoothGatt == null) {
            return AbstractJsonLexerKt.NULL;
        }
        try {
            return bluetoothGatt.toString().replace("android.bluetooth.BluetoothGatt", "gatt");
        } catch (Exception unused) {
            return AbstractJsonLexerKt.NULL;
        }
    }

    public static String e(BluetoothGatt bluetoothGatt, int i, int i2, String str) {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("gattStatus=" + i + "(" + i2 + "),");
        StringBuilder sb = new StringBuilder();
        sb.append("bleStatus=");
        sb.append(p6q.p().c0());
        sb.append(Consistents.CONTACT_DOS);
        stringBuffer.append(sb.toString());
        stringBuffer.append("isBond:" + (p6q.p().C(str) != null) + Consistents.CONTACT_DOS);
        stringBuffer.append("isConnected:" + (p6q.p().n(str) != null) + "; ");
        StringBuilder sb2 = new StringBuilder();
        sb2.append("obj=");
        sb2.append(d(bluetoothGatt));
        stringBuffer.append(sb2.toString());
        return stringBuffer.toString();
    }

    public static String f(com.lifesense.plugin.ble.a.a.o oVar) {
        return oVar == null ? AbstractJsonLexerKt.NULL : com.lifesense.plugin.ble.a.a.o.EnableCharacteristic == oVar ? "Enable" : com.lifesense.plugin.ble.a.a.o.DisableCharacteristic == oVar ? "Disable" : com.lifesense.plugin.ble.a.a.o.ReadCharacteristic == oVar ? "Reading" : oVar.toString();
    }

    public static String g(String str) {
        if (str == null || str.length() <= 0) {
            return null;
        }
        return str.toUpperCase();
    }

    public static String h(List list) {
        if (list == null || list.size() == 0) {
            return AbstractJsonLexerKt.NULL;
        }
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("size = " + list.size());
        stringBuffer.append("{");
        Iterator it = list.iterator();
        int i = 1;
        while (it.hasNext()) {
            LSDeviceInfo lSDeviceInfo = (LSDeviceInfo) it.next();
            stringBuffer.append(i);
            stringBuffer.append(" >>");
            stringBuffer.append(lSDeviceInfo.getDeviceSimplifyInfo());
            if (i < list.size()) {
                stringBuffer.append(Consistents.CONTACT_DOS);
            }
            i++;
        }
        stringBuffer.append("}");
        return stringBuffer.toString();
    }

    public static String i(Map map) {
        if (map == null || map.size() == 0) {
            return AbstractJsonLexerKt.NULL;
        }
        try {
            ArrayList arrayList = new ArrayList();
            Iterator it = map.keySet().iterator();
            while (it.hasNext()) {
                arrayList.add(map.get((String) it.next()));
            }
            return h(arrayList);
        } catch (Exception unused) {
            return "Exception";
        }
    }

    public static String j(Queue queue) {
        if (queue == null || queue.isEmpty()) {
            return AbstractJsonLexerKt.NULL;
        }
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("size = " + queue.size());
        stringBuffer.append("{");
        Iterator it = queue.iterator();
        int i = 1;
        while (it.hasNext()) {
            a5q a5qVar = (a5q) it.next();
            stringBuffer.append(i);
            stringBuffer.append(" >>");
            stringBuffer.append("[ mac = " + a5qVar.e() + "]");
            if (i < queue.size()) {
                stringBuffer.append(Consistents.CONTACT_DOS);
            }
            i++;
        }
        stringBuffer.append("}");
        return stringBuffer.toString();
    }

    public static String k(UUID uuid) {
        if (uuid == null) {
            return AbstractJsonLexerKt.NULL;
        }
        String string = uuid.toString();
        if (!TextUtils.isEmpty(string) && string.length() > 8) {
            string = string.substring(4, 8);
        }
        return string.toUpperCase();
    }

    @SuppressLint({"NewApi"})
    public static Queue l(Queue queue, LSProtocolType lSProtocolType) {
        if (queue != null && queue.size() != 0) {
            if (LSProtocolType.A5 == lSProtocolType) {
                LinkedList linkedList = new LinkedList(queue);
                Iterator it = queue.iterator();
                while (it.hasNext()) {
                    BluetoothGattCharacteristic bluetoothGattCharacteristic = (BluetoothGattCharacteristic) it.next();
                    if (bluetoothGattCharacteristic.getService().getUuid().equals(p9q.q)) {
                        linkedList.remove(bluetoothGattCharacteristic);
                    }
                    if (bluetoothGattCharacteristic.getService().getUuid().equals(p9q.I)) {
                        linkedList.remove(bluetoothGattCharacteristic);
                    }
                    if (bluetoothGattCharacteristic.getService().getUuid().equals(p9q.M)) {
                        linkedList.remove(bluetoothGattCharacteristic);
                    }
                }
                return linkedList;
            }
            if (LSProtocolType.UpgradeOfApollo == lSProtocolType) {
                LinkedList linkedList2 = new LinkedList(queue);
                Iterator it2 = queue.iterator();
                while (it2.hasNext()) {
                    BluetoothGattCharacteristic bluetoothGattCharacteristic2 = (BluetoothGattCharacteristic) it2.next();
                    if (bluetoothGattCharacteristic2.getService().getUuid().equals(p9q.I)) {
                        linkedList2.remove(bluetoothGattCharacteristic2);
                    }
                }
                return linkedList2;
            }
        }
        return queue;
    }

    @SuppressLint({"NewApi"})
    public static Queue m(Queue queue, ATGattServiceType aTGattServiceType) {
        if (queue != null && queue.size() != 0) {
            BluetoothGattCharacteristic bluetoothGattCharacteristic = null;
            if (ATGattServiceType.AncsService == aTGattServiceType) {
                LinkedList linkedList = new LinkedList(queue);
                Iterator it = queue.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    BluetoothGattCharacteristic bluetoothGattCharacteristic2 = (BluetoothGattCharacteristic) it.next();
                    if (bluetoothGattCharacteristic2.getService().getUuid().equals(p9q.x)) {
                        bluetoothGattCharacteristic = bluetoothGattCharacteristic2;
                        break;
                    }
                }
                linkedList.clear();
                linkedList.add(bluetoothGattCharacteristic);
                return linkedList;
            }
            if (ATGattServiceType.DataService == aTGattServiceType) {
                LinkedList linkedList2 = new LinkedList(queue);
                Iterator it2 = queue.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    }
                    BluetoothGattCharacteristic bluetoothGattCharacteristic3 = (BluetoothGattCharacteristic) it2.next();
                    if (bluetoothGattCharacteristic3.getService().getUuid().equals(p9q.x)) {
                        bluetoothGattCharacteristic = bluetoothGattCharacteristic3;
                        break;
                    }
                }
                linkedList2.remove(bluetoothGattCharacteristic);
                return linkedList2;
            }
        }
        return queue;
    }

    public static boolean n(String str, mv5 mv5Var) {
        if (!TextUtils.isEmpty(str) && mv5Var != null && !TextUtils.isEmpty(mv5Var.a())) {
            if (mv5Var.b() == BroadcastNameMatchWay.PREFIX) {
                return str.startsWith(mv5Var.a());
            }
            if (mv5Var.b() == BroadcastNameMatchWay.SUFFIX) {
                return str.endsWith(mv5Var.a());
            }
            if (mv5Var.b() == BroadcastNameMatchWay.EQUALS) {
                return str.equals(mv5Var.a());
            }
            if (mv5Var.b() == BroadcastNameMatchWay.EQUALS_IGNORE_CASE) {
                return str.equalsIgnoreCase(mv5Var.a());
            }
            if (mv5Var.b() == BroadcastNameMatchWay.PREFIX_IGNORE_CASE) {
                return str.toLowerCase().startsWith(mv5Var.a().toLowerCase());
            }
            if (mv5Var.b() == BroadcastNameMatchWay.SUFFIX_IGNORE_CASE) {
                return str.toLowerCase().endsWith(mv5Var.a().toLowerCase());
            }
        }
        return false;
    }

    public static int o() {
        return Build.VERSION.SDK_INT;
    }

    public static String p(long j) {
        int iCurrentTimeMillis = (int) ((System.currentTimeMillis() - j) / 1000);
        int i = iCurrentTimeMillis / 3600;
        int i2 = (iCurrentTimeMillis / 60) % 60;
        int i3 = iCurrentTimeMillis % 60;
        StringBuffer stringBuffer = new StringBuffer();
        if (i > 0) {
            stringBuffer.append(i + " h ");
        }
        if (i2 > 0) {
            stringBuffer.append(i2 + " m ");
        }
        stringBuffer.append(i3 + " s");
        return stringBuffer.toString();
    }

    public static String q(String str) {
        return (str == null || str.length() == 0) ? str : new String(str).toUpperCase();
    }

    public static String r(List list) {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("[ ");
        if (list == null || list.size() <= 0) {
            stringBuffer.append(AbstractJsonLexerKt.NULL);
        } else {
            Iterator it = list.iterator();
            boolean z = false;
            while (it.hasNext()) {
                String strK = k((UUID) it.next());
                if (!z || !"A500".equalsIgnoreCase(strK)) {
                    stringBuffer.append(strK);
                    stringBuffer.append(Consistents.CONTACT_DOS);
                }
                if ("A500".equalsIgnoreCase(strK)) {
                    z = true;
                }
            }
        }
        stringBuffer.append(" ]");
        return stringBuffer.toString().toUpperCase();
    }

    public static String s(Map map) {
        if (map == null || map.size() == 0) {
            return null;
        }
        try {
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("{");
            Set<String> setKeySet = map.keySet();
            int size = setKeySet.size();
            for (String str : setKeySet) {
                size--;
                stringBuffer.append(u(str) + ":");
                stringBuffer.append(z((List) map.get(str)));
                if (size > 0) {
                    stringBuffer.append("; ");
                }
            }
            stringBuffer.append("}");
            return stringBuffer.toString();
        } catch (Exception unused) {
            return "Exception";
        }
    }

    public static String t(Queue queue) {
        if (queue == null || queue.size() == 0) {
            return AbstractJsonLexerKt.NULL;
        }
        int size = queue.size();
        StringBuffer stringBuffer = new StringBuffer();
        Iterator it = queue.iterator();
        while (it.hasNext()) {
            size--;
            stringBuffer.append(k(((BluetoothGattCharacteristic) it.next()).getUuid()));
            if (size > 0) {
                stringBuffer.append(Consistents.SPLIT_DOS);
            }
        }
        return stringBuffer.toString();
    }

    public static int u(String str) {
        if (TextUtils.isEmpty(str)) {
            return 0;
        }
        if (ScanMode.SCAN_FOR_SYNC.toString().equalsIgnoreCase(str)) {
            return 1;
        }
        return ScanMode.SCAN_FOR_NORMAL.toString().equalsIgnoreCase(str) ? 2 : 0;
    }

    public static TimePeriod v(long j) {
        TimePeriod timePeriod = TimePeriod.UNKNOWN;
        if (j != 0) {
            int iCurrentTimeMillis = (int) ((System.currentTimeMillis() - j) / 1000);
            if (iCurrentTimeMillis >= 0 && iCurrentTimeMillis <= 5) {
                return TimePeriod.PERIOD_5;
            }
            if (iCurrentTimeMillis > 5 && iCurrentTimeMillis <= 60) {
                return TimePeriod.PERIOD_60;
            }
            if (iCurrentTimeMillis > 60 && iCurrentTimeMillis <= 120) {
                return TimePeriod.PERIOD_120;
            }
            if (iCurrentTimeMillis > 120 && iCurrentTimeMillis <= 300) {
                return TimePeriod.PERIOD_300;
            }
            if (iCurrentTimeMillis > 300 && iCurrentTimeMillis < 600) {
                return TimePeriod.PERIOD_600;
            }
            if (iCurrentTimeMillis >= 600) {
                return TimePeriod.PERIOD_MAX;
            }
        }
        return timePeriod;
    }

    public static nfe w() {
        nfe nfeVar = new nfe();
        nfeVar.a(Build.BRAND);
        nfeVar.c(Build.VERSION.RELEASE);
        nfeVar.e(Build.VERSION.SDK_INT);
        nfeVar.b(Build.MODEL);
        nfeVar.d(Build.PRODUCT);
        return nfeVar;
    }

    public static List x(List list) {
        if (list == null || list.size() <= 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(k((UUID) it.next()).toUpperCase());
        }
        return arrayList;
    }

    public static String y() {
        int iA = A();
        String str = String.format("%02d:%02d", Integer.valueOf(Math.abs(iA / 3600000)), Integer.valueOf(Math.abs((iA / 60000) % 60)));
        StringBuilder sb = new StringBuilder();
        sb.append("GMT");
        sb.append(iA >= 0 ? "+" : "-");
        sb.append(str);
        return sb.toString();
    }

    public static String z(List list) {
        if (list == null || list.size() == 0) {
            return null;
        }
        StringBuffer stringBuffer = new StringBuffer();
        int size = list.size();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            size--;
            stringBuffer.append(((mv5) it.next()).c());
            if (size > 0) {
                stringBuffer.append(Consistents.CONTACT_DOS);
            }
        }
        return stringBuffer.toString();
    }
}
