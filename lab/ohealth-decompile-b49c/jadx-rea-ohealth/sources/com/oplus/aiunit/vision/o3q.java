package com.oplus.aiunit.vision;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Arrays;
import kotlin.UShort;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

@SuppressLint({"DefaultLocale"})
/* loaded from: classes7.dex */
public class o3q {
    public static String A(byte[] bArr) {
        StringBuilder sb;
        String string = "";
        if (bArr == null) {
            return "";
        }
        for (int i = 0; i < bArr.length; i++) {
            String hexString = Integer.toHexString(bArr[i] & 255);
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
            if (i < bArr.length - 1) {
                string = string + "-";
            }
        }
        return string.toUpperCase();
    }

    public static int B(float f) {
        String strValueOf = String.valueOf(f);
        if (strValueOf.contains(".")) {
            return strValueOf.indexOf(".");
        }
        return 0;
    }

    public static int C(byte[] bArr) {
        try {
            return new DataInputStream(new ByteArrayInputStream(bArr)).readInt();
        } catch (IOException unused) {
            return 0;
        }
    }

    public static int D(byte[] bArr) {
        try {
            return new DataInputStream(new ByteArrayInputStream(bArr)).readShort();
        } catch (IOException unused) {
            return 0;
        }
    }

    @TargetApi(9)
    public static byte[] E(byte[] bArr) {
        int length = bArr.length - 1;
        while (length >= 0 && bArr[length] == 0) {
            length--;
        }
        return Arrays.copyOf(bArr, length + 1);
    }

    public static String F(byte[] bArr) {
        if (bArr != null && bArr.length > 0) {
            try {
                return new String(bArr, "UTF-8");
            } catch (UnsupportedEncodingException unused) {
            }
        }
        return null;
    }

    public static byte[] G(byte[] bArr) {
        return s(w(Long.toHexString(I(bArr)), 8));
    }

    public static int H(byte[] bArr) {
        if (bArr.length <= 0) {
            return 0;
        }
        int iC = 0;
        for (byte b : bArr) {
            iC += c(b);
        }
        return iC;
    }

    public static long I(byte[] bArr) {
        long[] jArr = new long[256];
        k(jArr);
        long j = 0;
        for (byte b : bArr) {
            j = (j >> 8) ^ jArr[(int) ((b ^ j) & 255)];
        }
        return j;
    }

    public static byte a(char c) {
        return (byte) "0123456789ABCDEF".indexOf(c);
    }

    public static float b(float f, int i) {
        return new BigDecimal(f).setScale(i - B(f), RoundingMode.HALF_UP).floatValue();
    }

    public static int c(byte b) {
        return b & 255;
    }

    public static int d(char c, int i) {
        int iDigit = Character.digit(c, 16);
        if (iDigit != -1) {
            return iDigit;
        }
        throw new RuntimeException("Illegal hexadecimal character " + c + " at index " + i);
    }

    public static int e(short s) {
        return s & UShort.MAX_VALUE;
    }

    public static String f(float f) {
        float fB = b(f, 6);
        String hexString = Integer.toHexString((-z(fB)) & 255);
        String strX = x(fB);
        if (strX.length() < 6) {
            strX = p(6 - strX.length()) + strX;
        }
        return hexString + strX;
    }

    public static String g(String str, int i) {
        int length;
        StringBuilder sb = new StringBuilder();
        if (str != null && str.length() > 0) {
            if (str.length() < i && (length = i - str.length()) > 0) {
                for (int i2 = 0; i2 < length; i2++) {
                    sb.append("0");
                }
            }
            sb.append(str);
        }
        return sb.toString();
    }

    public static String h(byte[] bArr) {
        String str = "";
        if (bArr == null) {
            return "";
        }
        int length = bArr.length;
        char[] cArr = new char[length];
        for (int i = 0; i < bArr.length; i++) {
            cArr[i] = (char) bArr[i];
        }
        for (int i2 = 0; i2 < length; i2++) {
            str = str + cArr[i2];
        }
        return str.trim();
    }

