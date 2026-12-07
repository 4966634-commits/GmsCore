package com.oplus.aiunit.vision;

import java.util.Iterator;
import java.util.List;

/* loaded from: classes3.dex */
public interface ioq {
    public static final ioq P = new jqq();
    public static final ioq S = new vnq();
    public static final ioq T = new nmq("continue");
    public static final ioq U = new nmq("break");
    public static final ioq V = new nmq("return");
    public static final ioq a0 = new llq(Boolean.TRUE);
    public static final ioq b0 = new llq(Boolean.FALSE);
    public static final ioq c0 = new woq("");

    ioq a(String str, krr krrVar, List<ioq> list);

    ioq zzc();

    Boolean zzd();

    Double zze();

    String zzf();

    Iterator<ioq> zzh();
}
