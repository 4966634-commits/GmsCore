package com.lifesense.plugin.ble.device.proto.A5.parser;

import android.annotation.SuppressLint;
import com.oplus.aiunit.vision.i9q;
import com.oplus.aiunit.vision.m5q;
import com.oplus.aiunit.vision.o3q;
import com.oplus.aiunit.vision.o5q;
import com.oplus.aiunit.vision.p9q;
import com.oplus.aiunit.vision.q8q;
import com.oplus.aiunit.vision.y8q;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;

@SuppressLint({"UseSparseArrays"})
/* loaded from: classes7.dex */
public class a extends i9q {
    public y8q e;
    public int j;
    public q8q k;
    public q8q l;
    public String o;
    public e d = e.UNKNOWN;
    public Map f = new HashMap();
    public HashMap g = new HashMap();
    public String h = "";
    public int i = 0;
    public StringBuffer m = new StringBuffer();
    public boolean n = true;

    public a(String str, y8q y8qVar) {
        this.o = str;
        this.e = y8qVar;
    }

    public static int G(String str) {
        if (str == null || str.length() == 0) {
            return 0;
        }
        try {
            return Integer.parseInt(str, 16);
        } catch (Exception unused) {
            return 255;
        }
    }

    public static List w(String str) {
        try {
            byte[] bArrL = o3q.l(str);
            if (bArrL != null && bArrL.length > 0) {
                if (bArrL.length > 249) {
                    byte[] bArr = new byte[249];
                    System.arraycopy(bArrL, 0, bArr, 0, 249);
                    bArrL = bArr;
                }
                int length = bArrL.length;
                int i = length + 4;
                ByteBuffer byteBufferAllocate = ByteBuffer.allocate(i);
                ByteOrder byteOrder = ByteOrder.BIG_ENDIAN;
                ByteBuffer byteBufferOrder = byteBufferAllocate.order(byteOrder);
                byteBufferOrder.put((byte) 1);
                byteBufferOrder.put((byte) 0);
                byteBufferOrder.put(bArrL);
                byte[] bArrCopyOf = Arrays.copyOf(byteBufferOrder.array(), byteBufferOrder.position());
                int iH = o3q.H(bArrCopyOf);
                ByteBuffer byteBufferOrder2 = ByteBuffer.allocate(length + 5).order(byteOrder);
                byteBufferOrder2.put((byte) i);
                byteBufferOrder2.put(bArrCopyOf);
                byteBufferOrder2.putShort((short) iH);
                ArrayList arrayListI = o3q.i(Arrays.copyOf(byteBufferOrder2.array(), byteBufferOrder2.position()), 19);
                ArrayList arrayList = new ArrayList();
                int i2 = 0;
                while (i2 < arrayListI.size()) {
                    byte[] bArr2 = (byte[]) arrayListI.get(i2);
                    byte[] bArr3 = new byte[bArr2.length + 1];
                    i2++;
                    bArr3[0] = (byte) i2;
                    System.arraycopy(bArr2, 0, bArr3, 1, bArr2.length);
                    arrayList.add(bArr3);
                }
                return arrayList;
            }
        } catch (Exception unused) {
        }
        return null;
    }

    @SuppressLint({"DefaultLocale"})
    public static String y(String str, int i) {
        String str2 = "";
        for (int i2 = 0; i2 < i - str.length(); i2++) {
            str2 = str2 + "0";
        }
        return str2 + str;
    }

    public final int A(Map map) {
        int size = 0;
        if (map != null) {
            Iterator it = map.entrySet().iterator();
            while (it.hasNext()) {
                HashMap map2 = (HashMap) ((Map.Entry) it.next()).getValue();
                if (map2 != null) {
                    size = map2.size();
                    Iterator it2 = map2.values().iterator();
                    while (it2.hasNext()) {
                        if (((q8q) it2.next()) == null) {
                            size--;
                        }
                    }
                }
            }
        }
        return size;
    }

