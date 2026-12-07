package com.google.android.libraries.wear.companion.oauth;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import com.google.android.gms.internal.wear_companion.zzbne;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* loaded from: classes4.dex */
public final class zzf {
    private zzf() {
        throw null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String zzb(Context context) throws PackageManager.NameNotFoundException {
        ApplicationInfo applicationInfo = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128);
        Intrinsics.checkNotNullExpressionValue(applicationInfo, "getApplicationInfo(...)");
        Bundle bundle = applicationInfo.metaData;
        if (bundle == null) {
            String str = zzk.zza;
            if (zzbne.zza() ? Log.isLoggable(str, 3) : Log.isLoggable(str, 4)) {
                Iterator<String> it = StringsKt.chunked("Can't get metadata", 4064 - str.length()).iterator();
                while (it.hasNext()) {
                    Log.d(str, it.next());
                }
            }
            return null;
        }
        String string = bundle.getString("com.google.android.libraries.wear.companion.oauth.REDIRECT_SCHEME");
        if (string == null) {
            String str2 = zzk.zza;
            if (zzbne.zza() ? Log.isLoggable(str2, 3) : Log.isLoggable(str2, 4)) {
                Iterator<String> it2 = StringsKt.chunked("Can't find redirect scheme", 4064 - str2.length()).iterator();
                while (it2.hasNext()) {
                    Log.d(str2, it2.next());
                }
            }
            return null;
        }
        List<ResolveInfo> listQueryIntentActivities = context.getPackageManager().queryIntentActivities(new Intent("android.intent.action.VIEW", Uri.parse(string)), 65536);
        Intrinsics.checkNotNullExpressionValue(listQueryIntentActivities, "queryIntentActivities(...)");
        if (listQueryIntentActivities.size() == 1) {
            return string;
        }
        String str3 = zzk.zza;
        if (zzbne.zza() ? Log.isLoggable(str3, 3) : Log.isLoggable(str3, 4)) {
            Iterator<String> it3 = StringsKt.chunked("Companion is not the only handler for ".concat(string), 4064 - str3.length()).iterator();
            while (it3.hasNext()) {
                Log.d(str3, it3.next());
            }
        }
        return null;
    }

    public /* synthetic */ zzf(DefaultConstructorMarker defaultConstructorMarker) {
    }
}
