package com.google.android.gms.internal.wear_companion;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzeel {
    public static final zzeel zza = new zzeel();

    private zzeel() {
    }

    public final Bundle zza(zzvh zzvhVar) {
        Intrinsics.checkNotNullParameter(zzvhVar, "<this>");
        Bundle bundle = new Bundle();
        Map mapZza = zzvhVar.zza();
        Intrinsics.checkNotNullExpressionValue(mapZza, "getEntriesMap(...)");
        for (Map.Entry entry : mapZza.entrySet()) {
            String str = (String) entry.getKey();
            zzte zzteVar = (zzte) entry.getValue();
            int iZzM = zzteVar != null ? zzteVar.zzM() : 0;
            if (iZzM != 0) {
                switch (zzeek.zza[iZzM - 1]) {
                    case -1:
                    case 18:
                        break;
                    case 0:
                    default:
                        throw new NoWhenBranchMatchedException();
                    case 1:
                        bundle.putString(str, zzteVar.zzb());
                        break;
                    case 2:
                        bundle.putBoolean(str, zzteVar.zza());
                        break;
                    case 3:
                        bundle.putByte(str, (byte) zzteVar.zzc());
                        break;
                    case 4:
                        bundle.putShort(str, (short) zzteVar.zzd());
                        break;
                    case 5:
                        bundle.putInt(str, zzteVar.zze());
                        break;
                    case 6:
                        bundle.putLong(str, zzteVar.zzg());
                        break;
                    case 7:
                        bundle.putFloat(str, zzteVar.zzh());
                        break;
                    case 8:
                        bundle.putDouble(str, zzteVar.zzi());
                        break;
                    case 9:
                        zzvh zzvhVarZzj = zzteVar.zzj();
                        Intrinsics.checkNotNullExpressionValue(zzvhVarZzj, "getBundleValue(...)");
                        bundle.putBundle(str, zza(zzvhVarZzj));
                        break;
                    case 10:
                        List listZza = zzteVar.zzk().zza();
                        Intrinsics.checkNotNullExpressionValue(listZza, "getBooleanValuesList(...)");
                        bundle.putBooleanArray(str, CollectionsKt.toBooleanArray(listZza));
                        break;
                    case 11:
                        List listZza2 = zzteVar.zzl().zza();
                        Intrinsics.checkNotNullExpressionValue(listZza2, "getStringValuesList(...)");
                        bundle.putStringArray(str, (String[]) listZza2.toArray(new String[0]));
                        break;
                    case 12:
                        bundle.putByteArray(str, zzteVar.zzm().zzah());
                        break;
                    case 13:
                        List listZza3 = zzteVar.zzn().zza();
                        Intrinsics.checkNotNullExpressionValue(listZza3, "getIntValuesList(...)");
                        List list = listZza3;
                        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            arrayList.add(Short.valueOf((short) ((Integer) it.next()).intValue()));
                        }
                        bundle.putShortArray(str, CollectionsKt.toShortArray(arrayList));
                        break;
                    case 14:
                        List listZza4 = zzteVar.zzo().zza();
                        Intrinsics.checkNotNullExpressionValue(listZza4, "getIntValuesList(...)");
                        bundle.putIntArray(str, CollectionsKt.toIntArray(listZza4));
                        break;
                    case 15:
                        List listZza5 = zzteVar.zzp().zza();
                        Intrinsics.checkNotNullExpressionValue(listZza5, "getLongValuesList(...)");
                        bundle.putLongArray(str, CollectionsKt.toLongArray(listZza5));
                        break;
                    case 16:
                        List listZza6 = zzteVar.zzq().zza();
                        Intrinsics.checkNotNullExpressionValue(listZza6, "getFloatValuesList(...)");
                        bundle.putFloatArray(str, CollectionsKt.toFloatArray(listZza6));
                        break;
                    case 17:
                        List listZza7 = zzteVar.zzr().zza();
                        Intrinsics.checkNotNullExpressionValue(listZza7, "getDoubleValuesList(...)");
                        bundle.putDoubleArray(str, CollectionsKt.toDoubleArray(listZza7));
                        break;
                }
            }
        }
        return bundle;
    }

    public final zzvh zzb(Bundle bundle) {
        String str;
        Iterator<String> it;
        Bundle bundle2 = bundle;
        Intrinsics.checkNotNullParameter(bundle2, "<this>");
        zzvf builder = zzvh.zzb();
        String str2 = "builder";
        Intrinsics.checkNotNullParameter(builder, "builder");
        Iterator<String> it2 = bundle2.keySet().iterator();
        while (it2.hasNext()) {
            String key = it2.next();
            Map mapZza = builder.zza();
            Intrinsics.checkNotNullExpressionValue(mapZza, "getEntriesMap(...)");
            zzjnk zzjnkVar = new zzjnk(mapZza);
            Intrinsics.checkNotNull(key);
            Object obj = bundle2.get(key);
            zztc zztcVarZzs = zzte.zzs();
            Intrinsics.checkNotNullParameter(zztcVarZzs, str2);
            if (obj instanceof String) {
                String value = (String) obj;
                Intrinsics.checkNotNullParameter(value, "value");
                zztcVarZzs.zzb(value);
            } else if (obj instanceof Boolean) {
                zztcVarZzs.zza(((Boolean) obj).booleanValue());
            } else if (obj instanceof Integer) {
                zztcVarZzs.zze(((Number) obj).intValue());
            } else if (obj instanceof Short) {
                zztcVarZzs.zzd(((Number) obj).shortValue());
            } else if (obj instanceof Byte) {
                zztcVarZzs.zzc(((Number) obj).byteValue());
            } else if (obj instanceof Long) {
                zztcVarZzs.zzf(((Number) obj).longValue());
            } else if (obj instanceof Double) {
                zztcVarZzs.zzh(((Number) obj).doubleValue());
            } else if (obj instanceof Float) {
                zztcVarZzs.zzg(((Number) obj).floatValue());
            } else if (obj instanceof Bundle) {
                zzvh value2 = zza.zzb((Bundle) obj);
                Intrinsics.checkNotNullParameter(value2, "value");
                zztcVarZzs.zzi(value2);
            } else if (obj instanceof boolean[]) {
                zzsz zzszVarZzb = zzta.zzb();
                Intrinsics.checkNotNullParameter(zzszVarZzb, str2);
                List listZza = zzszVarZzb.zza();
                Intrinsics.checkNotNullExpressionValue(listZza, "getBooleanValuesList(...)");
                zzjnj zzjnjVar = new zzjnj(listZza);
                List<Boolean> values = ArraysKt.asList((boolean[]) obj);
                Intrinsics.checkNotNullParameter(zzjnjVar, "<this>");
                Intrinsics.checkNotNullParameter(values, "values");
                zzszVarZzb.zzb(values);
                zzjjo zzjjoVarZzR = zzszVarZzb.zzR();
                Intrinsics.checkNotNullExpressionValue(zzjjoVarZzR, "build(...)");
                zzta value3 = (zzta) zzjjoVarZzR;
                Intrinsics.checkNotNullParameter(value3, "value");
                zztcVarZzs.zzj(value3);
            } else {
                int i = 0;
                if (obj instanceof byte[]) {
                    zztg zztgVarZzb = zzth.zzb();
                    Intrinsics.checkNotNullParameter(zztgVarZzb, str2);
                    List listZza2 = zztgVarZzb.zza();
                    Intrinsics.checkNotNullExpressionValue(listZza2, "getByteValuesList(...)");
                    zzjnj zzjnjVar2 = new zzjnj(listZza2);
                    byte[] bArr = (byte[]) obj;
                    zzjhx zzjhxVar = zzjhx.zzb;
                    zzjhx value4 = zzjhx.zzp(bArr, 0, bArr.length);
                    Intrinsics.checkNotNullExpressionValue(value4, "copyFrom(...)");
                    Intrinsics.checkNotNullParameter(zzjnjVar2, "<this>");
                    Intrinsics.checkNotNullParameter(value4, "value");
                    zztgVarZzb.zzb(value4);
                    zzjjo zzjjoVarZzR2 = zztgVarZzb.zzR();
                    Intrinsics.checkNotNullExpressionValue(zzjjoVarZzR2, "build(...)");
                    zzth value5 = (zzth) zzjjoVarZzR2;
                    Intrinsics.checkNotNullParameter(value5, "value");
                    zztcVarZzs.zzl(value5);
                } else if (obj instanceof short[]) {
                    zzup zzupVarZza = zzup.zza.zza(zzun.zzb());
                    zzjnj zzjnjVarZzb = zzupVarZza.zzb();
                    short[] sArr = (short[]) obj;
                    int length = sArr.length;
                    ArrayList arrayList = new ArrayList(length);
                    while (i < length) {
                        arrayList.add(Integer.valueOf(sArr[i]));
                        i++;
                    }
                    zzupVarZza.zzc(zzjnjVarZzb, arrayList);
                    zzun value6 = zzupVarZza.zza();
                    Intrinsics.checkNotNullParameter(value6, "value");
                    zztcVarZzs.zzm(value6);
                } else if (obj instanceof int[]) {
                    zzup zzupVarZza2 = zzup.zza.zza(zzun.zzb());
                    zzupVarZza2.zzc(zzupVarZza2.zzb(), ArraysKt.asList((int[]) obj));
                    zzun value7 = zzupVarZza2.zza();
                    Intrinsics.checkNotNullParameter(value7, "value");
                    zztcVarZzs.zzn(value7);
                } else if (obj instanceof long[]) {
                    zzvc zzvcVarZzb = zzvd.zzb();
                    Intrinsics.checkNotNullParameter(zzvcVarZzb, str2);
                    List listZza3 = zzvcVarZzb.zza();
                    Intrinsics.checkNotNullExpressionValue(listZza3, "getLongValuesList(...)");
                    zzjnj zzjnjVar3 = new zzjnj(listZza3);
                    List<Long> values2 = ArraysKt.toList((long[]) obj);
                    Intrinsics.checkNotNullParameter(zzjnjVar3, "<this>");
                    Intrinsics.checkNotNullParameter(values2, "values");
                    zzvcVarZzb.zzb(values2);
                    zzjjo zzjjoVarZzR3 = zzvcVarZzb.zzR();
                    Intrinsics.checkNotNullExpressionValue(zzjjoVarZzR3, "build(...)");
                    zzvd value8 = (zzvd) zzjjoVarZzR3;
                    Intrinsics.checkNotNullParameter(value8, "value");
                    zztcVarZzs.zzo(value8);
                } else if (obj instanceof float[]) {
                    zzug zzugVarZzb = zzuh.zzb();
                    Intrinsics.checkNotNullParameter(zzugVarZzb, str2);
                    List listZza4 = zzugVarZzb.zza();
                    Intrinsics.checkNotNullExpressionValue(listZza4, "getFloatValuesList(...)");
                    zzjnj zzjnjVar4 = new zzjnj(listZza4);
                    List<Float> values3 = ArraysKt.toList((float[]) obj);
                    Intrinsics.checkNotNullParameter(zzjnjVar4, "<this>");
                    Intrinsics.checkNotNullParameter(values3, "values");
                    zzugVarZzb.zzb(values3);
                    zzjjo zzjjoVarZzR4 = zzugVarZzb.zzR();
                    Intrinsics.checkNotNullExpressionValue(zzjjoVarZzR4, "build(...)");
                    zzuh value9 = (zzuh) zzjjoVarZzR4;
                    Intrinsics.checkNotNullParameter(value9, "value");
                    zztcVarZzs.zzp(value9);
                } else if (obj instanceof double[]) {
                    zzud zzudVarZzb = zzue.zzb();
                    Intrinsics.checkNotNullParameter(zzudVarZzb, str2);
                    List listZza5 = zzudVarZzb.zza();
                    Intrinsics.checkNotNullExpressionValue(listZza5, "getDoubleValuesList(...)");
                    zzjnj zzjnjVar5 = new zzjnj(listZza5);
                    List<Double> values4 = ArraysKt.toList((double[]) obj);
                    Intrinsics.checkNotNullParameter(zzjnjVar5, "<this>");
                    Intrinsics.checkNotNullParameter(values4, "values");
                    zzudVarZzb.zzb(values4);
                    zzjjo zzjjoVarZzR5 = zzudVarZzb.zzR();
                    Intrinsics.checkNotNullExpressionValue(zzjjoVarZzR5, "build(...)");
                    zzue value10 = (zzue) zzjjoVarZzR5;
                    Intrinsics.checkNotNullParameter(value10, "value");
                    zztcVarZzs.zzq(value10);
                } else {
                    if (obj instanceof Object[]) {
                        Object[] objArr = (Object[]) obj;
                        if (objArr instanceof String[]) {
                            zzzi zzziVarZzb = zzzj.zzb();
                            Intrinsics.checkNotNullParameter(zzziVarZzb, str2);
                            List listZza6 = zzziVarZzb.zza();
                            Intrinsics.checkNotNullExpressionValue(listZza6, "getStringValuesList(...)");
                            zzjnj zzjnjVar6 = new zzjnj(listZza6);
                            int length2 = objArr.length;
                            ArrayList values5 = new ArrayList(length2);
                            while (i < length2) {
                                String str3 = str2;
                                Object obj2 = objArr[i];
                                Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.String");
                                values5.add((String) obj2);
                                i++;
                                str2 = str3;
                                it2 = it2;
                            }
                            str = str2;
                            it = it2;
                            Intrinsics.checkNotNullParameter(zzjnjVar6, "<this>");
                            Intrinsics.checkNotNullParameter(values5, "values");
                            zzziVarZzb.zzb(values5);
                            zzjjo zzjjoVarZzR6 = zzziVarZzb.zzR();
                            Intrinsics.checkNotNullExpressionValue(zzjjoVarZzR6, "build(...)");
                            zzzj value11 = (zzzj) zzjjoVarZzR6;
                            Intrinsics.checkNotNullParameter(value11, "value");
                            zztcVarZzs.zzk(value11);
                        }
                    }
                    zzjjo zzjjoVarZzR7 = zztcVarZzs.zzR();
                    Intrinsics.checkNotNullExpressionValue(zzjjoVarZzR7, "build(...)");
                    zzte value12 = (zzte) zzjjoVarZzR7;
                    Intrinsics.checkNotNullParameter(zzjnkVar, "<this>");
                    Intrinsics.checkNotNullParameter(key, "key");
                    Intrinsics.checkNotNullParameter(value12, "value");
                    builder.zzb(key, value12);
                    str2 = str;
                    bundle2 = bundle;
                    it2 = it;
                }
            }
            str = str2;
            it = it2;
            zzjjo zzjjoVarZzR72 = zztcVarZzs.zzR();
            Intrinsics.checkNotNullExpressionValue(zzjjoVarZzR72, "build(...)");
            zzte value122 = (zzte) zzjjoVarZzR72;
            Intrinsics.checkNotNullParameter(zzjnkVar, "<this>");
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(value122, "value");
            builder.zzb(key, value122);
            str2 = str;
            bundle2 = bundle;
            it2 = it;
        }
        zzjjo zzjjoVarZzR8 = builder.zzR();
        Intrinsics.checkNotNullExpressionValue(zzjjoVarZzR8, "build(...)");
        return (zzvh) zzjjoVarZzR8;
    }
}
