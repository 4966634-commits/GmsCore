package com.google.android.gms.internal.wear_companion;

import java.lang.reflect.Array;

/* loaded from: classes3.dex */
public class zzjxj {
    public static final zzjxj zza;
    public static final zzjxj zzb;
    private final boolean zzc;

    static {
        boolean z = true;
        byte[] bArr = null;
        zza = new zzjxh(z, bArr);
        zzb = new zzjxi(z, bArr);
    }

    public /* synthetic */ zzjxj(boolean z, boolean z2, byte[] bArr) {
        this.zzc = z;
    }

    public final boolean zza(CharSequence charSequence, CharSequence... charSequenceArr) {
        int length;
        char upperCase;
        char upperCase2;
        if (charSequence != null && charSequence.length() != 0 && charSequenceArr != null && Array.getLength(charSequenceArr) != 0) {
            for (CharSequence charSequence2 : charSequenceArr) {
                if (charSequence2 != null && (length = charSequence2.length()) <= charSequence.length()) {
                    boolean z = this.zzc;
                    if (!(charSequence2 instanceof String)) {
                        int length2 = charSequence.length();
                        int length3 = charSequence2.length();
                        if (length >= 0 && length2 >= length && length3 >= length) {
                            int i = 0;
                            int i2 = 0;
                            while (length > 0) {
                                length--;
                                int i3 = i + 1;
                                char cCharAt = charSequence.charAt(i);
                                int i4 = i2 + 1;
                                char cCharAt2 = charSequence2.charAt(i2);
                                if (cCharAt != cCharAt2 && (!z || ((upperCase = Character.toUpperCase(cCharAt)) != (upperCase2 = Character.toUpperCase(cCharAt2)) && Character.toLowerCase(upperCase) != Character.toLowerCase(upperCase2)))) {
                                    break;
                                }
                                i = i3;
                                i2 = i4;
                            }
                            return true;
                        }
                    } else if (((String) charSequence).regionMatches(z, 0, (String) charSequence2, 0, length)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }
}
