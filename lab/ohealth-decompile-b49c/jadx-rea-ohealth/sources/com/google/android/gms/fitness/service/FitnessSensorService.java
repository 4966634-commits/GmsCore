package com.google.android.gms.fitness.service;

import android.annotation.TargetApi;
import android.app.AppOpsManager;
import android.app.Service;
import android.content.Intent;
import android.os.Binder;
import android.os.IBinder;
import android.os.RemoteException;
import android.util.Log;
import androidx.annotation.CallSuper;
import androidx.annotation.RecentlyNonNull;
import androidx.annotation.RecentlyNullable;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.fitness.data.DataSource;
import com.google.android.gms.fitness.data.DataType;
import com.google.android.gms.fitness.result.DataSourcesResult;
import com.google.android.gms.internal.fitness.zzbh;
import com.google.android.gms.internal.fitness.zzcn;
import com.google.android.gms.internal.fitness.zzer;
import com.google.android.gms.internal.fitness.zzet;
import com.google.android.gms.internal.fitness.zzeu;
import com.oplus.aiunit.vision.zoe;
import java.util.List;

/* loaded from: classes3.dex */
public abstract class FitnessSensorService extends Service {
    public zza i;

    @RecentlyNonNull
    public abstract List<DataSource> a(@RecentlyNonNull List<DataType> list);

    public abstract boolean b(@RecentlyNonNull FitnessSensorServiceRequest fitnessSensorServiceRequest);

    public abstract boolean c(@RecentlyNonNull DataSource dataSource);

    @VisibleForTesting
    @TargetApi(19)
    public final void d() {
        int callingUid = Binder.getCallingUid();
        if (zoe.b()) {
            ((AppOpsManager) getSystemService("appops")).checkPackage(callingUid, "com.google.android.gms");
            return;
        }
        String[] packagesForUid = getPackageManager().getPackagesForUid(callingUid);
        if (packagesForUid != null) {
            for (String str : packagesForUid) {
                if (str.equals("com.google.android.gms")) {
                    return;
                }
            }
        }
        throw new SecurityException("Unauthorized caller");
    }

    @Override // android.app.Service
    @RecentlyNullable
    @CallSuper
    public IBinder onBind(@RecentlyNonNull Intent intent) {
        if (!"com.google.android.gms.fitness.service.FitnessSensorService".equals(intent.getAction())) {
            return null;
        }
        if (Log.isLoggable("FitnessSensorService", 3)) {
            String strValueOf = String.valueOf(intent);
            String name = getClass().getName();
            StringBuilder sb = new StringBuilder(strValueOf.length() + 20 + name.length());
            sb.append("Intent ");
            sb.append(strValueOf);
            sb.append(" received by ");
            sb.append(name);
            Log.d("FitnessSensorService", sb.toString());
        }
        return this.i.asBinder();
    }

    @Override // android.app.Service
    @CallSuper
    public void onCreate() {
        super.onCreate();
        this.i = new zza();
    }

    public static class zza extends zzeu {
        private final FitnessSensorService zztc;

        private zza(FitnessSensorService fitnessSensorService) {
            this.zztc = fitnessSensorService;
        }

        @Override // com.google.android.gms.internal.fitness.zzev
        public final void zza(zzer zzerVar, zzbh zzbhVar) throws RemoteException {
            this.zztc.d();
            zzbhVar.zza(new DataSourcesResult(this.zztc.a(zzerVar.getDataTypes()), Status.RESULT_SUCCESS));
        }

        @Override // com.google.android.gms.internal.fitness.zzev
        public final void zza(FitnessSensorServiceRequest fitnessSensorServiceRequest, zzcn zzcnVar) throws RemoteException {
            this.zztc.d();
            if (this.zztc.b(fitnessSensorServiceRequest)) {
                zzcnVar.onResult(Status.RESULT_SUCCESS);
            } else {
                zzcnVar.onResult(new Status(13));
            }
        }

        @Override // com.google.android.gms.internal.fitness.zzev
        public final void zza(zzet zzetVar, zzcn zzcnVar) throws RemoteException {
            this.zztc.d();
            if (this.zztc.c(zzetVar.getDataSource())) {
                zzcnVar.onResult(Status.RESULT_SUCCESS);
            } else {
                zzcnVar.onResult(new Status(13));
            }
        }
    }
}
