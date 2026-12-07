package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.oplus.aiunit.vision.eyq;
import java.util.List;

/* loaded from: classes3.dex */
public abstract class zzbm extends zzb implements zzbn {
    public zzbm() {
        super("com.google.mlkit.vision.barcode.aidls.IBarcodeScanner");
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzb
    public final boolean zza(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
        if (i == 1) {
            zzd();
            parcel2.writeNoException();
        } else if (i == 2) {
            zzf();
            parcel2.writeNoException();
        } else if (i == 3) {
            IObjectWrapper iObjectWrapperAsInterface = IObjectWrapper.Stub.asInterface(parcel.readStrongBinder());
            zzcc zzccVar = (zzcc) eyq.a(parcel, zzcc.CREATOR);
            eyq.b(parcel);
            List listZzb = zzb(iObjectWrapperAsInterface, zzccVar);
            parcel2.writeNoException();
            parcel2.writeTypedList(listZzb);
        } else if (i == 4) {
            IObjectWrapper iObjectWrapperAsInterface2 = IObjectWrapper.Stub.asInterface(parcel.readStrongBinder());
            zzcc zzccVar2 = (zzcc) eyq.a(parcel, zzcc.CREATOR);
            zzbc zzbcVar = (zzbc) eyq.a(parcel, zzbc.CREATOR);
            eyq.b(parcel);
            List listZzc = zzc(iObjectWrapperAsInterface2, zzccVar2, zzbcVar);
            parcel2.writeNoException();
            parcel2.writeTypedList(listZzc);
        } else {
            if (i != 5) {
                return false;
            }
            zzbe zzbeVar = (zzbe) eyq.a(parcel, zzbe.CREATOR);
            eyq.b(parcel);
            zze(zzbeVar);
            parcel2.writeNoException();
        }
        return true;
    }
}
