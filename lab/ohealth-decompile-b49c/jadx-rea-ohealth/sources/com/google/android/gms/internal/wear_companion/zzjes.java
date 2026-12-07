package com.google.android.gms.internal.wear_companion;

import androidx.camera.video.AudioStats;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes3.dex */
final class zzjes extends zzjeo {
    static final Map zza;
    private final Constructor zzb;
    private final Object[] zzc;
    private final Map zzd;

    static {
        HashMap map = new HashMap();
        map.put(Byte.TYPE, (byte) 0);
        map.put(Short.TYPE, (short) 0);
        map.put(Integer.TYPE, 0);
        map.put(Long.TYPE, 0L);
        map.put(Float.TYPE, Float.valueOf(0.0f));
        map.put(Double.TYPE, Double.valueOf(AudioStats.AUDIO_AMPLITUDE_NONE));
        map.put(Character.TYPE, (char) 0);
        map.put(Boolean.TYPE, Boolean.FALSE);
        zza = map;
    }

    public zzjes(Class cls, zzjer zzjerVar, boolean z) throws zzjas, SecurityException {
        super(zzjerVar);
        this.zzd = new HashMap();
        Constructor constructorZzj = zzjgk.zzj(cls);
        this.zzb = constructorZzj;
        if (z) {
            zzjet.zzb(null, constructorZzj);
        } else {
            zzjgk.zza(constructorZzj);
        }
        String[] strArrZzh = zzjgk.zzh(cls);
        for (int i = 0; i < strArrZzh.length; i++) {
            this.zzd.put(strArrZzh[i], Integer.valueOf(i));
        }
        Class<?>[] parameterTypes = this.zzb.getParameterTypes();
        this.zzc = new Object[parameterTypes.length];
        for (int i2 = 0; i2 < parameterTypes.length; i2++) {
            this.zzc[i2] = zza.get(parameterTypes[i2]);
        }
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjeo
    public final /* synthetic */ Object zzc() {
        return (Object[]) this.zzc.clone();
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjeo
    public final /* synthetic */ void zzd(Object obj, zzjgw zzjgwVar, zzjep zzjepVar) throws IllegalAccessException, zzjav, IOException {
        Map map = this.zzd;
        String str = zzjepVar.zzi;
        Object[] objArr = (Object[]) obj;
        Integer num = (Integer) map.get(str);
        if (num != null) {
            zzjepVar.zzb(zzjgwVar, num.intValue(), objArr);
            return;
        }
        String strZzd = zzjgk.zzd(this.zzb);
        StringBuilder sb = new StringBuilder(strZzd.length() + 68 + String.valueOf(str).length() + 310);
        sb.append("Could not find the index in the constructor '");
        sb.append(strZzd);
        sb.append("' for field with name '");
        sb.append(str);
        sb.append("', unable to determine which argument in the constructor the field corresponds to. This is unexpected behavior, as we expect the RecordComponents to have the same names as the fields in the Java class, and that the order of the RecordComponents is the same as the order of the canonical constructor parameters.");
        throw new IllegalStateException(sb.toString());
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjeo
    /* renamed from: zzg, reason: merged with bridge method [inline-methods] */
    public final Object zzf(Object[] objArr) {
        try {
            return this.zzb.newInstance(objArr);
        } catch (IllegalAccessException e) {
            throw zzjgk.zzk(e);
        } catch (IllegalArgumentException | InstantiationException e2) {
            String strZzd = zzjgk.zzd(this.zzb);
            String string = Arrays.toString(objArr);
            StringBuilder sb = new StringBuilder(strZzd.length() + 42 + String.valueOf(string).length());
            sb.append("Failed to invoke constructor '");
            sb.append(strZzd);
            sb.append("' with args ");
            sb.append(string);
            throw new RuntimeException(sb.toString(), e2);
        } catch (InvocationTargetException e3) {
            String strZzd2 = zzjgk.zzd(this.zzb);
            String string2 = Arrays.toString(objArr);
            StringBuilder sb2 = new StringBuilder(strZzd2.length() + 42 + String.valueOf(string2).length());
            sb2.append("Failed to invoke constructor '");
            sb2.append(strZzd2);
            sb2.append("' with args ");
            sb2.append(string2);
            throw new RuntimeException(sb2.toString(), e3.getCause());
        }
    }
}