    public final String B(Map map) {
        if (map == null) {
            return "";
        }
        StringBuffer stringBuffer = new StringBuffer();
        Iterator it = map.entrySet().iterator();
        int i = 0;
        while (it.hasNext()) {
            HashMap map2 = (HashMap) ((Map.Entry) it.next()).getValue();
            if (map2 != null) {
                for (int i2 = 0; i2 < map2.size(); i2++) {
                    q8q q8qVar = (q8q) map2.get(Integer.valueOf(i2));
                    if (q8qVar != null) {
                        if (q8qVar.f() != null && q8qVar.f().length() > 0) {
                            i = q8qVar.i();
                        }
                        if (q8qVar.q() != null && q8qVar.q().length() > 0) {
                            stringBuffer.append(q8qVar.q());
                        }
                    }
                }
            }
        }
        String strReplace = stringBuffer.toString().replace(" ", "");
        if (i <= 0) {
            return strReplace;
        }
        int i3 = (i - 4) * 2;
        this.k.n(strReplace.substring(r0.length() - 8, strReplace.substring(0, i3 + 8).length()));
        return strReplace.substring(0, i3);
    }

    @SuppressLint({"DefaultLocale"})
    public final byte[] C(String str) {
        if (str == null || str.equals("")) {
            return null;
        }
        String upperCase = str.toUpperCase();
        int length = upperCase.length() / 2;
        char[] charArray = upperCase.toCharArray();
        byte[] bArr = new byte[length];
        for (int i = 0; i < length; i++) {
            int i2 = i * 2;
            bArr[i] = (byte) (r(charArray[i2 + 1]) | (r(charArray[i2]) << 4));
        }
        return bArr;
    }

    public final void D(long[] jArr) {
        for (int i = 0; i < 256; i++) {
            long j = i;
            for (int i2 = 0; i2 < 8; i2++) {
                j = (j & 1) == 1 ? (j >> 1) ^ 3988292384L : j >> 1;
            }
            jArr[i] = j;
        }
    }

    public final String E(byte[] bArr, String str) {
        if (bArr != null && str != null && str.length() > 0) {
            byte[] bArr2 = new byte[2];
            System.arraycopy(bArr, 4, bArr2, 0, 2);
            String strP = p(bArr2);
            if (strP != null && str.equalsIgnoreCase(strP)) {
                return strP;
            }
        }
        return null;
    }

    public final boolean F(String str) {
        Map map = this.f;
        return (map == null || map.isEmpty() || this.f.containsKey(str)) ? false : true;
    }

    public final q8q H(byte[] bArr, int i, int i2, String str, String str2) {
        String strP;
        int i3;
        byte[] bArr2;
        String strP2;
        int i4 = 0;
        String strE = null;
        if (bArr == null) {
            return null;
        }
        q8q q8qVar = new q8q();
        if (!o5q.p(bArr)) {
            q8qVar.g(Integer.parseInt(p(new byte[]{bArr[0]}), 16));
            int length = bArr.length - 1;
            byte[] bArr3 = new byte[length];
            while (i4 < length) {
                int i5 = i4 + 1;
                bArr3[i4] = bArr[i5];
                i4 = i5;
            }
            q8qVar.k(p(bArr3));
            q8qVar.j(length);
            return q8qVar;
        }
        String strP3 = p(new byte[]{bArr[0], bArr[1]});
        String strP4 = p(new byte[]{bArr[2]});
        String strP5 = p(new byte[]{bArr[3]});
        if (E(bArr, str2) != null) {
            strE = E(bArr, str2);
            strP = p(new byte[]{bArr[6]});
        } else {
            strP = p(new byte[]{bArr[4]});
        }
        int length2 = bArr.length - 4;
        if (Integer.parseInt(strP4, 16) <= length2) {
            bArr2 = new byte[Integer.parseInt(strP4, 16)];
            if (Integer.parseInt(strP4, 16) == length2) {
                i3 = 0;
                strP2 = p(new byte[]{bArr[bArr.length - 4], bArr[bArr.length - 3], bArr[bArr.length - 2], bArr[bArr.length - 1]});
            } else {
                i3 = 0;
                int i6 = length2 - Integer.parseInt(strP4, 16);
                strP2 = p(new byte[]{bArr[(bArr.length - 4) - i6], bArr[(bArr.length - 3) - i6], bArr[(bArr.length - 2) - i6], bArr[(bArr.length - 1) - i6]});
            }
            q8qVar.n(strP2);
        } else {
            i3 = 0;
            bArr2 = new byte[bArr.length - 4];
        }
        for (int i7 = i3; i7 < bArr2.length; i7++) {
            bArr2[i7] = bArr[i7 + 4];
        }
        String strP6 = p(bArr2);
        q8qVar.h(strP3);
        q8qVar.b(Integer.parseInt(strP4, 16));
        q8qVar.m(((int) Math.ceil((Integer.parseInt(strP4, 16) - 16) / 19.0d)) + 1);
        q8qVar.g(Integer.parseInt(strP5, 16));
        q8qVar.c(strP);
        q8qVar.j(bArr2.length);
        q8qVar.k(strP6);
        q8qVar.p(strE);
        return q8qVar;
    }

