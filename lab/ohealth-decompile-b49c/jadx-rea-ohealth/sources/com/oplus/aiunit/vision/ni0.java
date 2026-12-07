package com.oplus.aiunit.vision;

import androidx.exifinterface.media.ExifInterface;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.sporthealth.blib.Consistents;
import com.lifesense.plugin.ble.data.other.AppStatus;

/* loaded from: classes7.dex */
public class ni0 {
    public boolean a;
    public boolean b;
    public boolean c;
    public boolean d;
    public boolean e;
    public boolean f;
    public boolean g;
    public boolean h;
    public boolean i;
    public AppStatus j = AppStatus.UNKOWN;

    public static String a(boolean z) {
        return z ? ExifInterface.GPS_DIRECTION_TRUE : UserInfo.SEX_FEMALE;
    }

    public String b() {
        String str;
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("{");
        if (AppStatus.BACKGROUND == this.j) {
            str = "appStatus:background,";
        } else {
            stringBuffer.append("PS:" + a(this.c) + Consistents.CONTACT_DOS);
            stringBuffer.append("GPS:" + a(this.g) + Consistents.CONTACT_DOS);
            stringBuffer.append("Sms:" + a(this.a) + Consistents.CONTACT_DOS);
            str = "Contacts:" + a(this.b) + Consistents.CONTACT_DOS;
        }
        stringBuffer.append(str);
        stringBuffer.append("NLS:[" + a(this.d) + ",isWork:" + a(this.e) + ",isBind:" + a(this.f) + "], ");
        StringBuilder sb = new StringBuilder();
        sb.append("NAS:[");
        sb.append(a(this.h));
        sb.append(",isConnect:");
        sb.append(a(this.i));
        sb.append("]");
        stringBuffer.append(sb.toString());
        stringBuffer.append("}");
        return stringBuffer.toString();
    }

    public void c(boolean z) {
        this.i = z;
    }

    public void d(boolean z) {
        this.d = z;
    }

    public void e(boolean z) {
        this.f = z;
    }

    public void f(boolean z) {
        this.e = z;
    }

    public String toString() {
        return "AppPermission [enableReadSms=" + this.a + ", enableReadContacts=" + this.b + ", enableReadPhoneState=" + this.c + ", enableReceiveNotify=" + this.d + ", isNotifyServiceWorking=" + this.e + ", isNotifyServiceBind=" + this.f + ", enableGps=" + this.g + ", enableAccessService=" + this.h + ", isAccessServiceWorking=" + this.i + ", applicationStatus=" + this.j + "]";
    }
}
