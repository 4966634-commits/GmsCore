package com.google.android.gms.internal.fitness;

import com.oplus.aiunit.vision.ajr;
import com.oplus.aiunit.vision.xfr;
import com.oplus.aiunit.vision.zhr;
import java.util.Iterator;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes3.dex */
final class zzfn<E> extends zzfh<E> {
    private final transient E zzts;
    private transient int zztt;

    public zzfn(E e) {
        this.zzts = (E) xfr.a(e);
    }

    @Override // com.google.android.gms.internal.fitness.zzfd, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return this.zzts.equals(obj);
    }

    @Override // com.google.android.gms.internal.fitness.zzfh, java.util.Collection, java.util.Set
    public final int hashCode() {
        int i = this.zztt;
        if (i != 0) {
            return i;
        }
        int iHashCode = this.zzts.hashCode();
        this.zztt = iHashCode;
        return iHashCode;
    }

    @Override // com.google.android.gms.internal.fitness.zzfh, com.google.android.gms.internal.fitness.zzfd, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final /* synthetic */ Iterator iterator() {
        return iterator();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return 1;
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        String string = this.zzts.toString();
        StringBuilder sb = new StringBuilder(String.valueOf(string).length() + 2);
        sb.append(AbstractJsonLexerKt.BEGIN_LIST);
        sb.append(string);
        sb.append(AbstractJsonLexerKt.END_LIST);
        return sb.toString();
    }

    @Override // com.google.android.gms.internal.fitness.zzfd
    /* renamed from: zzae */
    public final ajr<E> iterator() {
        return new zhr(this.zzts);
    }

    @Override // com.google.android.gms.internal.fitness.zzfd
    public final boolean zzaj() {
        return false;
    }

    @Override // com.google.android.gms.internal.fitness.zzfh
    public final boolean zzak() {
        return this.zztt != 0;
    }

    @Override // com.google.android.gms.internal.fitness.zzfh
    public final zzfc<E> zzal() {
        return zzfc.zzb(this.zzts);
    }

    @Override // com.google.android.gms.internal.fitness.zzfd
    public final int zzb(Object[] objArr, int i) {
        objArr[0] = this.zzts;
        return 1;
    }

    public zzfn(E e, int i) {
        this.zzts = e;
        this.zztt = i;
    }
}