    public void I(UUID uuid, byte[] bArr, String str) {
        HashMap map;
        y8q y8qVar;
        if (bArr != null) {
            this.d = (uuid != null && p9q.u.equals(uuid)) ? e.LOGIN_REQUEST_PACKAGE : e.MEASURE_DATA_PACKAGE;
            if (!o5q.p(bArr)) {
                q8q q8qVar = this.l;
                if (q8qVar == null) {
                    return;
                }
                q8q q8qVarH = H(bArr, this.i, q8qVar.o(), this.l.q(), str);
                Map map2 = this.f;
                if (map2 == null || !map2.containsKey(this.h) || (map = (HashMap) this.f.get(this.h)) == null) {
                    return;
                }
                map.put(Integer.valueOf(q8qVarH.l() - 1), q8qVarH);
                this.f.remove(this.h);
                this.f.put(this.h, map);
                this.l = q8qVarH;
                if (t(q8qVarH)) {
                    String strB = B(this.f);
                    this.k.k(strB);
                    this.k.j((strB.length() / 2) + 4);
                    q(this.k);
                    return;
                }
                return;
            }
            q8q q8qVarH2 = H(bArr, 0, 0, "", str);
            if (q8qVarH2 == null || q8qVarH2.f() == null || q8qVarH2.f().length() <= 0) {
                m5q.c(this, "Error,failed to parse pedometer data package....", 1);
                return;
            }
            if (F(q8qVarH2.f()) && (y8qVar = this.e) != null) {
                y8qVar.b(this.o, ((HashMap) this.f.get(this.h)).values());
            }
            this.k = q8qVarH2;
            this.l = q8qVarH2;
            this.i = q8qVarH2.i();
            this.h = q8qVarH2.f();
            this.j = q8qVarH2.t();
            this.g.put(Integer.valueOf(q8qVarH2.l() - 1), q8qVarH2);
            this.f.put(q8qVarH2.f(), this.g);
            if (t(this.k)) {
                this.k.k(B(this.f));
                q(this.k);
            }
        }
    }

    public final int J(char c, int i) {
        int iDigit = Character.digit(c, 16);
        if (iDigit != -1) {
            return iDigit;
        }
        throw new RuntimeException("Illegal hexadecimal character " + c + " at index " + i);
    }

