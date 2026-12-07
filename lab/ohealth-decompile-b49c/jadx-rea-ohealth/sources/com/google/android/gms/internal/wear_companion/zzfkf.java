package com.google.android.gms.internal.wear_companion;

import java.util.Locale;
import java.util.Stack;

/* loaded from: classes3.dex */
final class zzfkf implements Comparable {
    private String zza;
    private String zzb;
    private zzfkd zzc = new zzfkd(null);

    public zzfkf(String str) {
        this.zza = str;
        String lowerCase = str.toLowerCase(Locale.ENGLISH);
        zzfkd zzfkdVar = this.zzc;
        Stack stack = new Stack();
        stack.push(zzfkdVar);
        int i = 0;
        int i2 = 0;
        boolean z = false;
        while (i < lowerCase.length()) {
            int i3 = i + 1;
            char cCharAt = lowerCase.charAt(i);
            if (cCharAt == '.') {
                if (i == i2) {
                    zzfkdVar.add(zzfkb.zza);
                } else {
                    zzfkdVar.add(zzb(z, lowerCase.substring(i2, i)));
                }
            } else if (cCharAt == '-') {
                if (i == i2) {
                    zzfkdVar.add(zzfkb.zza);
                } else {
                    zzfkdVar.add(zzb(z, lowerCase.substring(i2, i)));
                }
                zzfkd zzfkdVar2 = new zzfkd(null);
                zzfkdVar.add(zzfkdVar2);
                stack.push(zzfkdVar2);
                zzfkdVar = zzfkdVar2;
            } else {
                if (Character.isDigit(cCharAt)) {
                    if (z || i <= i2) {
                        i = i2;
                    } else {
                        zzfkdVar.add(new zzfke(lowerCase.substring(i2, i), true));
                        zzfkd zzfkdVar3 = new zzfkd(null);
                        zzfkdVar.add(zzfkdVar3);
                        stack.push(zzfkdVar3);
                        zzfkdVar = zzfkdVar3;
                    }
                    i2 = i;
                    z = true;
                } else {
                    if (!z || i <= i2) {
                        i = i2;
                    } else {
                        zzfkdVar.add(zzb(true, lowerCase.substring(i2, i)));
                        zzfkd zzfkdVar4 = new zzfkd(null);
                        zzfkdVar.add(zzfkdVar4);
                        stack.push(zzfkdVar4);
                        zzfkdVar = zzfkdVar4;
                    }
                    z = false;
                    i2 = i;
                }
                i = i3;
            }
            i2 = i3;
            i = i3;
        }
        if (lowerCase.length() > i2) {
            zzfkdVar.add(zzb(z, lowerCase.substring(i2)));
        }
        while (!stack.isEmpty()) {
            zzfkd zzfkdVar5 = (zzfkd) stack.pop();
            int size = zzfkdVar5.size();
            while (true) {
                size--;
                if (size >= 0) {
                    zzfkc zzfkcVar = (zzfkc) zzfkdVar5.get(size);
                    if (zzfkcVar.zzb()) {
                        zzfkdVar5.remove(size);
                    } else if (!(zzfkcVar instanceof zzfkd)) {
                        break;
                    }
                }
            }
        }
        this.zzb = this.zzc.toString();
    }

    private static zzfkc zzb(boolean z, String str) {
        return z ? new zzfkb(str) : new zzfke(str, false);
    }

    public final boolean equals(Object obj) {
        return (obj instanceof zzfkf) && this.zzb.equals(((zzfkf) obj).zzb);
    }

    public final int hashCode() {
        return this.zzb.hashCode();
    }

    public final String toString() {
        return this.zza;
    }

    @Override // java.lang.Comparable
    /* renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final int compareTo(zzfkf zzfkfVar) {
        return this.zzc.zzc(zzfkfVar.zzc);
    }
}
