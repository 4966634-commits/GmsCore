package com.google.android.gms.internal.wear_companion;

import android.R;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.res.TypedArray;
import android.os.Bundle;
import android.util.Log;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* loaded from: classes3.dex */
public final class zzdyj {
    public static final zzdyi zza = new zzdyi(null);
    private static final String zzc;
    private static final zzdyh zzd;
    private static final int[] zze;
    private final Context zzb;

    static {
        String strZzb = zzbne.zzb("MediaThemeRetriever");
        zzbni.zzb(strZzb);
        zzc = strZzb;
        zzd = new zzdyh(-4342339, -12369085);
        zze = new int[]{R.attr.colorPrimary, R.attr.colorPrimaryDark};
    }

    public zzdyj(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.zzb = context;
    }

    @SuppressLint({"ResourceType"})
    public final zzdyh zza(String packageName) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        TypedArray typedArrayObtainStyledAttributes = null;
        try {
            try {
                Context context = this.zzb;
                Context contextCreatePackageContext = context.createPackageContext(packageName, 0);
                ApplicationInfo applicationInfo = context.getPackageManager().getApplicationInfo(packageName, 128);
                Intrinsics.checkNotNullExpressionValue(applicationInfo, "getApplicationInfo(...)");
                Bundle bundle = applicationInfo.metaData;
                int i = applicationInfo.theme;
                if (bundle != null) {
                    i = bundle.getInt("com.google.android.wearable.media.theme", i);
                }
                contextCreatePackageContext.setTheme(i);
                typedArrayObtainStyledAttributes = contextCreatePackageContext.getTheme().obtainStyledAttributes(zze);
                zzdyh zzdyhVar = zzd;
                zzdyh zzdyhVar2 = new zzdyh(typedArrayObtainStyledAttributes.getColor(1, zzdyhVar.zza()), typedArrayObtainStyledAttributes.getColor(0, zzdyhVar.zzb()));
                typedArrayObtainStyledAttributes.recycle();
                return zzdyhVar2;
            } catch (PackageManager.NameNotFoundException e) {
                String str = zzc;
                if (Log.isLoggable(str, 6)) {
                    Iterator<String> it = StringsKt.chunked("Unable to retrieve media theme attributes.", 4064 - str.length()).iterator();
                    while (it.hasNext()) {
                        Log.e(str, it.next(), e);
                    }
                }
                zzdyh zzdyhVar3 = zzd;
                if (typedArrayObtainStyledAttributes != null) {
                    typedArrayObtainStyledAttributes.recycle();
                }
                return zzdyhVar3;
            }
        } catch (Throwable th) {
            if (typedArrayObtainStyledAttributes != null) {
                typedArrayObtainStyledAttributes.recycle();
            }
            throw th;
        }
    }
}
