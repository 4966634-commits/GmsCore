package com.google.android.gms.internal.wear_companion;

import com.heytap.health.watch.commonnotification.NTFCmdId;
import java.io.EOFException;
import java.io.IOException;
import java.io.Reader;
import java.io.StringReader;
import java.io.Writer;
import java.lang.reflect.Type;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicLongArray;

/* loaded from: classes3.dex */
public final class zzjal {
    final List zze;
    final zzjcm zzf;
    final zzjac zzg;
    final Map zzh;
    final boolean zzi;
    final zzjad zzj;
    final String zzk;
    final List zzl;
    final List zzm;
    final zzjbk zzn;
    final zzjbk zzo;
    final List zzp;
    final int zzr;
    private final ThreadLocal zzs;
    private final ConcurrentMap zzt;
    private final zzjck zzu;
    private final zzjeb zzv;
    static final zzjad zza = zzjad.zza;
    static final zzjac zzb = zzjab.IDENTITY;
    static final zzjbk zzc = zzjbj.DOUBLE;
    static final zzjbk zzd = zzjbj.LAZILY_PARSED_NUMBER;
    private static final Class zzw = zzjlg.class;
    public static final zzjbh zzq = zzjak.zza;

    /* JADX WARN: Illegal instructions before constructor call */
    public zzjal() {
        zzjcm zzjcmVar = zzjcm.zza;
        zzjac zzjacVar = zzb;
        Map map = Collections.EMPTY_MAP;
        zzjad zzjadVar = zza;
        int i = zzjbb.zza;
        List list = Collections.EMPTY_LIST;
        this(zzjcmVar, zzjacVar, map, false, false, false, true, zzjadVar, null, false, true, i, null, 2, 2, list, list, list, zzc, zzd, list);
    }

    public static void zza(double d) {
        if (Double.isNaN(d) || Double.isInfinite(d)) {
            StringBuilder sb = new StringBuilder(String.valueOf(d).length() + NTFCmdId.CID_NTF_SYNC_NEED_ICON_VALUE);
            sb.append(d);
            sb.append(" is not a valid double value as per JSON specification. To override this behavior, use GsonBuilder.serializeSpecialFloatingPointValues() method.");
            throw new IllegalArgumentException(sb.toString());
        }
    }

    public static /* synthetic */ int zzk(Class cls) {
        Class cls2 = zzw;
        return (cls2 == null || !cls2.isAssignableFrom(cls)) ? zzjbg.zzb : zzjbg.zza;
    }

    public final String toString() {
        zzjck zzjckVar = this.zzu;
        String strValueOf = String.valueOf(this.zze);
        String string = zzjckVar.toString();
        StringBuilder sb = new StringBuilder(strValueOf.length() + 50 + string.length() + 1);
        sb.append("{serializeNulls:false,factories:");
        sb.append(strValueOf);
        sb.append(",instanceCreators:");
        sb.append(string);
        sb.append("}");
        return sb.toString();
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0050, code lost:
    
        r4.zzc(r6);
        r1.put(r9, r6);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final zzjbm zzb(zzjgu zzjguVar) {
        boolean z;
        Objects.requireNonNull(zzjguVar, "type must not be null");
        zzjbm zzjbmVar = (zzjbm) this.zzt.get(zzjguVar);
        if (zzjbmVar != null) {
            return zzjbmVar;
        }
        ThreadLocal threadLocal = this.zzs;
        Map map = (Map) threadLocal.get();
        boolean z2 = false;
        if (map == null) {
            map = new HashMap();
            threadLocal.set(map);
            z = true;
        } else {
            zzjbm zzjbmVar2 = (zzjbm) map.get(zzjguVar);
            if (zzjbmVar2 != null) {
                return zzjbmVar2;
            }
            z = false;
        }
        try {
            zzjaj zzjajVar = new zzjaj();
            map.put(zzjguVar, zzjajVar);
            Iterator it = this.zze.iterator();
            zzjbm zzjbmVarZza = null;
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                zzjbmVarZza = ((zzjbn) it.next()).zza(this, zzjguVar);
                if (zzjbmVarZza != null) {
                    break;
                }
            }
            if (z) {
                this.zzs.remove();
                z2 = true;
            }
            if (zzjbmVarZza == null) {
                throw new IllegalArgumentException("GSON (2.13.2) cannot handle ".concat(String.valueOf(zzjguVar)));
            }
            if (z2) {
                this.zzt.putAll(map);
            }
            return zzjbmVarZza;
        } catch (Throwable th) {
            if (z) {
                this.zzs.remove();
            }
            throw th;
        }
    }

