package com.oplus.aiunit.vision;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.core.internal.view.SupportMenu;
import com.heytap.databaseengine.safeparcel.SafeParcelable;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.List;

/* loaded from: classes3.dex */
public class xoh {
    public static void A(@NonNull Parcel parcel, int i, @NonNull long[] jArr, boolean z) {
        if (jArr == null) {
            if (z) {
                M(parcel, i, 0);
            }
        } else {
            int iN = N(parcel, i);
            parcel.writeLongArray(jArr);
            O(parcel, iN);
        }
    }

    public static void B(@NonNull Parcel parcel, int i, @NonNull List<Long> list, boolean z) {
        if (list == null) {
            if (z) {
                M(parcel, i, 0);
                return;
            }
            return;
        }
        int iN = N(parcel, i);
        int size = list.size();
        parcel.writeInt(size);
        for (int i2 = 0; i2 < size; i2++) {
            parcel.writeLong(list.get(i2).longValue());
        }
        O(parcel, iN);
    }

    public static void C(@NonNull Parcel parcel, int i, @NonNull Long l, boolean z) {
        if (l != null) {
            M(parcel, i, 8);
            parcel.writeLong(l.longValue());
        } else if (z) {
            M(parcel, i, 0);
        }
    }

    public static void D(@NonNull Parcel parcel, int i, @NonNull Parcel parcel2, boolean z) {
        if (parcel2 == null) {
            if (z) {
                M(parcel, i, 0);
            }
        } else {
            int iN = N(parcel, i);
            parcel.appendFrom(parcel2, 0, parcel2.dataSize());
            O(parcel, iN);
        }
    }

    public static void E(@NonNull Parcel parcel, int i, @NonNull List<Parcel> list, boolean z) {
        if (list == null) {
            if (z) {
                M(parcel, i, 0);
                return;
            }
            return;
        }
        int iN = N(parcel, i);
        int size = list.size();
        parcel.writeInt(size);
        for (int i2 = 0; i2 < size; i2++) {
            Parcel parcel2 = list.get(i2);
            if (parcel2 != null) {
                parcel.writeInt(parcel2.dataSize());
                parcel.appendFrom(parcel2, 0, parcel2.dataSize());
            } else {
                parcel.writeInt(0);
            }
        }
        O(parcel, iN);
    }

    public static void F(@NonNull Parcel parcel, int i, @NonNull Parcelable parcelable, int i2, boolean z) {
        if (parcelable == null) {
            if (z) {
                M(parcel, i, 0);
            }
        } else {
            int iN = N(parcel, i);
            parcelable.writeToParcel(parcel, i2);
            O(parcel, iN);
        }
    }

    public static void G(@NonNull Parcel parcel, int i, short s) {
        M(parcel, i, 4);
        parcel.writeInt(s);
    }

    public static void H(@NonNull Parcel parcel, int i, @NonNull String str, boolean z) {
        if (str == null) {
            if (z) {
                M(parcel, i, 0);
            }
        } else {
            int iN = N(parcel, i);
            parcel.writeString(str);
            O(parcel, iN);
        }
    }

    public static void I(@NonNull Parcel parcel, int i, @NonNull String[] strArr, boolean z) {
        if (strArr == null) {
            if (z) {
                M(parcel, i, 0);
            }
        } else {
            int iN = N(parcel, i);
            parcel.writeStringArray(strArr);
            O(parcel, iN);
        }
    }

    public static void J(@NonNull Parcel parcel, int i, @NonNull List<String> list, boolean z) {
        if (list == null) {
            if (z) {
                M(parcel, i, 0);
            }
        } else {
            int iN = N(parcel, i);
            parcel.writeStringList(list);
            O(parcel, iN);
        }
    }

    public static <T extends Parcelable> void K(@NonNull Parcel parcel, int i, @NonNull T[] tArr, int i2, boolean z) {
        if (tArr == null) {
            if (z) {
                M(parcel, i, 0);
                return;
            }
            return;
        }
        int iN = N(parcel, i);
        parcel.writeInt(tArr.length);
        for (T t : tArr) {
            if (t == null) {
                parcel.writeInt(0);
            } else {
                P(parcel, t, i2);
            }
        }
        O(parcel, iN);
    }

    public static <T extends Parcelable> void L(@NonNull Parcel parcel, int i, @NonNull List<T> list, boolean z) {
        if (list == null) {
            if (z) {
                M(parcel, i, 0);
                return;
            }
            return;
        }
        int iN = N(parcel, i);
        int size = list.size();
        parcel.writeInt(size);
        for (int i2 = 0; i2 < size; i2++) {
            T t = list.get(i2);
            if (t == null) {
                parcel.writeInt(0);
            } else {
                P(parcel, t, 0);
            }
        }
        O(parcel, iN);
    }

