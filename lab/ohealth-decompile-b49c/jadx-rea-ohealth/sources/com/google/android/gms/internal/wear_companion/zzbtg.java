package com.google.android.gms.internal.wear_companion;

import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import com.google.android.libraries.wear.companion.init.configuration.DeviceExperience;
import com.google.android.libraries.wear.companion.init.configuration.StyleConfiguration;
import com.google.android.libraries.wear.companion.init.configuration.ThemeConfiguration;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzbtg {
    private static final zzbtf zza = new zzbtf(null);
    private final PackageManager zzb;

    public zzbtg(PackageManager packageManager) {
        Intrinsics.checkNotNullParameter(packageManager, "packageManager");
        this.zzb = packageManager;
    }

    private final Intent zzc(String str, String str2, StyleConfiguration styleConfiguration, String str3, int i) {
        boolean zZza = zzbte.zza(this.zzb);
        Uri.Builder builderBuildUpon = Uri.parse("googleapp://deeplink/").buildUpon();
        builderBuildUpon.appendQueryParameter("data", str3);
        builderBuildUpon.appendQueryParameter("assistant_device_id", str2);
        builderBuildUpon.appendQueryParameter("node_id", str);
        builderBuildUpon.appendQueryParameter("app_version_code", "6.1.9-eap01");
        builderBuildUpon.appendQueryParameter("is_3p_app", "true");
        builderBuildUpon.appendQueryParameter("source", String.valueOf(i));
        Intrinsics.checkNotNull(builderBuildUpon);
        ThemeConfiguration theme = styleConfiguration.getTheme();
        if (theme != null) {
            builderBuildUpon.appendQueryParameter("theme_configuration", theme.name());
        }
        Boolean dynamicColorEnabled = styleConfiguration.getDynamicColorEnabled();
        if (dynamicColorEnabled != null) {
            builderBuildUpon.appendQueryParameter("is_dynamic_color_enabled", String.valueOf(dynamicColorEnabled.booleanValue()));
        }
        builderBuildUpon.appendQueryParameter("screen_item_size", styleConfiguration.getScreenItemsSize().name());
        builderBuildUpon.appendQueryParameter("screen_alignment", styleConfiguration.getAlignment().name());
        if (styleConfiguration.getDeviceExperience() == DeviceExperience.MATERIAL3) {
            builderBuildUpon.appendQueryParameter("theme_code", "9");
        }
        Uri uriBuild = builderBuildUpon.build();
        Intent intentAddCategory = new Intent("android.intent.action.VIEW").addCategory("android.intent.category.BROWSABLE");
        Intrinsics.checkNotNullExpressionValue(intentAddCategory, "addCategory(...)");
        if (zZza) {
            intentAddCategory.setData(uriBuild).setPackage("com.google.android.googlequicksearchbox");
            return intentAddCategory;
        }
        intentAddCategory.setData(Uri.parse("https://search.app.goo.gl/?link=https://assistant.google.com&apn=com.google.android.googlequicksearchbox&amv=301195453").buildUpon().appendQueryParameter("al", uriBuild.toString()).build()).setPackage("com.google.android.gms");
        return intentAddCategory;
    }

    public final Intent zza(String watchNodeId, String watchMacAddress, StyleConfiguration styleConfiguration) {
        Intrinsics.checkNotNullParameter(watchNodeId, "watchNodeId");
        Intrinsics.checkNotNullParameter(watchMacAddress, "watchMacAddress");
        Intrinsics.checkNotNullParameter(styleConfiguration, "styleConfiguration");
        return zzc(watchNodeId, watchMacAddress, styleConfiguration, "CkwBDb3mGzBFAiBEjfXF_UP3ceBC2e8ZPEsbulAlJHkQLvh-OThexVX_0gIhAPC88za04aryx3BV-4UMwrK2YEDCFMG24w3mBXha8rekEm8KBgjR5s2PARIICOgFEgNvcGEaNRIzCAkSL_rxnKMJKQgBIh9jb20uZ29vZ2xlLmFuZHJvaWQud2VhcmFibGUuYXBwKAFAAVABIiQKImh0dHA6Ly9hc3Npc3RhbnQuZ29vZ2xlLmNvbS9kZXZpY2U", 5);
    }

    public final Intent zzb(String watchNodeId, String watchMacAddress, StyleConfiguration styleConfiguration) {
        Intrinsics.checkNotNullParameter(watchNodeId, "watchNodeId");
        Intrinsics.checkNotNullParameter(watchMacAddress, "watchMacAddress");
        Intrinsics.checkNotNullParameter(styleConfiguration, "styleConfiguration");
        return zzc(watchNodeId, watchMacAddress, styleConfiguration, "CkwBDb3mGzBFAiByjzhj2jhrsuvdvY09VCD4yzPjmAqDzFWNcOgKQEN1ngIhAIuXc45yhUANHWi_IGoBjz09Ay2JsoFAhp3rK2JHnRiTEm0KBgjR5s2PARIICOgFEgNvcGEaMxIxCAkSLfrxnKMJJwgBIh9jb20uZ29vZ2xlLmFuZHJvaWQud2VhcmFibGUuYXBwKAFAASIkCiJodHRwOi8vYXNzaXN0YW50Lmdvb2dsZS5jb20vZGV2aWNl", 16);
    }
}
