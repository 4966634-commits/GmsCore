package com.google.android.gms.internal.smartdevice;

import com.oplus.wearable.linkservice.sdk.Node;
import java.lang.reflect.Field;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.security.AccessController;
import java.util.logging.Level;
import java.util.logging.Logger;
import libcore.io.Memory;
import sun.misc.Unsafe;

/* loaded from: classes3.dex */
final class zzev {
    static final boolean zza;
    private static final Unsafe zzb;
    private static final Class zzc;
    private static final boolean zzd;
    private static final zzeu zze;
    private static final boolean zzf;
    private static final boolean zzg;
    private static final long zzh;

    /* JADX WARN: Removed duplicated region for block: B:11:0x003d  */
    static {
        boolean z;
        boolean z2;
        zzeu zzeuVar;
        Unsafe unsafeZzi = zzi();
        zzb = unsafeZzi;
        int i = zzbj.zza;
        zzc = Memory.class;
        Class cls = Long.TYPE;
        boolean zZzv = zzv(cls);
        zzd = zZzv;
        Class cls2 = Integer.TYPE;
        boolean zZzv2 = zzv(cls2);
        zzeu zzesVar = null;
        if (unsafeZzi != null) {
            if (zZzv) {
                zzesVar = new zzet(unsafeZzi);
            } else if (zZzv2) {
                zzesVar = new zzes(unsafeZzi);
            }
        }
        zze = zzesVar;
        if (zzesVar == null) {
            z = false;
        } else {
            try {
                Class<?> cls3 = zzesVar.zza.getClass();
                cls3.getMethod("objectFieldOffset", Field.class);
                cls3.getMethod("getLong", Object.class, cls);
                if (zzB() != null) {
                    z = true;
                }
            } catch (Throwable th) {
                zzj(th);
            }
        }
        zzf = z;
        zzeu zzeuVar2 = zze;
        if (zzeuVar2 == null) {
            z2 = false;
        } else {
            try {
                Class<?> cls4 = zzeuVar2.zza.getClass();
                cls4.getMethod("objectFieldOffset", Field.class);
                cls4.getMethod("arrayBaseOffset", Class.class);
                cls4.getMethod("arrayIndexScale", Class.class);
                cls4.getMethod("getInt", Object.class, cls);
                cls4.getMethod("putInt", Object.class, cls, cls2);
                cls4.getMethod("getLong", Object.class, cls);
                cls4.getMethod("putLong", Object.class, cls, cls);
                cls4.getMethod("getObject", Object.class, cls);
                cls4.getMethod("putObject", Object.class, cls, Object.class);
                z2 = true;
            } catch (Throwable th2) {
                zzj(th2);
            }
        }
        zzg = z2;
        zzz(byte[].class);
        zzz(boolean[].class);
        zzA(boolean[].class);
        zzz(int[].class);
        zzA(int[].class);
        zzz(long[].class);
        zzA(long[].class);
        zzz(float[].class);
        zzA(float[].class);
        zzz(double[].class);
        zzA(double[].class);
        zzz(Object[].class);
        zzA(Object[].class);
        Field fieldZzB = zzB();
        long jObjectFieldOffset = -1;
        if (fieldZzB != null && (zzeuVar = zze) != null) {
            jObjectFieldOffset = zzeuVar.zza.objectFieldOffset(fieldZzB);
        }
        zzh = jObjectFieldOffset;
        zza = ByteOrder.nativeOrder() == ByteOrder.BIG_ENDIAN;
    }

    private zzev() {
    }

    private static int zzA(Class cls) {
        if (zzg) {
            return zze.zza.arrayIndexScale(cls);
        }
        return -1;
    }

    private static Field zzB() {
        int i = zzbj.zza;
        Field fieldZzC = zzC(Buffer.class, "effectiveDirectAddress");
        if (fieldZzC != null) {
            return fieldZzC;
        }
        Field fieldZzC2 = zzC(Buffer.class, Node.ADDRESS);
        if (fieldZzC2 == null || fieldZzC2.getType() != Long.TYPE) {
            return null;
        }
        return fieldZzC2;
    }

    private static Field zzC(Class cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (Throwable unused) {
            return null;
        }
    }

    public static byte zza(long j) {
        return zze.zza(j);
    }

    public static double zzb(Object obj, long j) {
        return zze.zzb(obj, j);
    }

    public static float zzc(Object obj, long j) {
        return zze.zzc(obj, j);
    }

