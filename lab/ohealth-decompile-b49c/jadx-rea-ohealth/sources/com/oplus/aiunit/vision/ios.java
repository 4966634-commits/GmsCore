package com.oplus.aiunit.vision;

import android.content.Context;
import android.media.Image;
import android.os.RemoteException;
import android.os.SystemClock;
import android.util.Log;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.annotation.WorkerThread;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.android.gms.dynamite.DynamiteModule;
import com.google.android.gms.dynamite.descriptors.com.google.mlkit.dynamite.barcode.ModuleDescriptor;
import com.google.android.gms.internal.mlkit_vision_barcode.zzcs;
import com.google.android.gms.internal.mlkit_vision_barcode.zzrb;
import com.google.android.gms.internal.mlkit_vision_barcode.zzyb;
import com.google.android.gms.internal.mlkit_vision_barcode.zzyd;
import com.google.android.gms.internal.mlkit_vision_barcode.zzyl;
import com.google.android.gms.internal.mlkit_vision_barcode.zzyn;
import com.google.android.gms.internal.mlkit_vision_barcode.zzyo;
import com.google.android.gms.internal.mlkit_vision_barcode.zzyu;
import com.google.mlkit.common.MlKitException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes4.dex */
public final class ios implements ugs {
    public static final zzcs h = zzcs.zzh("com.google.android.gms.vision.barcode", "com.google.android.gms.tflite_dynamite");
    public boolean a;
    public boolean b;
    public boolean c;
    public final Context d;
    public final b31 e;
    public final s4t f;

    @Nullable
    public zzyl g;

    public ios(Context context, b31 b31Var, s4t s4tVar) {
        this.d = context;
        this.e = b31Var;
        this.f = s4tVar;
    }

    public static boolean b(Context context) {
        return DynamiteModule.a(context, ModuleDescriptor.MODULE_ID) > 0;
    }

    @Override // com.oplus.aiunit.vision.ugs
    @WorkerThread
    public final List a(r7a r7aVar) throws MlKitException {
        if (this.g == null) {
            zzc();
        }
        zzyl zzylVar = (zzyl) ise.l(this.g);
        if (!this.a) {
            try {
                zzylVar.zze();
                this.a = true;
            } catch (RemoteException e) {
                throw new MlKitException("Failed to init barcode scanner.", 13, e);
            }
        }
        int iK = r7aVar.k();
        if (r7aVar.f() == 35) {
            iK = ((Image.Plane[]) ise.l(r7aVar.i()))[0].getRowStride();
        }
        try {
            List listZzd = zzylVar.zzd(o4a.b().a(r7aVar), new zzyu(r7aVar.f(), iK, r7aVar.g(), ei3.a(r7aVar.j()), SystemClock.elapsedRealtime()));
            ArrayList arrayList = new ArrayList();
            Iterator it = listZzd.iterator();
            while (it.hasNext()) {
                arrayList.add(new x21(new wks((zzyb) it.next()), r7aVar.e()));
            }
            return arrayList;
        } catch (RemoteException e2) {
            throw new MlKitException("Failed to run barcode scanner.", 13, e2);
        }
    }

    @VisibleForTesting
    public final zzyl c(DynamiteModule.a aVar, String str, String str2) throws RemoteException, DynamiteModule.LoadingException {
        boolean z;
        zzyo zzyoVarZza = zzyn.zza(DynamiteModule.e(this.d, aVar, str).d(str2));
        b31 b31Var = this.e;
        IObjectWrapper iObjectWrapperWrap = ObjectWrapper.wrap(this.d);
        int iA = b31Var.a();
        if (b31Var.d()) {
            z = true;
        } else {
            this.e.b();
            z = false;
        }
        return zzyoVarZza.zzd(iObjectWrapperWrap, new zzyd(iA, z));
    }

    @Override // com.oplus.aiunit.vision.ugs
    @WorkerThread
    public final void zzb() {
        zzyl zzylVar = this.g;
        if (zzylVar != null) {
            try {
                zzylVar.zzf();
            } catch (RemoteException e) {
                Log.e("DecoupledBarcodeScanner", "Failed to release barcode scanner.", e);
            }
            this.g = null;
            this.a = false;
        }
    }

    @Override // com.oplus.aiunit.vision.ugs
    @WorkerThread
    public final boolean zzc() throws MlKitException {
        if (this.g != null) {
            return this.b;
        }
        if (b(this.d)) {
            this.b = true;
            try {
                this.g = c(DynamiteModule.c, ModuleDescriptor.MODULE_ID, "com.google.mlkit.vision.barcode.bundled.internal.ThickBarcodeScannerCreator");
            } catch (RemoteException e) {
                throw new MlKitException("Failed to create thick barcode scanner.", 13, e);
            } catch (DynamiteModule.LoadingException e2) {
                throw new MlKitException("Failed to load the bundled barcode module.", 13, e2);
            }
        } else {
            this.b = false;
            if (!ipd.a(this.d, h)) {
                if (!this.c) {
                    ipd.d(this.d, zzcs.zzh("barcode", "tflite_dynamite"));
                    this.c = true;
                }
                asq.e(this.f, zzrb.OPTIONAL_MODULE_NOT_AVAILABLE);
                throw new MlKitException("Waiting for the barcode module to be downloaded. Please wait.", 14);
            }
            try {
                this.g = c(DynamiteModule.b, "com.google.android.gms.vision.barcode", "com.google.android.gms.vision.barcode.mlkit.BarcodeScannerCreator");
            } catch (RemoteException | DynamiteModule.LoadingException e3) {
                asq.e(this.f, zzrb.OPTIONAL_MODULE_INIT_ERROR);
                throw new MlKitException("Failed to create thin barcode scanner.", 13, e3);
            }
        }
        asq.e(this.f, zzrb.NO_ERROR);
        return this.b;
    }
}
