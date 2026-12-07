package com.google.android.gms.internal.wear_companion;

import android.os.UserHandle;
import android.util.Log;
import java.lang.reflect.InvocationTargetException;
import java.util.Iterator;
import java.util.Objects;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* loaded from: classes3.dex */
final class zzenn {
    private zzenn() {
        throw null;
    }

    public final int zza(UserHandle userHandle) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        Intrinsics.checkNotNullParameter(userHandle, "<this>");
        Object objInvoke = userHandle.getClass().getMethod("getIdentifier", null).invoke(userHandle, null);
        Intrinsics.checkNotNull(objInvoke, "null cannot be cast to non-null type kotlin.Int");
        return ((Integer) objInvoke).intValue();
    }

    public final boolean zzb(Exception ex, UserHandle user) {
        Intrinsics.checkNotNullParameter(ex, "ex");
        Intrinsics.checkNotNullParameter(user, "user");
        if (!(ex instanceof IllegalArgumentException) && !(ex instanceof SecurityException)) {
            String str = zzeno.zzc;
            if (!Log.isLoggable(str, 5)) {
                throw ex;
            }
            new StringBuilder(String.valueOf(user).length() + 43);
            Objects.toString(user);
            Iterator<String> it = StringsKt.chunked("Unexpected getUserProperties exception for ".concat(String.valueOf(user)), 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.w(str, it.next(), ex);
            }
            throw ex;
        }
        String str2 = zzeno.zzc;
        if (!Log.isLoggable(str2, 4)) {
            return false;
        }
        StringBuilder sb = new StringBuilder(String.valueOf(user).length() + 56);
        sb.append("getUserProperties exception: ");
        sb.append(user);
        sb.append(" in non-personal user group");
        Iterator<String> it2 = StringsKt.chunked(sb.toString(), 4064 - str2.length()).iterator();
        while (it2.hasNext()) {
            Log.i(str2, it2.next(), ex);
        }
        return false;
    }

    public /* synthetic */ zzenn(DefaultConstructorMarker defaultConstructorMarker) {
    }
}
