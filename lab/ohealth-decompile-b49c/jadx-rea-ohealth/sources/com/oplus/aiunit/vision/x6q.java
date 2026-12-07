package com.oplus.aiunit.vision;

import android.text.TextUtils;
import com.lifesense.plugin.ble.data.tracker.setting.ATEncourageType;
import com.lifesense.plugin.ble.data.tracker.setting.ATGpsStatus;
import com.lifesense.plugin.ble.data.tracker.setting.ATWeekDay;
import java.util.Calendar;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes7.dex */
public class x6q {
    public static byte a(List list) {
        int i;
        byte b = 0;
        if (list != null && list.size() > 0) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                switch (s8q.b[((ATWeekDay) it.next()).ordinal()]) {
                    case 1:
                        i = b | 1;
                        b = (byte) i;
                        break;
                    case 2:
                        i = b | 2;
                        b = (byte) i;
                        break;
                    case 3:
                        i = b | 4;
                        b = (byte) i;
                        break;
                    case 4:
                        i = b | 8;
                        b = (byte) i;
                        break;
                    case 5:
                        i = b | 16;
                        b = (byte) i;
                        break;
                    case 6:
                        i = b | 32;
                        b = (byte) i;
                        break;
                    case 7:
                        i = b | 64;
                        b = (byte) i;
                        break;
                }
            }
        }
        return b;
    }

    public static int b(String str) {
        if (str == null || str.lastIndexOf(":") == -1) {
            return 0;
        }
        return Integer.parseInt(str.substring(0, str.lastIndexOf(":")));
    }

    public static q4 c() {
        q4 q4Var = new q4();
        q4Var.u(60.0f);
        q4Var.q(1.7f);
        q4Var.s(ATEncourageType.Step);
        q4Var.t(100000);
        q4Var.r(0);
        q4Var.m(false);
        q4Var.p(true);
        q4Var.o("08:00");
        q4Var.n("22:00");
        return q4Var;
    }

    public static byte[] d(c3 c3Var, ATGpsStatus aTGpsStatus) {
        if (c3Var == null) {
            return null;
        }
        byte[] bArr = new byte[10];
        bArr[0] = -31;
        bArr[1] = (byte) c3Var.l();
        if (c3Var.l() == 1) {
            if (aTGpsStatus == null) {
                bArr[2] = (byte) ATGpsStatus.Unavailable.getGpsStatus();
            } else {
                bArr[2] = (byte) aTGpsStatus.getGpsStatus();
            }
            for (int i = 0; i < 7; i++) {
                bArr[i + 3] = 0;
            }
        } else {
            bArr[2] = 1;
            for (int i2 = 0; i2 < 7; i2++) {
                bArr[i2 + 3] = 0;
            }
        }
        return bArr;
    }

    public static byte[] e(q4 q4Var) {
        String strF;
        float fH;
        if (q4Var == null) {
            return null;
        }
        byte[] bArr = new byte[28];
        bArr[0] = (byte) 80;
        byte[] bArrH = h();
        bArr[1] = bArrH[0];
        bArr[2] = bArrH[1];
        bArr[3] = bArrH[2];
        bArr[4] = bArrH[3];
        if (q4Var.j() > 0.0f) {
            float fJ = q4Var.j();
            if (fJ > 300.0f) {
                fJ = 300.0f;
            }
            if (fJ < 5.0f) {
                fJ = 5.0f;
            }
            byte[] bArrS = o3q.s(o3q.f(fJ));
            bArr[5] = bArrS[0];
            bArr[6] = bArrS[1];
            bArr[7] = bArrS[2];
            bArr[8] = bArrS[3];
        } else {
            bArr[5] = -1;
            bArr[6] = 0;
            bArr[7] = 2;
            bArr[8] = 88;
        }
        if (q4Var.d() > 0.0f) {
            float fD = q4Var.d();
            if (fD > 3.0f) {
                fD = 3.0f;
            }
            if (fD < 0.5d) {
                fD = 0.5f;
            }
            byte[] bArrS2 = o3q.s(o3q.f(fD));
            bArr[9] = bArrS2[0];
            bArr[10] = bArrS2[1];
            bArr[11] = bArrS2[2];
            bArr[12] = bArrS2[3];
        } else {
            bArr[9] = -2;
            bArr[10] = 0;
            bArr[11] = 0;
            bArr[12] = -81;
        }
        bArr[13] = (byte) (q4Var.e() == null ? 0 : q4Var.e().getValue());
        byte[] bArrS3 = new byte[4];
        if (q4Var.e() == ATEncourageType.Step) {
            strF = o3q.g(Long.toHexString(q4Var.i()), 8);
        } else {
            if (q4Var.e() == ATEncourageType.Calories) {
                fH = q4Var.f();
            } else if (q4Var.e() == ATEncourageType.Distance) {
                fH = q4Var.g();
            } else if (q4Var.e() == ATEncourageType.ExerciseAmount) {
                fH = q4Var.h();
            } else {
                strF = "";
            }
            strF = o3q.f(fH);
        }
        if (strF != null && strF.length() > 1) {
            bArrS3 = o3q.s(strF);
        }
        bArr[14] = bArrS3[0];
        bArr[15] = bArrS3[1];
        bArr[16] = bArrS3[2];
        bArr[17] = bArrS3[3];
        bArr[18] = 0;
        bArr[19] = 0;
        bArr[20] = 0;
        bArr[21] = 0;
        if (q4Var.k()) {
            bArr[21] = 1;
        }
        bArr[22] = 0;
        bArr[23] = 1;
        if (!q4Var.l()) {
            bArr[23] = 0;
        }
        bArr[24] = (byte) b(q4Var.c());
        bArr[25] = (byte) g(q4Var.c());
        bArr[26] = (byte) b(q4Var.b());
        bArr[27] = (byte) g(q4Var.b());
        return bArr;
    }

    public static byte[] f(String str, String str2) {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(str2);
        stringBuffer.append(str);
        return o3q.n(stringBuffer.toString().toCharArray());
    }

    public static int g(String str) {
        if (str == null || str.lastIndexOf(":") == -1) {
            return 0;
        }
        return Integer.parseInt(str.substring(str.lastIndexOf(":") + 1, str.length()));
    }

    public static byte[] h() {
        return o3q.n(o3q.w(Long.toHexString(Calendar.getInstance().getTimeInMillis() / 1000), 8).toCharArray());
    }

    public static byte[] i(String str, String str2) throws NumberFormatException {
        String strSubstring;
        if (str2 == null || str2.length() <= 2) {
            strSubstring = String.format("%02X", Long.valueOf(Long.parseLong(Integer.toHexString(d5q.A() / 3600000), 16)));
            if (strSubstring.length() > 2) {
                strSubstring = strSubstring.substring(strSubstring.length() - 2, strSubstring.length());
            }
        } else {
            strSubstring = j(d5q.y());
            if (strSubstring == null || strSubstring.length() == 0) {
                strSubstring = "50";
            }
        }
        String strY = o3q.y(h());
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(str);
        stringBuffer.append(strY);
        stringBuffer.append(strSubstring);
        stringBuffer.append("02");
        return o3q.n(stringBuffer.toString().toCharArray());
    }

    public static String j(String str) throws NumberFormatException {
        String hexString = null;
        if (str != null && str.length() != 0) {
            try {
                boolean zContains = str.contains("-");
                int i = Integer.parseInt(str.substring(4, 6));
                int i2 = Integer.parseInt(str.substring(7));
                if (zContains) {
                    i2 = -i2;
                    i = -i;
                }
                int i3 = (((i * 60) + i2) / 15) + 48;
                if (i3 < 0) {
                    return null;
                }
                hexString = Integer.toHexString(i3);
                if (hexString.length() < 2) {
                    return "0" + hexString;
                }
            } catch (Exception unused) {
            }
        }
        return hexString;
    }

    public static String k(String str, String str2) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            try {
                if (str.equalsIgnoreCase(str2.replace(":", ""))) {
                    return null;
                }
                return str.toUpperCase();
            } catch (Exception unused) {
            }
        }
        return null;
    }

    public static int l(String str, String str2) {
        if (str == null || str.lastIndexOf(":") == -1 || str2 == null || str2.lastIndexOf(":") == -1) {
            return 0;
        }
        return ((b(str2) * 60) + g(str2)) - ((b(str) * 60) + g(str));
    }

    public static String m(String str) throws NumberFormatException {
        if (str != null && str.length() >= 12) {
            try {
                String strSubstring = str.substring(0, 6);
                String strSubstring2 = str.substring(6, str.length());
                long j = Long.parseLong(strSubstring, 16);
                long j2 = Long.parseLong(strSubstring2, 16);
                return String.format("%08d", Long.valueOf(j)) + String.format("%08d", Long.valueOf(j2));
            } catch (Exception unused) {
            }
        }
        return null;
    }
}
