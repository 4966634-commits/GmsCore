package com.oplus.aiunit.vision;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import android.util.Log;
import androidx.annotation.Nullable;
import com.google.android.gms.common.GooglePlayServicesNotAvailableException;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.android.gms.dynamite.DynamiteModule;
import com.google.android.gms.maps.MapsInitializer;
import com.google.android.gms.maps.model.RuntimeRemoteException;

/* loaded from: classes3.dex */
public final class pzq {
    public static final String a = "pzq";

    @Nullable
    @SuppressLint({"StaticFieldLeak"})
    public static Context b;
    public static com.google.android.gms.maps.internal.zzf c;

    public static com.google.android.gms.maps.internal.zzf a(Context context, @Nullable MapsInitializer.Renderer renderer) throws GooglePlayServicesNotAvailableException {
        ise.l(context);
        Log.d(a, "preferredRenderer: ".concat(String.valueOf(renderer)));
        com.google.android.gms.maps.internal.zzf zzfVar = c;
        if (zzfVar != null) {
            return zzfVar;
        }
        int iIsGooglePlayServicesAvailable = GooglePlayServicesUtil.isGooglePlayServicesAvailable(context, 13400000);
        if (iIsGooglePlayServicesAvailable != 0) {
            throw new GooglePlayServicesNotAvailableException(iIsGooglePlayServicesAvailable);
        }
        com.google.android.gms.maps.internal.zzf zzfVarD = d(context, renderer);
        c = zzfVarD;
        try {
            if (zzfVarD.zzd() == 2) {
                try {
                    c.zzm(ObjectWrapper.wrap(c(context, renderer)));
                } catch (RemoteException e) {
                    throw new RuntimeRemoteException(e);
                } catch (UnsatisfiedLinkError unused) {
                    Log.w(a, "Caught UnsatisfiedLinkError attempting to load the LATEST renderer's native library. Attempting to use the LEGACY renderer instead.");
                    b = null;
                    c = d(context, MapsInitializer.Renderer.LEGACY);
                }
            }
            try {
                com.google.android.gms.maps.internal.zzf zzfVar2 = c;
                Context contextC = c(context, renderer);
                contextC.getClass();
                zzfVar2.zzk(ObjectWrapper.wrap(contextC.getResources()), 18020000);
                return c;
            } catch (RemoteException e2) {
                throw new RuntimeRemoteException(e2);
            }
        } catch (RemoteException e3) {
            throw new RuntimeRemoteException(e3);
        }
    }

    public static Context b(Exception exc, Context context) {
        Log.e(a, "Failed to load maps module, use pre-Chimera", exc);
        return GooglePlayServicesUtil.getRemoteContext(context);
    }

    @Nullable
    public static Context c(Context context, @Nullable MapsInitializer.Renderer renderer) {
        Context contextB;
        Context context2 = b;
        if (context2 != null) {
            return context2;
        }
        String str = renderer == MapsInitializer.Renderer.LEGACY ? "com.google.android.gms.maps_legacy_dynamite" : "com.google.android.gms.maps_core_dynamite";
        try {
            contextB = DynamiteModule.e(context, DynamiteModule.b, str).b();
        } catch (Exception e) {
            if (str.equals("com.google.android.gms.maps_dynamite")) {
                contextB = b(e, context);
            } else {
                try {
                    Log.d(a, "Attempting to load maps_dynamite again.");
                    contextB = DynamiteModule.e(context, DynamiteModule.b, "com.google.android.gms.maps_dynamite").b();
                } catch (Exception e2) {
                    contextB = b(e2, context);
                }
            }
        }
        b = contextB;
        return contextB;
    }

    public static com.google.android.gms.maps.internal.zzf d(Context context, @Nullable MapsInitializer.Renderer renderer) {
        Log.i(a, "Making Creator dynamically");
        try {
            IBinder iBinder = (IBinder) e(((ClassLoader) ise.l(c(context, renderer).getClassLoader())).loadClass("com.google.android.gms.maps.internal.CreatorImpl"));
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.maps.internal.ICreator");
            return iInterfaceQueryLocalInterface instanceof com.google.android.gms.maps.internal.zzf ? (com.google.android.gms.maps.internal.zzf) iInterfaceQueryLocalInterface : new com.google.android.gms.maps.internal.zze(iBinder);
        } catch (ClassNotFoundException e) {
            throw new IllegalStateException("Unable to find dynamic class com.google.android.gms.maps.internal.CreatorImpl", e);
        }
    }

    public static Object e(Class cls) {
        try {
            return cls.newInstance();
        } catch (IllegalAccessException e) {
            throw new IllegalStateException("Unable to call the default constructor of ".concat(cls.getName()), e);
        } catch (InstantiationException e2) {
            throw new IllegalStateException("Unable to instantiate the dynamic class ".concat(cls.getName()), e2);
        }
    }
}
