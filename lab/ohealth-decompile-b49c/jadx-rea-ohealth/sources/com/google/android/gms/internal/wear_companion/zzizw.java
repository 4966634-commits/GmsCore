package com.google.android.gms.internal.wear_companion;

import android.annotation.TargetApi;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.os.Bundle;
import com.google.common.collect.ImmutableList;
import com.oplus.aiunit.vision.dz6;
import com.oplus.aiunit.vision.kpc;
import com.oplus.aiunit.vision.lpc;
import io.grpc.Status;
import io.grpc.StatusException;
import io.grpc.binder.AndroidComponentAddress;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.Collection;
import java.util.Collections;
import java.util.concurrent.Executor;

@TargetApi(22)
/* loaded from: classes3.dex */
public final class zzizw extends lpc {
    private final Context zza;
    private final Executor zzb;

    public zzizw(Context context, Executor executor) {
        this.zza = context;
        this.zzb = executor;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: zzc, reason: merged with bridge method [inline-methods] */
    public final void zza(URI uri, kpc.e eVar) {
        ServiceInfo serviceInfo;
        try {
            Intent intentZzd = zzd(uri);
            ResolveInfo resolveInfoResolveService = this.zza.getPackageManager().resolveService(intentZzd, 128);
            if (resolveInfoResolveService == null || (serviceInfo = resolveInfoResolveService.serviceInfo) == null) {
                throw Status.r.r("Service not found for intent ".concat(String.valueOf(intentZzd))).c();
            }
            Intent intentZze = zze(serviceInfo);
            if (intentZze != null) {
                intentZzd = intentZze;
            } else {
                intentZzd.setComponent(new ComponentName(serviceInfo.packageName, serviceInfo.name));
            }
            eVar.c(kpc.g.d().b(ImmutableList.of(new dz6(AndroidComponentAddress.forBindIntent(intentZzd)))).a());
        } catch (StatusException e) {
            eVar.b(e.getStatus());
        } catch (Throwable th) {
            eVar.b(Status.l(th));
            throw th;
        }
    }

    private final Intent zzd(URI uri) throws StatusException {
        try {
            return Intent.parseUri(uri.toString(), 2);
        } catch (URISyntaxException e) {
            Status statusQ = Status.h.q(e);
            String strValueOf = String.valueOf(uri);
            StringBuilder sb = new StringBuilder(strValueOf.length() + 37);
            sb.append("Failed to parse target URI ");
            sb.append(strValueOf);
            sb.append(" as intent");
            throw statusQ.r(sb.toString()).c();
        }
    }

    private static Intent zze(ServiceInfo serviceInfo) throws URISyntaxException, StatusException {
        CharSequence charSequence;
        Bundle bundle = serviceInfo.metaData;
        if (bundle == null || (charSequence = bundle.getCharSequence("grpc-redirect")) == null) {
            return null;
        }
        try {
            Intent uri = Intent.parseUri(charSequence.toString(), 1);
            if (uri.getComponent() != null) {
                return uri;
            }
            Status status = Status.o;
            String string = charSequence.toString();
            String str = serviceInfo.packageName;
            String str2 = serviceInfo.name;
            StringBuilder sb = new StringBuilder(string.length() + 49 + String.valueOf(str).length() + 1 + String.valueOf(str2).length());
            sb.append("No component set on redirect URI ");
            sb.append(string);
            sb.append(" from component ");
            sb.append(str);
            sb.append("/");
            sb.append(str2);
            throw status.r(sb.toString()).c();
        } catch (URISyntaxException e) {
            Status statusQ = Status.o.q(e);
            String string2 = charSequence.toString();
            String str3 = serviceInfo.packageName;
            String str4 = serviceInfo.name;
            StringBuilder sb2 = new StringBuilder(string2.length() + 45 + String.valueOf(str3).length() + 1 + String.valueOf(str4).length());
            sb2.append("Failed to parse redirect URI ");
            sb2.append(string2);
            sb2.append(" from component ");
            sb2.append(str3);
            sb2.append("/");
            sb2.append(str4);
            throw statusQ.r(sb2.toString()).c();
        }
    }

    @Override // com.oplus.aiunit.vision.kpc.d
    public final String getDefaultScheme() {
        return "android-app";
    }

    @Override // com.oplus.aiunit.vision.lpc
    public final Collection getProducedSocketAddressTypes() {
        return Collections.singleton(AndroidComponentAddress.class);
    }

    @Override // com.oplus.aiunit.vision.lpc
    public final boolean isAvailable() {
        return true;
    }

    @Override // com.oplus.aiunit.vision.kpc.d
    public final kpc newNameResolver(URI uri, kpc.b bVar) {
        if (uri.getScheme().equals("android-app")) {
            return new zzizv(this, uri, null);
        }
        return null;
    }

    @Override // com.oplus.aiunit.vision.lpc
    public final int priority() {
        return 5;
    }

    public final /* synthetic */ Executor zzb() {
        return this.zzb;
    }
}