    public final zzjbm zzc(zzjbn zzjbnVar, zzjgu zzjguVar) {
        Objects.requireNonNull(zzjbnVar, "skipPast must not be null");
        Objects.requireNonNull(zzjguVar, "type must not be null");
        zzjeb zzjebVar = this.zzv;
        if (true == zzjebVar.zzc(zzjguVar, zzjbnVar)) {
            zzjbnVar = zzjebVar;
        }
        boolean z = false;
        for (zzjbn zzjbnVar2 : this.zze) {
            if (z) {
                zzjbm zzjbmVarZza = zzjbnVar2.zza(this, zzjguVar);
                if (zzjbmVarZza != null) {
                    return zzjbmVarZza;
                }
            } else if (zzjbnVar2 == zzjbnVar) {
                z = true;
            }
        }
        if (z) {
            throw new IllegalArgumentException("GSON cannot serialize or deserialize ".concat(String.valueOf(zzjguVar)));
        }
        return zzb(zzjguVar);
    }

    public final String zzd(Object obj) throws zzjas {
        StringBuilder sb;
        if (obj == null) {
            zzjat zzjatVar = zzjat.zza;
            sb = new StringBuilder();
            try {
                zzf(zzjatVar, zzg(zzjdk.zzb(sb)));
            } catch (IOException e) {
                throw new zzjas(e);
            }
        } else {
            sb = new StringBuilder();
            try {
                zze(obj, obj.getClass(), zzg(zzjdk.zzb(sb)));
            } catch (IOException e2) {
                throw new zzjas(e2);
            }
        }
        return sb.toString();
    }

    public final void zze(Object obj, Type type, zzjgy zzjgyVar) throws zzjas {
        zzjbm zzjbmVarZzb = zzb(zzjgu.zzc(type));
        zzjbi zzjbiVarZzc = zzjgyVar.zzc();
        if (zzjgyVar.zzc() == zzjbi.LEGACY_STRICT) {
            zzjgyVar.zzb(zzjbi.LENIENT);
        }
        boolean zZze = zzjgyVar.zze();
        boolean zZzg = zzjgyVar.zzg();
        zzjgyVar.zzd(this.zzi);
        zzjgyVar.zzf(false);
        try {
            try {
                zzjbmVarZzb.zzb(zzjgyVar, obj);
            } catch (IOException e) {
                throw new zzjas(e);
            } catch (AssertionError e2) {
                String message = e2.getMessage();
                StringBuilder sb = new StringBuilder(String.valueOf(message).length() + 30);
                sb.append("AssertionError (GSON 2.13.2): ");
                sb.append(message);
                throw new AssertionError(sb.toString(), e2);
            }
        } finally {
            zzjgyVar.zzb(zzjbiVarZzc);
            zzjgyVar.zzd(zZze);
            zzjgyVar.zzf(zZzg);
        }
    }

    public final void zzf(zzjar zzjarVar, zzjgy zzjgyVar) throws zzjas {
        zzjbi zzjbiVarZzc = zzjgyVar.zzc();
        boolean zZze = zzjgyVar.zze();
        boolean zZzg = zzjgyVar.zzg();
        zzjgyVar.zzd(this.zzi);
        zzjgyVar.zzf(false);
        if (zzjgyVar.zzc() == zzjbi.LEGACY_STRICT) {
            zzjgyVar.zzb(zzjbi.LENIENT);
        }
        try {
            try {
                zzjgf.zzV.zzb(zzjgyVar, zzjarVar);
            } catch (IOException e) {
                throw new zzjas(e);
            } catch (AssertionError e2) {
                String message = e2.getMessage();
                StringBuilder sb = new StringBuilder(String.valueOf(message).length() + 30);
                sb.append("AssertionError (GSON 2.13.2): ");
                sb.append(message);
                throw new AssertionError(sb.toString(), e2);
            }
        } finally {
            zzjgyVar.zzb(zzjbiVarZzc);
            zzjgyVar.zzd(zZze);
            zzjgyVar.zzf(zZzg);
        }
    }

