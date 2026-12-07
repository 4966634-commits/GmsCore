package com.google.android.libraries.wear.companion.esim.provisioning.odsa.steps;

import androidx.health.connect.client.records.Vo2MaxRecord;
import com.google.android.libraries.wear.common.annotations.PublicApi;
import com.google.android.libraries.wear.companion.setup.SetupStep;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@PublicApi
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\b'\u0018\u00002\u00020\u0001:\u0001\u000eB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\f\u001a\u00020\rH&R\u0012\u0010\u0004\u001a\u00020\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u0004\u0018\u00010\tX¦\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000b¨\u0006\u000f"}, d2 = {"Lcom/google/android/libraries/wear/companion/esim/provisioning/odsa/steps/CarrierAppSetupStep;", "Lcom/google/android/libraries/wear/companion/setup/SetupStep;", "<init>", "()V", "carrierName", "", "getCarrierName", "()Ljava/lang/String;", "appInfo", "Lcom/google/android/libraries/wear/companion/esim/provisioning/odsa/steps/CarrierAppSetupStep$AppInfo;", "getAppInfo", "()Lcom/google/android/libraries/wear/companion/esim/provisioning/odsa/steps/CarrierAppSetupStep$AppInfo;", "finish", "", "AppInfo", "java.com.google.android.libraries.wear.companion.esim.provisioning.odsa.steps_steps"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
public abstract class CarrierAppSetupStep implements SetupStep {

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0006HÆ\u0003J'\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00062\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\f¨\u0006\u0016"}, d2 = {"Lcom/google/android/libraries/wear/companion/esim/provisioning/odsa/steps/CarrierAppSetupStep$AppInfo;", "", "appName", "", "packageName", "isPackageNeedPreInstalled", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Z)V", "getAppName", "()Ljava/lang/String;", "getPackageName", "()Z", "component1", "component2", "component3", "copy", "equals", Vo2MaxRecord.MeasurementMethod.OTHER, "hashCode", "", "toString", "java.com.google.android.libraries.wear.companion.esim.provisioning.odsa.steps_steps"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class AppInfo {

        /* renamed from: zza, reason: from toString */
        private final String appName;

        /* renamed from: zzb, reason: from toString */
        private final String packageName;

        /* renamed from: zzc, reason: from toString */
        private final boolean isPackageNeedPreInstalled;

        public AppInfo(String appName, String packageName, boolean z) {
            Intrinsics.checkNotNullParameter(appName, "appName");
            Intrinsics.checkNotNullParameter(packageName, "packageName");
            this.appName = appName;
            this.packageName = packageName;
            this.isPackageNeedPreInstalled = z;
        }

        public final boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof AppInfo)) {
                return false;
            }
            AppInfo appInfo = (AppInfo) other;
            return Intrinsics.areEqual(this.appName, appInfo.appName) && Intrinsics.areEqual(this.packageName, appInfo.packageName) && this.isPackageNeedPreInstalled == appInfo.isPackageNeedPreInstalled;
        }

        public final int hashCode() {
            return (((this.appName.hashCode() * 31) + this.packageName.hashCode()) * 31) + Boolean.hashCode(this.isPackageNeedPreInstalled);
        }

        public final String toString() {
            String str = this.appName;
            int length = String.valueOf(str).length();
            String str2 = this.packageName;
            int length2 = String.valueOf(str2).length();
            boolean z = this.isPackageNeedPreInstalled;
            StringBuilder sb = new StringBuilder(length + 30 + length2 + 28 + String.valueOf(z).length() + 1);
            sb.append("AppInfo(appName=");
            sb.append(str);
            sb.append(", packageName=");
            sb.append(str2);
            sb.append(", isPackageNeedPreInstalled=");
            sb.append(z);
            sb.append(")");
            return sb.toString();
        }

        /* renamed from: zza, reason: from getter */
        public final String getPackageName() {
            return this.packageName;
        }
    }

    public abstract void finish();

    public abstract AppInfo getAppInfo();

    public abstract String getCarrierName();
}
