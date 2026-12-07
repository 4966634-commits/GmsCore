package com.google.android.gms.internal.wear_companion;

import java.io.PrintStream;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;

/* loaded from: classes3.dex */
public final class zzjto extends RuntimeException {
    private final List zza;
    private final String zzb;
    private Throwable zzc;

    public zzjto(Iterable iterable) {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        ArrayList arrayList = new ArrayList();
        if (iterable != null) {
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                Throwable th = (Throwable) it.next();
                if (th instanceof zzjto) {
                    linkedHashSet.addAll(((zzjto) th).zza);
                } else if (th != null) {
                    linkedHashSet.add(th);
                } else {
                    linkedHashSet.add(new NullPointerException("Throwable was null!"));
                }
            }
        } else {
            linkedHashSet.add(new NullPointerException("errors was null"));
        }
        if (linkedHashSet.isEmpty()) {
            throw new IllegalArgumentException("errors is empty");
        }
        arrayList.addAll(linkedHashSet);
        List listUnmodifiableList = Collections.unmodifiableList(arrayList);
        this.zza = listUnmodifiableList;
        int size = listUnmodifiableList.size();
        StringBuilder sb = new StringBuilder(String.valueOf(size).length() + 22);
        sb.append(size);
        sb.append(" exceptions occurred. ");
        this.zzb = sb.toString();
    }

    private final void zza(zzjtl zzjtlVar) {
        StringBuilder sb = new StringBuilder(128);
        sb.append(this);
        sb.append('\n');
        for (StackTraceElement stackTraceElement : getStackTrace()) {
            sb.append("\tat ");
            sb.append(stackTraceElement);
            sb.append('\n');
        }
        int i = 1;
        for (Throwable th : this.zza) {
            sb.append("  ComposedException ");
            sb.append(i);
            sb.append(" :\n");
            zzb(sb, th, "\t");
            i++;
        }
        zzjtlVar.zza(sb.toString());
    }

    private final void zzb(StringBuilder sb, Throwable th, String str) {
        sb.append(str);
        sb.append(th);
        sb.append('\n');
        for (StackTraceElement stackTraceElement : th.getStackTrace()) {
            sb.append("\t\tat ");
            sb.append(stackTraceElement);
            sb.append('\n');
        }
        if (th.getCause() != null) {
            sb.append("\tCaused by: ");
            zzb(sb, th.getCause(), "");
        }
    }

    @Override // java.lang.Throwable
    public final synchronized Throwable getCause() {
        try {
            if (this.zzc == null) {
                zzjtk zzjtkVar = new zzjtk();
                HashSet hashSet = new HashSet();
                zzjtk zzjtkVar2 = zzjtkVar;
                for (Throwable runtimeException : this.zza) {
                    if (!hashSet.contains(runtimeException)) {
                        hashSet.add(runtimeException);
                        ArrayList<Throwable> arrayList = new ArrayList();
                        Throwable cause = runtimeException.getCause();
                        if (cause != null && cause != runtimeException) {
                            while (true) {
                                arrayList.add(cause);
                                Throwable cause2 = cause.getCause();
                                if (cause2 == null || cause2 == cause) {
                                    break;
                                }
                                cause = cause2;
                            }
                        }
                        for (Throwable th : arrayList) {
                            if (hashSet.contains(th)) {
                                runtimeException = new RuntimeException("Duplicate found in causal chain so cropping to prevent loop ...");
                            } else {
                                hashSet.add(th);
                            }
                        }
                        try {
                            zzjtkVar2.initCause(runtimeException);
                        } catch (Throwable unused) {
                        }
                        Throwable cause3 = zzjtkVar2.getCause();
                        if (cause3 != null && zzjtkVar2 != cause3) {
                            do {
                                zzjtkVar2 = cause3;
                                cause3 = zzjtkVar2.getCause();
                                if (cause3 != null) {
                                }
                            } while (cause3 != zzjtkVar2);
                        }
                    }
                }
                this.zzc = zzjtkVar;
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return this.zzc;
    }

    @Override // java.lang.Throwable
    public final String getMessage() {
        return this.zzb;
    }

    @Override // java.lang.Throwable
    public final void printStackTrace() {
    }

    @Override // java.lang.Throwable
    public final void printStackTrace(PrintStream printStream) {
        zza(new zzjtm(printStream));
    }

    @Override // java.lang.Throwable
    public final void printStackTrace(PrintWriter printWriter) {
        zza(new zzjtn(printWriter));
    }
}
