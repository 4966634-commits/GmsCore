package com.oplus.aiunit.vision;

import java.io.File;

/* loaded from: classes3.dex */
public final class p0r implements v0r {
    @Override // com.oplus.aiunit.vision.v0r
    public final String a(String str, e1r e1rVar, int i) {
        return str;
    }

    @Override // com.oplus.aiunit.vision.v0r
    public final /* synthetic */ String b(File file, String str, e1r e1rVar) {
        return c(new File(file, str).getPath(), e1rVar);
    }

    @Override // com.oplus.aiunit.vision.v0r
    public final /* synthetic */ String c(String str, e1r e1rVar) {
        return a(str, e1rVar, 1);
    }

    @Override // com.oplus.aiunit.vision.v0r
    public final /* synthetic */ String zza(String str) {
        return c(str, e1r.a);
    }

    @Override // com.oplus.aiunit.vision.v0r
    public final /* synthetic */ String zza(File file, String str) {
        return b(file, str, e1r.a);
    }
}
