package com.google.android.gms.wearable.internal;

import android.app.Activity;
import android.content.Context;
import android.content.IntentFilter;
import android.net.Uri;
import android.os.RemoteException;
import androidx.annotation.NonNull;
import com.google.android.gms.common.api.b;
import com.google.android.gms.common.api.c;
import com.google.android.gms.wearable.CapabilityApi;
import com.google.android.gms.wearable.CapabilityClient;
import com.google.android.gms.wearable.CapabilityInfo;
import com.oplus.aiunit.vision.ise;
import com.oplus.aiunit.vision.kbe;
import com.oplus.aiunit.vision.nkm;
import com.oplus.aiunit.vision.nlm;
import com.oplus.aiunit.vision.prg;
import com.oplus.aiunit.vision.twa;
import com.oplus.aiunit.vision.uwa;
import com.oplus.aiunit.vision.xn0;
import com.oplus.aiunit.vision.yug;
import java.util.Map;

/* loaded from: classes3.dex */
public final class zzba extends CapabilityClient {
    public static final /* synthetic */ int zza = 0;
    private final CapabilityApi zzb;

    public zzba(@NonNull Activity activity, @NonNull b.a aVar) {
        super(activity, aVar);
        this.zzb = new zzau();
    }

    private final nkm zza(final twa twaVar, final CapabilityClient.OnCapabilityChangedListener onCapabilityChangedListener, final IntentFilter[] intentFilterArr) {
        return doRegisterEventListener(prg.a().g(twaVar).b(new yug() { // from class: com.google.android.gms.wearable.internal.zzaz
            @Override // com.oplus.aiunit.vision.yug
            public final /* synthetic */ void accept(Object obj, Object obj2) throws RemoteException {
                ((zzpx) obj).zzz(new zznr((nlm) obj2), onCapabilityChangedListener, twaVar, intentFilterArr);
            }
        }).f(new yug() { // from class: com.google.android.gms.wearable.internal.zzay
            @Override // com.oplus.aiunit.vision.yug
            public final /* synthetic */ void accept(Object obj, Object obj2) throws RemoteException {
                ((zzpx) obj).zzI(new zznq((nlm) obj2), onCapabilityChangedListener);
            }
        }).e(24013).a());
    }

    @Override // com.google.android.gms.wearable.CapabilityClient
    public final nkm<Void> addListener(@NonNull CapabilityClient.OnCapabilityChangedListener onCapabilityChangedListener, @NonNull Uri uri, int i) {
        xn0.d(onCapabilityChangedListener, "listener must not be null");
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
        return zza(uwa.a(onCapabilityChangedListener, getLooper(), "CapabilityListener"), onCapabilityChangedListener, new IntentFilter[]{zznx.zzb("com.google.android.gms.wearable.CAPABILITY_CHANGED", uri, i)});
    }

    @Override // com.google.android.gms.wearable.CapabilityClient
    public final nkm<Void> addLocalCapability(@NonNull String str) {
        xn0.d(str, "capability must not be null");
        c cVarAsGoogleApiClient = asGoogleApiClient();
        return kbe.b(cVarAsGoogleApiClient.a(new zzal((zzau) this.zzb, cVarAsGoogleApiClient, str)));
    }

    @Override // com.google.android.gms.wearable.CapabilityClient
    public final nkm<Map<String, CapabilityInfo>> getAllCapabilities(int i) {
        c cVarAsGoogleApiClient = asGoogleApiClient();
        boolean z = true;
        if (i != 0) {
            if (i == 1) {
                i = 1;
            } else {
                z = false;
            }
        }
        CapabilityApi capabilityApi = this.zzb;
        ise.a(z);
        return kbe.a(cVarAsGoogleApiClient.a(new zzak((zzau) capabilityApi, cVarAsGoogleApiClient, i)), zzaw.zza);
    }

    @Override // com.google.android.gms.wearable.CapabilityClient
    public final nkm<CapabilityInfo> getCapability(@NonNull String str, int i) {
        xn0.d(str, "capability must not be null");
        c cVarAsGoogleApiClient = asGoogleApiClient();
        boolean z = true;
        if (i != 0) {
            if (i == 1) {
                i = 1;
            } else {
                z = false;
            }
        }
        CapabilityApi capabilityApi = this.zzb;
        ise.a(z);
        return kbe.a(cVarAsGoogleApiClient.a(new zzaj((zzau) capabilityApi, cVarAsGoogleApiClient, str, i)), zzax.zza);
    }

    @Override // com.google.android.gms.wearable.CapabilityClient
    public final nkm<Boolean> removeListener(@NonNull CapabilityClient.OnCapabilityChangedListener onCapabilityChangedListener) {
        xn0.d(onCapabilityChangedListener, "listener must not be null");
        return doUnregisterEventListener((twa.a) ise.m(uwa.a(onCapabilityChangedListener, getLooper(), "CapabilityListener").b(), "Key must not be null"), 24003);
    }

    @Override // com.google.android.gms.wearable.CapabilityClient
    public final nkm<Void> removeLocalCapability(@NonNull String str) {
        xn0.d(str, "capability must not be null");
        c cVarAsGoogleApiClient = asGoogleApiClient();
        return kbe.b(cVarAsGoogleApiClient.a(new zzam((zzau) this.zzb, cVarAsGoogleApiClient, str)));
    }

    public zzba(@NonNull Context context, @NonNull b.a aVar) {
        super(context, aVar);
        this.zzb = new zzau();
    }

    @Override // com.google.android.gms.wearable.CapabilityClient
    public final nkm<Boolean> removeListener(@NonNull CapabilityClient.OnCapabilityChangedListener onCapabilityChangedListener, String str) {
        xn0.d(onCapabilityChangedListener, "listener must not be null");
        xn0.d(str, "capability must not be null");
        if (!str.startsWith("/")) {
            str = "/".concat(str);
        }
        return doUnregisterEventListener((twa.a) ise.m(uwa.a(onCapabilityChangedListener, getLooper(), "CapabilityListener:".concat(String.valueOf(str))).b(), "Key must not be null"), 24003);
    }

    @Override // com.google.android.gms.wearable.CapabilityClient
    public final nkm<Void> addListener(@NonNull CapabilityClient.OnCapabilityChangedListener onCapabilityChangedListener, @NonNull String str) {
        xn0.d(onCapabilityChangedListener, "listener must not be null");
        xn0.d(str, "capability must not be null");
        IntentFilter intentFilterZza = zznx.zza("com.google.android.gms.wearable.CAPABILITY_CHANGED");
        if (!str.startsWith("/")) {
            str = "/".concat(str);
        }
        intentFilterZza.addDataPath(str, 0);
        return zza(uwa.a(onCapabilityChangedListener, getLooper(), "CapabilityListener:".concat(String.valueOf(str))), new zzav(onCapabilityChangedListener, str), new IntentFilter[]{intentFilterZza});
    }
}
