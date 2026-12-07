package com.google.android.gms.wearable.internal;

import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.common.api.Status;
import com.oplus.aiunit.vision.ea1;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes3.dex */
final class zzkm {
    private final Map zza = new HashMap();

    public final void zza(IBinder iBinder) {
        zzki zzkhVar;
        Map map = this.zza;
        synchronized (map) {
            if (iBinder == null) {
                zzkhVar = null;
            } else {
                try {
                    IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.wearable.internal.IWearableService");
                    zzkhVar = iInterfaceQueryLocalInterface instanceof zzki ? (zzki) iInterfaceQueryLocalInterface : new zzkh(iBinder);
                } catch (Throwable th) {
                    throw th;
                }
            }
            zzpj zzpjVar = new zzpj();
            for (Map.Entry entry : map.entrySet()) {
                zzqk zzqkVar = (zzqk) entry.getValue();
                try {
                    zzkhVar.zzH(zzpjVar, new zzh(zzqkVar));
                    if (Log.isLoggable("WearableClient", 3)) {
                        String strValueOf = String.valueOf(entry.getKey());
                        String strValueOf2 = String.valueOf(zzqkVar);
                        StringBuilder sb = new StringBuilder(strValueOf.length() + 27 + strValueOf2.length());
                        sb.append("onPostInitHandler: added: ");
                        sb.append(strValueOf);
                        sb.append("/");
                        sb.append(strValueOf2);
                        Log.d("WearableClient", sb.toString());
                    }
                } catch (RemoteException unused) {
                    String strValueOf3 = String.valueOf(entry.getKey());
                    String strValueOf4 = String.valueOf(zzqkVar);
                    StringBuilder sb2 = new StringBuilder(strValueOf3.length() + 32 + strValueOf4.length());
                    sb2.append("onPostInitHandler: Didn't add: ");
                    sb2.append(strValueOf3);
                    sb2.append("/");
                    sb2.append(strValueOf4);
                    Log.w("WearableClient", sb2.toString());
                }
            }
        }
    }

    public final void zzb(zzpx zzpxVar, ea1 ea1Var, Object obj, zzqk zzqkVar) throws RemoteException {
        Map map = this.zza;
        synchronized (map) {
            try {
                if (map.get(obj) != null) {
                    if (Log.isLoggable("WearableClient", 2)) {
                        String strValueOf = String.valueOf(obj);
                        StringBuilder sb = new StringBuilder(strValueOf.length() + 20);
                        sb.append("duplicate listener: ");
                        sb.append(strValueOf);
                        Log.v("WearableClient", sb.toString());
                    }
                    ea1Var.setResult(new Status(4001));
                    return;
                }
                if (Log.isLoggable("WearableClient", 2)) {
                    String strValueOf2 = String.valueOf(obj);
                    StringBuilder sb2 = new StringBuilder(strValueOf2.length() + 14);
                    sb2.append("new listener: ");
                    sb2.append(strValueOf2);
                    Log.v("WearableClient", sb2.toString());
                }
                map.put(obj, zzqkVar);
                try {
                    ((zzki) zzpxVar.getService()).zzH(new zzkk(map, obj, ea1Var), new zzh(zzqkVar));
                } catch (RemoteException e) {
                    if (Log.isLoggable("WearableClient", 3)) {
                        String strValueOf3 = String.valueOf(obj);
                        StringBuilder sb3 = new StringBuilder(strValueOf3.length() + 39);
                        sb3.append("addListener failed, removing listener: ");
                        sb3.append(strValueOf3);
                        Log.d("WearableClient", sb3.toString());
                    }
                    this.zza.remove(obj);
                    throw e;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void zzc(zzpx zzpxVar, ea1 ea1Var, Object obj) throws RemoteException {
        Map map = this.zza;
        synchronized (map) {
            try {
                zzqk zzqkVar = (zzqk) map.remove(obj);
                if (zzqkVar == null) {
                    if (Log.isLoggable("WearableClient", 2)) {
                        String strValueOf = String.valueOf(obj);
                        StringBuilder sb = new StringBuilder(strValueOf.length() + 25);
                        sb.append("remove Listener unknown: ");
                        sb.append(strValueOf);
                        Log.v("WearableClient", sb.toString());
                    }
                    ea1Var.setResult(new Status(4002));
                    return;
                }
                zzqkVar.zzA();
                if (Log.isLoggable("WearableClient", 2)) {
                    String strValueOf2 = String.valueOf(obj);
                    StringBuilder sb2 = new StringBuilder(strValueOf2.length() + 24);
                    sb2.append("service.removeListener: ");
                    sb2.append(strValueOf2);
                    Log.v("WearableClient", sb2.toString());
                }
                ((zzki) zzpxVar.getService()).zzI(new zzkl(map, obj, ea1Var), new zzmy(zzqkVar));
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
