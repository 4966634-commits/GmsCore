package com.google.android.gms.wearable.internal;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.ParcelFileDescriptor;
import android.os.RemoteException;
import android.util.Log;
import androidx.annotation.NonNull;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.c;
import com.google.android.gms.common.internal.a;
import com.google.android.gms.common.internal.b;
import com.google.android.gms.wearable.Asset;
import com.google.android.gms.wearable.CapabilityApi;
import com.google.android.gms.wearable.ChannelApi;
import com.google.android.gms.wearable.ConnectionClient;
import com.google.android.gms.wearable.ConsentClient;
import com.google.android.gms.wearable.DataApi;
import com.google.android.gms.wearable.MessageApi;
import com.google.android.gms.wearable.MessageClient;
import com.google.android.gms.wearable.PutDataRequest;
import com.google.android.gms.wearable.WearBackupClient;
import com.oplus.aiunit.vision.ea1;
import com.oplus.aiunit.vision.ise;
import com.oplus.aiunit.vision.m93;
import com.oplus.aiunit.vision.twa;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.FutureTask;

/* loaded from: classes3.dex */
public final class zzpx extends b {
    public static final /* synthetic */ int zze = 0;
    private final ExecutorService zzf;
    private final zzkm zzg;
    private final zzkm zzh;
    private final zzkm zzi;
    private final zzkm zzj;
    private final zzkm zzk;
    private final zzkm zzl;
    private final zzkm zzm;
    private final zzkm zzn;
    private final zzkm zzo;
    private final zzkm zzp;
    private final zzkm zzq;
    private final zzkm zzr;
    private final zzql zzs;
    private final com.google.android.gms.internal.wearable_oem.zzak zzt;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzpx(final Context context, Looper looper, c.a aVar, c.b bVar, m93 m93Var) {
        super(context, looper, 14, m93Var, aVar, bVar);
        com.google.android.gms.internal.wearable_oem.zzp.zza();
        ExecutorService executorServiceUnconfigurableExecutorService = Executors.unconfigurableExecutorService(Executors.newCachedThreadPool());
        zzql zzqlVarZza = zzql.zza(context);
        this.zzg = new zzkm();
        this.zzh = new zzkm();
        this.zzi = new zzkm();
        this.zzj = new zzkm();
        this.zzk = new zzkm();
        this.zzl = new zzkm();
        this.zzm = new zzkm();
        this.zzn = new zzkm();
        this.zzo = new zzkm();
        this.zzp = new zzkm();
        this.zzq = new zzkm();
        this.zzr = new zzkm();
        this.zzf = (ExecutorService) ise.l(executorServiceUnconfigurableExecutorService);
        this.zzs = zzqlVarZza;
        this.zzt = com.google.android.gms.internal.wearable_oem.zzan.zza(new com.google.android.gms.internal.wearable_oem.zzak() { // from class: com.google.android.gms.wearable.internal.zzpw
            @Override // com.google.android.gms.internal.wearable_oem.zzak
            public final /* synthetic */ Object zza() {
                int i = zzpx.zze;
                File file = new File(com.google.android.gms.internal.wearable_oem.zzh.zza().zza(new File(com.google.android.gms.internal.wearable_oem.zzh.zza().zza(context.getFilesDir(), "wearos_assets")), "streamtmp"));
                file.mkdirs();
                File[] fileArrListFiles = file.listFiles();
                if (fileArrListFiles != null) {
                    for (File file2 : fileArrListFiles) {
                        file2.delete();
                    }
                }
                return file;
            }
        });
    }

