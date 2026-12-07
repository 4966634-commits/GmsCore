package com.google.android.gms.measurement;

import android.os.Bundle;
import androidx.annotation.NonNull;
import com.google.android.gms.measurement.AppMeasurement;
import com.google.android.gms.measurement.internal.h;
import com.oplus.aiunit.vision.bur;
import com.oplus.aiunit.vision.ise;
import com.oplus.aiunit.vision.y0s;
import java.util.List;
import java.util.Map;

/* loaded from: classes3.dex */
public final class a extends AppMeasurement.b {
    public final bur a;
    public final h b;

    public a(@NonNull bur burVar) {
        super();
        ise.l(burVar);
        this.a = burVar;
        this.b = burVar.C();
    }

    @Override // com.oplus.aiunit.vision.j9s
    public final List<Bundle> a(String str, String str2) {
        return this.b.A(str, str2);
    }

    @Override // com.oplus.aiunit.vision.j9s
    public final void b(String str, String str2, Bundle bundle) throws IllegalStateException {
        this.a.C().b0(str, str2, bundle);
    }

    @Override // com.oplus.aiunit.vision.j9s
    public final void c(String str, String str2, Bundle bundle) throws IllegalStateException {
        this.b.M0(str, str2, bundle);
    }

    @Override // com.oplus.aiunit.vision.j9s
    public final void d(y0s y0sVar) {
        this.b.T(y0sVar);
    }

    @Override // com.oplus.aiunit.vision.j9s
    public final void e(y0s y0sVar) {
        this.b.J0(y0sVar);
    }

    @Override // com.oplus.aiunit.vision.j9s
    public final Map<String, Object> f(String str, String str2, boolean z) {
        return this.b.B(str, str2, z);
    }

    @Override // com.oplus.aiunit.vision.j9s
    public final int zza(String str) {
        return h.y(str);
    }

    @Override // com.oplus.aiunit.vision.j9s
    public final void zzb(String str) throws IllegalStateException {
        this.a.t().u(str, this.a.zzb().elapsedRealtime());
    }

    @Override // com.oplus.aiunit.vision.j9s
    public final void zzc(String str) throws IllegalStateException {
        this.a.t().y(str, this.a.zzb().elapsedRealtime());
    }

    @Override // com.oplus.aiunit.vision.j9s
    public final String zzf() {
        return this.b.p0();
    }

    @Override // com.oplus.aiunit.vision.j9s
    public final String zzg() {
        return this.b.q0();
    }

    @Override // com.oplus.aiunit.vision.j9s
    public final String zzh() {
        return this.b.r0();
    }

    @Override // com.oplus.aiunit.vision.j9s
    public final String zzi() {
        return this.b.p0();
    }

    @Override // com.oplus.aiunit.vision.j9s
    public final long zza() {
        return this.a.G().M0();
    }

    @Override // com.oplus.aiunit.vision.j9s
    public final void zza(Bundle bundle) throws IllegalStateException {
        this.b.F0(bundle);
    }
}
