package com.google.android.gms.internal.wear_companion;

import java.io.IOException;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes3.dex */
final class zzjdz extends zzjbm {
    static final zzjbn zza = new zzjdy();
    private final Map zzb = new HashMap();
    private final Map zzc = new HashMap();
    private final Map zzd = new HashMap();

    public /* synthetic */ zzjdz(Class cls, byte[] bArr) throws SecurityException {
        try {
            Field[] declaredFields = cls.getDeclaredFields();
            int i = 0;
            for (Field field : declaredFields) {
                if (field.isEnumConstant()) {
                    declaredFields[i] = field;
                    i++;
                }
            }
            Field[] fieldArr = (Field[]) Arrays.copyOf(declaredFields, i);
            AccessibleObject.setAccessible(fieldArr, true);
            for (Field field2 : fieldArr) {
                Enum r3 = (Enum) field2.get(null);
                String strName = r3.name();
                String string = r3.toString();
                zzjbp zzjbpVar = (zzjbp) field2.getAnnotation(zzjbp.class);
                if (zzjbpVar != null) {
                    strName = zzjbpVar.zza();
                    for (String str : zzjbpVar.zzb()) {
                        this.zzb.put(str, r3);
                    }
                }
                this.zzb.put(strName, r3);
                this.zzc.put(string, r3);
                this.zzd.put(r3, strName);
            }
        } catch (IllegalAccessException e) {
            throw new AssertionError(e);
        }
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjbm
    public final /* synthetic */ Object zza(zzjgw zzjgwVar) throws IOException {
        if (zzjgwVar.zzu() == zzjgx.zzi) {
            zzjgwVar.zzl();
            return null;
        }
        String strZzj = zzjgwVar.zzj();
        Enum r02 = (Enum) this.zzb.get(strZzj);
        return r02 != null ? r02 : (Enum) this.zzc.get(strZzj);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjbm
    public final /* synthetic */ void zzb(zzjgy zzjgyVar, Object obj) throws IOException {
        Enum r2 = (Enum) obj;
        zzjgyVar.zzm(r2 == null ? null : (String) this.zzd.get(r2));
    }
}
