package com.oplus.aiunit.vision;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.text.TextUtils;
import com.lifesense.plugin.ble.data.LSConnectState;
import com.lifesense.plugin.ble.data.LSDeviceInfo;
import java.io.File;
import java.util.Map;
import java.util.concurrent.ConcurrentSkipListMap;

/* loaded from: classes7.dex */
public class x5q {
    public static x5q k;
    public final String a = "Debug";
    public final String b = "0.0.O";
    public final String c = "FF:FF:FF:FF:FF:FF";
    public Context d;
    public Map e;
    public Map f;
    public c5q g;
    public u8q h;
    public HandlerThread i;
    public Handler j;

    public static synchronized x5q a() {
        x5q x5qVar = k;
        if (x5qVar != null) {
            return x5qVar;
        }
        x5q x5qVar2 = new x5q();
        k = x5qVar2;
        return x5qVar2;
    }

    @SuppressLint({"NewApi"})
    public synchronized void b(Context context, boolean z) {
        this.f = new ConcurrentSkipListMap();
        this.e = new ConcurrentSkipListMap();
        com.lifesense.plugin.ble.b.a.a aVar = com.lifesense.plugin.ble.b.a.a.Start_SDK;
        c5q c5qVar = new c5q(aVar, true, null, null);
        this.g = c5qVar;
        c5qVar.d(aVar);
        this.d = context;
        HandlerThread handlerThread = new HandlerThread("ReportCentreThread");
        this.i = handlerThread;
        handlerThread.start();
        this.j = new Handler(this.i.getLooper());
        if (this.h == null) {
            u8q u8qVar = new u8q(z);
            this.h = u8qVar;
            u8qVar.e("Debug");
            this.h.b(null);
            this.h.g("0.0.O");
        }
    }

    public synchronized void d(String str, com.lifesense.plugin.ble.b.a.a aVar, boolean z, String str2, String str3) {
        try {
            u8q u8qVar = this.h;
            if (u8qVar != null && u8qVar.i() && this.h.h()) {
                if (this.j == null) {
                    return;
                }
                if (!TextUtils.isEmpty(str) && k(str) == null) {
                    p(str);
                }
                if (k("FF:FF:FF:FF:FF:FF") == null) {
                    p("FF:FF:FF:FF:FF:FF");
                }
                this.j.post(new h6q(this, aVar, str, new c5q(aVar, z, str2, str3)));
            }
        } finally {
        }
    }

    public final void e(String str, c5q c5qVar) {
        saq saqVarR;
        try {
            Map map = this.e;
            if (map != null && map.size() != 0 && c5qVar != null) {
                com.lifesense.plugin.ble.b.a.a aVarA = c5qVar.a();
                String strQ = q(str);
                if (strQ != null && this.e.get(strQ) != null && (this.e.get(strQ) instanceof e9q)) {
                    e9q e9qVar = (e9q) this.e.get(strQ);
                    if ((com.lifesense.plugin.ble.b.a.a.Scan_Caching == aVarA || com.lifesense.plugin.ble.b.a.a.Reset_Protocol == aVarA) && (saqVarR = lbq.s().R(str)) != null && saqVarR.h() == LSConnectState.ConnectSuccess) {
                        return;
                    }
                    e9qVar.d(c5qVar);
                }
            }
        } catch (Exception unused) {
        }
    }

