package com.oplus.aiunit.vision;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import java.io.Serializable;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes8.dex */
public final class oea {
    public static Intent a(String str) {
        Intent intent = new Intent();
        intent.setPackage("com.android.settings");
        intent.addFlags(268435456);
        intent.setAction("android.settings.APPLICATION_DETAILS_SETTINGS");
        intent.setData(Uri.fromParts("package", str, null));
        return intent;
    }

    public static boolean b(Intent intent, String str, boolean z) {
        try {
            return intent.getBooleanExtra(str, z);
        } catch (Exception unused) {
            return z;
        }
    }

    @Nullable
    public static Bundle c(Intent intent, String str) {
        try {
            return intent.getBundleExtra(str);
        } catch (Exception unused) {
            return null;
        }
    }

    @Nullable
    public static byte[] d(Intent intent, String str) {
        try {
            return intent.getByteArrayExtra(str);
        } catch (Exception unused) {
            return null;
        }
    }

    public static int e(Intent intent, String str, int i) {
        try {
            return intent.getIntExtra(str, i);
        } catch (Exception unused) {
            return i;
        }
    }

    public static <T extends Parcelable> T f(Intent intent, String str) {
        try {
            return (T) intent.getParcelableExtra(str);
        } catch (Exception unused) {
            return null;
        }
    }

    @Nullable
    public static Serializable g(Intent intent, String str) {
        try {
            return intent.getSerializableExtra(str);
        } catch (Exception unused) {
            return null;
        }
    }

    @Nullable
    public static String h(Intent intent, String str) {
        try {
            return intent.getStringExtra(str);
        } catch (Exception unused) {
            return null;
        }
    }

    public static String i(Intent intent, String str, @NotNull String str2) {
        String stringExtra;
        try {
            stringExtra = intent.getStringExtra(str);
        } catch (Exception unused) {
            stringExtra = null;
        }
        return TextUtils.isEmpty(stringExtra) ? str2 : stringExtra;
    }
}