    @Override // com.oplus.aiunit.vision.i9q
    public void n(UUID uuid, byte[] bArr, String str) {
        HashMap map;
        y8q y8qVar;
        if (bArr != null) {
            this.d = (uuid != null && p9q.u.equals(uuid)) ? e.LOGIN_REQUEST_PACKAGE : e.MEASURE_DATA_PACKAGE;
            if (!o5q.p(bArr)) {
                q8q q8qVar = this.l;
                if (q8qVar == null) {
                    return;
                }
                q8q q8qVarH = H(bArr, this.i, q8qVar.o(), this.l.q(), str);
                Map map2 = this.f;
                if (map2 == null || !map2.containsKey(this.h) || (map = (HashMap) this.f.get(this.h)) == null) {
                    return;
                }
                map.put(Integer.valueOf(q8qVarH.l() - 1), q8qVarH);
                this.f.remove(this.h);
                this.f.put(this.h, map);
                this.l = q8qVarH;
                if (t(q8qVarH)) {
                    String strB = B(this.f);
                    this.k.k(strB);
                    this.k.j((strB.length() / 2) + 4);
                    q(this.k);
                    return;
                }
                return;
            }
            q8q q8qVarH2 = H(bArr, 0, 0, "", str);
            if (q8qVarH2 == null || q8qVarH2.f() == null || q8qVarH2.f().length() <= 0) {
                m5q.c(this, "Error,failed to parse pedometer data package....", 1);
                return;
            }
            if (F(q8qVarH2.f()) && (y8qVar = this.e) != null) {
                y8qVar.b(this.o, ((HashMap) this.f.get(this.h)).values());
            }
            this.k = q8qVarH2;
            this.l = q8qVarH2;
            this.i = q8qVarH2.i();
            this.h = q8qVarH2.f();
            this.j = q8qVarH2.t();
            this.g.put(Integer.valueOf(q8qVarH2.l() - 1), q8qVarH2);
            this.f.put(q8qVarH2.f(), this.g);
            if (t(this.k)) {
                this.k.k(B(this.f));
                q(this.k);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x008f A[PHI: r4
  0x008f: PHI (r4v3 int) = (r4v2 int), (r4v4 int) binds: [B:22:0x00a5, B:18:0x008d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0095  */
    @Override // com.oplus.aiunit.vision.i9q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public byte[] o(String str, byte[] bArr, String str2) {
        int i;
        String strSubstring;
        int length;
        if (str == null || str.length() <= 0 || bArr == null) {
            return null;
        }
        String strP = p(bArr);
        if (str2 != null && str2.length() > 2) {
            strP = str2 + strP;
        }
        String strZ = z(strP);
        String strY = y(Integer.toHexString((strP.length() / 2) + 4), 2);
        int iCeil = ((int) Math.ceil((Integer.parseInt(strY, 16) - 16) / 19.0d)) + 1;
        StringBuffer stringBuffer = new StringBuffer();
        if (iCeil > 1) {
            String str3 = strP + strZ;
            stringBuffer.append(str);
            stringBuffer.append(strY);
            int i2 = 0;
            int i3 = 1;
            while (i3 <= iCeil) {
                stringBuffer.append(String.format("%02X", Byte.valueOf(Byte.parseByte(Integer.toHexString(i3), 16))));
                int length2 = str3.length();
                if (i3 == 1) {
                    i = 32;
                    if (length2 - 32 >= 0) {
                        strSubstring = str3.substring(i2, i);
                        length = i;
                    } else {
                        strSubstring = str3.substring(i2, str3.length());
                        length = str3.length();
                    }
                } else {
                    i = i2 + 38;
                    if (length2 - i >= 0) {
                    }
                }
                stringBuffer.append(strSubstring);
                i3++;
                i2 = length;
            }
        } else {
            stringBuffer.append(str);
            stringBuffer.append(strY);
            stringBuffer.append("01");
            stringBuffer.append(strP);
            stringBuffer.append(strZ);
        }
        return o3q.s(stringBuffer.toString());
    }

    @SuppressLint({"DefaultLocale"})
    public final String p(byte[] bArr) {
        StringBuilder sb;
        String string = "";
        if (bArr == null) {
            return "";
        }
        for (byte b : bArr) {
            String hexString = Integer.toHexString(b & 255);
            if (hexString.length() == 1) {
                sb = new StringBuilder();
                sb.append(string);
                string = "0";
            } else {
                sb = new StringBuilder();
            }
            sb.append(string);
            sb.append(hexString);
            string = sb.toString();
        }
        return string.toUpperCase().trim();
    }

    public final void q(q8q q8qVar) {
        if (q8qVar == null || this.e == null) {
            return;
        }
        try {
            q8q q8qVar2 = new q8q();
            q8qVar2.k(q8qVar.q());
            q8qVar2.n(q8qVar.r());
            q8qVar2.j(q8qVar.o());
            q8qVar2.g(q8qVar.l());
            q8qVar2.c(q8qVar.a());
            q8qVar2.h(q8qVar.f());
            q8qVar2.b(q8qVar.i());
            q8qVar2.m(q8qVar.t());
            q8qVar2.p(q8qVar.u());
            byte[] bArrS = o3q.s(q8qVar2.q());
            if (bArrS != null && bArrS.length > 2) {
                int length = bArrS.length - 2;
                byte[] bArr = new byte[length];
                System.arraycopy(bArrS, 2, bArr, 0, length);
                q8qVar2.e(bArr);
            }
            q8qVar2.d(s(q8qVar2.r(), z(q8qVar2.q())));
            if (this.d == e.LOGIN_REQUEST_PACKAGE) {
                this.e.c(this.o, q8qVar2);
            } else {
                this.e.a(this.o, q8qVar2);
            }
            HashMap map = this.g;
            if (map != null) {
                map.clear();
            }
            Map map2 = this.f;
            if (map2 != null) {
                map2.clear();
            }
        } catch (Exception e) {
            m(j(null, "callback parse results has exception >>" + e.toString() + "; data=" + q8qVar.toString(), com.lifesense.plugin.ble.b.a.a.Warning_Message, null, true));
        }
    }

    public final byte r(char c) {
        return (byte) "0123456789ABCDEF".indexOf(c);
    }

    public final boolean s(String str, String str2) {
        if (str == null || str.length() <= 0 || str2 == null || str2.length() <= 0) {
            return false;
        }
        return str.equalsIgnoreCase(str2);
    }

    public final boolean t(q8q q8qVar) {
        if (q8qVar != null) {
            int iL = q8qVar.l();
            int i = this.j;
            if (iL == i && i == A(this.f)) {
                return true;
            }
            int i2 = this.j;
            if (iL < i2 && i2 == A(this.f)) {
                return true;
            }
        }
        return false;
    }

    public final long u(byte[] bArr) {
        long[] jArr = new long[256];
        D(jArr);
        long j = 0;
        for (byte b : bArr) {
            j = (j >> 8) ^ jArr[(int) ((b ^ j) & 255)];
        }
        return j;
    }

    public final byte[] v(char[] cArr) {
        int length = cArr.length;
        if ((length & 1) != 0) {
            throw new RuntimeException("Odd number of characters.");
        }
        byte[] bArr = new byte[length >> 1];
        int i = 0;
        int i2 = 0;
        while (i < length) {
            int i3 = i + 1;
            int iJ = (J(cArr[i], i) << 4) | J(cArr[i3], i3);
            i += 2;
            bArr[i2] = (byte) (iJ & 255);
            i2++;
        }
        return bArr;
    }

    public byte[] x(String str, byte[] bArr, String str2) {
        int i;
        int length;
        String strSubstring;
        int length2;
        if (str != null && str.length() > 0 && bArr != null && bArr.length > 0) {
            try {
                String strP = p(bArr);
                if (str2 != null && str2.length() > 2) {
                    strP = str2 + strP;
                }
                String strZ = z(strP);
                String strY = y(Integer.toHexString((strP.length() / 2) + 4), 2);
                int iCeil = ((int) Math.ceil((Integer.parseInt(strY, 16) - 16) / 19.0d)) + 1;
                StringBuffer stringBuffer = new StringBuffer();
                if (iCeil > 1) {
                    String str3 = strP + strZ;
                    stringBuffer.append(str);
                    stringBuffer.append(strY);
                    int i2 = 0;
                    int i3 = 1;
                    while (i3 <= iCeil) {
                        stringBuffer.append(String.format("%02X", Byte.valueOf(Byte.parseByte(Integer.toHexString(i3), 16))));
                        if (i3 == 1) {
                            i = 32;
                            if (str3.length() - 32 < 0) {
                                length = str3.length();
                                strSubstring = str3.substring(i2, length);
                                length2 = str3.length();
                            }
                            strSubstring = str3.substring(i2, i);
                            length2 = i;
                        } else {
                            i = i2 + 38;
                            if (str3.length() - i >= 0) {
                                strSubstring = str3.substring(i2, i);
                                length2 = i;
                            } else {
                                length = str3.length();
                                strSubstring = str3.substring(i2, length);
                                length2 = str3.length();
                            }
                        }
                        stringBuffer.append(strSubstring);
                        i3++;
                        i2 = length2;
                    }
                } else {
                    stringBuffer.append(str);
                    stringBuffer.append(strY);
                    stringBuffer.append("01");
                    stringBuffer.append(strP);
                    stringBuffer.append(strZ);
                }
                return v(stringBuffer.toString().toCharArray());
            } catch (Exception unused) {
            }
        }
        return null;
    }

    @SuppressLint({"DefaultLocale"})
    public final String z(String str) {
        return y(Long.toHexString(u(C(str.replace(" ", "").toUpperCase()))), 8);
    }
}
