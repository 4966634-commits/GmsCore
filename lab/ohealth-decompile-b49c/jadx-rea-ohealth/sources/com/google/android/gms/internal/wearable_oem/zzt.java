package com.google.android.gms.internal.wearable_oem;

import androidx.annotation.VisibleForTesting;
import com.google.android.gms.wearable.Asset;
import com.google.android.gms.wearable.DataMap;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.TreeSet;

@VisibleForTesting
/* loaded from: classes3.dex */
public final class zzt {
    public static zzs zza(DataMap dataMap) {
        ArrayList arrayList = new ArrayList();
        zzu zzuVarZzd = zzad.zzd();
        TreeSet treeSet = new TreeSet(dataMap.keySet());
        ArrayList arrayList2 = new ArrayList();
        Iterator it = treeSet.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            Object obj = dataMap.get(str);
            zzv zzvVarZzc = zzac.zzc();
            zzvVarZzc.zza(str);
            zzvVarZzc.zzb(zzc(arrayList, obj));
            arrayList2.add((zzac) zzvVarZzc.zzv());
        }
        zzuVarZzd.zza(arrayList2);
        return new zzs((zzad) zzuVarZzd.zzv(), arrayList);
    }

    public static DataMap zzb(zzs zzsVar) {
        DataMap dataMap = new DataMap();
        for (zzac zzacVar : zzsVar.zza.zza()) {
            zzd(zzsVar.zzb, dataMap, zzacVar.zza(), zzacVar.zzb());
        }
        return dataMap;
    }

    /* JADX WARN: Removed duplicated region for block: B:79:0x01b9 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:83:0x01b3 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static zzab zzc(List list, Object obj) {
        zzw zzwVarZzb = zzab.zzb();
        zzwVarZzb.zzb(1);
        if (obj == null) {
            zzwVarZzb.zzb(14);
            return (zzab) zzwVarZzb.zzv();
        }
        zzz zzzVarZzp = zzaa.zzp();
        if (obj instanceof String) {
            zzwVarZzb.zzb(2);
            zzzVarZzp.zzb((String) obj);
        } else if (obj instanceof Integer) {
            zzwVarZzb.zzb(6);
            zzzVarZzp.zzf(((Integer) obj).intValue());
        } else if (obj instanceof Long) {
            zzwVarZzb.zzb(5);
            zzzVarZzp.zze(((Long) obj).longValue());
        } else if (obj instanceof Double) {
            zzwVarZzb.zzb(3);
            zzzVarZzp.zzc(((Double) obj).doubleValue());
        } else if (obj instanceof Float) {
            zzwVarZzb.zzb(4);
            zzzVarZzp.zzd(((Float) obj).floatValue());
        } else if (obj instanceof Boolean) {
            zzwVarZzb.zzb(8);
            zzzVarZzp.zzh(((Boolean) obj).booleanValue());
        } else if (obj instanceof Byte) {
            zzwVarZzb.zzb(7);
            zzzVarZzp.zzg(((Byte) obj).byteValue());
        } else {
            int i = 0;
            if (obj instanceof byte[]) {
                zzwVarZzb.zzb(1);
                byte[] bArr = (byte[]) obj;
                zzzVarZzp.zza(zzbu.zzi(bArr, 0, bArr.length));
            } else if (obj instanceof String[]) {
                zzwVarZzb.zzb(11);
                zzzVarZzp.zzk(Arrays.asList((String[]) obj));
            } else if (obj instanceof long[]) {
                zzwVarZzb.zzb(12);
                zzzVarZzp.zzl(zzbf.zza((long[]) obj));
            } else if (obj instanceof float[]) {
                zzwVarZzb.zzb(15);
                zzzVarZzp.zzm(zzbc.zza((float[]) obj));
            } else if (obj instanceof Asset) {
                zzwVarZzb.zzb(13);
                list.add((Asset) obj);
                zzzVarZzp.zzn(list.size() - 1);
            } else if (obj instanceof DataMap) {
                zzwVarZzb.zzb(9);
                DataMap dataMap = (DataMap) obj;
                TreeSet treeSet = new TreeSet(dataMap.keySet());
                zzac[] zzacVarArr = new zzac[treeSet.size()];
                Iterator it = treeSet.iterator();
                while (it.hasNext()) {
                    String str = (String) it.next();
                    zzv zzvVarZzc = zzac.zzc();
                    zzvVarZzc.zza(str);
                    zzvVarZzc.zzb(zzc(list, dataMap.get(str)));
                    zzacVarArr[i] = (zzac) zzvVarZzc.zzv();
                    i++;
                }
                zzzVarZzp.zzi(Arrays.asList(zzacVarArr));
            } else {
                if (!(obj instanceof ArrayList)) {
                    throw new RuntimeException("newFieldValueFromValue: unexpected value ".concat(obj.getClass().getSimpleName()));
                }
                zzwVarZzb.zzb(10);
                ArrayList arrayList = (ArrayList) obj;
                int size = arrayList.size();
                Object obj2 = null;
                int iZzf = 14;
                while (i < size) {
                    Object obj3 = arrayList.get(i);
                    zzab zzabVarZzc = zzc(list, obj3);
                    if (zzabVarZzc.zzf() != 14 && zzabVarZzc.zzf() != 2 && zzabVarZzc.zzf() != 6 && zzabVarZzc.zzf() != 9) {
                        throw new IllegalArgumentException("The only ArrayList element types supported by DataBundleUtil are String, Integer, Bundle, and null, but this ArrayList contains a ".concat(String.valueOf(obj3.getClass())));
                    }
                    if (iZzf != 14) {
                        if (zzabVarZzc.zzf() == iZzf) {
                            String strValueOf = String.valueOf(obj2.getClass());
                            String strValueOf2 = String.valueOf(obj3.getClass());
                            StringBuilder sb = new StringBuilder(strValueOf.length() + 80 + strValueOf2.length());
                            sb.append("ArrayList elements must all be of the sameclass, but this one contains a ");
                            sb.append(strValueOf);
                            sb.append(" and a ");
                            sb.append(strValueOf2);
                            throw new IllegalArgumentException(sb.toString());
                        }
                    } else if (zzabVarZzc.zzf() != 14) {
                        iZzf = zzabVarZzc.zzf();
                        obj2 = obj3;
                    } else {
                        iZzf = 14;
                        if (zzabVarZzc.zzf() == iZzf) {
                        }
                    }
                    zzzVarZzp.zzj(zzabVarZzc);
                    i++;
                }
            }
        }
        zzwVarZzb.zza(zzzVarZzp);
        return (zzab) zzwVarZzb.zzv();
    }

    private static void zzd(List list, DataMap dataMap, String str, zzab zzabVar) {
        int iZzf = zzabVar.zzf();
        if (iZzf == 14) {
            dataMap.putString(str, null);
            return;
        }
        zzaa zzaaVarZza = zzabVar.zza();
        if (iZzf == 1) {
            dataMap.putByteArray(str, zzaaVarZza.zza().zzj());
            return;
        }
        int i = 0;
        if (iZzf == 11) {
            dataMap.putStringArray(str, (String[]) zzaaVarZza.zzl().toArray(new String[0]));
            return;
        }
        if (iZzf == 12) {
            Object[] array = zzaaVarZza.zzm().toArray();
            int length = array.length;
            long[] jArr = new long[length];
            while (i < length) {
                Object obj = array[i];
                obj.getClass();
                jArr[i] = ((Number) obj).longValue();
                i++;
            }
            dataMap.putLongArray(str, jArr);
            return;
        }
        if (iZzf == 15) {
            Object[] array2 = zzaaVarZza.zzn().toArray();
            int length2 = array2.length;
            float[] fArr = new float[length2];
            while (i < length2) {
                Object obj2 = array2[i];
                obj2.getClass();
                fArr[i] = ((Number) obj2).floatValue();
                i++;
            }
            dataMap.putFloatArray(str, fArr);
            return;
        }
        if (iZzf == 2) {
            dataMap.putString(str, zzaaVarZza.zzb());
            return;
        }
        if (iZzf == 3) {
            dataMap.putDouble(str, zzaaVarZza.zzc());
            return;
        }
        if (iZzf == 4) {
            dataMap.putFloat(str, zzaaVarZza.zzd());
            return;
        }
        if (iZzf == 5) {
            dataMap.putLong(str, zzaaVarZza.zze());
            return;
        }
        if (iZzf == 6) {
            dataMap.putInt(str, zzaaVarZza.zzf());
            return;
        }
        if (iZzf == 7) {
            dataMap.putByte(str, (byte) zzaaVarZza.zzg());
            return;
        }
        if (iZzf == 8) {
            dataMap.putBoolean(str, zzaaVarZza.zzh());
            return;
        }
        if (iZzf == 13) {
            dataMap.putAsset(str, (Asset) list.get((int) zzaaVarZza.zzo()));
            return;
        }
        if (iZzf == 9) {
            DataMap dataMap2 = new DataMap();
            for (zzac zzacVar : zzaaVarZza.zzi()) {
                try {
                    zzd(list, dataMap2, zzacVar.zza(), zzacVar.zzb());
                } catch (RuntimeException e) {
                    throw new RuntimeException("DataBundle parse error for: ".concat(String.valueOf(str)), e);
                }
            }
            dataMap.putDataMap(str, dataMap2);
            return;
        }
        if (iZzf != 10) {
            throw new RuntimeException("populateBundle: unexpected type ".concat(Integer.toString(iZzf)));
        }
        do {
            int iZzf2 = 14;
            for (zzab zzabVar2 : zzaaVarZza.zzj()) {
                if (iZzf2 != 14) {
                    if (zzabVar2.zzf() != iZzf2) {
                        String string = Integer.toString(iZzf2);
                        String string2 = Integer.toString(zzabVar2.zzf());
                        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 99 + string.length() + 5 + string2.length());
                        sb.append("The ArrayList elements should all be the same type, but ArrayList with key ");
                        sb.append(str);
                        sb.append(" contains items of type ");
                        sb.append(string);
                        sb.append(" and ");
                        sb.append(string2);
                        throw new IllegalArgumentException(sb.toString());
                    }
                } else if (zzabVar2.zzf() == 9 || zzabVar2.zzf() == 2 || zzabVar2.zzf() == 6) {
                    iZzf2 = zzabVar2.zzf();
                }
            }
            ArrayList<Integer> arrayList = new ArrayList<>(zzaaVarZza.zzk());
            for (zzab zzabVar3 : zzaaVarZza.zzj()) {
                if (zzabVar3.zzf() == 14) {
                    arrayList.add(null);
                } else if (iZzf2 == 9) {
                    DataMap dataMap3 = new DataMap();
                    for (zzac zzacVar2 : zzabVar3.zza().zzi()) {
                        zzd(list, dataMap3, zzacVar2.zza(), zzacVar2.zzb());
                    }
                    arrayList.add(dataMap3);
                } else if (iZzf2 == 2) {
                    arrayList.add(zzabVar3.zza().zzb());
                } else {
                    if (iZzf2 != 6) {
                        throw new IllegalArgumentException("Unexpected typeOfArrayList: ".concat(Integer.toString(iZzf2)));
                    }
                    arrayList.add(Integer.valueOf(zzabVar3.zza().zzf()));
                }
            }
            if (iZzf2 == 14) {
                dataMap.putStringArrayList(str, arrayList);
                return;
            }
            if (iZzf2 == 9) {
                dataMap.putDataMapArrayList(str, arrayList);
                return;
            } else if (iZzf2 == 2) {
                dataMap.putStringArrayList(str, arrayList);
                return;
            } else {
                if (iZzf2 != 6) {
                    throw new IllegalStateException("Unexpected typeOfArrayList: ".concat(Integer.toString(iZzf2)));
                }
                dataMap.putIntegerArrayList(str, arrayList);
                return;
            }
        } while (zzabVar2.zzf() == 14);
        String string3 = Integer.toString(zzabVar2.zzf());
        StringBuilder sb2 = new StringBuilder(string3.length() + 37 + String.valueOf(str).length());
        sb2.append("Unexpected TypedValue type: ");
        sb2.append(string3);
        sb2.append(" for key ");
        sb2.append(str);
        throw new IllegalArgumentException(sb2.toString());
    }
}