    @Override // com.google.android.gms.common.internal.a, com.google.android.gms.common.api.a.f
    public final void connect(@NonNull a.c cVar) {
        if (!requiresGooglePlayServices()) {
            try {
                Bundle bundle = getContext().getPackageManager().getApplicationInfo("com.google.android.wearable.app.cn", 128).metaData;
                int i = bundle != null ? bundle.getInt("com.google.android.wearable.api.version", 0) : 0;
                if (i < 8600000) {
                    StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 71);
                    sb.append("The Wear OS app is out of date. Requires API version 8600000 but found ");
                    sb.append(i);
                    Log.w("WearableClient", sb.toString());
                    Context context = getContext();
                    Context context2 = getContext();
                    Intent intent = new Intent("com.google.android.wearable.app.cn.UPDATE_ANDROID_WEAR").setPackage("com.google.android.wearable.app.cn");
                    if (context2.getPackageManager().resolveActivity(intent, 65536) == null) {
                        intent = new Intent("android.intent.action.VIEW", Uri.parse("market://details").buildUpon().appendQueryParameter("id", "com.google.android.wearable.app.cn").build());
                    }
                    triggerNotAvailable(cVar, 6, com.google.android.gms.internal.wearable_oem.zzm.zza(context, 0, intent, com.google.android.gms.internal.wearable_oem.zzm.zza));
                    return;
                }
            } catch (PackageManager.NameNotFoundException unused) {
                triggerNotAvailable(cVar, 16, null);
                return;
            }
        }
        super.connect(cVar);
    }

    @Override // com.google.android.gms.common.internal.a
    public final /* synthetic */ IInterface createServiceInterface(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.wearable.internal.IWearableService");
        return iInterfaceQueryLocalInterface instanceof zzki ? (zzki) iInterfaceQueryLocalInterface : new zzkh(iBinder);
    }

    @Override // com.google.android.gms.common.internal.a
    public final Feature[] getApiFeatures() {
        return com.google.android.gms.wearable.zzq.zzF;
    }

    @Override // com.google.android.gms.common.internal.a, com.google.android.gms.common.api.a.f
    public final int getMinApkVersion() {
        return 8600000;
    }

    @Override // com.google.android.gms.common.internal.a
    public final String getServiceDescriptor() {
        return "com.google.android.gms.wearable.internal.IWearableService";
    }

    @Override // com.google.android.gms.common.internal.a
    public final String getStartServiceAction() {
        return "com.google.android.gms.wearable.BIND";
    }

    @Override // com.google.android.gms.common.internal.a
    public final String getStartServicePackage() {
        return this.zzs.zzb() ? "com.google.android.wearable.app.cn" : "com.google.android.gms";
    }

    @Override // com.google.android.gms.common.internal.a
    public final void onPostInitHandler(int i, IBinder iBinder, Bundle bundle, int i2) {
        if (Log.isLoggable("WearableClient", 2)) {
            StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 30);
            sb.append("onPostInitHandler: statusCode ");
            sb.append(i);
            Log.v("WearableClient", sb.toString());
        }
        if (i == 0) {
            this.zzg.zza(iBinder);
            this.zzh.zza(iBinder);
            this.zzi.zza(iBinder);
            this.zzk.zza(iBinder);
            this.zzl.zza(iBinder);
            this.zzm.zza(iBinder);
            this.zzn.zza(iBinder);
            this.zzo.zza(iBinder);
            this.zzp.zza(iBinder);
            this.zzj.zza(iBinder);
            i = 0;
        }
        super.onPostInitHandler(i, iBinder, bundle, i2);
    }

    @Override // com.google.android.gms.common.internal.a, com.google.android.gms.common.api.a.f
    public final boolean requiresGooglePlayServices() {
        return !this.zzs.zzb();
    }

    @Override // com.google.android.gms.common.internal.a
    public final boolean usesClientTelemetry() {
        return true;
    }

    public final void zzA(ea1 ea1Var, ChannelApi.ChannelListener channelListener, twa twaVar, String str, IntentFilter[] intentFilterArr) throws RemoteException {
        if (str == null) {
            this.zzi.zzb(this, ea1Var, channelListener, zzqk.zzu(twaVar, intentFilterArr));
        } else {
            this.zzi.zzb(this, ea1Var, new zznk(str, channelListener), zzqk.zzv(twaVar, str, intentFilterArr));
        }
    }

    public final void zzB(ea1 ea1Var, ConnectionClient.OnConnectionStateChangeListener onConnectionStateChangeListener, twa twaVar, IntentFilter[] intentFilterArr) throws RemoteException {
        this.zzq.zzb(this, ea1Var, onConnectionStateChangeListener, zzqk.zzy(twaVar, intentFilterArr));
    }

    public final void zzC(ea1 ea1Var, WearBackupClient.RestoreCompletedListener restoreCompletedListener, twa twaVar, IntentFilter[] intentFilterArr) throws RemoteException {
        this.zzr.zzb(this, ea1Var, restoreCompletedListener, zzqk.zzz(twaVar, intentFilterArr));
    }

    public final void zzD(ea1 ea1Var, DataApi.DataListener dataListener) throws RemoteException {
        this.zzk.zzc(this, ea1Var, dataListener);
    }

    public final void zzE(ea1 ea1Var, MessageApi.MessageListener messageListener) throws RemoteException {
        this.zzl.zzc(this, ea1Var, messageListener);
    }

    public final void zzF(ea1 ea1Var, MessageClient.RpcService rpcService) throws RemoteException {
        this.zzm.zzc(this, ea1Var, rpcService);
    }

    public final void zzG(ea1 ea1Var, com.google.android.gms.wearable.zzt zztVar) throws RemoteException {
        this.zzn.zzc(this, ea1Var, zztVar);
    }

    public final void zzH(ea1 ea1Var, com.google.android.gms.wearable.zzs zzsVar) throws RemoteException {
        this.zzo.zzc(this, ea1Var, zzsVar);
    }

    public final void zzI(ea1 ea1Var, CapabilityApi.CapabilityListener capabilityListener) throws RemoteException {
        this.zzp.zzc(this, ea1Var, capabilityListener);
    }

    public final void zzJ(ea1 ea1Var, ChannelApi.ChannelListener channelListener, String str) throws RemoteException {
        if (str == null) {
            this.zzi.zzc(this, ea1Var, channelListener);
        } else {
            this.zzi.zzc(this, ea1Var, new zznk(str, channelListener));
        }
    }

    public final void zzK(ea1 ea1Var, ConsentClient.OnConsentChangedListener onConsentChangedListener) throws RemoteException {
        this.zzj.zzc(this, ea1Var, onConsentChangedListener);
    }

    public final void zzL(ea1 ea1Var, ConnectionClient.OnConnectionStateChangeListener onConnectionStateChangeListener) throws RemoteException {
        this.zzq.zzc(this, ea1Var, onConnectionStateChangeListener);
    }

    public final void zzM(ea1 ea1Var, WearBackupClient.RestoreCompletedListener restoreCompletedListener) throws RemoteException {
        this.zzr.zzc(this, ea1Var, restoreCompletedListener);
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x0207  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void zzp(ea1 ea1Var, PutDataRequest putDataRequest) throws Throwable {
        File fileZza;
        char c;
        Iterator<Map.Entry<String, Asset>> it = putDataRequest.getAssets().entrySet().iterator();
        while (it.hasNext()) {
            Asset value = it.next().getValue();
            if (value.getData() == null && value.getDigest() == null && value.getFd() == null && value.getUri() == null) {
                String strValueOf = String.valueOf(putDataRequest.getUri());
                String strValueOf2 = String.valueOf(value);
                StringBuilder sb = new StringBuilder(strValueOf.length() + 33 + strValueOf2.length());
                sb.append("Put for ");
                sb.append(strValueOf);
                sb.append(" contains invalid asset: ");
                sb.append(strValueOf2);
                throw new IllegalArgumentException(sb.toString());
            }
        }
        PutDataRequest putDataRequestZza = PutDataRequest.zza(putDataRequest.getUri());
        putDataRequestZza.setData(putDataRequest.getData());
        if (putDataRequest.isUrgent()) {
            putDataRequestZza.setUrgent();
        }
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<String, Asset> entry : putDataRequest.getAssets().entrySet()) {
            Asset value2 = entry.getValue();
            if (value2.getData() != null) {
                try {
                    ParcelFileDescriptor[] parcelFileDescriptorArrCreatePipe = ParcelFileDescriptor.createPipe();
                    if (Log.isLoggable("WearableClient", 3)) {
                        String strValueOf3 = String.valueOf(value2);
                        String strValueOf4 = String.valueOf(parcelFileDescriptorArrCreatePipe[0]);
                        String strValueOf5 = String.valueOf(parcelFileDescriptorArrCreatePipe[1]);
                        c = 1;
                        StringBuilder sb2 = new StringBuilder(strValueOf3.length() + 54 + strValueOf4.length() + 7 + strValueOf5.length());
                        sb2.append("processAssets: replacing data with FD in asset: ");
                        sb2.append(strValueOf3);
                        sb2.append(" read:");
                        sb2.append(strValueOf4);
                        sb2.append(" write:");
                        sb2.append(strValueOf5);
                        Log.d("WearableClient", sb2.toString());
                    } else {
                        c = 1;
                    }
                    putDataRequestZza.putAsset(entry.getKey(), Asset.createFromFd(parcelFileDescriptorArrCreatePipe[0]));
                    FutureTask futureTask = new FutureTask(new zzpt(this, parcelFileDescriptorArrCreatePipe[c], value2.getData()));
                    arrayList.add(futureTask);
                    this.zzf.submit(futureTask);
                } catch (IOException e) {
                    throw new IllegalStateException("Unable to create ParcelFileDescriptor for asset in request: ".concat(String.valueOf(putDataRequest)), e);
                }
            } else {
                File file = null;
                if (value2.getUri() != null) {
                    try {
                        putDataRequestZza.putAsset(entry.getKey(), Asset.createFromFd(getContext().getContentResolver().openFileDescriptor(value2.getUri(), "r")));
                    } catch (FileNotFoundException unused) {
                        new zzpm(ea1Var, arrayList).zzh(new zzmu(4005, null));
                        Log.w("WearableClient", "Couldn't resolve asset URI: ".concat(String.valueOf(value2.getUri())));
                        return;
                    }
                } else if (value2.getFd() != null) {
                    try {
                        fileZza = com.google.android.gms.internal.wearable_oem.zzr.zza(value2.getFd(), (File) this.zzt.zza());
                        try {
                            try {
                                putDataRequestZza.putAsset(entry.getKey(), Asset.createFromFd(ParcelFileDescriptor.open(fileZza, 268435456)));
                                if (fileZza != null) {
                                    fileZza.delete();
                                }
                            } catch (Throwable th) {
                                th = th;
                                file = fileZza;
                                if (file != null) {
                                    file.delete();
                                }
                                throw th;
                            }
                        } catch (IOException e2) {
                            e = e2;
                            Log.w("WearableClient", "DataItem asset copy failed", e);
                            new zzpm(ea1Var, arrayList).zzh(new zzmu(4005, null));
                            String strValueOf6 = String.valueOf(value2.getFd());
                            StringBuilder sb3 = new StringBuilder(strValueOf6.length() + 39);
                            sb3.append("Couldn't asset from a file descriptor: ");
                            sb3.append(strValueOf6);
                            Log.w("WearableClient", sb3.toString());
                            if (fileZza != null) {
                                fileZza.delete();
                                return;
                            }
                            return;
                        }
                    } catch (IOException e3) {
                        e = e3;
                        fileZza = null;
                    } catch (Throwable th2) {
                        th = th2;
                        if (file != null) {
                        }
                        throw th;
                    }
                } else {
                    putDataRequestZza.putAsset(entry.getKey(), value2);
                }
            }
        }
        ((zzki) getService()).zzo(new zzpm(ea1Var, arrayList), putDataRequestZza);
    }

    public final void zzq(ea1 ea1Var, Asset asset) throws RemoteException {
        ((zzki) getService()).zzx(new zzph(ea1Var), asset);
    }

    public final void zzr(ea1 ea1Var, String str, Uri uri, boolean z) {
        ea1 ea1Var2;
        try {
            ExecutorService executorService = this.zzf;
            ise.l(ea1Var);
            ise.l(str);
            ise.l(uri);
            ea1Var2 = ea1Var;
            try {
                executorService.execute(new zzpu(this, uri, ea1Var2, z, str));
            } catch (RuntimeException e) {
                e = e;
                RuntimeException runtimeException = e;
                ea1Var2.setFailedResult(new Status(8));
                throw runtimeException;
            }
        } catch (RuntimeException e2) {
            e = e2;
            ea1Var2 = ea1Var;
        }
    }

    public final void zzs(ea1 ea1Var, String str, Uri uri, long j, long j2) {
        try {
            ExecutorService executorService = this.zzf;
            ise.l(ea1Var);
            ise.l(str);
            ise.l(uri);
            ise.c(j >= 0, "startOffset is negative: %s", Long.valueOf(j));
            ise.c(j2 >= -1, "invalid length: %s", Long.valueOf(j2));
            executorService.execute(new zzpv(this, uri, ea1Var, str, j, j2));
        } catch (RuntimeException e) {
            ea1Var.setFailedResult(new Status(8));
            throw e;
        }
    }

    public final void zzt(zznr zznrVar, ConsentClient.OnConsentChangedListener onConsentChangedListener, twa twaVar, IntentFilter[] intentFilterArr) throws RemoteException {
        this.zzj.zzb(this, zznrVar, onConsentChangedListener, zzqk.zzx(twaVar, intentFilterArr));
    }

    public final void zzu(ea1 ea1Var, DataApi.DataListener dataListener, twa twaVar, IntentFilter[] intentFilterArr) throws RemoteException {
        this.zzk.zzb(this, ea1Var, dataListener, zzqk.zzp(twaVar, intentFilterArr));
    }

    public final void zzv(ea1 ea1Var, MessageApi.MessageListener messageListener, twa twaVar, IntentFilter[] intentFilterArr) throws RemoteException {
        this.zzl.zzb(this, ea1Var, messageListener, zzqk.zzq(twaVar, intentFilterArr));
    }

    public final void zzw(ea1 ea1Var, MessageClient.RpcService rpcService, twa twaVar, IntentFilter[] intentFilterArr) throws RemoteException {
        this.zzm.zzb(this, ea1Var, rpcService, zzqk.zzr(twaVar, intentFilterArr));
    }

    public final void zzx(ea1 ea1Var, com.google.android.gms.wearable.zzt zztVar, twa twaVar, IntentFilter[] intentFilterArr) throws RemoteException {
        this.zzn.zzb(this, ea1Var, zztVar, zzqk.zzs(twaVar, intentFilterArr));
    }

    public final void zzy(ea1 ea1Var, com.google.android.gms.wearable.zzs zzsVar, twa twaVar, IntentFilter[] intentFilterArr) throws RemoteException {
        this.zzo.zzb(this, ea1Var, zzsVar, zzqk.zzt(twaVar, intentFilterArr));
    }

    public final void zzz(ea1 ea1Var, CapabilityApi.CapabilityListener capabilityListener, twa twaVar, IntentFilter[] intentFilterArr) throws RemoteException {
        this.zzp.zzb(this, ea1Var, capabilityListener, zzqk.zzw(twaVar, intentFilterArr));
    }
}
