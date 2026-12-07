package com.oplus.aiunit.vision;

import java.util.Arrays;
import java.util.Comparator;

/* loaded from: classes3.dex */
public final class ztq implements Comparator<ioq> {
    public final /* synthetic */ gnq i;
    public final /* synthetic */ krr j;

    public ztq(gnq gnqVar, krr krrVar) {
        this.i = gnqVar;
        this.j = krrVar;
    }

    @Override // java.util.Comparator
    public final /* synthetic */ int compare(ioq ioqVar, ioq ioqVar2) {
        ioq ioqVar3 = ioqVar;
        ioq ioqVar4 = ioqVar2;
        gnq gnqVar = this.i;
        krr krrVar = this.j;
        if (ioqVar3 instanceof jqq) {
            return !(ioqVar4 instanceof jqq) ? 1 : 0;
        }
        if (ioqVar4 instanceof jqq) {
            return -1;
        }
        return gnqVar == null ? ioqVar3.zzf().compareTo(ioqVar4.zzf()) : (int) hlr.a(gnqVar.c(krrVar, Arrays.asList(ioqVar3, ioqVar4)).zze().doubleValue());
    }
}
