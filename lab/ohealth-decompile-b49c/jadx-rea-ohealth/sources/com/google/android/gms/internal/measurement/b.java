package com.google.android.gms.internal.measurement;

import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.android.gms.dynamite.DynamiteModule;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import com.google.android.gms.internal.measurement.zzdn;
import com.oplus.aiunit.vision.btr;
import com.oplus.aiunit.vision.ise;

/* loaded from: classes3.dex */
public final class b extends zzdn.a {
    public final /* synthetic */ String m;
    public final /* synthetic */ String n;
    public final /* synthetic */ Context o;
    public final /* synthetic */ Bundle p;
    public final /* synthetic */ zzdn q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(zzdn zzdnVar, String str, String str2, Context context, Bundle bundle) {
        super(zzdnVar);
        this.m = str;
        this.n = str2;
        this.o = context;
        this.p = bundle;
        this.q = zzdnVar;
    }

    @Override // com.google.android.gms.internal.measurement.zzdn.a
    public final void a() {
        String str;
        String str2;
        String str3;
        try {
            if (this.q.G(this.m, this.n)) {
                str3 = this.n;
                str2 = this.m;
                str = this.q.a;
            } else {
                str = null;
                str2 = null;
                str3 = null;
            }
            ise.l(this.o);
            zzdn zzdnVar = this.q;
            zzdnVar.i = zzdnVar.c(this.o, true);
            if (this.q.i == null) {
                Log.w(this.q.a, "Failed to connect to measurement client.");
                return;
            }
            int iA = DynamiteModule.a(this.o, ModuleDescriptor.MODULE_ID);
            ((zzdc) ise.l(this.q.i)).initialize(ObjectWrapper.wrap(this.o), new zzdl(95001L, Math.max(iA, r0), DynamiteModule.c(this.o, ModuleDescriptor.MODULE_ID) < iA, str, str2, str3, this.p, btr.a(this.o)), this.i);
        } catch (Exception e) {
            this.q.r(e, true, false);
        }
    }
}
