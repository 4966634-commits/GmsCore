package com.google.android.gms.wearable.internal;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.annotation.KeepName;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.wearable.DataItemAsset;
import com.heytap.sporthealth.blib.Consistents;
import com.oplus.aiunit.vision.ise;
import com.oplus.aiunit.vision.xoh;

@KeepName
/* loaded from: classes3.dex */
public class DataItemAssetParcelable extends AbstractSafeParcelable implements DataItemAsset, ReflectedParcelable {

    @NonNull
    public static final Parcelable.Creator<DataItemAssetParcelable> CREATOR = new zzhj();
    private final String zza;
    private final String zzb;

    public DataItemAssetParcelable(@NonNull DataItemAsset dataItemAsset) {
        this.zza = (String) ise.l(dataItemAsset.getId());
        this.zzb = (String) ise.l(dataItemAsset.getDataItemKey());
    }

    @Override // com.google.android.gms.wearable.DataItemAsset
    @NonNull
    public final /* bridge */ /* synthetic */ Object freeze() {
        return this;
    }

    @Override // com.google.android.gms.wearable.DataItemAsset
    @NonNull
    public final String getDataItemKey() {
        return this.zzb;
    }

    @Override // com.google.android.gms.wearable.DataItemAsset
    @NonNull
    public final String getId() {
        return this.zza;
    }

    @Override // com.google.android.gms.wearable.DataItemAsset
    public final boolean isDataValid() {
        return true;
    }

    @NonNull
    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("DataItemAssetParcelable[@");
        sb.append(Integer.toHexString(hashCode()));
        String str = this.zza;
        if (str == null) {
            sb.append(",noid");
        } else {
            sb.append(Consistents.CONTACT_DOS);
            sb.append(str);
        }
        sb.append(", key=");
        sb.append(this.zzb);
        sb.append("]");
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i) {
        String str = this.zza;
        int iA = xoh.a(parcel);
        xoh.H(parcel, 2, str, false);
        xoh.H(parcel, 3, this.zzb, false);
        xoh.b(parcel, iA);
    }

    public DataItemAssetParcelable(String str, String str2) {
        this.zza = str;
        this.zzb = str2;
    }
}
