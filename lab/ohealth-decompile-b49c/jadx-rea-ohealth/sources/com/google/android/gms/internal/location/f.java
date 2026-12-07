package com.google.android.gms.internal.location;

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.RemoteException;
import androidx.collection.SimpleArrayMap;
import com.google.android.gms.common.Feature;
import com.google.android.gms.location.LocationRequest;
import com.oplus.aiunit.vision.dhs;
import com.oplus.aiunit.vision.kx3;
import com.oplus.aiunit.vision.m93;
import com.oplus.aiunit.vision.mfd;
import com.oplus.aiunit.vision.nlm;
import com.oplus.aiunit.vision.o2r;
import com.oplus.aiunit.vision.twa;

/* loaded from: classes3.dex */
public final class f extends com.google.android.gms.common.internal.b {
    public final SimpleArrayMap i;
    public final SimpleArrayMap j;
    public final SimpleArrayMap k;

    public f(Context context, Looper looper, m93 m93Var, kx3 kx3Var, mfd mfdVar) {
        super(context, looper, 23, m93Var, kx3Var, mfdVar);
        this.i = new SimpleArrayMap();
        this.j = new SimpleArrayMap();
        this.k = new SimpleArrayMap();
    }

    public final void c(twa.a aVar, boolean z, nlm nlmVar) throws RemoteException {
        synchronized (this.j) {
            try {
                zzcw zzcwVar = (zzcw) this.j.remove(aVar);
                if (zzcwVar == null) {
                    nlmVar.c(Boolean.FALSE);
                    return;
                }
                zzcwVar.zzh();
                if (!z) {
                    nlmVar.c(Boolean.TRUE);
                } else if (d(dhs.j)) {
                    ((zzo) getService()).zzy(zzdb.zzb(null, zzcwVar, null, null), new zzcl(this, Boolean.TRUE, nlmVar));
                } else {
                    ((zzo) getService()).zzz(new zzdf(2, null, null, zzcwVar, null, new zzcn(Boolean.TRUE, nlmVar), null));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.gms.common.internal.a
    public final /* synthetic */ IInterface createServiceInterface(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.location.internal.IGoogleLocationManagerService");
        return iInterfaceQueryLocalInterface instanceof zzo ? (zzo) iInterfaceQueryLocalInterface : new zzn(iBinder);
    }

    public final boolean d(Feature feature) {
        Feature feature2;
        Feature[] availableFeatures = getAvailableFeatures();
        if (availableFeatures == null) {
            return false;
        }
        int length = availableFeatures.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                feature2 = null;
                break;
            }
            feature2 = availableFeatures[i];
            if (feature.getName().equals(feature2.getName())) {
                break;
            }
            i++;
        }
        return feature2 != null && feature2.getVersion() >= feature.getVersion();
    }

    public final void e(o2r o2rVar, LocationRequest locationRequest, nlm nlmVar) throws RemoteException {
        zzcw zzcwVar;
        twa twaVarZza = o2rVar.zza();
        twa.a aVarB = twaVarZza.b();
        aVarB.getClass();
        boolean zD = d(dhs.j);
        synchronized (this.j) {
            try {
                zzcw zzcwVar2 = (zzcw) this.j.get(aVarB);
                if (zzcwVar2 == null || zD) {
                    zzcw zzcwVar3 = new zzcw(o2rVar);
                    this.j.put(aVarB, zzcwVar3);
                    zzcwVar = zzcwVar3;
                } else {
                    zzcwVar2.zzg(twaVarZza);
                    zzcwVar = zzcwVar2;
                    zzcwVar2 = null;
                }
                getContext();
                String strA = aVarB.a();
                if (zD) {
                    ((zzo) getService()).zzk(zzdb.zzb(zzcwVar2, zzcwVar, null, strA), locationRequest, new zzcl(this, null, nlmVar));
                } else {
                    zzo zzoVar = (zzo) getService();
                    LocationRequest.a aVar = new LocationRequest.a(locationRequest);
                    aVar.f(null);
                    zzoVar.zzz(new zzdf(1, zzdd.zza(null, aVar.a()), null, zzcwVar, null, new zzcp(nlmVar, zzcwVar), strA));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.gms.common.internal.a
    public final Feature[] getApiFeatures() {
        return dhs.l;
    }

    @Override // com.google.android.gms.common.internal.a, com.google.android.gms.common.api.a.f
    public final int getMinApkVersion() {
        return 11717000;
    }

    @Override // com.google.android.gms.common.internal.a
    public final String getServiceDescriptor() {
        return "com.google.android.gms.location.internal.IGoogleLocationManagerService";
    }

    @Override // com.google.android.gms.common.internal.a
    public final String getStartServiceAction() {
        return "com.google.android.location.internal.GoogleLocationManagerService.START";
    }

    @Override // com.google.android.gms.common.internal.a
    public final void onConnectionSuspended(int i) {
        super.onConnectionSuspended(i);
        synchronized (this.i) {
            this.i.clear();
        }
        synchronized (this.j) {
            this.j.clear();
        }
        synchronized (this.k) {
            this.k.clear();
        }
    }

    @Override // com.google.android.gms.common.internal.a
    public final boolean usesClientTelemetry() {
        return true;
    }
}
