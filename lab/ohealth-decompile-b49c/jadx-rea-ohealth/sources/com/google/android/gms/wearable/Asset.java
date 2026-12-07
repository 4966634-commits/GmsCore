package com.google.android.gms.wearable;

import android.net.Uri;
import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.heytap.sporthealth.blib.Consistents;
import com.oplus.aiunit.vision.icd;
import com.oplus.aiunit.vision.ise;
import com.oplus.aiunit.vision.xoh;
import java.util.Arrays;

/* loaded from: classes3.dex */
public class Asset extends AbstractSafeParcelable implements ReflectedParcelable {

    @NonNull
    public static final Parcelable.Creator<Asset> CREATOR = new zzc();

    @Nullable
    public final ParcelFileDescriptor zza;

    @Nullable
    public final Uri zzb;

    @Nullable
    private final byte[] zzc;

    @Nullable
    private final String zzd;

    public Asset(@Nullable byte[] bArr, @Nullable String str, @Nullable ParcelFileDescriptor parcelFileDescriptor, @Nullable Uri uri) {
        this.zzc = bArr;
        this.zzd = str;
        this.zza = parcelFileDescriptor;
        this.zzb = uri;
    }

    @NonNull
    public static Asset createFromBytes(@NonNull byte[] bArr) {
        ise.l(bArr);
        return new Asset(bArr, null, null, null);
    }

    @NonNull
    public static Asset createFromFd(@NonNull ParcelFileDescriptor parcelFileDescriptor) {
        ise.l(parcelFileDescriptor);
        return new Asset(null, null, parcelFileDescriptor, null);
    }

    @NonNull
    public static Asset createFromRef(@NonNull String str) {
        ise.l(str);
        return new Asset(null, str, null, null);
    }

    @NonNull
    public static Asset createFromUri(@NonNull Uri uri) {
        ise.l(uri);
        return new Asset(null, null, null, uri);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Asset)) {
            return false;
        }
        Asset asset = (Asset) obj;
        return Arrays.equals(this.zzc, asset.zzc) && icd.a(this.zzd, asset.zzd) && icd.a(this.zza, asset.zza) && icd.a(this.zzb, asset.zzb);
    }

    @Nullable
    @zzv
    public byte[] getData() {
        return this.zzc;
    }

    @Nullable
    public String getDigest() {
        return this.zzd;
    }

    @Nullable
    public ParcelFileDescriptor getFd() {
        return this.zza;
    }

    @Nullable
    public Uri getUri() {
        return this.zzb;
    }

    public int hashCode() {
        return Arrays.deepHashCode(new Object[]{this.zzc, this.zzd, this.zza, this.zzb});
    }

    @NonNull
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Asset[@");
        sb.append(Integer.toHexString(hashCode()));
        String str = this.zzd;
        if (str == null) {
            sb.append(", nodigest");
        } else {
            sb.append(Consistents.SPLIT_DOS);
            sb.append(str);
        }
        byte[] bArr = this.zzc;
        if (bArr != null) {
            sb.append(", size=");
            sb.append(((byte[]) ise.l(bArr)).length);
        }
        ParcelFileDescriptor parcelFileDescriptor = this.zza;
        if (parcelFileDescriptor != null) {
            sb.append(", fd=");
            sb.append(parcelFileDescriptor);
        }
        Uri uri = this.zzb;
        if (uri != null) {
            sb.append(", uri=");
            sb.append(uri);
        }
        sb.append("]");
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i) {
        ise.l(parcel);
        int iA = xoh.a(parcel);
        xoh.l(parcel, 2, getData(), false);
        xoh.H(parcel, 3, getDigest(), false);
        int i2 = i | 1;
        xoh.F(parcel, 4, this.zza, i2, false);
        xoh.F(parcel, 5, this.zzb, i2, false);
        xoh.b(parcel, iA);
    }
}
