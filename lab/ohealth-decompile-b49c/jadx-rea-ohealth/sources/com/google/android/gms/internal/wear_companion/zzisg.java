package com.google.android.gms.internal.wear_companion;

import android.os.Build;
import dalvik.system.VMStack;

/* loaded from: classes3.dex */
public final class zzisg extends zzirz {
    private static final boolean zza = zza.zza();
    private static final boolean zzb;
    private static final zziry zzc;

    final class zza {
        public static boolean zza() {
            return zzisg.zzp();
        }
    }

    static {
        String str = Build.FINGERPRINT;
        boolean z = true;
        if (str != null && !"robolectric".equals(str)) {
            z = false;
        }
        zzb = z;
        zzc = new zziry() { // from class: com.google.android.gms.internal.wear_companion.zzisg.1
            @Override // com.google.android.gms.internal.wear_companion.zziry
            public String zza(Class<? extends zzipb<?>> cls) {
                StackTraceElement stackTraceElementZza;
                if (zzisg.zza) {
                    try {
                        if (cls.equals(zzisg.zzr())) {
                            return VMStack.getStackClass2().getName();
                        }
                    } catch (Throwable unused) {
                    }
                }
                if (!zzisg.zzb || (stackTraceElementZza = zzitp.zza(cls, 1)) == null) {
                    return null;
                }
                return stackTraceElementZza.getClassName();
            }

            @Override // com.google.android.gms.internal.wear_companion.zziry
            public zzipq zzb(Class<?> cls, int i) {
                return zzipq.zza;
            }
        };
    }

    public static boolean zzp() {
        try {
            Class.forName("dalvik.system.VMStack").getMethod("getStackClass2", null);
            return zza.class.getName().equals(zzq());
        } catch (Throwable unused) {
            return false;
        }
    }

    public static String zzq() {
        try {
            return VMStack.getStackClass2().getName();
        } catch (Throwable unused) {
            return null;
        }
    }

    public static Class<?> zzr() {
        return VMStack.getStackClass2();
    }

    @Override // com.google.android.gms.internal.wear_companion.zzirz
    public zziry zzc() {
        return zzc;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzirz
    public zzirb zze(String str) {
        return zzism.zze(str);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzirz
    public zzisr zzg() {
        return zzisn.zza();
    }

    @Override // com.google.android.gms.internal.wear_companion.zzirz
    public String zzn() {
        return "platform: Android";
    }
}
