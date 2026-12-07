package ic0;

import android.annotation.SuppressLint;
import android.app.Notification;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import com.lifesense.plugin.ble.data.LSAppCategory;
import com.oplus.aiunit.vision.n4;
import com.oplus.aiunit.vision.s6q;
import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: classes7.dex */
public class c {
    public byte[] a;

    public static int b(Context context) {
        Cursor cursorQuery = context.getContentResolver().query(Uri.parse("content://sms"), null, "type = 1 and read = 0", null, null);
        if (cursorQuery == null) {
            return 1;
        }
        int count = cursorQuery.getCount();
        cursorQuery.close();
        return count;
    }

    public static LSAppCategory d(Context context, String str) {
        return (str == null || str.length() == 0) ? LSAppCategory.Unknown : "com.tencent.mm".equalsIgnoreCase(str) ? LSAppCategory.Wechat : "jp.naver.line.android".equalsIgnoreCase(str) ? LSAppCategory.Line : "com.google.android.gm".equalsIgnoreCase(str) ? LSAppCategory.Gmail : "com.whatsapp".equalsIgnoreCase(str) ? LSAppCategory.WhatsApp : "com.sewellness.android".equalsIgnoreCase(str) ? LSAppCategory.SeWellness : "com.kakao.talk".equalsIgnoreCase(str) ? LSAppCategory.KaKao : "com.tencent.mobileqq".equalsIgnoreCase(str) ? LSAppCategory.QQ : "com.facebook.katana".equalsIgnoreCase(str) ? LSAppCategory.Facebook : "com.twitter.android".equalsIgnoreCase(str) ? LSAppCategory.Twitter : "cn.com.tianruihealth".equalsIgnoreCase(str) ? LSAppCategory.TianruiHealth : "com.whatsapp".equalsIgnoreCase(str) ? LSAppCategory.WhatsApp : "tw.com.wgh3h".equalsIgnoreCase(str) ? LSAppCategory.WoWgoHealth : "tw.com.wgh3h_SEE".equalsIgnoreCase(str) ? LSAppCategory.iCare : "com.instagram.android".equalsIgnoreCase(str) ? LSAppCategory.Instagram : LSAppCategory.Other;
    }

    @SuppressLint({"NewApi"})
    public static n4 e(Context context, String str, Notification notification) {
        try {
            if (notification == null) {
                Objects.toString(notification);
                return null;
            }
            Bundle bundle = notification.extras;
            if (bundle == null) {
                Objects.toString(bundle);
                return null;
            }
            if (notification.tickerText == null) {
                Objects.toString(notification.tickerText);
                return null;
            }
            n4 n4Var = new n4(LSAppCategory.Unknown);
            n4Var.j(str);
            String string = bundle.getString(NotificationCompat.EXTRA_TITLE);
            CharSequence charSequence = bundle.getCharSequence(NotificationCompat.EXTRA_TEXT);
            if (TextUtils.isEmpty(string)) {
                return null;
            }
            n4Var.h(TextUtils.isEmpty(charSequence) ? "" : charSequence.toString());
            n4Var.l(string);
            n4Var.b(d(context, n4Var.e()));
            return n4Var;
        } catch (Exception unused) {
            return null;
        }
    }

    public static String f(String str, Context context) {
        try {
            String strE = s6q.e(context, str);
            if (strE != null) {
                if (strE.length() != 0) {
                    return strE;
                }
            }
        } catch (Exception unused) {
        }
        return str;
    }

    public static String g(String str, String str2) {
        String strN = n(str);
        int iIndexOf = strN.indexOf(":");
        return iIndexOf != -1 ? strN.substring(0, iIndexOf) : str2;
    }

    public static String l(String str, String str2) {
        String strN = n(str);
        String strG = g(strN, str2);
        int iIndexOf = strN.indexOf(strG + ":");
        if (iIndexOf == 0) {
            return strN.substring((strG + ":").length());
        }
        if (iIndexOf != -1) {
            return strN;
        }
        return " " + strN;
    }

    public static String n(String str) {
        Matcher matcher = Pattern.compile("^\\[\\d+条\\]").matcher(str);
        return matcher.find() ? str.substring(matcher.group().length()) : str;
    }

    public static int p(String str) {
        Matcher matcher = Pattern.compile("\\[\\d+条\\]").matcher(str);
        if (matcher.find()) {
            String strGroup = matcher.group();
            if (str.indexOf(strGroup) == 0) {
                return Integer.parseInt(strGroup.substring(strGroup.indexOf("[") + 1, strGroup.indexOf("条]")));
            }
        }
        return 1;
    }

    public int a(byte b) {
        return b & 255;
    }

    public int c(byte[] bArr) {
        try {
            return new DataInputStream(new ByteArrayInputStream(bArr)).readInt();
        } catch (IOException unused) {
            return 0;
        }
    }

    public List h(byte[] bArr, int i) {
        if (bArr == null || bArr.length == 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        if (bArr.length <= i) {
            arrayList.add(bArr);
            return arrayList;
        }
        int i2 = 0;
        while (i2 < bArr.length - i) {
            byte[] bArr2 = new byte[i];
            System.arraycopy(bArr, i2, bArr2, 0, i);
            i2 += i;
            arrayList.add(bArr2);
        }
        int length = bArr.length - i2;
        byte[] bArr3 = new byte[length];
        System.arraycopy(bArr, i2, bArr3, 0, length);
        arrayList.add(bArr3);
        return arrayList;
    }

    public byte[] i(short s) {
        return new byte[]{(byte) ((s >> 8) & 255), (byte) (s & 255)};
    }

    public int j(short s) {
        return 65535 & s;
    }

    public int k(byte[] bArr) {
        try {
            return new DataInputStream(new ByteArrayInputStream(bArr)).readShort();
        } catch (IOException unused) {
            return 0;
        }
    }

    public int m(byte[] bArr) {
        if (bArr.length <= 0) {
            return 0;
        }
        int iA = 0;
        for (byte b : bArr) {
            iA += a(b);
        }
        return iA;
    }

    public byte[] o(int i) {
        return new byte[]{(byte) ((i >> 24) & 255), (byte) ((i >> 16) & 255), (byte) ((i >> 8) & 255), (byte) (i & 255)};
    }
}
