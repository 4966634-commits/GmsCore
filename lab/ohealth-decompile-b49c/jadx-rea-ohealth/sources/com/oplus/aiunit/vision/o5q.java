package com.oplus.aiunit.vision;

import android.annotation.SuppressLint;
import com.lifesense.plugin.ble.data.LSAppCategory;
import com.lifesense.plugin.ble.data.LSProtocolType;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;

/* loaded from: classes7.dex */
public class o5q {
    public static n6q a = n6q.o();

    public static int a(int i, int i2) {
        int i3 = i / 100;
        if (i == i2 || i2 > i) {
            return 100;
        }
        if (i2 % i3 >= i3) {
            return 0;
        }
        int i4 = i2 / i3;
        if (i4 == 100 || i4 > 100) {
            return 99;
        }
        return i4;
    }

    public static String b(String str) {
        if (str == null || str.length() == 0) {
            return str;
        }
        try {
            int iLastIndexOf = str.lastIndexOf(":");
            String hexString = Integer.toHexString(o3q.c((byte) (Integer.parseInt(str.substring(iLastIndexOf + 1), 16) - 2)));
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append(str.substring(0, iLastIndexOf));
            stringBuffer.append(":");
            stringBuffer.append(o3q.w(hexString, 2));
            return stringBuffer.toString().toUpperCase();
        } catch (Exception unused) {
            return str;
        }
    }

    public static String c(String str, List list) {
        if (list == null || list.size() <= 0) {
            return "00";
        }
        String string = n6q.o().n(list).toString();
        return LSProtocolType.WechatActivityTracker.toString().equalsIgnoreCase(string) ? (str == null || str.length() <= 0) ? "04" : (str.startsWith("LS_SCA") || str.startsWith("LS_W")) ? "01" : (str.equals("1LS_G") || str.equals("LS_SHK")) ? "06" : "04" : LSProtocolType.A6.toString().equalsIgnoreCase(string) ? (str == null || !str.startsWith("LS2")) ? "01" : "02" : d(list);
    }

    public static String d(List list) {
        if (list == null || list.size() <= 0) {
            return "00";
        }
        Iterator it = list.iterator();
        String str = "00";
        while (it.hasNext()) {
            UUID uuid = (UUID) it.next();
            String strC = a.C(uuid.toString());
            if (strC != "00") {
                m5q.c(d5q.class, "set device type—?" + strC + " uuid—?" + uuid.toString().substring(4, 8), 3);
                return strC;
            }
            str = strC;
        }
        return str;
    }

    public static String e(byte[] bArr, String str, String str2) {
        String str3;
        StringBuilder sb = null;
        if (str == null || str.length() == 0) {
            str3 = "faield to parse device broadcast name,protocol is null..." + str2;
        } else {
            if (str.equals(LSProtocolType.A4.toString())) {
                byte[] bArrE = o3q.E(bArr);
                if (bArr != null && bArrE.length > 0) {
                    sb = new StringBuilder(bArrE.length);
                    for (byte b : bArrE) {
                        sb.append(String.format("%02X ", Byte.valueOf(b)));
                    }
                }
                String strSubstring = sb.toString().replace(" ", "").substring(r9.length() - 12);
                m5q.c(d5q.class, "current scan device broadcast name:" + h(bArr) + "; broadcast Id=" + strSubstring, 3);
                return strSubstring;
            }
            if (str.equals(LSProtocolType.A5.toString()) || str.equals(LSProtocolType.WechatActivityTracker.toString()) || str.equals(LSProtocolType.WechatCallAT.toString()) || str.equals(LSProtocolType.WechatScale.toString()) || str.equals(LSProtocolType.A6.toString())) {
                return str2.replace(":", "");
            }
            String strH = h(bArr);
            if (strH != null) {
                m5q.c(d5q.class, "current scan device broadcast name:" + strH + "[" + str2 + "]; ;protocol :" + str, 3);
                return strH;
            }
            str3 = "Failed to parse device broadcast name:" + strH + "[" + str2 + "]";
        }
        m5q.c(d5q.class, str3, 3);
        return null;
    }

    public static List f(byte[] bArr) {
        byte b;
        ArrayList arrayList = new ArrayList();
        try {
            ByteBuffer byteBufferOrder = ByteBuffer.wrap(bArr).order(ByteOrder.LITTLE_ENDIAN);
            while (byteBufferOrder.remaining() > 2 && (b = byteBufferOrder.get()) != 0) {
                byte b2 = byteBufferOrder.get();
                if (b2 == 2 || b2 == 3) {
                    while (b >= 2) {
                        UUID uuidFromString = UUID.fromString(String.format("%08x-0000-1000-8000-00805f9b34fb", Short.valueOf(byteBufferOrder.getShort())));
                        if (!arrayList.contains(uuidFromString)) {
                            arrayList.add(uuidFromString);
                        }
                        b = (byte) (b - 2);
                    }
                } else if (b2 == 6 || b2 == 7) {
                    while (b >= 16) {
                        arrayList.add(new UUID(byteBufferOrder.getLong(), byteBufferOrder.getLong()));
                        b = (byte) (b - 16);
                    }
                } else {
                    byteBufferOrder.position((byteBufferOrder.position() + b) - 1);
                }
            }
        } catch (Exception unused) {
        }
        return arrayList;
    }

    public static String g(String str, List list) {
        LSProtocolType lSProtocolType;
        if (list != null && list.size() > 0) {
            String string = n6q.o().n(list).toString();
            if (string != null && LSProtocolType.WechatActivityTracker.toString().equalsIgnoreCase(string) && str != null && str.length() > 0) {
                if (str.startsWith("LS_SCA") || str.startsWith("LS_W") || str.startsWith("1LS_W")) {
                    lSProtocolType = LSProtocolType.WechatScale;
                } else if (str.startsWith("1LS_G") || str.startsWith("LS_SHK")) {
                    lSProtocolType = LSProtocolType.WechatGlucoseMeter;
                }
            }
            return string;
        }
        lSProtocolType = LSProtocolType.Unknown;
        return lSProtocolType.toString();
    }