    public final zzjgy zzg(Writer writer) throws IOException {
        zzjgy zzjgyVar = new zzjgy(writer);
        zzjgyVar.zza(this.zzj);
        zzjgyVar.zzd(this.zzi);
        zzjgyVar.zzb(zzjbi.LEGACY_STRICT);
        zzjgyVar.zzf(false);
        return zzjgyVar;
    }

    public final zzjgw zzh(Reader reader) {
        zzjgw zzjgwVar = new zzjgw(reader);
        zzjgwVar.zza(zzjbi.LEGACY_STRICT);
        return zzjgwVar;
    }

    public final Object zzi(String str, zzjgu zzjguVar) throws zzjas, zzjba {
        if (str == null) {
            return null;
        }
        zzjgw zzjgwVarZzh = zzh(new StringReader(str));
        Object objZzj = zzj(zzjgwVarZzh, zzjguVar);
        if (objZzj != null) {
            try {
                if (zzjgwVarZzh.zzu() != zzjgx.zzj) {
                    throw new zzjba("JSON document was not fully consumed.");
                }
            } catch (zzjgz e) {
                throw new zzjba(e);
            } catch (IOException e2) {
                throw new zzjas(e2);
            }
        }
        return objZzj;
    }

    public final Object zzj(zzjgw zzjgwVar, zzjgu zzjguVar) throws zzjas, zzjba {
        boolean z;
        zzjbi zzjbiVarZzb = zzjgwVar.zzb();
        if (zzjgwVar.zzb() == zzjbi.LEGACY_STRICT) {
            zzjgwVar.zza(zzjbi.LENIENT);
        }
        try {
            try {
                try {
                    try {
                        try {
                            zzjgwVar.zzu();
                            z = false;
                        } catch (IOException e) {
                            throw new zzjba(e);
                        }
                    } catch (IllegalStateException e2) {
                        throw new zzjba(e2);
                    }
                } catch (AssertionError e3) {
                    String message = e3.getMessage();
                    StringBuilder sb = new StringBuilder(String.valueOf(message).length() + 30);
                    sb.append("AssertionError (GSON 2.13.2): ");
                    sb.append(message);
                    throw new AssertionError(sb.toString(), e3);
                }
            } finally {
                zzjgwVar.zza(zzjbiVarZzb);
            }
        } catch (EOFException e4) {
            e = e4;
            z = true;
        }
        try {
            zzjbm zzjbmVarZzb = zzb(zzjguVar);
            Object objZza = zzjbmVarZzb.zza(zzjgwVar);
            Class clsZza = zzjguVar.zza();
            if (clsZza == Integer.TYPE) {
                clsZza = Integer.class;
            } else if (clsZza == Float.TYPE) {
                clsZza = Float.class;
            } else if (clsZza == Byte.TYPE) {
                clsZza = Byte.class;
            } else if (clsZza == Double.TYPE) {
                clsZza = Double.class;
            } else if (clsZza == Long.TYPE) {
                clsZza = Long.class;
            } else if (clsZza == Character.TYPE) {
                clsZza = Character.class;
            } else if (clsZza == Boolean.TYPE) {
                clsZza = Boolean.class;
            } else if (clsZza == Short.TYPE) {
                clsZza = Short.class;
            } else if (clsZza == Void.TYPE) {
                clsZza = Void.class;
            }
            if (objZza != null && !clsZza.isInstance(objZza)) {
                String string = zzjbmVarZzb.toString();
                String strValueOf = String.valueOf(zzjguVar.zza());
                String strValueOf2 = String.valueOf(objZza.getClass());
                StringBuilder sb2 = new StringBuilder(string.length() + 47 + strValueOf.length() + 21 + strValueOf2.length() + 61);
                sb2.append("Type adapter '");
                sb2.append(string);
                sb2.append("' returned wrong type; requested ");
                sb2.append(strValueOf);
                sb2.append(" but got instance of ");
                sb2.append(strValueOf2);
                sb2.append("\nVerify that the adapter was registered for the correct type.");
                throw new ClassCastException(sb2.toString());
            }
            return objZza;
        } catch (EOFException e5) {
            e = e5;
            if (!z) {
                throw new zzjba(e);
            }
            zzjgwVar.zza(zzjbiVarZzb);
            return null;
        }
    }