    public static int zzd(Object obj, long j) {
        return zze.zza.getInt(obj, j);
    }

    public static long zze(ByteBuffer byteBuffer) {
        zzeu zzeuVar = zze;
        return zzeuVar.zza.getLong(byteBuffer, zzh);
    }

    public static long zzf(Object obj, long j) {
        return zze.zza.getLong(obj, j);
    }

    public static Object zzg(Class cls) {
        try {
            return zzb.allocateInstance(cls);
        } catch (InstantiationException e) {
            throw new IllegalStateException(e);
        }
    }

    public static Object zzh(Object obj, long j) {
        return zze.zza.getObject(obj, j);
    }

    public static Unsafe zzi() {
        try {
            return (Unsafe) AccessController.doPrivileged(new zzer());
        } catch (Throwable unused) {
            return null;
        }
    }

    public static /* bridge */ /* synthetic */ void zzj(Throwable th) {
        Logger.getLogger(zzev.class.getName()).logp(Level.WARNING, "com.google.protobuf.UnsafeUtil", "logMissingMethod", "platform method missing - proto runtime falling back to safer methods: ".concat(th.toString()));
    }

    public static /* synthetic */ void zzk(Object obj, long j, boolean z) {
        zzeu zzeuVar = zze;
        long j2 = (-4) & j;
        int i = zzeuVar.zza.getInt(obj, j2);
        int i2 = ((~((int) j)) & 3) << 3;
        zzeuVar.zza.putInt(obj, j2, ((z ? 1 : 0) << i2) | ((~(255 << i2)) & i));
    }

    public static /* synthetic */ void zzl(Object obj, long j, boolean z) {
        zzeu zzeuVar = zze;
        long j2 = (-4) & j;
        int i = (((int) j) & 3) << 3;
        zzeuVar.zza.putInt(obj, j2, ((z ? 1 : 0) << i) | ((~(255 << i)) & zzeuVar.zza.getInt(obj, j2)));
    }

    public static void zzm(long j, byte[] bArr, long j2, long j3) {
        zze.zzd(j, bArr, 0L, j3);
    }

    public static void zzn(Object obj, long j, boolean z) {
        zze.zze(obj, j, z);
    }

    public static void zzo(Object obj, long j, double d) {
        zze.zzf(obj, j, d);
    }

    public static void zzp(Object obj, long j, float f) {
        zze.zzg(obj, j, f);
    }

    public static void zzq(Object obj, long j, int i) {
        zze.zza.putInt(obj, j, i);
    }

    public static void zzr(Object obj, long j, long j2) {
        zze.zza.putLong(obj, j, j2);
    }

    public static void zzs(Object obj, long j, Object obj2) {
        zze.zza.putObject(obj, j, obj2);
    }

    public static /* bridge */ /* synthetic */ boolean zzt(Object obj, long j) {
        return ((byte) ((zze.zza.getInt(obj, (-4) & j) >>> ((int) (((~j) & 3) << 3))) & 255)) != 0;
    }

    public static /* bridge */ /* synthetic */ boolean zzu(Object obj, long j) {
        return ((byte) ((zze.zza.getInt(obj, (-4) & j) >>> ((int) ((j & 3) << 3))) & 255)) != 0;
    }

    public static boolean zzv(Class cls) {
        int i = zzbj.zza;
        try {
            Class cls2 = zzc;
            Class cls3 = Boolean.TYPE;
            cls2.getMethod("peekLong", cls, cls3);
            cls2.getMethod("pokeLong", cls, Long.TYPE, cls3);
            Class cls4 = Integer.TYPE;
            cls2.getMethod("pokeInt", cls, cls4, cls3);
            cls2.getMethod("peekInt", cls, cls3);
            cls2.getMethod("pokeByte", cls, Byte.TYPE);
            cls2.getMethod("peekByte", cls);
            cls2.getMethod("pokeByteArray", cls, byte[].class, cls4, cls4);
            cls2.getMethod("peekByteArray", cls, byte[].class, cls4, cls4);
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    public static boolean zzw(Object obj, long j) {
        return zze.zzh(obj, j);
    }

    public static boolean zzx() {
        return zzg;
    }

    public static boolean zzy() {
        return zzf;
    }

    private static int zzz(Class cls) {
        if (zzg) {
            return zze.zza.arrayBaseOffset(cls);
        }
        return -1;
    }
}
