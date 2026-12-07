package com.oplus.aiunit.vision;

import android.content.Context;
import android.media.Image;
import android.os.RemoteException;
import android.util.Log;
import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.android.gms.dynamite.DynamiteModule;
import com.google.android.gms.internal.mlkit_vision_barcode.zzah;
import com.google.android.gms.internal.mlkit_vision_barcode.zzaj;
import com.google.android.gms.internal.mlkit_vision_barcode.zzal;
import com.google.android.gms.internal.mlkit_vision_barcode.zzan;
import com.google.android.gms.internal.mlkit_vision_barcode.zzrb;
import com.google.android.gms.internal.mlkit_vision_barcode.zzu;
import com.google.mlkit.common.MlKitException;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes4.dex */
public final class vts implements ugs {
    public boolean a;
    public final Context b;
    public final zzah c;
    public final s4t d;

    @Nullable
    public zzaj e;

    public vts(Context context, b31 b31Var, s4t s4tVar) {
        zzah zzahVar = new zzah();
        this.c = zzahVar;
        this.b = context;
        zzahVar.zza = b31Var.a();
        this.d = s4tVar;
    }

    @Override // com.oplus.aiunit.vision.ugs
    @WorkerThread
    public final List a(r7a r7aVar) throws MlKitException {
        zzu[] zzuVarArrZzf;
        if (this.e == null) {
            zzc();
        }
        zzaj zzajVar = this.e;
        if (zzajVar == null) {
            throw new MlKitException("Error initializing the legacy barcode scanner.", 14);
        }
        zzaj zzajVar2 = (zzaj) ise.l(zzajVar);
        zzan zzanVar = new zzan(r7aVar.k(), r7aVar.g(), 0, 0L, ei3.a(r7aVar.j()));
        try {
            int iF = r7aVar.f();
            if (iF == -1) {
                zzuVarArrZzf = zzajVar2.zzf(ObjectWrapper.wrap(r7aVar.c()), zzanVar);
            } else if (iF == 17) {
                zzuVarArrZzf = zzajVar2.zze(ObjectWrapper.wrap(r7aVar.d()), zzanVar);
            } else if (iF == 35) {
                Image.Plane[] planeArr = (Image.Plane[]) ise.l(r7aVar.i());
                zzanVar.zza = planeArr[0].getRowStride();
                zzuVarArrZzf = zzajVar2.zze(ObjectWrapper.wrap(planeArr[0].getBuffer()), zzanVar);
            } else {
                if (iF != 842094169) {
                    throw new MlKitException("Unsupported image format: " + r7aVar.f(), 3);
                }
                zzuVarArrZzf = zzajVar2.zze(ObjectWrapper.wrap(m0a.d().c(r7aVar, false)), zzanVar);
            }
            ArrayList arrayList = new ArrayList();
            for (zzu zzuVar : zzuVarArrZzf) {
                arrayList.add(new x21(new zqs(zzuVar), r7aVar.e()));
            }
            return arrayList;
        } catch (RemoteException e) {
            throw new MlKitException("Failed to detect with legacy barcode detector", 13, e);
        }
    }

    @Override // com.oplus.aiunit.vision.ugs
    @WorkerThread
    public final void zzb() {
        zzaj zzajVar = this.e;
        if (zzajVar != null) {
            try {
                zzajVar.zzd();
            } catch (RemoteException e) {
                Log.e("LegacyBarcodeScanner", "Failed to release legacy barcode detector.", e);
            }
            this.e = null;
        }
    }

    @Override // com.oplus.aiunit.vision.ugs
    @WorkerThread
    public final boolean zzc() throws MlKitException {
        if (this.e != null) {
            return false;
        }
        try {
            zzaj zzajVarZzd = zzal.zza(DynamiteModule.e(this.b, DynamiteModule.b, "com.google.android.gms.vision.dynamite").d("com.google.android.gms.vision.barcode.ChimeraNativeBarcodeDetectorCreator")).zzd(ObjectWrapper.wrap(this.b), this.c);
            this.e = zzajVarZzd;
            if (zzajVarZzd == null && !this.a) {
                Log.d("LegacyBarcodeScanner", "Request optional module download.");
                ipd.c(this.b, "barcode");
                this.a = true;
                asq.e(this.d, zzrb.OPTIONAL_MODULE_NOT_AVAILABLE);
                throw new MlKitException("Waiting for the barcode module to be downloaded. Please wait.", 14);
            }
            asq.e(this.d, zzrb.NO_ERROR);
            return false;
        } catch (RemoteException e) {
            throw new MlKitException("Failed to create legacy barcode detector.", 13, e);
        } catch (DynamiteModule.LoadingException e2) {
            throw new MlKitException("Failed to load deprecated vision dynamite module.", 13, e2);
        }
    }
}
