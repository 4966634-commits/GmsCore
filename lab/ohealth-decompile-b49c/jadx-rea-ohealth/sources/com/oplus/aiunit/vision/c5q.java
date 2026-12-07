package com.oplus.aiunit.vision;

import java.util.Date;

/* loaded from: classes7.dex */
public class c5q {
    public com.lifesense.plugin.ble.b.a.a a;
    public String b = z5q.c.format(new Date(System.currentTimeMillis()));
    public int c = 1;
    public String d;
    public String e;
    public String f;
    public String g;
    public boolean h;
    public int i;

    public c5q(com.lifesense.plugin.ble.b.a.a aVar, boolean z, String str, String str2) {
        com.lifesense.plugin.ble.b.a.a aVar2;
        this.a = aVar;
        this.d = z ? "  S" : "  F";
        if (com.lifesense.plugin.ble.b.a.a.Connect_State_Change == aVar || (aVar2 = com.lifesense.plugin.ble.b.a.a.Data_Parse) == aVar) {
            this.d = "  /";
            this.g = str2;
            this.f = str;
            return;
        }
        if (com.lifesense.plugin.ble.b.a.a.Enable_Character == aVar) {
            this.e = str;
            return;
        }
        if (com.lifesense.plugin.ble.b.a.a.Gatt_Message == aVar) {
            this.e = str2;
            this.f = str;
            return;
        }
        if (com.lifesense.plugin.ble.b.a.a.Call_State_Changed == aVar || com.lifesense.plugin.ble.b.a.a.Message_Remind == aVar || aVar2 == aVar || com.lifesense.plugin.ble.b.a.a.Write_Push_Msg == aVar) {
            this.f = str;
            this.e = str2;
            return;
        }
        if (com.lifesense.plugin.ble.b.a.a.Receive_Data == aVar) {
            this.e = str2;
            if (str == null || str.length() < 2) {
                return;
            }
            this.f = str;
            return;
        }
        this.g = str2;
        if (str == null || str.length() < 2) {
            return;
        }
        this.f = str;
    }

    public com.lifesense.plugin.ble.b.a.a a() {
        return this.a;
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x015b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String b(boolean z) {
        StringBuilder sb;
        String strI;
        StringBuffer stringBuffer = new StringBuffer();
        com.lifesense.plugin.ble.b.a.a aVarA = a();
        com.lifesense.plugin.ble.b.a.a aVar = com.lifesense.plugin.ble.b.a.a.Abnormal_Disconnect;
        if (aVarA == aVar && !z) {
            stringBuffer.append("\r\n");
        }
        com.lifesense.plugin.ble.b.a.a aVarA2 = a();
        com.lifesense.plugin.ble.b.a.a aVar2 = com.lifesense.plugin.ble.b.a.a.App_Message;
        if (aVarA2 == aVar2) {
            stringBuffer.append("\r\n");
        }
        if (com.lifesense.plugin.ble.b.a.a.Start_Service == a() && this.i > 1) {
            stringBuffer.append("\r\n");
        }
        stringBuffer.append("[" + e() + "]");
        stringBuffer.append("\t\t");
        stringBuffer.append(a().toString().replace("_", " "));
        if (a().a() >= 61440) {
            stringBuffer.append("\t");
        } else {
            stringBuffer.append("\t\t");
        }
        stringBuffer.append(g());
        stringBuffer.append("\t\t");
        if (j() == null || j().length() <= 0) {
            stringBuffer.append("  /");
        } else {
            stringBuffer.append("  " + j());
        }
        stringBuffer.append("\t\t");
        if (h() != null && h().length() > 0) {
            sb = new StringBuilder();
            sb.append(" ");
            sb.append(h());
        } else {
            if (a() != com.lifesense.plugin.ble.b.a.a.Start_Scan && a() != com.lifesense.plugin.ble.b.a.a.Connect_Device && a() != com.lifesense.plugin.ble.b.a.a.Cancel_Connection && a() != com.lifesense.plugin.ble.b.a.a.Close_Gatt) {
                stringBuffer.append("  /");
                stringBuffer.append("\t\t");
                if (i() != null || i().length() <= 0) {
                    stringBuffer.append("  /");
                } else {
                    if (a() == com.lifesense.plugin.ble.b.a.a.Write_Response || a() == com.lifesense.plugin.ble.b.a.a.Write_Call_Msg || a() == com.lifesense.plugin.ble.b.a.a.Write_Push_Msg) {
                        strI = ">>" + i();
                    } else {
                        strI = i();
                    }
                    stringBuffer.append(strI);
                }
                if ((a() != aVar || a() == aVar2 || a() == com.lifesense.plugin.ble.b.a.a.Close_Gatt) && (a() != aVar || !z)) {
                    stringBuffer.append("\r\n");
                }
                return stringBuffer.toString();
            }
            sb = new StringBuilder();
            sb.append("  ");
            sb.append(f());
        }
        stringBuffer.append(sb.toString());
        stringBuffer.append("\t\t");
        if (i() != null) {
            stringBuffer.append("  /");
        }
        if (a() != aVar) {
            stringBuffer.append("\r\n");
        } else {
            stringBuffer.append("\r\n");
        }
        return stringBuffer.toString();
    }

    public void c(int i) {
        this.i = i;
    }

    public void d(com.lifesense.plugin.ble.b.a.a aVar) {
        this.a = aVar;
    }

    public String e() {
        return this.b;
    }

    public int f() {
        return this.c;
    }

    public String g() {
        return this.d;
    }

    public String h() {
        return this.e;
    }

    public String i() {
        return this.f;
    }

    public String j() {
        return this.g;
    }

    public String toString() {
        return "ActionEventInfo [eventType=" + this.a + ", startTime=" + this.b + ", count=" + this.c + ", status=" + this.d + ", remark=" + this.e + ", sourceData=" + this.f + ", dataType=" + this.g + ", isSuccess=" + this.h + ", eventCount=" + this.i + "]";
    }
}
