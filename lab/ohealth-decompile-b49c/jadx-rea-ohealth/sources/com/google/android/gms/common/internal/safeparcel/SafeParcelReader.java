package com.google.android.gms.common.internal.safeparcel;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.core.internal.view.SupportMenu;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes3.dex */
public class SafeParcelReader {

    public static class ParseException extends RuntimeException {
        public ParseException(@NonNull String str, @NonNull Parcel parcel) {
            int iDataPosition = parcel.dataPosition();
            int iDataSize = parcel.dataSize();
            int length = String.valueOf(str).length();
            StringBuilder sb = new StringBuilder(length + 13 + String.valueOf(iDataPosition).length() + 6 + String.valueOf(iDataSize).length());
            sb.append(str);
            sb.append(" Parcel: pos=");
            sb.append(iDataPosition);
            sb.append(" size=");
            sb.append(iDataSize);
            super(sb.toString());
        }
    }

    public static byte A(@NonNull Parcel parcel, int i) {
        Q(parcel, i, 4);
        return (byte) parcel.readInt();
    }

    public static double B(@NonNull Parcel parcel, int i) {
        Q(parcel, i, 8);
        return parcel.readDouble();
    }

    @NonNull
    public static Double C(@NonNull Parcel parcel, int i) {
        int iN = N(parcel, i);
        if (iN == 0) {
            return null;
        }
        R(parcel, i, iN, 8);
        return Double.valueOf(parcel.readDouble());
    }

    public static float D(@NonNull Parcel parcel, int i) {
        Q(parcel, i, 4);
        return parcel.readFloat();
    }

    @NonNull
    public static Float E(@NonNull Parcel parcel, int i) {
        int iN = N(parcel, i);
        if (iN == 0) {
            return null;
        }
        R(parcel, i, iN, 4);
        return Float.valueOf(parcel.readFloat());
    }

    public static int F(@NonNull Parcel parcel) {
        return parcel.readInt();
    }

    @NonNull
    public static IBinder G(@NonNull Parcel parcel, int i) {
        int iN = N(parcel, i);
        int iDataPosition = parcel.dataPosition();
        if (iN == 0) {
            return null;
        }
        IBinder strongBinder = parcel.readStrongBinder();
        parcel.setDataPosition(iDataPosition + iN);
        return strongBinder;
    }

    public static int H(@NonNull Parcel parcel, int i) {
        Q(parcel, i, 4);
        return parcel.readInt();
    }

    @NonNull
    public static Integer I(@NonNull Parcel parcel, int i) {
        int iN = N(parcel, i);
        if (iN == 0) {
            return null;
        }
        R(parcel, i, iN, 4);
        return Integer.valueOf(parcel.readInt());
    }

    public static void J(@NonNull Parcel parcel, int i, @NonNull List list, @NonNull ClassLoader classLoader) {
        int iN = N(parcel, i);
        int iDataPosition = parcel.dataPosition();
        if (iN == 0) {
            return;
        }
        parcel.readList(list, classLoader);
        parcel.setDataPosition(iDataPosition + iN);
    }

    public static long K(@NonNull Parcel parcel, int i) {
        Q(parcel, i, 8);
        return parcel.readLong();
    }

    @NonNull
    public static Long L(@NonNull Parcel parcel, int i) {
        int iN = N(parcel, i);
        if (iN == 0) {
            return null;
        }
        R(parcel, i, iN, 8);
        return Long.valueOf(parcel.readLong());
    }

    public static short M(@NonNull Parcel parcel, int i) {
        Q(parcel, i, 4);
        return (short) parcel.readInt();
    }

    public static int N(@NonNull Parcel parcel, int i) {
        return (i & SupportMenu.CATEGORY_MASK) != -65536 ? (char) (i >> 16) : parcel.readInt();
    }

    public static void O(@NonNull Parcel parcel, int i) {
        parcel.setDataPosition(parcel.dataPosition() + N(parcel, i));
    }

