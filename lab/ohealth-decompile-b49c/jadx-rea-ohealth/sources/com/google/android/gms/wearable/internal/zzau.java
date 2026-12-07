package com.google.android.gms.wearable.internal;

import android.content.IntentFilter;
import android.net.Uri;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.c;
import com.google.android.gms.wearable.CapabilityApi;
import com.oplus.aiunit.vision.hbe;
import com.oplus.aiunit.vision.ise;
import com.oplus.aiunit.vision.xn0;

/* loaded from: classes3.dex */
public final class zzau implements CapabilityApi {
    @Override // com.google.android.gms.wearable.CapabilityApi
    public final hbe<Status> addCapabilityListener(c cVar, CapabilityApi.CapabilityListener capabilityListener, String str) {
        xn0.d(str, "capability must not be null");
        zzap zzapVar = new zzap(capabilityListener, str);
        IntentFilter intentFilterZza = zznx.zza("com.google.android.gms.wearable.CAPABILITY_CHANGED");
        if (!str.startsWith("/")) {
            str = "/".concat(str);
        }
        intentFilterZza.addDataPath(str, 0);
        return zzg.zza(cVar, new zzan(new IntentFilter[]{intentFilterZza}), zzapVar);
    }

    @Override // com.google.android.gms.wearable.CapabilityApi
    public final hbe<Status> addListener(c cVar, CapabilityApi.CapabilityListener capabilityListener, Uri uri, int i) {
        xn0.d(uri, "uri must not be null");
        boolean z = true;
        if (i != 0) {
            if (i == 1) {
                i = 1;
            } else {
                z = false;
            }
        }
        ise.b(z, "invalid filter type");
        return zzg.zza(cVar, new zzan(new IntentFilter[]{zznx.zzb("com.google.android.gms.wearable.CAPABILITY_CHANGED", uri, i)}), capabilityListener);
    }

    @Override // com.google.android.gms.wearable.CapabilityApi
    public final hbe<CapabilityApi.AddLocalCapabilityResult> addLocalCapability(c cVar, String str) {
        return cVar.a(new zzal(this, cVar, str));
    }

    @Override // com.google.android.gms.wearable.CapabilityApi
    public final hbe<CapabilityApi.GetAllCapabilitiesResult> getAllCapabilities(c cVar, int i) {
        boolean z = true;
        if (i != 0) {
            if (i == 1) {
                i = 1;
            } else {
                z = false;
            }
        }
        ise.a(z);
        return cVar.a(new zzak(this, cVar, i));
    }

    @Override // com.google.android.gms.wearable.CapabilityApi
    public final hbe<CapabilityApi.GetCapabilityResult> getCapability(c cVar, String str, int i) {
        boolean z = true;
        if (i != 0) {
            if (i == 1) {
                i = 1;
            } else {
                z = false;
            }
        }
        ise.a(z);
        return cVar.a(new zzaj(this, cVar, str, i));
    }

    @Override // com.google.android.gms.wearable.CapabilityApi
    public final hbe<Status> removeCapabilityListener(c cVar, CapabilityApi.CapabilityListener capabilityListener, String str) {
        return cVar.a(new zzat(cVar, new zzap(capabilityListener, str), null));
    }

    @Override // com.google.android.gms.wearable.CapabilityApi
    public final hbe<Status> removeListener(c cVar, CapabilityApi.CapabilityListener capabilityListener) {
        return cVar.a(new zzat(cVar, capabilityListener, null));
    }

    @Override // com.google.android.gms.wearable.CapabilityApi
    public final hbe<CapabilityApi.RemoveLocalCapabilityResult> removeLocalCapability(c cVar, String str) {
        return cVar.a(new zzam(this, cVar, str));
    }
}
