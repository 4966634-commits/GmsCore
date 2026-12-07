package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.pm.PackageManager;
import android.util.Pair;
import androidx.annotation.WorkerThread;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import com.google.android.gms.measurement.internal.zzin;
import java.math.BigInteger;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;

/* loaded from: classes3.dex */
public final class qhs extends mls {
    public final Map<String, ais> d;
    public final xor e;
    public final xor f;
    public final xor g;
    public final xor h;
    public final xor i;

    public qhs(com.google.android.gms.measurement.internal.n nVar) {
        super(nVar);
        this.d = new HashMap();
        ror rorVarE = e();
        Objects.requireNonNull(rorVarE);
        this.e = new xor(rorVarE, "last_delete_stale", 0L);
        ror rorVarE2 = e();
        Objects.requireNonNull(rorVarE2);
        this.f = new xor(rorVarE2, "backoff", 0L);
        ror rorVarE3 = e();
        Objects.requireNonNull(rorVarE3);
        this.g = new xor(rorVarE3, "last_upload", 0L);
        ror rorVarE4 = e();
        Objects.requireNonNull(rorVarE4);
        this.h = new xor(rorVarE4, "last_upload_attempt", 0L);
        ror rorVarE5 = e();
        Objects.requireNonNull(rorVarE5);
        this.i = new xor(rorVarE5, "midnight_offset", 0L);
    }

    @WorkerThread
    @Deprecated
    private final Pair<String, Boolean> t(String str) {
        ais aisVar;
        AdvertisingIdClient.Info advertisingIdInfo;
        i();
        long jElapsedRealtime = zzb().elapsedRealtime();
        ais aisVar2 = this.d.get(str);
        if (aisVar2 != null && jElapsedRealtime < aisVar2.c) {
            return new Pair<>(aisVar2.a, Boolean.valueOf(aisVar2.b));
        }
        AdvertisingIdClient.setShouldSkipGmsCoreVersionCheck(true);
        long jV = b().v(str) + jElapsedRealtime;
        try {
            try {
                advertisingIdInfo = AdvertisingIdClient.getAdvertisingIdInfo(zza());
            } catch (PackageManager.NameNotFoundException unused) {
                if (aisVar2 != null && jElapsedRealtime < aisVar2.c + b().u(str, cuq.c)) {
                    return new Pair<>(aisVar2.a, Boolean.valueOf(aisVar2.b));
                }
                advertisingIdInfo = null;
            }
        } catch (Exception e) {
            zzj().A().b("Unable to get advertising id", e);
            aisVar = new ais("", false, jV);
        }
        if (advertisingIdInfo == null) {
            return new Pair<>("00000000-0000-0000-0000-000000000000", Boolean.FALSE);
        }
        String id = advertisingIdInfo.getId();
        aisVar = id != null ? new ais(id, advertisingIdInfo.isLimitAdTrackingEnabled(), jV) : new ais("", advertisingIdInfo.isLimitAdTrackingEnabled(), jV);
        this.d.put(str, aisVar);
        AdvertisingIdClient.setShouldSkipGmsCoreVersionCheck(false);
        return new Pair<>(aisVar.a, Boolean.valueOf(aisVar.b));
    }

    @Override // com.oplus.aiunit.vision.fzr
    public final /* bridge */ /* synthetic */ fkq b() {
        return super.b();
    }

    @Override // com.oplus.aiunit.vision.fzr
    public final /* bridge */ /* synthetic */ arq c() {
        return super.c();
    }

    @Override // com.oplus.aiunit.vision.fzr
    public final /* bridge */ /* synthetic */ hkr d() {
        return super.d();
    }

    @Override // com.oplus.aiunit.vision.fzr
    public final /* bridge */ /* synthetic */ ror e() {
        return super.e();
    }

    @Override // com.oplus.aiunit.vision.fzr
    public final /* bridge */ /* synthetic */ lns f() {
        return super.f();
    }

    @Override // com.oplus.aiunit.vision.fzr
    public final /* bridge */ /* synthetic */ void g() {
        super.g();
    }

    @Override // com.oplus.aiunit.vision.fzr
    public final /* bridge */ /* synthetic */ void h() {
        super.h();
    }

    @Override // com.oplus.aiunit.vision.fzr
    public final /* bridge */ /* synthetic */ void i() {
        super.i();
    }

    @Override // com.oplus.aiunit.vision.lks
    public final /* bridge */ /* synthetic */ com.google.android.gms.measurement.internal.o j() {
        return super.j();
    }

    @Override // com.oplus.aiunit.vision.lks
    public final /* bridge */ /* synthetic */ vws k() {
        return super.k();
    }

    @Override // com.oplus.aiunit.vision.lks
    public final /* bridge */ /* synthetic */ rnq l() {
        return super.l();
    }

    @Override // com.oplus.aiunit.vision.lks
    public final /* bridge */ /* synthetic */ com.google.android.gms.measurement.internal.d m() {
        return super.m();
    }

    @Override // com.oplus.aiunit.vision.lks
    public final /* bridge */ /* synthetic */ qhs n() {
        return super.n();
    }

    @Override // com.oplus.aiunit.vision.lks
    public final /* bridge */ /* synthetic */ jls o() {
        return super.o();
    }

    @Override // com.oplus.aiunit.vision.mls
    public final boolean s() {
        return false;
    }

    @WorkerThread
    public final Pair<String, Boolean> u(String str, zzin zzinVar) {
        return zzinVar.A() ? t(str) : new Pair<>("", Boolean.FALSE);
    }

    @WorkerThread
    @Deprecated
    public final String v(String str, boolean z) throws NoSuchAlgorithmException {
        i();
        String str2 = z ? (String) t(str).first : "00000000-0000-0000-0000-000000000000";
        MessageDigest messageDigestQ0 = lns.Q0();
        if (messageDigestQ0 == null) {
            return null;
        }
        return String.format(Locale.US, "%032X", new BigInteger(1, messageDigestQ0.digest(str2.getBytes())));
    }

    @Override // com.oplus.aiunit.vision.fzr, com.oplus.aiunit.vision.ozr
    public final /* bridge */ /* synthetic */ Context zza() {
        return super.zza();
    }

    @Override // com.oplus.aiunit.vision.fzr, com.oplus.aiunit.vision.ozr
    public final /* bridge */ /* synthetic */ y93 zzb() {
        return super.zzb();
    }

    @Override // com.oplus.aiunit.vision.fzr, com.oplus.aiunit.vision.ozr
    public final /* bridge */ /* synthetic */ bkq zzd() {
        return super.zzd();
    }

    @Override // com.oplus.aiunit.vision.fzr, com.oplus.aiunit.vision.ozr
    public final /* bridge */ /* synthetic */ nkr zzj() {
        return super.zzj();
    }

    @Override // com.oplus.aiunit.vision.fzr, com.oplus.aiunit.vision.ozr
    public final /* bridge */ /* synthetic */ ntr zzl() {
        return super.zzl();
    }
}
