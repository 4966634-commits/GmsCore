package com.google.android.gms.internal.wear_companion;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import com.google.android.libraries.wear.companion.watchfaces.editor.thirdparty.ThirdPartyWatchFaceConfigModel;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzife implements ThirdPartyWatchFaceConfigModel {
    public static final zzifd zza = new zzifd(null);
    private final String zzb;
    private final Context zzc;
    private final ComponentName zzd;
    private final String zze;

    public zzife(String nodeId, Context context, ComponentName watchFaceComponentName, String str) {
        Intrinsics.checkNotNullParameter(nodeId, "nodeId");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(watchFaceComponentName, "watchFaceComponentName");
        this.zzb = nodeId;
        this.zzc = context;
        this.zzd = watchFaceComponentName;
        this.zze = str;
    }

    @Override // com.google.android.libraries.wear.companion.watchfaces.editor.thirdparty.ThirdPartyWatchFaceConfigModel
    public final boolean isInstalledOnPhone() {
        String str = this.zze;
        if (str == null) {
            return false;
        }
        Intent intent = new Intent(str).addCategory("com.google.android.wearable.watchface.category.COMPANION_CONFIGURATION").setPackage(this.zzd.getPackageName());
        Intrinsics.checkNotNullExpressionValue(intent, "setPackage(...)");
        List<ResolveInfo> listQueryIntentActivities = this.zzc.getPackageManager().queryIntentActivities(intent, 0);
        Intrinsics.checkNotNullExpressionValue(listQueryIntentActivities, "queryIntentActivities(...)");
        return !listQueryIntentActivities.isEmpty();
    }

    @Override // com.google.android.libraries.wear.companion.watchfaces.editor.thirdparty.ThirdPartyWatchFaceConfigModel
    public final boolean isSupportedByWatchFace() {
        return this.zze != null;
    }

    @Override // com.google.android.libraries.wear.companion.watchfaces.editor.thirdparty.ThirdPartyWatchFaceConfigModel
    public final void openAppStore() {
        Intent intentAddFlags = new Intent("android.intent.action.VIEW", Uri.parse("market://details?id=".concat(String.valueOf(this.zzd.getPackageName())))).addFlags(268435456);
        Intrinsics.checkNotNullExpressionValue(intentAddFlags, "addFlags(...)");
        this.zzc.startActivity(intentAddFlags);
    }

    @Override // com.google.android.libraries.wear.companion.watchfaces.editor.thirdparty.ThirdPartyWatchFaceConfigModel
    public final void startConfigActivity() {
        String str = this.zze;
        if (str == null) {
            return;
        }
        Intent intentAddCategory = new Intent(str).addCategory("com.google.android.wearable.watchface.category.COMPANION_CONFIGURATION");
        ComponentName componentName = this.zzd;
        Intent intentAddFlags = intentAddCategory.setPackage(componentName.getPackageName()).putExtra("android.support.wearable.watchface.extra.WATCH_FACE_COMPONENT", componentName).putExtra("android.support.wearable.watchface.extra.PEER_ID", this.zzb).addFlags(268435456);
        Intrinsics.checkNotNullExpressionValue(intentAddFlags, "addFlags(...)");
        this.zzc.startActivity(intentAddFlags);
    }

    public final String toString() {
        String str = this.zzb;
        int length = String.valueOf(str).length();
        ComponentName componentName = this.zzd;
        int length2 = componentName.toString().length();
        String str2 = this.zze;
        StringBuilder sb = new StringBuilder(length + 65 + length2 + 24 + String.valueOf(str2).length() + 1);
        sb.append("ThirdPartyWatchFaceConfigModel(nodeId='");
        sb.append(str);
        sb.append("', watchFaceComponentName=");
        sb.append(componentName);
        sb.append(", companionConfigAction=");
        sb.append(str2);
        sb.append(")");
        return sb.toString();
    }
}
