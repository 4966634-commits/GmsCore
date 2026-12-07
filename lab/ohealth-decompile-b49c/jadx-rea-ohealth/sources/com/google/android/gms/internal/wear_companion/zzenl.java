package com.google.android.gms.internal.wear_companion;

import android.annotation.SuppressLint;
import android.os.UserHandle;
import android.os.UserManager;
import com.google.android.libraries.wear.common.result.Result;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;

@SuppressLint({"PrivateApi"})
/* loaded from: classes3.dex */
public final class zzenl implements zzeni {
    private static final zzenk zza = new zzenk(null);
    private static final Map zzc = MapsKt.mapOf(TuplesKt.to(-1, zzenh.zza), TuplesKt.to(0, zzenh.zzb), TuplesKt.to(1, zzenh.zzc), TuplesKt.to(2, zzenh.zzd));
    private final UserManager zzb;

    public zzenl(UserManager userManager) {
        Intrinsics.checkNotNullParameter(userManager, "userManager");
        this.zzb = userManager;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzeni
    public final Object zza(UserHandle user) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        Intrinsics.checkNotNullParameter(user, "user");
        try {
            UserManager userManager = this.zzb;
            Object objInvoke = Class.forName("android.content.pm.UserProperties").getMethod("getShowInQuietMode", null).invoke(userManager.getClass().getMethod("getUserProperties", user.getClass()).invoke(userManager, user), null);
            Intrinsics.checkNotNull(objInvoke, "null cannot be cast to non-null type kotlin.Int");
            Integer num = (Integer) objInvoke;
            num.intValue();
            zzenh zzenhVar = (zzenh) zzc.get(num);
            return zzenhVar == null ? zzenh.zzd : zzenhVar;
        } catch (Exception e) {
            e = e;
            Result.Companion companion = Result.INSTANCE;
            if (e instanceof InvocationTargetException) {
                InvocationTargetException invocationTargetException = (InvocationTargetException) e;
                if (invocationTargetException.getCause() instanceof Exception) {
                    Throwable cause = invocationTargetException.getCause();
                    Intrinsics.checkNotNull(cause, "null cannot be cast to non-null type java.lang.Exception");
                    e = (Exception) cause;
                }
            }
            return companion.createFailure(e);
        }
    }

    @Override // com.google.android.gms.internal.wear_companion.zzeni
    public final Object zzb(UserHandle user) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        Intrinsics.checkNotNullParameter(user, "user");
        try {
            UserManager userManager = this.zzb;
            Method method = userManager.getClass().getMethod("isManagedProfile", Integer.TYPE);
            Intrinsics.checkNotNullParameter(user, "<this>");
            Object objInvoke = user.getClass().getMethod("getIdentifier", null).invoke(user, null);
            Intrinsics.checkNotNull(objInvoke, "null cannot be cast to non-null type kotlin.Int");
            Integer num = (Integer) objInvoke;
            num.intValue();
            Object objInvoke2 = method.invoke(userManager, num);
            Intrinsics.checkNotNull(objInvoke2, "null cannot be cast to non-null type kotlin.Boolean");
            Boolean bool = (Boolean) objInvoke2;
            bool.booleanValue();
            return bool;
        } catch (Exception e) {
            e = e;
            Result.Companion companion = Result.INSTANCE;
            if (e instanceof InvocationTargetException) {
                InvocationTargetException invocationTargetException = (InvocationTargetException) e;
                if (invocationTargetException.getCause() instanceof Exception) {
                    Throwable cause = invocationTargetException.getCause();
                    Intrinsics.checkNotNull(cause, "null cannot be cast to non-null type java.lang.Exception");
                    e = (Exception) cause;
                }
            }
            return companion.createFailure(e);
        }
    }
}
