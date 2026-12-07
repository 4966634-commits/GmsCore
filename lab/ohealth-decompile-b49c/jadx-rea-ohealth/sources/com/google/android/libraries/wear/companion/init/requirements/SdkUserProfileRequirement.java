package com.google.android.libraries.wear.companion.init.requirements;

import android.content.Context;
import androidx.health.connect.client.records.Vo2MaxRecord;
import com.google.android.gms.internal.wear_companion.zzbhw;
import com.google.android.libraries.wear.common.annotations.PublicApi;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@PublicApi
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016J\u0010\u0010\f\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016J\u0013\u0010\r\u001a\u00020\t2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0005HÖ\u0001R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0013"}, d2 = {"Lcom/google/android/libraries/wear/companion/init/requirements/SdkUserProfileRequirement;", "Lcom/google/android/libraries/wear/companion/init/requirements/SdkRequirement;", "<init>", "()V", "description", "", "getDescription", "()Ljava/lang/String;", "isApplicable", "", "context", "Landroid/content/Context;", "isMet", "equals", Vo2MaxRecord.MeasurementMethod.OTHER, "", "hashCode", "", "toString", "java.com.google.android.libraries.wear.companion.init.requirements_requirements"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class SdkUserProfileRequirement extends SdkRequirement {
    public static final SdkUserProfileRequirement INSTANCE = new SdkUserProfileRequirement();

    private SdkUserProfileRequirement() {
    }

    public boolean equals(Object other) {
        return this == other || (other instanceof SdkUserProfileRequirement);
    }

    @Override // com.google.android.libraries.wear.companion.init.requirements.SdkRequirement
    public String getDescription() {
        return "Requires non-work profile";
    }

    public int hashCode() {
        return -1995843926;
    }

    @Override // com.google.android.libraries.wear.companion.init.requirements.SdkRequirement
    public boolean isApplicable(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return true;
    }

    @Override // com.google.android.libraries.wear.companion.init.requirements.SdkRequirement
    public boolean isMet(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return !zzbhw.zza(context);
    }

    public String toString() {
        return "SdkUserProfileRequirement";
    }
}