    public static void M(Parcel parcel, int i, int i2) {
        parcel.writeInt(i | (i2 << 16));
    }

    public static int N(Parcel parcel, int i) {
        parcel.writeInt(i | SupportMenu.CATEGORY_MASK);
        parcel.writeInt(0);
        return parcel.dataPosition();
    }

    public static void O(Parcel parcel, int i) {
        int iDataPosition = parcel.dataPosition();
        parcel.setDataPosition(i - 4);
        parcel.writeInt(iDataPosition - i);
        parcel.setDataPosition(iDataPosition);
    }

    public static void P(Parcel parcel, Parcelable parcelable, int i) {
        int iDataPosition = parcel.dataPosition();
        parcel.writeInt(1);
        int iDataPosition2 = parcel.dataPosition();
        parcelable.writeToParcel(parcel, i);
        int iDataPosition3 = parcel.dataPosition();
        parcel.setDataPosition(iDataPosition);
        parcel.writeInt(iDataPosition3 - iDataPosition2);
        parcel.setDataPosition(iDataPosition3);
    }

    public static int a(@NonNull Parcel parcel) {
        return N(parcel, SafeParcelable.SAFE_PARCEL_OBJECT_MAGIC);
    }

    public static void b(@NonNull Parcel parcel, int i) {
        O(parcel, i);
    }

    public static void c(@NonNull Parcel parcel, int i, @NonNull BigDecimal bigDecimal, boolean z) {
        if (bigDecimal == null) {
            if (z) {
                M(parcel, i, 0);
            }
        } else {
            int iN = N(parcel, i);
            parcel.writeByteArray(bigDecimal.unscaledValue().toByteArray());
            parcel.writeInt(bigDecimal.scale());
            O(parcel, iN);
        }
    }

    public static void d(@NonNull Parcel parcel, int i, @NonNull BigDecimal[] bigDecimalArr, boolean z) {
        if (bigDecimalArr == null) {
            if (z) {
                M(parcel, i, 0);
                return;
            }
            return;
        }
        int iN = N(parcel, i);
        int length = bigDecimalArr.length;
        parcel.writeInt(length);
        for (int i2 = 0; i2 < length; i2++) {
            parcel.writeByteArray(bigDecimalArr[i2].unscaledValue().toByteArray());
            parcel.writeInt(bigDecimalArr[i2].scale());
        }
        O(parcel, iN);
    }

    public static void e(@NonNull Parcel parcel, int i, @NonNull BigInteger bigInteger, boolean z) {
        if (bigInteger == null) {
            if (z) {
                M(parcel, i, 0);
            }
        } else {
            int iN = N(parcel, i);
            parcel.writeByteArray(bigInteger.toByteArray());
            O(parcel, iN);
        }
    }

    public static void f(@NonNull Parcel parcel, int i, @NonNull BigInteger[] bigIntegerArr, boolean z) {
        if (bigIntegerArr == null) {
            if (z) {
                M(parcel, i, 0);
                return;
            }
            return;
        }
        int iN = N(parcel, i);
        parcel.writeInt(bigIntegerArr.length);
        for (BigInteger bigInteger : bigIntegerArr) {
            parcel.writeByteArray(bigInteger.toByteArray());
        }
        O(parcel, iN);
    }

    public static void g(@NonNull Parcel parcel, int i, boolean z) {
        M(parcel, i, 4);
        parcel.writeInt(z ? 1 : 0);
    }

    public static void h(@NonNull Parcel parcel, int i, @NonNull boolean[] zArr, boolean z) {
        if (zArr == null) {
            if (z) {
                M(parcel, i, 0);
            }
        } else {
            int iN = N(parcel, i);
            parcel.writeBooleanArray(zArr);
            O(parcel, iN);
        }
    }

    public static void i(@NonNull Parcel parcel, int i, @NonNull Boolean bool, boolean z) {
        if (bool != null) {
            M(parcel, i, 4);
            parcel.writeInt(bool.booleanValue() ? 1 : 0);
        } else if (z) {
            M(parcel, i, 0);
        }
    }

    public static void j(@NonNull Parcel parcel, int i, @NonNull Bundle bundle, boolean z) {
        if (bundle == null) {
            if (z) {
                M(parcel, i, 0);
            }
        } else {
            int iN = N(parcel, i);
            parcel.writeBundle(bundle);
            O(parcel, iN);
        }
    }

