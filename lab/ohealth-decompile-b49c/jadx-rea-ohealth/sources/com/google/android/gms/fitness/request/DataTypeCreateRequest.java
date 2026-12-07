package com.google.android.gms.fitness.request;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import androidx.annotation.RecentlyNonNull;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.fitness.data.Field;
import com.google.android.gms.internal.fitness.zzbl;
import com.oplus.aiunit.vision.gxs;
import com.oplus.aiunit.vision.icd;
import com.oplus.aiunit.vision.xoh;
import java.util.Collections;
import java.util.List;

@Deprecated
/* loaded from: classes3.dex */
public class DataTypeCreateRequest extends AbstractSafeParcelable {

    @RecentlyNonNull
    public static final Parcelable.Creator<DataTypeCreateRequest> CREATOR = new gxs();
    private final String name;
    private final List<Field> zzlz;

    @Nullable
    private final com.google.android.gms.internal.fitness.zzbi zzrj;

    public static class a {
        public static /* synthetic */ String a(a aVar) {
            throw null;
        }

        public static /* synthetic */ List b(a aVar) {
            throw null;
        }
    }

    public DataTypeCreateRequest(String str, List<Field> list, @Nullable IBinder iBinder) {
        this.name = str;
        this.zzlz = Collections.unmodifiableList(list);
        this.zzrj = iBinder == null ? null : zzbl.zze(iBinder);
    }

    public boolean equals(@Nullable Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof DataTypeCreateRequest)) {
            return false;
        }
        DataTypeCreateRequest dataTypeCreateRequest = (DataTypeCreateRequest) obj;
        return icd.a(this.name, dataTypeCreateRequest.name) && icd.a(this.zzlz, dataTypeCreateRequest.zzlz);
    }

    @RecentlyNonNull
    public List<Field> getFields() {
        return this.zzlz;
    }

    @RecentlyNonNull
    public String getName() {
        return this.name;
    }

    public int hashCode() {
        return icd.b(this.name, this.zzlz);
    }

    @RecentlyNonNull
    public String toString() {
        return icd.c(this).a("name", this.name).a("fields", this.zzlz).toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@RecentlyNonNull Parcel parcel, int i) {
        int iA = xoh.a(parcel);
        xoh.H(parcel, 1, getName(), false);
        xoh.L(parcel, 2, getFields(), false);
        com.google.android.gms.internal.fitness.zzbi zzbiVar = this.zzrj;
        xoh.t(parcel, 3, zzbiVar == null ? null : zzbiVar.asBinder(), false);
        xoh.b(parcel, iA);
    }

    private DataTypeCreateRequest(a aVar) {
        this(a.a(aVar), (List<Field>) a.b(aVar), (com.google.android.gms.internal.fitness.zzbi) null);
    }

    public DataTypeCreateRequest(DataTypeCreateRequest dataTypeCreateRequest, com.google.android.gms.internal.fitness.zzbi zzbiVar) {
        this(dataTypeCreateRequest.name, dataTypeCreateRequest.zzlz, zzbiVar);
    }

    private DataTypeCreateRequest(String str, List<Field> list, @Nullable com.google.android.gms.internal.fitness.zzbi zzbiVar) {
        this.name = str;
        this.zzlz = Collections.unmodifiableList(list);
        this.zzrj = zzbiVar;
    }
}
