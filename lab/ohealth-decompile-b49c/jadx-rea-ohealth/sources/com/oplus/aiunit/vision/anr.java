package com.oplus.aiunit.vision;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import androidx.annotation.WorkerThread;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;

/* loaded from: classes3.dex */
public final class anr extends mls {
    public anr(com.google.android.gms.measurement.internal.n nVar) {
        super(nVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @WorkerThread
    public static byte[] u(HttpURLConnection httpURLConnection) throws IOException {
        InputStream inputStream = null;
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            inputStream = httpURLConnection.getInputStream();
            byte[] bArr = new byte[1024];
            while (true) {
                int i = inputStream.read(bArr);
                if (i <= 0) {
                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                    inputStream.close();
                    return byteArray;
                }
                byteArrayOutputStream.write(bArr, 0, i);
            }
        } catch (Throwable th) {
            if (inputStream != null) {
                inputStream.close();
            }
            throw th;
        }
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

    public final boolean v() {
        p();
        ConnectivityManager connectivityManager = (ConnectivityManager) zza().getSystemService("connectivity");
        NetworkInfo activeNetworkInfo = null;
        if (connectivityManager != null) {
            try {
                activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
            } catch (SecurityException unused) {
            }
        }
        return activeNetworkInfo != null && activeNetworkInfo.isConnected();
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
