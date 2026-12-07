package com.google.android.gms.common.moduleinstall.internal;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.moduleinstall.internal.ApiFeatureRequest;
import com.oplus.aiunit.vision.fdc;
import com.oplus.aiunit.vision.hpd;
import com.oplus.aiunit.vision.icd;
import com.oplus.aiunit.vision.ise;
import com.oplus.aiunit.vision.jdq;
import com.oplus.aiunit.vision.xoh;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.TreeSet;

/* loaded from: classes3.dex */
public class ApiFeatureRequest extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<ApiFeatureRequest> CREATOR = new jdq();
    private static final Comparator zaa = new Comparator() { // from class: com.oplus.aiunit.vision.hcq
        @Override // java.util.Comparator
        public final /* synthetic */ int compare(Object obj, Object obj2) {
            Feature feature = (Feature) obj2;
            Feature feature2 = (Feature) obj;
            Parcelable.Creator<ApiFeatureRequest> creator = ApiFeatureRequest.CREATOR;
            return !feature2.getName().equals(feature.getName()) ? feature2.getName().compareTo(feature.getName()) : Long.compare(feature2.getVersion(), feature.getVersion());
        }
    };
    private final List zab;
    private final boolean zac;

    @Nullable
    private final String zad;

    @Nullable
    private final String zae;

    public ApiFeatureRequest(@NonNull List list, boolean z, @Nullable String str, @Nullable String str2) {
        ise.l(list);
        this.zab = list;
        this.zac = z;
        this.zad = str;
        this.zae = str2;
    }

    @NonNull
    public static ApiFeatureRequest fromModuleInstallRequest(@NonNull fdc fdcVar) {
        return zaa(fdcVar.a(), true);
    }

    public static ApiFeatureRequest zaa(List list, boolean z) {
        TreeSet treeSet = new TreeSet(zaa);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Collections.addAll(treeSet, ((hpd) it.next()).h());
        }
        return new ApiFeatureRequest(new ArrayList(treeSet), z, null, null);
    }

    public final boolean equals(@Nullable Object obj) {
        if (obj == null || !(obj instanceof ApiFeatureRequest)) {
            return false;
        }
        ApiFeatureRequest apiFeatureRequest = (ApiFeatureRequest) obj;
        return this.zac == apiFeatureRequest.zac && icd.a(this.zab, apiFeatureRequest.zab) && icd.a(this.zad, apiFeatureRequest.zad) && icd.a(this.zae, apiFeatureRequest.zae);
    }

    @NonNull
    public List<Feature> getApiFeatures() {
        return this.zab;
    }

    public final int hashCode() {
        return icd.b(Boolean.valueOf(this.zac), this.zab, this.zad, this.zae);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i) {
        int iA = xoh.a(parcel);
        xoh.L(parcel, 1, getApiFeatures(), false);
        xoh.g(parcel, 2, this.zac);
        xoh.H(parcel, 3, this.zad, false);
        xoh.H(parcel, 4, this.zae, false);
        xoh.b(parcel, iA);
    }
}
