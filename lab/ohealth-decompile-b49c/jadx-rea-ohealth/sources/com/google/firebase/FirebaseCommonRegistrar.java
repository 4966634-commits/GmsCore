package com.google.firebase;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.os.Build;
import com.google.firebase.FirebaseCommonRegistrar;
import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.heartbeatinfo.a;
import com.oplus.aiunit.vision.ai5;
import com.oplus.aiunit.vision.kta;
import com.oplus.aiunit.vision.tl3;
import com.oplus.aiunit.vision.zla;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes4.dex */
public class FirebaseCommonRegistrar implements ComponentRegistrar {
    public static /* synthetic */ String a(Context context) {
        String installerPackageName = context.getPackageManager().getInstallerPackageName(context.getPackageName());
        return installerPackageName != null ? e(installerPackageName) : "";
    }

    public static /* synthetic */ String b(Context context) {
        ApplicationInfo applicationInfo = context.getApplicationInfo();
        return applicationInfo != null ? String.valueOf(applicationInfo.minSdkVersion) : "";
    }

    public static /* synthetic */ String c(Context context) {
        ApplicationInfo applicationInfo = context.getApplicationInfo();
        return applicationInfo != null ? String.valueOf(applicationInfo.targetSdkVersion) : "";
    }

    public static /* synthetic */ String d(Context context) {
        return context.getPackageManager().hasSystemFeature("android.hardware.type.television") ? "tv" : context.getPackageManager().hasSystemFeature("android.hardware.type.watch") ? "watch" : context.getPackageManager().hasSystemFeature("android.hardware.type.automotive") ? "auto" : context.getPackageManager().hasSystemFeature("android.hardware.type.embedded") ? "embedded" : "";
    }

    public static String e(String str) {
        return str.replace(' ', '_').replace('/', '_');
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<tl3<?>> getComponents() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(ai5.c());
        arrayList.add(a.g());
        arrayList.add(kta.b("fire-android", String.valueOf(Build.VERSION.SDK_INT)));
        arrayList.add(kta.b("fire-core", "21.0.0"));
        arrayList.add(kta.b("device-name", e(Build.PRODUCT)));
        arrayList.add(kta.b("device-model", e(Build.DEVICE)));
        arrayList.add(kta.b("device-brand", e(Build.BRAND)));
        arrayList.add(kta.c("android-target-sdk", new kta.a() { // from class: com.oplus.aiunit.vision.pr7
            @Override // com.oplus.aiunit.vision.kta.a
            public final String a(Object obj) {
                return FirebaseCommonRegistrar.c((Context) obj);
            }
        }));
        arrayList.add(kta.c("android-min-sdk", new kta.a() { // from class: com.oplus.aiunit.vision.qr7
            @Override // com.oplus.aiunit.vision.kta.a
            public final String a(Object obj) {
                return FirebaseCommonRegistrar.b((Context) obj);
            }
        }));
        arrayList.add(kta.c("android-platform", new kta.a() { // from class: com.oplus.aiunit.vision.rr7
            @Override // com.oplus.aiunit.vision.kta.a
            public final String a(Object obj) {
                return FirebaseCommonRegistrar.d((Context) obj);
            }
        }));
        arrayList.add(kta.c("android-installer", new kta.a() { // from class: com.oplus.aiunit.vision.sr7
            @Override // com.oplus.aiunit.vision.kta.a
            public final String a(Object obj) {
                return FirebaseCommonRegistrar.a((Context) obj);
            }
        }));
        String strA = zla.a();
        if (strA != null) {
            arrayList.add(kta.b("kotlin", strA));
        }
        return arrayList;
    }
}
