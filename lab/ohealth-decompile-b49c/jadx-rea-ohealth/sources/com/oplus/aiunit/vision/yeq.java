package com.oplus.aiunit.vision;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Build;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

/* loaded from: classes3.dex */
public abstract class yeq implements DialogInterface.OnClickListener {
    public static yeq b(Activity activity, @Nullable Intent intent, int i) {
        return new jeq(intent, activity, i);
    }

    public static yeq c(@NonNull Fragment fragment, @Nullable Intent intent, int i) {
        return new peq(intent, fragment, i);
    }

    public static yeq d(@NonNull vta vtaVar, @Nullable Intent intent, int i) {
        return new ueq(intent, vtaVar, 2);
    }

    public abstract void a();

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        try {
            try {
                a();
            } catch (ActivityNotFoundException e) {
                Log.e("DialogRedirect", true == Build.FINGERPRINT.contains("generic") ? "Failed to start resolution intent. This may occur when resolving Google Play services connection issues on emulators with Google APIs but not Google Play Store." : "Failed to start resolution intent.", e);
            }
        } finally {
            dialogInterface.dismiss();
        }
    }
}
