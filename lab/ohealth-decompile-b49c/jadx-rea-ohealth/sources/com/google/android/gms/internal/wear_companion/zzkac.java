package com.google.android.gms.internal.wear_companion;

import java.util.Objects;
import okhttp3.Headers;
import okhttp3.Response;
import okhttp3.ResponseBody;

/* loaded from: classes3.dex */
public final class zzkac<T> {
    private final Response zza;
    private final Object zzb;
    private final ResponseBody zzc;

    private zzkac(Response response, Object obj, ResponseBody responseBody) {
        this.zza = response;
        this.zzb = obj;
        this.zzc = responseBody;
    }

    public static zzkac zza(Object obj, Response response) {
        Objects.requireNonNull(response, "rawResponse == null");
        if (response.isSuccessful()) {
            return new zzkac(response, obj, null);
        }
        throw new IllegalArgumentException("rawResponse must be successful response");
    }

    public static zzkac zzb(ResponseBody responseBody, Response response) {
        Objects.requireNonNull(responseBody, "body == null");
        Objects.requireNonNull(response, "rawResponse == null");
        if (response.isSuccessful()) {
            throw new IllegalArgumentException("rawResponse should not be successful response");
        }
        return new zzkac(response, null, responseBody);
    }

    public final String toString() {
        return this.zza.toString();
    }

    public final Response zzc() {
        return this.zza;
    }

    public final int zzd() {
        return this.zza.code();
    }

    public final String zze() {
        return this.zza.message();
    }

    public final Headers zzf() {
        return this.zza.headers();
    }

    public final boolean zzg() {
        return this.zza.isSuccessful();
    }

    public final Object zzh() {
        return this.zzb;
    }
}