    public static int P(@NonNull Parcel parcel) {
        int iF = F(parcel);
        int iN = N(parcel, iF);
        int iX = x(iF);
        int iDataPosition = parcel.dataPosition();
        if (iX != 20293) {
            throw new ParseException("Expected object header. Got 0x".concat(String.valueOf(Integer.toHexString(iF))), parcel);
        }
        int i = iN + iDataPosition;
        if (i >= iDataPosition && i <= parcel.dataSize()) {
            return i;
        }
        StringBuilder sb = new StringBuilder(String.valueOf(iDataPosition).length() + 32 + String.valueOf(i).length());
        sb.append("Size read is invalid start=");
        sb.append(iDataPosition);
        sb.append(" end=");
        sb.append(i);
        throw new ParseException(sb.toString(), parcel);
    }

    public static void Q(Parcel parcel, int i, int i2) {
        int iN = N(parcel, i);
        if (iN == i2) {
            return;
        }
        String hexString = Integer.toHexString(iN);
        int length = String.valueOf(i2).length();
        StringBuilder sb = new StringBuilder(length + 19 + String.valueOf(iN).length() + 4 + String.valueOf(hexString).length() + 1);
        sb.append("Expected size ");
        sb.append(i2);
        sb.append(" got ");
        sb.append(iN);
        sb.append(" (0x");
        sb.append(hexString);
        sb.append(")");
        throw new ParseException(sb.toString(), parcel);
    }

    public static void R(Parcel parcel, int i, int i2, int i3) {
        if (i2 == i3) {
            return;
        }
        String hexString = Integer.toHexString(i2);
        int length = String.valueOf(i3).length();
        StringBuilder sb = new StringBuilder(length + 19 + String.valueOf(i2).length() + 4 + String.valueOf(hexString).length() + 1);
        sb.append("Expected size ");
        sb.append(i3);
        sb.append(" got ");
        sb.append(i2);
        sb.append(" (0x");
        sb.append(hexString);
        sb.append(")");
        throw new ParseException(sb.toString(), parcel);
    }

    @NonNull
    public static BigDecimal a(@NonNull Parcel parcel, int i) {
        int iN = N(parcel, i);
        int iDataPosition = parcel.dataPosition();
        if (iN == 0) {
            return null;
        }
        byte[] bArrCreateByteArray = parcel.createByteArray();
        int i2 = parcel.readInt();
        parcel.setDataPosition(iDataPosition + iN);
        return new BigDecimal(new BigInteger(bArrCreateByteArray), i2);
    }

    @NonNull
    public static BigDecimal[] b(@NonNull Parcel parcel, int i) {
        int iN = N(parcel, i);
        int iDataPosition = parcel.dataPosition();
        if (iN == 0) {
            return null;
        }
        int i2 = parcel.readInt();
        BigDecimal[] bigDecimalArr = new BigDecimal[i2];
        for (int i3 = 0; i3 < i2; i3++) {
            byte[] bArrCreateByteArray = parcel.createByteArray();
            bigDecimalArr[i3] = new BigDecimal(new BigInteger(bArrCreateByteArray), parcel.readInt());
        }
        parcel.setDataPosition(iDataPosition + iN);
        return bigDecimalArr;
    }

    @NonNull
    public static BigInteger c(@NonNull Parcel parcel, int i) {
        int iN = N(parcel, i);
        int iDataPosition = parcel.dataPosition();
        if (iN == 0) {
            return null;
        }
        byte[] bArrCreateByteArray = parcel.createByteArray();
        parcel.setDataPosition(iDataPosition + iN);
        return new BigInteger(bArrCreateByteArray);
    }

    @NonNull
    public static BigInteger[] d(@NonNull Parcel parcel, int i) {
        int iN = N(parcel, i);
        int iDataPosition = parcel.dataPosition();
        if (iN == 0) {
            return null;
        }
        int i2 = parcel.readInt();
        BigInteger[] bigIntegerArr = new BigInteger[i2];
        for (int i3 = 0; i3 < i2; i3++) {
            bigIntegerArr[i3] = new BigInteger(parcel.createByteArray());
        }
        parcel.setDataPosition(iDataPosition + iN);
        return bigIntegerArr;
    }

    @NonNull
    public static boolean[] e(@NonNull Parcel parcel, int i) {
        int iN = N(parcel, i);
        int iDataPosition = parcel.dataPosition();
        if (iN == 0) {
            return null;
        }
        boolean[] zArrCreateBooleanArray = parcel.createBooleanArray();
        parcel.setDataPosition(iDataPosition + iN);
        return zArrCreateBooleanArray;
    }