    @SuppressLint({"NewApi"})
    public static ArrayList i(byte[] bArr, int i) {
        if (bArr == null || bArr.length == 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        int length = bArr.length;
        int i2 = 0;
        while (i2 < length - i) {
            int i3 = i2 + i;
            arrayList.add(Arrays.copyOfRange(bArr, i2, i3));
            i2 = i3;
        }
        arrayList.add(Arrays.copyOfRange(bArr, i2, length));
        return arrayList;
    }

    public static short j(byte[] bArr, ByteOrder byteOrder) {
        if (bArr == null || bArr.length == 0) {
            return (short) 0;
        }
        return ByteBuffer.wrap(bArr).order(byteOrder).getShort();
    }

    public static void k(long[] jArr) {
        for (int i = 0; i < 256; i++) {
            long j = i;
            for (int i2 = 0; i2 < 8; i2++) {
                j = (j & 1) == 1 ? (j >> 1) ^ 3988292384L : j >> 1;
            }
            jArr[i] = j;
        }
    }

    public static byte[] l(String str) {
        if (str != null && str.length() >= 0) {
            try {
                return str.getBytes();
            } catch (Exception unused) {
            }
        }
        return null;
    }

    public static byte[] m(byte[] bArr, int i, int i2) {
        int i3 = i2 - i;
        try {
            byte[] bArr2 = new byte[i3];
            System.arraycopy(bArr, i, bArr2, 0, i3);
            return bArr2;
        } catch (Exception unused) {
            return null;
        }
    }

    public static byte[] n(char[] cArr) {
        int length = cArr.length;
        if ((length & 1) != 0) {
            throw new RuntimeException("Odd number of characters.");
        }
        byte[] bArr = new byte[length >> 1];
        int i = 0;
        int i2 = 0;
        while (i < length) {
            int i3 = i + 1;
            int iD = (d(cArr[i], i) << 4) | d(cArr[i3], i3);
            i += 2;
            bArr[i2] = (byte) (iD & 255);
            i2++;
        }
        return bArr;
    }

    public static int o(byte[] bArr, ByteOrder byteOrder) {
        if (bArr == null || bArr.length == 0) {
            return 0;
        }
        return ByteBuffer.wrap(bArr).order(byteOrder).getInt();
    }

    public static String p(int i) {
        if (i <= 0) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        for (int i2 = 0; i2 < i; i2++) {
            sb.append("0");
        }
        return sb.toString();
    }

    public static String q(String str, int i) {
        if (str == null || str.equals("")) {
            return "";
        }
        byte[] bytes = str.getBytes();
        int iMin = Math.min(i, bytes.length);
        byte[] bArr = new byte[iMin];
        System.arraycopy(bytes, 0, bArr, 0, iMin);
        String str2 = new String(bArr);
        while (!str.contains(str2)) {
            str2 = str2.substring(0, str2.length() - 1);
        }
        return str2;
    }

    public static String r(byte[] bArr) {
        try {
            return new String(bArr, "UTF-8");
        } catch (UnsupportedEncodingException unused) {
            return null;
        }
    }

    public static byte[] s(String str) {
        if (str == null || str.equals("")) {
            return null;
        }
        String upperCase = str.toUpperCase();
        int length = upperCase.length() / 2;
        char[] charArray = upperCase.toCharArray();
        byte[] bArr = new byte[length];
        for (int i = 0; i < length; i++) {
            int i2 = i * 2;
            bArr[i] = (byte) (a(charArray[i2 + 1]) | (a(charArray[i2]) << 4));
        }
        return bArr;
    }

    public static byte[] t(short s) {
        return new byte[]{(byte) ((s >> 8) & 255), (byte) (s & 255)};
    }

    public static float u(int i) {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(4);
        byteBufferAllocate.order(ByteOrder.BIG_ENDIAN);
        byteBufferAllocate.asIntBuffer().put(i);
        byte[] bArrArray = byteBufferAllocate.array();
        int iC = c(bArrArray[0]);
        return (float) (((c(bArrArray[1]) << 16) + (c(bArrArray[2]) << 8) + c(bArrArray[3])) * Math.pow(10.0d, (iC & 15) - 16));
    }

    public static float v(short s) {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(2);
        byteBufferAllocate.order(ByteOrder.BIG_ENDIAN);
        byteBufferAllocate.asShortBuffer().put(s);
        byte[] bArrArray = byteBufferAllocate.array();
        return (float) ((((c(bArrArray[0]) & 15) << 8) + c(bArrArray[1])) * Math.pow(10.0d, ((r0 & 240) >> 4) - 16));
    }

    public static String w(String str, int i) {
        String str2 = "";
        if (str == null) {
            return "";
        }
        for (int i2 = 0; i2 < i - str.length(); i2++) {
            str2 = str2 + "0";
        }
        return str2 + str;
    }

    public static String x(float f) {
        int iZ = z(f);
        for (int i = 0; i < iZ; i++) {
            f = (float) (f * 10.0d);
        }
        return Integer.toHexString((int) f);
    }

    public static String y(byte[] bArr) {
        StringBuilder sb;
        if (bArr == null) {
            return AbstractJsonLexerKt.NULL;
        }
        String string = "";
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

    public static int z(float f) {
        if (String.valueOf(f).contains(".")) {
            return (r2.length() - r2.indexOf(".")) - 1;
        }
        return 0;
    }
}
