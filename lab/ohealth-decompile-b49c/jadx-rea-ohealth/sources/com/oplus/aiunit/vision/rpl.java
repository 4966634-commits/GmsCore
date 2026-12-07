package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.res.Resources;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.core.motion.utils.TypedValues;

/* loaded from: classes3.dex */
public class rpl {
    public final Resources a;
    public final String b;

    public rpl(@NonNull Context context) {
        ise.l(context);
        Resources resources = context.getResources();
        this.a = resources;
        this.b = resources.getResourcePackageName(com.google.android.gms.common.R$string.common_google_play_services_unknown_issue);
    }

    @Nullable
    public String a(@NonNull String str) {
        String str2 = this.b;
        Resources resources = this.a;
        int identifier = resources.getIdentifier(str, TypedValues.Custom.S_STRING, str2);
        if (identifier == 0) {
            return null;
        }
        return resources.getString(identifier);
    }
}
