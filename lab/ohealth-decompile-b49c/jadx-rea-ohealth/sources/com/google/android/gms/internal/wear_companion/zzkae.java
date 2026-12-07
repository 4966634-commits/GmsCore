package com.google.android.gms.internal.wear_companion;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Executor;
import okhttp3.Call;
import okhttp3.HttpUrl;
import okhttp3.OkHttpClient;

/* loaded from: classes3.dex */
public final class zzkae {
    private final zzjzx zza;
    private Call.Factory zzb;
    private HttpUrl zzc;
    private final List zzd;
    private final List zze;
    private Executor zzf;

    public zzkae() {
        zzjzx zzjzxVarZzb = zzjzx.zzb();
        this.zzd = new ArrayList();
        this.zze = new ArrayList();
        this.zza = zzjzxVarZzb;
    }

    public final zzkae zza(Call.Factory factory) {
        Objects.requireNonNull(factory, "factory == null");
        this.zzb = factory;
        return this;
    }

    public final zzkae zzb(String str) {
        Objects.requireNonNull(str, "baseUrl == null");
        HttpUrl httpUrl = HttpUrl.get(str);
        Objects.requireNonNull(httpUrl, "baseUrl == null");
        if (!"".equals(httpUrl.pathSegments().get(r0.size() - 1))) {
            throw new IllegalArgumentException("baseUrl must end in /: ".concat(String.valueOf(httpUrl)));
        }
        this.zzc = httpUrl;
        return this;
    }

    public final zzkae zzc(zzjyb zzjybVar) {
        Objects.requireNonNull(zzjybVar, "factory == null");
        this.zzd.add(zzjybVar);
        return this;
    }

    public final zzkae zzd(Executor executor) {
        Objects.requireNonNull(executor, "executor == null");
        this.zzf = executor;
        return this;
    }

    public final zzkaf zze() {
        if (this.zzc == null) {
            throw new IllegalStateException("Base URL required.");
        }
        Call.Factory okHttpClient = this.zzb;
        if (okHttpClient == null) {
            okHttpClient = new OkHttpClient();
        }
        Call.Factory factory = okHttpClient;
        Executor executorZza = this.zzf;
        if (executorZza == null) {
            executorZza = this.zza.zza();
        }
        Executor executor = executorZza;
        ArrayList arrayList = new ArrayList(this.zze);
        arrayList.addAll(Arrays.asList(zzjya.zza, new zzjyi(executor)));
        List list = this.zzd;
        ArrayList arrayList2 = new ArrayList(list.size() + 2);
        arrayList2.add(new zzjxq());
        arrayList2.addAll(list);
        arrayList2.addAll(Collections.singletonList(zzjzc.zza));
        return new zzkaf(factory, this.zzc, Collections.unmodifiableList(arrayList2), Collections.unmodifiableList(arrayList), executor, false);
    }
}
