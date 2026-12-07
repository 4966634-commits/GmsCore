package com.google.android.libraries.wear.companion.init.configuration;

import androidx.health.connect.client.records.Vo2MaxRecord;
import com.google.android.libraries.wear.common.annotations.PublicApi;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@PublicApi
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B=\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0011J\t\u0010\u001b\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001c\u001a\u00020\tHÆ\u0003J\t\u0010\u001d\u001a\u00020\u000bHÆ\u0003JD\u0010\u001e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000bHÆ\u0001¢\u0006\u0002\u0010\u001fJ\u0013\u0010 \u001a\u00020\u00052\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\"\u001a\u00020#HÖ\u0001J\t\u0010$\u001a\u00020%HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018¨\u0006&"}, d2 = {"Lcom/google/android/libraries/wear/companion/init/configuration/StyleConfiguration;", "", "theme", "Lcom/google/android/libraries/wear/companion/init/configuration/ThemeConfiguration;", "dynamicColorEnabled", "", "screenItemsSize", "Lcom/google/android/libraries/wear/companion/init/configuration/ScreenItemsSize;", "alignment", "Lcom/google/android/libraries/wear/companion/init/configuration/ScreenAlignment;", "deviceExperience", "Lcom/google/android/libraries/wear/companion/init/configuration/DeviceExperience;", "<init>", "(Lcom/google/android/libraries/wear/companion/init/configuration/ThemeConfiguration;Ljava/lang/Boolean;Lcom/google/android/libraries/wear/companion/init/configuration/ScreenItemsSize;Lcom/google/android/libraries/wear/companion/init/configuration/ScreenAlignment;Lcom/google/android/libraries/wear/companion/init/configuration/DeviceExperience;)V", "getTheme", "()Lcom/google/android/libraries/wear/companion/init/configuration/ThemeConfiguration;", "getDynamicColorEnabled", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getScreenItemsSize", "()Lcom/google/android/libraries/wear/companion/init/configuration/ScreenItemsSize;", "getAlignment", "()Lcom/google/android/libraries/wear/companion/init/configuration/ScreenAlignment;", "getDeviceExperience", "()Lcom/google/android/libraries/wear/companion/init/configuration/DeviceExperience;", "component1", "component2", "component3", "component4", "component5", "copy", "(Lcom/google/android/libraries/wear/companion/init/configuration/ThemeConfiguration;Ljava/lang/Boolean;Lcom/google/android/libraries/wear/companion/init/configuration/ScreenItemsSize;Lcom/google/android/libraries/wear/companion/init/configuration/ScreenAlignment;Lcom/google/android/libraries/wear/companion/init/configuration/DeviceExperience;)Lcom/google/android/libraries/wear/companion/init/configuration/StyleConfiguration;", "equals", Vo2MaxRecord.MeasurementMethod.OTHER, "hashCode", "", "toString", "", "java.com.google.android.libraries.wear.companion.init.configuration_configuration"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class StyleConfiguration {

    /* renamed from: zza, reason: from toString */
    private final ThemeConfiguration theme;

    /* renamed from: zzb, reason: from toString */
    private final Boolean dynamicColorEnabled;

    /* renamed from: zzc, reason: from toString */
    private final ScreenItemsSize screenItemsSize;

    /* renamed from: zzd, reason: from toString */
    private final ScreenAlignment alignment;

    /* renamed from: zze, reason: from toString */
    private final DeviceExperience deviceExperience;

    public StyleConfiguration() {
        this(null, null, null, null, null, 31, null);
    }

    public static /* synthetic */ StyleConfiguration copy$default(StyleConfiguration styleConfiguration, ThemeConfiguration themeConfiguration, Boolean bool, ScreenItemsSize screenItemsSize, ScreenAlignment screenAlignment, DeviceExperience deviceExperience, int i, Object obj) {
        if ((i & 1) != 0) {
            themeConfiguration = styleConfiguration.theme;
        }
        if ((i & 2) != 0) {
            bool = styleConfiguration.dynamicColorEnabled;
        }
        if ((i & 4) != 0) {
            screenItemsSize = styleConfiguration.screenItemsSize;
        }
        if ((i & 8) != 0) {
            screenAlignment = styleConfiguration.alignment;
        }
        if ((i & 16) != 0) {
            deviceExperience = styleConfiguration.deviceExperience;
        }
        DeviceExperience deviceExperience2 = deviceExperience;
        ScreenItemsSize screenItemsSize2 = screenItemsSize;
        return styleConfiguration.copy(themeConfiguration, bool, screenItemsSize2, screenAlignment, deviceExperience2);
    }

    /* renamed from: component1, reason: from getter */
    public final ThemeConfiguration getTheme() {
        return this.theme;
    }

    /* renamed from: component2, reason: from getter */
    public final Boolean getDynamicColorEnabled() {
        return this.dynamicColorEnabled;
    }

    /* renamed from: component3, reason: from getter */
    public final ScreenItemsSize getScreenItemsSize() {
        return this.screenItemsSize;
    }

    /* renamed from: component4, reason: from getter */
    public final ScreenAlignment getAlignment() {
        return this.alignment;
    }

    /* renamed from: component5, reason: from getter */
    public final DeviceExperience getDeviceExperience() {
        return this.deviceExperience;
    }

    public final StyleConfiguration copy(ThemeConfiguration theme, Boolean dynamicColorEnabled, ScreenItemsSize screenItemsSize, ScreenAlignment alignment, DeviceExperience deviceExperience) {
        Intrinsics.checkNotNullParameter(screenItemsSize, "screenItemsSize");
        Intrinsics.checkNotNullParameter(alignment, "alignment");
        Intrinsics.checkNotNullParameter(deviceExperience, "deviceExperience");
        return new StyleConfiguration(theme, dynamicColorEnabled, screenItemsSize, alignment, deviceExperience);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StyleConfiguration)) {
            return false;
        }
        StyleConfiguration styleConfiguration = (StyleConfiguration) other;
        return this.theme == styleConfiguration.theme && Intrinsics.areEqual(this.dynamicColorEnabled, styleConfiguration.dynamicColorEnabled) && this.screenItemsSize == styleConfiguration.screenItemsSize && this.alignment == styleConfiguration.alignment && this.deviceExperience == styleConfiguration.deviceExperience;
    }

    public final ScreenAlignment getAlignment() {
        return this.alignment;
    }

    public final DeviceExperience getDeviceExperience() {
        return this.deviceExperience;
    }

    public final Boolean getDynamicColorEnabled() {
        return this.dynamicColorEnabled;
    }

    public final ScreenItemsSize getScreenItemsSize() {
        return this.screenItemsSize;
    }

    public final ThemeConfiguration getTheme() {
        return this.theme;
    }

    public int hashCode() {
        ThemeConfiguration themeConfiguration = this.theme;
        int iHashCode = themeConfiguration == null ? 0 : themeConfiguration.hashCode();
        Boolean bool = this.dynamicColorEnabled;
        return (((((((iHashCode * 31) + (bool != null ? bool.hashCode() : 0)) * 31) + this.screenItemsSize.hashCode()) * 31) + this.alignment.hashCode()) * 31) + this.deviceExperience.hashCode();
    }

    public String toString() {
        ThemeConfiguration themeConfiguration = this.theme;
        int length = String.valueOf(themeConfiguration).length();
        Boolean bool = this.dynamicColorEnabled;
        int length2 = String.valueOf(bool).length();
        ScreenItemsSize screenItemsSize = this.screenItemsSize;
        int length3 = String.valueOf(screenItemsSize).length();
        ScreenAlignment screenAlignment = this.alignment;
        int length4 = String.valueOf(screenAlignment).length();
        DeviceExperience deviceExperience = this.deviceExperience;
        StringBuilder sb = new StringBuilder(length + 47 + length2 + 18 + length3 + 12 + length4 + 19 + String.valueOf(deviceExperience).length() + 1);
        sb.append("StyleConfiguration(theme=");
        sb.append(themeConfiguration);
        sb.append(", dynamicColorEnabled=");
        sb.append(bool);
        sb.append(", screenItemsSize=");
        sb.append(screenItemsSize);
        sb.append(", alignment=");
        sb.append(screenAlignment);
        sb.append(", deviceExperience=");
        sb.append(deviceExperience);
        sb.append(")");
        return sb.toString();
    }

    public StyleConfiguration(ThemeConfiguration themeConfiguration, Boolean bool, ScreenItemsSize screenItemsSize, ScreenAlignment alignment, DeviceExperience deviceExperience) {
        Intrinsics.checkNotNullParameter(screenItemsSize, "screenItemsSize");
        Intrinsics.checkNotNullParameter(alignment, "alignment");
        Intrinsics.checkNotNullParameter(deviceExperience, "deviceExperience");
        this.theme = themeConfiguration;
        this.dynamicColorEnabled = bool;
        this.screenItemsSize = screenItemsSize;
        this.alignment = alignment;
        this.deviceExperience = deviceExperience;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ StyleConfiguration(ThemeConfiguration themeConfiguration, Boolean bool, ScreenItemsSize screenItemsSize, ScreenAlignment screenAlignment, DeviceExperience deviceExperience, int i, DefaultConstructorMarker defaultConstructorMarker) {
        ScreenItemsSize screenItemsSize2 = (i & 4) != 0 ? ScreenItemsSize.DEFAULT : screenItemsSize;
        ScreenAlignment screenAlignment2 = (i & 8) != 0 ? ScreenAlignment.DEFAULT : screenAlignment;
        DeviceExperience deviceExperience2 = (i & 16) != 0 ? DeviceExperience.DEFAULT : deviceExperience;
        int i2 = i & 1;
        this(1 == i2 ? null : themeConfiguration, (i & 2) != 0 ? null : bool, screenItemsSize2, screenAlignment2, deviceExperience2);
    }
}