    @NonNull
    public static Bundle f(@NonNull Parcel parcel, int i) {
        int iN = N(parcel, i);
        int iDataPosition = parcel.dataPosition();
        if (iN == 0) {
            return null;
        }
        Bundle bundle = parcel.readBundle();
        parcel.setDataPosition(iDataPosition + iN);
        return bundle;
    }

    @NonNull
    public static byte[] g(@NonNull Parcel parcel, int i) {
        int iN = N(parcel, i);
        int iDataPosition = parcel.dataPosition();
        if (iN == 0) {
            return null;
        }
        byte[] bArrCreateByteArray = parcel.createByteArray();
        parcel.setDataPosition(iDataPosition + iN);
        return bArrCreateByteArray;
    }

    @NonNull
    public static byte[][] h(@NonNull Parcel parcel, int i) {
        int iN = N(parcel, i);
        int iDataPosition = parcel.dataPosition();
        if (iN == 0) {
            return null;
        }
        int i2 = parcel.readInt();
        byte[][] bArr = new byte[i2][];
        for (int i3 = 0; i3 < i2; i3++) {
            bArr[i3] = parcel.createByteArray();
        }
        parcel.setDataPosition(iDataPosition + iN);
        return bArr;
    }

    @NonNull
    public static double[] i(@NonNull Parcel parcel, int i) {
        int iN = N(parcel, i);
        int iDataPosition = parcel.dataPosition();
        if (iN == 0) {
            return null;
        }
        double[] dArrCreateDoubleArray = parcel.createDoubleArray();
        parcel.setDataPosition(iDataPosition + iN);
        return dArrCreateDoubleArray;
    }

    @NonNull
    public static float[] j(@NonNull Parcel parcel, int i) {
        int iN = N(parcel, i);
        int iDataPosition = parcel.dataPosition();
        if (iN == 0) {
            return null;
        }
        float[] fArrCreateFloatArray = parcel.createFloatArray();
        parcel.setDataPosition(iDataPosition + iN);
        return fArrCreateFloatArray;
    }

    @NonNull
    public static int[] k(@NonNull Parcel parcel, int i) {
        int iN = N(parcel, i);
        int iDataPosition = parcel.dataPosition();
        if (iN == 0) {
            return null;
        }
        int[] iArrCreateIntArray = parcel.createIntArray();
        parcel.setDataPosition(iDataPosition + iN);
        return iArrCreateIntArray;
    }

    @NonNull
    public static ArrayList<Integer> l(@NonNull Parcel parcel, int i) {
        int iN = N(parcel, i);
        int iDataPosition = parcel.dataPosition();
        if (iN == 0) {
            return null;
        }
        ArrayList<Integer> arrayList = new ArrayList<>();
        int i2 = parcel.readInt();
        for (int i3 = 0; i3 < i2; i3++) {
            arrayList.add(Integer.valueOf(parcel.readInt()));
        }
        parcel.setDataPosition(iDataPosition + iN);
        return arrayList;
    }

    @NonNull
    public static long[] m(@NonNull Parcel parcel, int i) {
        int iN = N(parcel, i);
        int iDataPosition = parcel.dataPosition();
        if (iN == 0) {
            return null;
        }
        long[] jArrCreateLongArray = parcel.createLongArray();
        parcel.setDataPosition(iDataPosition + iN);
        return jArrCreateLongArray;
    }

    @NonNull
    public static ArrayList<Long> n(@NonNull Parcel parcel, int i) {
        int iN = N(parcel, i);
        int iDataPosition = parcel.dataPosition();
        if (iN == 0) {
            return null;
        }
        ArrayList<Long> arrayList = new ArrayList<>();
        int i2 = parcel.readInt();
        for (int i3 = 0; i3 < i2; i3++) {
            arrayList.add(Long.valueOf(parcel.readLong()));
        }
        parcel.setDataPosition(iDataPosition + iN);
        return arrayList;
    }

    @NonNull
    public static Parcel o(@NonNull Parcel parcel, int i) {
        int iN = N(parcel, i);
        int iDataPosition = parcel.dataPosition();
        if (iN == 0) {
            return null;
        }
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.appendFrom(parcel, iDataPosition, iN);
        parcel.setDataPosition(iDataPosition + iN);
        return parcelObtain;
    }