    public synchronized void f(String str, String str2, String str3) {
        try {
            u8q u8qVar = this.h;
            if (u8qVar == null) {
                return;
            }
            if (u8qVar.i()) {
                if (str == null || str.length() == 0) {
                    this.h.b(null);
                } else {
                    File file = new File(str);
                    try {
                        if (!file.isDirectory()) {
                            file.mkdirs();
                        }
                        if (file.exists() && file.isDirectory()) {
                            this.h.b(str);
                            n5q.l(str);
                        }
                    } catch (Exception unused) {
                    }
                }
                if (str2 != null && str2.length() > 0) {
                    this.h.e(str2);
                }
                if (str3 != null && str3.length() > 0) {
                    this.h.g(str3);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public void g(Map map) {
        u8q u8qVar = this.h;
        if (u8qVar == null || !u8qVar.i() || map == null || map.size() == 0) {
            return;
        }
        for (LSDeviceInfo lSDeviceInfo : map.values()) {
            String strQ = q(lSDeviceInfo.getMacAddress());
            if (strQ == null) {
                m5q.c(this, "Error,failed to create the statistic worker with mac:" + strQ, 1);
                return;
            }
            Map map2 = this.e;
            if (map2 != null && !map2.containsKey(strQ)) {
                this.e.put(strQ, new e9q(this.d, lSDeviceInfo, this.h));
            }
        }
    }

    public synchronized void h(boolean z) {
        try {
            u8q u8qVar = this.h;
            if (u8qVar != null) {
                u8qVar.c(true);
            } else {
                u8q u8qVar2 = new u8q(z);
                this.h = u8qVar2;
                u8qVar2.e("Debug");
                this.h.b(null);
                this.h.g("0.0.O");
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final boolean i(com.lifesense.plugin.ble.b.a.a aVar) {
        com.lifesense.plugin.ble.b.a.a aVar2;
        return com.lifesense.plugin.ble.b.a.a.Start_Service == aVar || com.lifesense.plugin.ble.b.a.a.Stop_Service == aVar || com.lifesense.plugin.ble.b.a.a.Stop_Scan == aVar || com.lifesense.plugin.ble.b.a.a.Start_Scan == aVar || com.lifesense.plugin.ble.b.a.a.Close_Bluetooth == aVar || com.lifesense.plugin.ble.b.a.a.Enable_Bluetooth == aVar || com.lifesense.plugin.ble.b.a.a.Call_State_Changed == aVar || com.lifesense.plugin.ble.b.a.a.App_Message == aVar || com.lifesense.plugin.ble.b.a.a.Stop_SDK == aVar || com.lifesense.plugin.ble.b.a.a.Start_SDK == aVar || com.lifesense.plugin.ble.b.a.a.Warning_Message == aVar || com.lifesense.plugin.ble.b.a.a.Upgrade_Message == aVar || com.lifesense.plugin.ble.b.a.a.Broadcast_Message == aVar || com.lifesense.plugin.ble.b.a.a.Scan_Results == aVar || com.lifesense.plugin.ble.b.a.a.Restart_Service == aVar || (aVar2 = com.lifesense.plugin.ble.b.a.a.Bluetooth_Status) == aVar || com.lifesense.plugin.ble.b.a.a.Scan_Message == aVar || com.lifesense.plugin.ble.b.a.a.Restart_Bluetooth == aVar || com.lifesense.plugin.ble.b.a.a.Ble_Event_Change == aVar || aVar2 == aVar || com.lifesense.plugin.ble.b.a.a.Update_Event == aVar || com.lifesense.plugin.ble.b.a.a.Set_Measure_Device == aVar || com.lifesense.plugin.ble.b.a.a.Add_Device == aVar || com.lifesense.plugin.ble.b.a.a.Program_Exception == aVar || com.lifesense.plugin.ble.b.a.a.Add_Action == aVar || com.lifesense.plugin.ble.b.a.a.Connect_Failure == aVar || com.lifesense.plugin.ble.b.a.a.Message_Remind == aVar || com.lifesense.plugin.ble.b.a.a.Check_Permission == aVar || com.lifesense.plugin.ble.b.a.a.Scan_Timeout == aVar || com.lifesense.plugin.ble.b.a.a.Release_Resources == aVar || com.lifesense.plugin.ble.b.a.a.Update_Gps_Status == aVar || com.lifesense.plugin.ble.b.a.a.Notification_Service == aVar || com.lifesense.plugin.ble.b.a.a.Access_Service == aVar || com.lifesense.plugin.ble.b.a.a.Device_Filter == aVar || com.lifesense.plugin.ble.b.a.a.Operating_Msg == aVar || com.lifesense.plugin.ble.b.a.a.Close_Gatt == aVar || com.lifesense.plugin.ble.b.a.a.Close_Gatt_Request == aVar || com.lifesense.plugin.ble.b.a.a.Cancel_Connection == aVar || com.lifesense.plugin.ble.b.a.a.Callback_Message == aVar || com.lifesense.plugin.ble.b.a.a.Check_Connected == aVar || com.lifesense.plugin.ble.b.a.a.Player_Service == aVar;
    }

    public e9q k(String str) {
        String strQ;
        u8q u8qVar = this.h;
        if (u8qVar == null || !u8qVar.i() || (strQ = q(str)) == null || !this.e.containsKey(strQ)) {
            return null;
        }
        return (e9q) this.e.get(strQ);
    }

    public void l() {
        Map map;
        c5q c5qVar;
        u8q u8qVar = this.h;
        if (u8qVar == null || !u8qVar.i() || (map = this.e) == null || map.size() == 0) {
            return;
        }
        for (Map.Entry entry : this.e.entrySet()) {
            e9q e9qVar = (e9q) entry.getValue();
            e9qVar.c();
            if (!this.f.containsKey(entry.getKey()) && (c5qVar = this.g) != null) {
                e9qVar.d(c5qVar);
                this.f.put(entry.getKey(), this.g);
            }
        }
    }

    public final void n(String str, c5q c5qVar) {
        if (c5qVar == null) {
            return;
        }
        try {
            com.lifesense.plugin.ble.b.a.a aVarA = c5qVar.a();
            if (com.lifesense.plugin.ble.b.a.a.Start_SDK == c5qVar.a()) {
                this.g = c5qVar;
            }
            String strQ = q(str);
            if (strQ != null && this.e.get(strQ) != null && (this.e.get(strQ) instanceof e9q)) {
                ((e9q) this.e.get(strQ)).d(c5qVar);
                return;
            }
            for (Map.Entry entry : this.e.entrySet()) {
                e9q e9qVar = (e9q) entry.getValue();
                if (e9qVar != null) {
                    if (lbq.s().R((String) entry.getKey()) == null || (com.lifesense.plugin.ble.b.a.a.Stop_Scan != aVarA && com.lifesense.plugin.ble.b.a.a.Start_Scan != aVarA && com.lifesense.plugin.ble.b.a.a.Scan_Message != aVarA && com.lifesense.plugin.ble.b.a.a.Scan_Results != aVarA && com.lifesense.plugin.ble.b.a.a.Scan_Timeout != aVarA)) {
                        e9qVar.d(c5qVar);
                    }
                }
            }
        } catch (Exception unused) {
        }
    }

    public void o() {
        Map map = this.e;
        if (map == null || map.size() == 0) {
            return;
        }
        for (e9q e9qVar : this.e.values()) {
            if (e9qVar != null) {
                e9qVar.l();
            }
        }
        this.e.clear();
    }

    public synchronized void p(String str) {
        c5q c5qVar;
        if (k(str) != null) {
            return;
        }
        u8q u8qVar = this.h;
        if (u8qVar != null && u8qVar.i()) {
            String strQ = q(str);
            if (strQ != null && !this.e.containsKey(strQ)) {
                LSDeviceInfo lSDeviceInfo = new LSDeviceInfo();
                lSDeviceInfo.setMacAddress(str);
                lSDeviceInfo.setBroadcastID(str.replace(":", ""));
                e9q e9qVar = new e9q(this.d, lSDeviceInfo, this.h);
                this.e.put(strQ, e9qVar);
                e9qVar.c();
                if (!this.f.containsKey(strQ) && (c5qVar = this.g) != null) {
                    e9qVar.d(c5qVar);
                    this.f.put(strQ, this.g);
                }
            }
        }
    }

    public final String q(String str) {
        if (str == null || str.length() <= 0) {
            return null;
        }
        return str.toUpperCase().replace(":", "");
    }
}
