package com.google.android.gms.internal.fitness;

/* loaded from: classes3.dex */
final class zzkb extends IllegalArgumentException {
    public zzkb(int i, int i2) {
        StringBuilder sb = new StringBuilder(54);
        sb.append("Unpaired surrogate at index ");
        sb.append(i);
        sb.append(" of ");
        sb.append(i2);
        super(sb.toString());
    }
}