    @NonNull
    public static Parcel[] p(@NonNull Parcel parcel, int i) {
        int iN = N(parcel, i);
        int iDataPosition = parcel.dataPosition();
        if (iN == 0) {
            return null;
        }
        int i2 = parcel.readInt();
        Parcel[] parcelArr = new Parcel[i2];
        for (int i3 = 0; i3 < i2; i3++) {
            int i4 = parcel.readInt();
            if (i4 != 0) {
                int iDataPosition2 = parcel.dataPosition();
                Parcel parcelObtain = Parcel.obtain();
                parcelObtain.appendFrom(parcel, iDataPosition2, i4);
                parcelArr[i3] = parcelObtain;
                parcel.setDataPosition(iDataPosition2 + i4);
            } else {
                parcelArr[i3] = null;
            }
        }
        parcel.setDataPosition(iDataPosition + iN);
        return parcelArr;
    }

    @NonNull
    public static <T extends Parcelable> T q(@NonNull Parcel parcel, int i, @NonNull Parcelable.Creator<T> creator) {
        int iN = N(parcel, i);
        int iDataPosition = parcel.dataPosition();
        if (iN == 0) {
            return null;
        }
        T tCreateFromParcel = creator.createFromParcel(parcel);
        parcel.setDataPosition(iDataPosition + iN);
        return tCreateFromParcel;
    }

    @NonNull
    public static String r(@NonNull Parcel parcel, int i) {
        int iN = N(parcel, i);
        int iDataPosition = parcel.dataPosition();
        if (iN == 0) {
            return null;
        }
        String string = parcel.readString();
        parcel.setDataPosition(iDataPosition + iN);
        return string;
    }

    @NonNull
    public static String[] s(@NonNull Parcel parcel, int i) {
        int iN = N(parcel, i);
        int iDataPosition = parcel.dataPosition();
        if (iN == 0) {
            return null;
        }
        String[] strArrCreateStringArray = parcel.createStringArray();
        parcel.setDataPosition(iDataPosition + iN);
        return strArrCreateStringArray;
    }

    @NonNull
    public static ArrayList<String> t(@NonNull Parcel parcel, int i) {
        int iN = N(parcel, i);
        int iDataPosition = parcel.dataPosition();
        if (iN == 0) {
            return null;
        }
        ArrayList<String> arrayListCreateStringArrayList = parcel.createStringArrayList();
        parcel.setDataPosition(iDataPosition + iN);
        return arrayListCreateStringArrayList;
    }

    @NonNull
    public static <T> T[] u(@NonNull Parcel parcel, int i, @NonNull Parcelable.Creator<T> creator) {
        int iN = N(parcel, i);
        int iDataPosition = parcel.dataPosition();
        if (iN == 0) {
            return null;
        }
        T[] tArr = (T[]) parcel.createTypedArray(creator);
        parcel.setDataPosition(iDataPosition + iN);
        return tArr;
    }

    @NonNull
    public static <T> ArrayList<T> v(@NonNull Parcel parcel, int i, @NonNull Parcelable.Creator<T> creator) {
        int iN = N(parcel, i);
        int iDataPosition = parcel.dataPosition();
        if (iN == 0) {
            return null;
        }
        ArrayList<T> arrayListCreateTypedArrayList = parcel.createTypedArrayList(creator);
        parcel.setDataPosition(iDataPosition + iN);
        return arrayListCreateTypedArrayList;
    }

    public static void w(@NonNull Parcel parcel, int i) {
        if (parcel.dataPosition() == i) {
            return;
        }
        StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 26);
        sb.append("Overread allowed size end=");
        sb.append(i);
        throw new ParseException(sb.toString(), parcel);
    }

    public static int x(int i) {
        return (char) i;
    }

    public static boolean y(@NonNull Parcel parcel, int i) {
        Q(parcel, i, 4);
        return parcel.readInt() != 0;
    }

    @NonNull
    public static Boolean z(@NonNull Parcel parcel, int i) {
        int iN = N(parcel, i);
        if (iN == 0) {
            return null;
        }
        R(parcel, i, iN, 4);
        return Boolean.valueOf(parcel.readInt() != 0);
    }
}