    public zzjal(zzjcm zzjcmVar, zzjac zzjacVar, Map map, boolean z, boolean z2, boolean z3, boolean z4, zzjad zzjadVar, zzjbi zzjbiVar, boolean z5, boolean z6, int i, String str, int i2, int i3, List list, List list2, List list3, zzjbk zzjbkVar, zzjbk zzjbkVar2, List list4) {
        this.zzs = new ThreadLocal();
        this.zzt = new ConcurrentHashMap();
        this.zzf = zzjcmVar;
        this.zzg = zzjacVar;
        this.zzh = map;
        zzjck zzjckVar = new zzjck(map, true, list4);
        this.zzu = zzjckVar;
        this.zzi = z4;
        this.zzj = zzjadVar;
        this.zzr = i;
        this.zzk = str;
        this.zzl = list;
        this.zzm = list2;
        this.zzn = zzjbkVar;
        this.zzo = zzjbkVar2;
        this.zzp = list4;
        ArrayList arrayList = new ArrayList();
        arrayList.add(zzjgf.zzW);
        arrayList.add(zzjel.zzc(zzjbkVar));
        arrayList.add(zzjcmVar);
        arrayList.addAll(list3);
        arrayList.add(zzjgf.zzC);
        arrayList.add(zzjgf.zzm);
        arrayList.add(zzjgf.zzg);
        arrayList.add(zzjgf.zzi);
        arrayList.add(zzjgf.zzk);
        zzjbm zzjagVar = i == zzjbb.zza ? zzjgf.zzt : new zzjag();
        arrayList.add(zzjgf.zzb(Long.TYPE, Long.class, zzjagVar));
        arrayList.add(zzjgf.zzb(Double.TYPE, Double.class, new zzjae(this)));
        arrayList.add(zzjgf.zzb(Float.TYPE, Float.class, new zzjaf(this)));
        arrayList.add(zzjei.zzc(zzjbkVar2));
        arrayList.add(zzjgf.zzo);
        arrayList.add(zzjgf.zzq);
        arrayList.add(zzjgf.zza(AtomicLong.class, new zzjah(zzjagVar).zze()));
        arrayList.add(zzjgf.zza(AtomicLongArray.class, new zzjai(zzjagVar).zze()));
        arrayList.add(zzjgf.zzs);
        arrayList.add(zzjgf.zzx);
        arrayList.add(zzjgf.zzE);
        arrayList.add(zzjgf.zzG);
        arrayList.add(zzjgf.zza(BigDecimal.class, zzjgf.zzz));
        arrayList.add(zzjgf.zza(BigInteger.class, zzjgf.zzA));
        arrayList.add(zzjgf.zza(zzjct.class, zzjgf.zzB));
        arrayList.add(zzjgf.zzI);
        arrayList.add(zzjgf.zzK);
        arrayList.add(zzjgf.zzO);
        arrayList.add(zzjgf.zzQ);
        arrayList.add(zzjgf.zzU);
        arrayList.add(zzjgf.zzM);
        arrayList.add(zzjgf.zzd);
        arrayList.add(zzjdx.zza);
        arrayList.add(zzjgf.zzS);
        if (zzjgt.zza) {
            arrayList.add(zzjgt.zze);
            arrayList.add(zzjgt.zzd);
            arrayList.add(zzjgt.zzf);
        }
        arrayList.add(zzjdr.zza);
        arrayList.add(zzjgf.zzb);
        arrayList.add(new zzjdt(zzjckVar));
        arrayList.add(new zzjef(zzjckVar, false));
        zzjeb zzjebVar = new zzjeb(zzjckVar);
        this.zzv = zzjebVar;
        arrayList.add(zzjebVar);
        arrayList.add(zzjgf.zzX);
        arrayList.add(new zzjet(zzjckVar, zzjacVar, zzjcmVar, zzjebVar, list4));
        this.zze = Collections.unmodifiableList(arrayList);
    }
}