    @SuppressLint({"NewApi"})
    public static String h(byte[] bArr) {
        byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
        byte[] bArr2 = null;
        int i = 0;
        while (i < bArrCopyOf.length - 2) {
            int i2 = i + 1;
            int i3 = bArrCopyOf[i];
            if (i3 == 0) {
                break;
            }
            i += 2;
            byte b = bArrCopyOf[i2];
            if (b == 8 || b == 9) {
                bArr2 = new byte[i3];
                int i4 = 0;
                while (i3 > 1) {
                    bArr2[i4] = bArrCopyOf[i];
                    i4++;
                    i3--;
                    i++;
                }
            } else {
                i += i3 - 1;
            }
        }
        if (bArr2 == null || bArr2.length <= 0) {
            return null;
        }
        return o3q.F(o3q.E(bArr2));
    }

    public static boolean i(int i, int i2) {
        return ((i >> i2) & 1) == 1;
    }

    public static boolean j(String str) {
        if (str == null || str.length() <= 0) {
            return false;
        }
        return str.startsWith("LsD") || str.startsWith("LsDfu");
    }

    public static int k(byte[] bArr) {
        byte b = 1;
        int i = 0;
        while (i < bArr.length - 2) {
            int i2 = i + 1;
            byte b2 = bArr[i];
            if (b2 == 0) {
                break;
            }
            int i3 = i + 2;
            if (bArr[i2] == -1 && b2 >= 11) {
                b = bArr[i + 6];
            }
            i = i3 + (b2 - 1);
        }
        return b;
    }

    public static LSAppCategory l(String str) throws NumberFormatException {
        if (str == null) {
            return null;
        }
        String str2 = new String(str);
        if (str.startsWith("AA01")) {
            str2 = str2.substring(4);
        }
        if (str2.length() < 4) {
            return null;
        }
        int i = Integer.parseInt(str2.substring(2, 4), 16);
        if (i == 2) {
            return LSAppCategory.All;
        }
        if (i == 254) {
            return LSAppCategory.SeWellness;
        }
        switch (i) {
            case 4:
                return LSAppCategory.Sms;
            case 5:
                return LSAppCategory.Wechat;
            case 6:
                return LSAppCategory.QQ;
            case 7:
                return LSAppCategory.Facebook;
            case 8:
                return LSAppCategory.Twitter;
            case 9:
                return LSAppCategory.Line;
            case 10:
                return LSAppCategory.Gmail;
            case 11:
                return LSAppCategory.KaKao;
            case 12:
                return LSAppCategory.WhatsApp;
            default:
                return null;
        }
    }

    public static String m(byte[] bArr) {
        String strY = "";
        int i = 0;
        while (i < bArr.length - 2) {
            int i2 = i + 1;
            byte b = bArr[i];
            if (b == 0) {
                break;
            }
            int i3 = i + 2;
            if (bArr[i2] == -1 && b >= 11) {
                strY = o3q.y(o3q.m(bArr, i3, i + 4));
            }
            i = i3 + (b - 1);
        }
        return strY;
    }

    public static boolean n(String str) {
        if (str == null) {
            return false;
        }
        String str2 = new String(str);
        if (str.startsWith("AA01")) {
            str2 = str2.substring(4);
        }
        return str2.length() >= 6 && Integer.parseInt(str2.substring(4, 6), 16) == 1;
    }

    public static String o(byte[] bArr) {
        String strY = "";
        int i = 0;
        while (i < bArr.length - 2) {
            int i2 = i + 1;
            byte b = bArr[i];
            if (b == 0) {
                break;
            }
            int i3 = i + 2;
            if (bArr[i2] == -1 && b >= 11) {
                strY = o3q.y(o3q.m(bArr, i + 4, i + 6));
            }
            i = i3 + (b - 1);
        }
        return strY;
    }

    public static boolean p(byte[] bArr) {
        return bArr != null && (Integer.parseInt(o3q.y(new byte[]{bArr[0]}), 16) & 128) == 128;
    }

    public static String q(byte[] bArr) {
        String str = "";
        int i = 0;
        while (i < bArr.length - 2) {
            try {
                int i2 = i + 1;
                int i3 = bArr[i] & 255;
                if (i3 == 0) {
                    break;
                }
                int i4 = i + 2;
                if ((bArr[i2] & 255) == 255) {
                    str = str + o3q.y(o3q.m(bArr, i4, (i3 - 1) + i4));
                }
                i = i4 + (i3 - 1);
            } catch (Exception unused) {
            }
        }
        return str;
    }

    public static int r(byte[] bArr) {
        try {
            if (bArr.length >= 11) {
                byte[] bArr2 = new byte[6];
                System.arraycopy(bArr, 2, bArr2, 0, 6);
                o3q.y(bArr2).toUpperCase();
                byte[] bArr3 = new byte[1];
                System.arraycopy(bArr, 10, bArr3, 0, 1);
                return o3q.c(bArr3[0]);
            }
        } catch (Exception unused) {
        }
        return 0;
    }

    public static String s(byte[] bArr) {
        try {
            byte[] bArr2 = new byte[6];
            if (bArr.length >= 11) {
                System.arraycopy(bArr, 2, bArr2, 0, 6);
            } else {
                System.arraycopy(bArr, bArr.length - 6, bArr2, 0, 6);
            }
            return o3q.y(bArr2).toUpperCase();
        } catch (Exception unused) {
            return "";
        }
    }
}
