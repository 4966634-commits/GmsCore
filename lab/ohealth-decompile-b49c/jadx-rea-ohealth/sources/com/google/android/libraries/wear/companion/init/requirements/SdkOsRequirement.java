package com.google.android.libraries.wear.companion.init.requirements;

import android.app.ActivityManager;
import android.content.Context;
import androidx.annotation.ChecksSdkIntAtLeast;
import androidx.health.connect.client.records.Vo2MaxRecord;
import com.google.android.libraries.wear.common.annotations.PublicApi;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@PublicApi
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0017J\u0010\u0010\f\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016J\u000e\u0010\r\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bJ\u0013\u0010\u000e\u001a\u00020\t2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0005HÖ\u0001R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0014"}, d2 = {"Lcom/google/android/libraries/wear/companion/init/requirements/SdkOsRequirement;", "Lcom/google/android/libraries/wear/companion/init/requirements/SdkRequirement;", "<init>", "()V", "description", "", "getDescription", "()Ljava/lang/String;", "isApplicable", "", "context", "Landroid/content/Context;", "isMet", "isLowRamDevice", "equals", Vo2MaxRecord.MeasurementMethod.OTHER, "", "hashCode", "", "toString", "java.com.google.android.libraries.wear.companion.init.requirements_requirements"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class SdkOsRequirement extends SdkRequirement {
    public static final SdkOsRequirement INSTANCE = new SdkOsRequirement();

    private SdkOsRequirement() {
    }

    public boolean equals(Object other) {
        return this == other || (other instanceof SdkOsRequirement);
    }

    @Override // com.google.android.libraries.wear.companion.init.requirements.SdkRequirement
    public String getDescription() {
        return "Requires Android Non-Go edition";
    }

    public int hashCode() {
        return 1212153210;
    }

    @Override // com.google.android.libraries.wear.companion.init.requirements.SdkRequirement
    @ChecksSdkIntAtLeast(api = 27)
    public boolean isApplicable(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return true;
    }

    public final boolean isLowRamDevice(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        ActivityManager activityManager = (ActivityManager) context.getSystemService(ActivityManager.class);
        return activityManager != null && activityManager.isLowRamDevice();
    }

    @Override // com.google.android.libraries.wear.companion.init.requirements.SdkRequirement
    public boolean isMet(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return !isLowRamDevice(context);
    }

    public String toString() {
        return "SdkOsRequirement";
    }
}
