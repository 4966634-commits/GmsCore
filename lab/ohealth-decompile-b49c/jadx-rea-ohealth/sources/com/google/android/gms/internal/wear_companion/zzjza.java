package com.google.android.gms.internal.wear_companion;

import java.io.IOException;
import java.util.Objects;
import okhttp3.Call;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;

/* loaded from: classes3.dex */
final class zzjza implements zzjxr {
    private final zzkab zza;
    private final Object[] zzb;
    private final Call.Factory zzc;
    private final zzjyc zzd;
    private volatile boolean zze;
    private Call zzf;
    private Throwable zzg;
    private boolean zzh;

    public zzjza(zzkab zzkabVar, Object[] objArr, Call.Factory factory, zzjyc zzjycVar) {
        this.zza = zzkabVar;
        this.zzb = objArr;
        this.zzc = factory;
        this.zzd = zzjycVar;
    }

    private final Call zzh() throws IOException {
        Call call = this.zzf;
        if (call != null) {
            return call;
        }
        Throwable th = this.zzg;
        if (th != null) {
            if (th instanceof IOException) {
                throw ((IOException) th);
            }
            if (th instanceof RuntimeException) {
                throw ((RuntimeException) th);
            }
            throw ((Error) th);
        }
        try {
            Call callZzi = zzi();
            this.zzf = callZzi;
            return callZzi;
        } catch (IOException | Error | RuntimeException e) {
            zzkam.zzo(e);
            this.zzg = e;
            throw e;
        }
    }

    private final Call zzi() throws IOException {
        Call callNewCall = this.zzc.newCall(this.zza.zza(this.zzb));
        if (callNewCall != null) {
            return callNewCall;
        }
        throw new NullPointerException("Call.Factory returned null.");
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxr
    public final void zza(zzjxu zzjxuVar) {
        Call call;
        Throwable th;
        Objects.requireNonNull(zzjxuVar, "callback == null");
        synchronized (this) {
            try {
                if (this.zzh) {
                    throw new IllegalStateException("Already executed.");
                }
                this.zzh = true;
                call = this.zzf;
                th = this.zzg;
                if (call == null && th == null) {
                    try {
                        Call callZzi = zzi();
                        this.zzf = callZzi;
                        call = callZzi;
                    } catch (Throwable th2) {
                        th = th2;
                        zzkam.zzo(th);
                        this.zzg = th;
                    }
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
        if (th != null) {
            zzjxuVar.zzb(this, th);
            return;
        }
        if (this.zze) {
            call.cancel();
        }
        call.enqueue(new zzjyw(this, zzjxuVar));
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxr
    public final void zzb() {
        Call call;
        this.zze = true;
        synchronized (this) {
            call = this.zzf;
        }
        if (call != null) {
            call.cancel();
        }
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxr
    public final boolean zzc() {
        boolean z = true;
        if (this.zze) {
            return true;
        }
        synchronized (this) {
            try {
                Call call = this.zzf;
                if (call == null || !call.getCanceled()) {
                    z = false;
                }
            } finally {
            }
        }
        return z;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxr
    public final synchronized Request zze() {
        try {
        } catch (IOException e) {
            throw new RuntimeException("Unable to create request.", e);
        }
        return zzh().request();
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxr
    /* renamed from: zzf, reason: merged with bridge method [inline-methods] */
    public final zzjza clone() {
        return new zzjza(this.zza, this.zzb, this.zzc, this.zzd);
    }

    public final zzkac zzg(Response response) throws IOException {
        ResponseBody responseBodyBody = response.body();
        Response responseBuild = response.newBuilder().body(new zzjyz(responseBodyBody.get$contentType(), responseBodyBody.getContentLength())).build();
        int iCode = responseBuild.code();
        if (iCode < 200 || iCode >= 300) {
            try {
                return zzkac.zzb(zzkam.zzl(responseBodyBody), responseBuild);
            } finally {
                responseBodyBody.close();
            }
        }
        if (iCode == 204 || iCode == 205) {
            responseBodyBody.close();
            return zzkac.zza(null, responseBuild);
        }
        return zzkac.zza(this.zzd.zza(new zzjyy(responseBodyBody)), responseBuild);
    }
}
