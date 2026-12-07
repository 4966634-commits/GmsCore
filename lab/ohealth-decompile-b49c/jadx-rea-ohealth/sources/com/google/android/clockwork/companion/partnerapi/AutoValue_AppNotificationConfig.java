package com.google.android.clockwork.companion.partnerapi;

import com.google.android.clockwork.companion.partnerapi.AppNotificationConfig;
import com.google.android.gms.internal.wear_companion.zzfjm;

/* loaded from: classes5.dex */
final class AutoValue_AppNotificationConfig extends AppNotificationConfig {
    private final String appName;
    private final boolean canChangeMuteSetting;
    private final int notificationStatus;
    private final String packageName;

    public static final class b extends AppNotificationConfig.b {
        public String a;
        public String b;
        public Boolean c;
        public Integer d;

        @Override // com.google.android.clockwork.companion.partnerapi.AppNotificationConfig.b
        public AppNotificationConfig a() {
            String str = "";
            if (this.a == null) {
                str = " packageName";
            }
            if (this.b == null) {
                str = str + " appName";
            }
            if (this.c == null) {
                str = str + " canChangeMuteSetting";
            }
            if (this.d == null) {
                str = str + " notificationStatus";
            }
            if (str.isEmpty()) {
                return new AutoValue_AppNotificationConfig(this.a, this.b, this.c.booleanValue(), this.d.intValue());
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // com.google.android.clockwork.companion.partnerapi.AppNotificationConfig.b
        public AppNotificationConfig.b b(String str) {
            if (str == null) {
                throw new NullPointerException("Null appName");
            }
            this.b = str;
            return this;
        }

        @Override // com.google.android.clockwork.companion.partnerapi.AppNotificationConfig.b
        public AppNotificationConfig.b c(boolean z) {
            this.c = Boolean.valueOf(z);
            return this;
        }

        @Override // com.google.android.clockwork.companion.partnerapi.AppNotificationConfig.b
        public AppNotificationConfig.b d(int i) {
            this.d = Integer.valueOf(i);
            return this;
        }

        @Override // com.google.android.clockwork.companion.partnerapi.AppNotificationConfig.b
        public AppNotificationConfig.b e(String str) {
            if (str == null) {
                throw new NullPointerException("Null packageName");
            }
            this.a = str;
            return this;
        }

        public b() {
        }

        public b(AppNotificationConfig appNotificationConfig) {
            this.a = appNotificationConfig.getPackageName();
            this.b = appNotificationConfig.getAppName();
            this.c = Boolean.valueOf(appNotificationConfig.getCanChangeMuteSetting());
            this.d = Integer.valueOf(appNotificationConfig.getNotificationStatus());
        }
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AppNotificationConfig) {
            AppNotificationConfig appNotificationConfig = (AppNotificationConfig) obj;
            if (this.packageName.equals(appNotificationConfig.getPackageName()) && this.appName.equals(appNotificationConfig.getAppName()) && this.canChangeMuteSetting == appNotificationConfig.getCanChangeMuteSetting() && this.notificationStatus == appNotificationConfig.getNotificationStatus()) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.clockwork.companion.partnerapi.AppNotificationConfig
    public String getAppName() {
        return this.appName;
    }

    @Override // com.google.android.clockwork.companion.partnerapi.AppNotificationConfig
    public boolean getCanChangeMuteSetting() {
        return this.canChangeMuteSetting;
    }

    @Override // com.google.android.clockwork.companion.partnerapi.AppNotificationConfig
    public int getNotificationStatus() {
        return this.notificationStatus;
    }

    @Override // com.google.android.clockwork.companion.partnerapi.AppNotificationConfig
    public String getPackageName() {
        return this.packageName;
    }

    public int hashCode() {
        return this.notificationStatus ^ ((((((this.packageName.hashCode() ^ 1000003) * 1000003) ^ this.appName.hashCode()) * 1000003) ^ (this.canChangeMuteSetting ? zzfjm.zzp : 1237)) * 1000003);
    }

    @Override // com.google.android.clockwork.companion.partnerapi.AppNotificationConfig
    public AppNotificationConfig.b toBuilder() {
        return new b(this);
    }

    public String toString() {
        return "AppNotificationConfig{packageName=" + this.packageName + ", appName=" + this.appName + ", canChangeMuteSetting=" + this.canChangeMuteSetting + ", notificationStatus=" + this.notificationStatus + "}";
    }

    private AutoValue_AppNotificationConfig(String str, String str2, boolean z, int i) {
        this.packageName = str;
        this.appName = str2;
        this.canChangeMuteSetting = z;
        this.notificationStatus = i;
    }
}
