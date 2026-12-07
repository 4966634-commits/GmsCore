package com.google.android.gms.internal.wear_companion;

import java.io.Serializable;
import java.util.AbstractMap;
import java.util.Comparator;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* loaded from: classes3.dex */
public final class zzjdb extends AbstractMap implements Serializable {
    private static final Comparator zze = new zzjcu();
    zzjda zza;
    int zzb;
    int zzc;
    final zzjda zzd;
    private final Comparator zzf;
    private final boolean zzg;
    private zzjcw zzh;
    private zzjcy zzi;

    public zzjdb() {
        this(zze, true);
    }

    private final void zzf(zzjda zzjdaVar, zzjda zzjdaVar2) {
        zzjda zzjdaVar3 = zzjdaVar.zza;
        zzjdaVar.zza = null;
        if (zzjdaVar2 != null) {
            zzjdaVar2.zza = zzjdaVar3;
        }
        if (zzjdaVar3 == null) {
            this.zza = zzjdaVar2;
        } else if (zzjdaVar3.zzb == zzjdaVar) {
            zzjdaVar3.zzb = zzjdaVar2;
        } else {
            zzjdaVar3.zzc = zzjdaVar2;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x0084 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0084 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0080 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0080 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void zzg(zzjda zzjdaVar, boolean z) {
        while (zzjdaVar != null) {
            zzjda zzjdaVar2 = zzjdaVar.zzb;
            zzjda zzjdaVar3 = zzjdaVar.zzc;
            boolean z2 = false;
            int i = zzjdaVar2 != null ? zzjdaVar2.zzi : 0;
            int i2 = zzjdaVar3 != null ? zzjdaVar3.zzi : 0;
            int i3 = i - i2;
            boolean z3 = true;
            if (i3 == -2) {
                zzjda zzjdaVar4 = zzjdaVar3.zzb;
                zzjda zzjdaVar5 = zzjdaVar3.zzc;
                int i4 = (zzjdaVar4 != null ? zzjdaVar4.zzi : 0) - (zzjdaVar5 != null ? zzjdaVar5.zzi : 0);
                if (i4 != -1) {
                    if (i4 == 0) {
                        if (!z) {
                        }
                        if (z3) {
                            return;
                        }
                    } else {
                        z3 = z;
                    }
                    zzi(zzjdaVar3);
                    zzh(zzjdaVar);
                    if (z3) {
                    }
                } else {
                    z2 = z;
                }
                zzh(zzjdaVar);
                z3 = z2;
                if (z3) {
                }
            } else if (i3 == 2) {
                zzjda zzjdaVar6 = zzjdaVar2.zzb;
                zzjda zzjdaVar7 = zzjdaVar2.zzc;
                int i5 = (zzjdaVar6 != null ? zzjdaVar6.zzi : 0) - (zzjdaVar7 != null ? zzjdaVar7.zzi : 0);
                if (i5 != 1) {
                    if (i5 == 0) {
                        if (!z) {
                        }
                        if (z3) {
                            return;
                        }
                    } else {
                        z3 = z;
                    }
                    zzh(zzjdaVar2);
                    zzi(zzjdaVar);
                    if (z3) {
                    }
                } else {
                    z2 = z;
                }
                zzi(zzjdaVar);
                z3 = z2;
                if (z3) {
                }
            } else if (i3 == 0) {
                zzjdaVar.zzi = i + 1;
                if (z) {
                    return;
                }
            } else {
                zzjdaVar.zzi = Math.max(i, i2) + 1;
                if (!z) {
                    return;
                }
            }
            zzjdaVar = zzjdaVar.zza;
        }
    }

    private final void zzh(zzjda zzjdaVar) {
        zzjda zzjdaVar2 = zzjdaVar.zzb;
        zzjda zzjdaVar3 = zzjdaVar.zzc;
        zzjda zzjdaVar4 = zzjdaVar3.zzb;
        zzjda zzjdaVar5 = zzjdaVar3.zzc;
        zzjdaVar.zzc = zzjdaVar4;
        if (zzjdaVar4 != null) {
            zzjdaVar4.zza = zzjdaVar;
        }
        zzf(zzjdaVar, zzjdaVar3);
        zzjdaVar3.zzb = zzjdaVar;
        zzjdaVar.zza = zzjdaVar3;
        int iMax = Math.max(zzjdaVar2 != null ? zzjdaVar2.zzi : 0, zzjdaVar4 != null ? zzjdaVar4.zzi : 0) + 1;
        zzjdaVar.zzi = iMax;
        zzjdaVar3.zzi = Math.max(iMax, zzjdaVar5 != null ? zzjdaVar5.zzi : 0) + 1;
    }

    private final void zzi(zzjda zzjdaVar) {
        zzjda zzjdaVar2 = zzjdaVar.zzb;
        zzjda zzjdaVar3 = zzjdaVar.zzc;
        zzjda zzjdaVar4 = zzjdaVar2.zzb;
        zzjda zzjdaVar5 = zzjdaVar2.zzc;
        zzjdaVar.zzb = zzjdaVar5;
        if (zzjdaVar5 != null) {
            zzjdaVar5.zza = zzjdaVar;
        }
        zzf(zzjdaVar, zzjdaVar2);
        zzjdaVar2.zzc = zzjdaVar;
        zzjdaVar.zza = zzjdaVar2;
        int iMax = Math.max(zzjdaVar3 != null ? zzjdaVar3.zzi : 0, zzjdaVar5 != null ? zzjdaVar5.zzi : 0) + 1;
        zzjdaVar.zzi = iMax;
        zzjdaVar2.zzi = Math.max(iMax, zzjdaVar4 != null ? zzjdaVar4.zzi : 0) + 1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        this.zza = null;
        this.zzb = 0;
        this.zzc++;
        zzjda zzjdaVar = this.zzd;
        zzjdaVar.zze = zzjdaVar;
        zzjdaVar.zzd = zzjdaVar;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        return zzb(obj) != null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        zzjcw zzjcwVar = this.zzh;
        if (zzjcwVar != null) {
            return zzjcwVar;
        }
        zzjcw zzjcwVar2 = new zzjcw(this);
        this.zzh = zzjcwVar2;
        return zzjcwVar2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        zzjda zzjdaVarZzb = zzb(obj);
        if (zzjdaVarZzb != null) {
            return zzjdaVarZzb.zzh;
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set keySet() {
        zzjcy zzjcyVar = this.zzi;
        if (zzjcyVar != null) {
            return zzjcyVar;
        }
        zzjcy zzjcyVar2 = new zzjcy(this);
        this.zzi = zzjcyVar2;
        return zzjcyVar2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object put(Object obj, Object obj2) {
        if (obj == null) {
            throw new NullPointerException("key == null");
        }
        if (obj2 == null && !this.zzg) {
            throw new NullPointerException("value == null");
        }
        zzjda zzjdaVarZza = zza(obj, true);
        Object obj3 = zzjdaVarZza.zzh;
        zzjdaVarZza.zzh = obj2;
        return obj3;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        zzjda zzjdaVarZze = zze(obj);
        if (zzjdaVarZze != null) {
            return zzjdaVarZze.zzh;
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return this.zzb;
    }

    public final zzjda zza(Object obj, boolean z) {
        int iCompareTo;
        zzjda zzjdaVar;
        Comparator comparator = this.zzf;
        zzjda zzjdaVar2 = this.zza;
        if (zzjdaVar2 != null) {
            Comparable comparable = comparator == zze ? (Comparable) obj : null;
            while (true) {
                iCompareTo = comparable != null ? comparable.compareTo(zzjdaVar2.zzf) : comparator.compare(obj, zzjdaVar2.zzf);
                if (iCompareTo == 0) {
                    return zzjdaVar2;
                }
                zzjda zzjdaVar3 = iCompareTo < 0 ? zzjdaVar2.zzb : zzjdaVar2.zzc;
                if (zzjdaVar3 == null) {
                    break;
                }
                zzjdaVar2 = zzjdaVar3;
            }
        } else {
            iCompareTo = 0;
        }
        int i = iCompareTo;
        if (!z) {
            return null;
        }
        zzjda zzjdaVar4 = this.zzd;
        if (zzjdaVar2 != null) {
            zzjda zzjdaVar5 = zzjdaVar2;
            zzjdaVar = new zzjda(this.zzg, zzjdaVar5, obj, zzjdaVar4, zzjdaVar4.zze);
            if (i < 0) {
                zzjdaVar5.zzb = zzjdaVar;
            } else {
                zzjdaVar5.zzc = zzjdaVar;
            }
            zzg(zzjdaVar5, true);
        } else {
            if (comparator == zze && !(obj instanceof Comparable)) {
                throw new ClassCastException(obj.getClass().getName().concat(" is not Comparable"));
            }
            zzjdaVar = new zzjda(this.zzg, null, obj, zzjdaVar4, zzjdaVar4.zze);
            this.zza = zzjdaVar;
        }
        this.zzb++;
        this.zzc++;
        return zzjdaVar;
    }

    public final zzjda zzb(Object obj) {
        if (obj != null) {
            try {
                return zza(obj, false);
            } catch (ClassCastException unused) {
            }
        }
        return null;
    }

    public final zzjda zzc(Map.Entry entry) {
        zzjda zzjdaVarZzb = zzb(entry.getKey());
        if (zzjdaVarZzb == null || !Objects.equals(zzjdaVarZzb.zzh, entry.getValue())) {
            return null;
        }
        return zzjdaVarZzb;
    }

    public final void zzd(zzjda zzjdaVar, boolean z) {
        zzjda zzjdaVar2;
        zzjda zzjdaVar3;
        int i;
        if (z) {
            zzjda zzjdaVar4 = zzjdaVar.zze;
            zzjdaVar4.zzd = zzjdaVar.zzd;
            zzjdaVar.zzd.zze = zzjdaVar4;
        }
        zzjda zzjdaVar5 = zzjdaVar.zzb;
        zzjda zzjdaVar6 = zzjdaVar.zzc;
        zzjda zzjdaVar7 = zzjdaVar.zza;
        int i2 = 0;
        if (zzjdaVar5 == null || zzjdaVar6 == null) {
            if (zzjdaVar5 != null) {
                zzf(zzjdaVar, zzjdaVar5);
                zzjdaVar.zzb = null;
            } else if (zzjdaVar6 != null) {
                zzf(zzjdaVar, zzjdaVar6);
                zzjdaVar.zzc = null;
            } else {
                zzf(zzjdaVar, null);
            }
            zzg(zzjdaVar7, false);
            this.zzb--;
            this.zzc++;
            return;
        }
        if (zzjdaVar5.zzi > zzjdaVar6.zzi) {
            do {
                zzjdaVar3 = zzjdaVar5;
                zzjdaVar5 = zzjdaVar5.zzc;
            } while (zzjdaVar5 != null);
        } else {
            do {
                zzjdaVar2 = zzjdaVar6;
                zzjdaVar6 = zzjdaVar6.zzb;
            } while (zzjdaVar6 != null);
            zzjdaVar3 = zzjdaVar2;
        }
        zzd(zzjdaVar3, false);
        zzjda zzjdaVar8 = zzjdaVar.zzb;
        if (zzjdaVar8 != null) {
            i = zzjdaVar8.zzi;
            zzjdaVar3.zzb = zzjdaVar8;
            zzjdaVar8.zza = zzjdaVar3;
            zzjdaVar.zzb = null;
        } else {
            i = 0;
        }
        zzjda zzjdaVar9 = zzjdaVar.zzc;
        if (zzjdaVar9 != null) {
            i2 = zzjdaVar9.zzi;
            zzjdaVar3.zzc = zzjdaVar9;
            zzjdaVar9.zza = zzjdaVar3;
            zzjdaVar.zzc = null;
        }
        zzjdaVar3.zzi = Math.max(i, i2) + 1;
        zzf(zzjdaVar, zzjdaVar3);
    }

    public final zzjda zze(Object obj) {
        zzjda zzjdaVarZzb = zzb(obj);
        if (zzjdaVarZzb != null) {
            zzd(zzjdaVarZzb, true);
        }
        return zzjdaVarZzb;
    }

    public zzjdb(Comparator comparator, boolean z) {
        this.zzb = 0;
        this.zzc = 0;
        this.zzf = comparator;
        this.zzg = z;
        this.zzd = new zzjda(z);
    }

    public zzjdb(boolean z) {
        this(zze, false);
    }
}