    public static void k(@NonNull Parcel parcel, int i, byte b) {
        M(parcel, i, 4);
        parcel.writeInt(b);
    }

    public static void l(@NonNull Parcel parcel, int i, @NonNull byte[] bArr, boolean z) {
        if (bArr == null) {
            if (z) {
                M(parcel, i, 0);
            }
        } else {
            int iN = N(parcel, i);
            parcel.writeByteArray(bArr);
            O(parcel, iN);
        }
    }

    public static void m(@NonNull Parcel parcel, int i, @NonNull byte[][] bArr, boolean z) {
        if (bArr == null) {
            if (z) {
                M(parcel, i, 0);
                return;
            }
            return;
        }
        int iN = N(parcel, i);
        parcel.writeInt(bArr.length);
        for (byte[] bArr2 : bArr) {
            parcel.writeByteArray(bArr2);
        }
        O(parcel, iN);
    }

    public static void n(@NonNull Parcel parcel, int i, double d) {
        M(parcel, i, 8);
        parcel.writeDouble(d);
    }

    public static void o(@NonNull Parcel parcel, int i, @NonNull double[] dArr, boolean z) {
        if (dArr == null) {
            if (z) {
                M(parcel, i, 0);
            }
        } else {
            int iN = N(parcel, i);
            parcel.writeDoubleArray(dArr);
            O(parcel, iN);
        }
    }

    public static void p(@NonNull Parcel parcel, int i, @NonNull Double d, boolean z) {
        if (d != null) {
            M(parcel, i, 8);
            parcel.writeDouble(d.doubleValue());
        } else if (z) {
            M(parcel, i, 0);
        }
    }

    public static void q(@NonNull Parcel parcel, int i, float f) {
        M(parcel, i, 4);
        parcel.writeFloat(f);
    }

    public static void r(@NonNull Parcel parcel, int i, @NonNull float[] fArr, boolean z) {
        if (fArr == null) {
            if (z) {
                M(parcel, i, 0);
            }
        } else {
            int iN = N(parcel, i);
            parcel.writeFloatArray(fArr);
            O(parcel, iN);
        }
    }

    public static void s(@NonNull Parcel parcel, int i, @NonNull Float f, boolean z) {
        if (f != null) {
            M(parcel, i, 4);
            parcel.writeFloat(f.floatValue());
        } else if (z) {
            M(parcel, i, 0);
        }
    }

    public static void t(@NonNull Parcel parcel, int i, @NonNull IBinder iBinder, boolean z) {
        if (iBinder == null) {
            if (z) {
                M(parcel, i, 0);
            }
        } else {
            int iN = N(parcel, i);
            parcel.writeStrongBinder(iBinder);
            O(parcel, iN);
        }
    }

    public static void u(@NonNull Parcel parcel, int i, int i2) {
        M(parcel, i, 4);
        parcel.writeInt(i2);
    }

    public static void v(@NonNull Parcel parcel, int i, @NonNull int[] iArr, boolean z) {
        if (iArr == null) {
            if (z) {
                M(parcel, i, 0);
            }
        } else {
            int iN = N(parcel, i);
            parcel.writeIntArray(iArr);
            O(parcel, iN);
        }
    }

    public static void w(@NonNull Parcel parcel, int i, @NonNull List<Integer> list, boolean z) {
        if (list == null) {
            if (z) {
                M(parcel, i, 0);
                return;
            }
            return;
        }
        int iN = N(parcel, i);
        int size = list.size();
        parcel.writeInt(size);
        for (int i2 = 0; i2 < size; i2++) {
            parcel.writeInt(list.get(i2).intValue());
        }
        O(parcel, iN);
    }

    public static void x(@NonNull Parcel parcel, int i, @NonNull Integer num, boolean z) {
        if (num != null) {
            M(parcel, i, 4);
            parcel.writeInt(num.intValue());
        } else if (z) {
            M(parcel, i, 0);
        }
    }

    public static void y(@NonNull Parcel parcel, int i, @NonNull List list, boolean z) {
        if (list == null) {
            if (z) {
                M(parcel, i, 0);
            }
        } else {
            int iN = N(parcel, i);
            parcel.writeList(list);
            O(parcel, iN);
        }
    }

    public static void z(@NonNull Parcel parcel, int i, long j) {
        M(parcel, i, 8);
        parcel.writeLong(j);
    }
}
