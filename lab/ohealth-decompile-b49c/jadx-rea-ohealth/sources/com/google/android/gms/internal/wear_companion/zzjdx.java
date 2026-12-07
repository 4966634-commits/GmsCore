package com.google.android.gms.internal.wear_companion;

import com.heytap.accessory.constant.FastPairConstants;
import java.io.IOException;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.ParsePosition;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.TimeZone;

/* loaded from: classes3.dex */
public final class zzjdx extends zzjbm {
    public static final zzjbn zza = new zzjdu();
    private final zzjdw zzb;
    private final List zzc;

    public /* synthetic */ zzjdx(zzjdw zzjdwVar, int i, int i2, byte[] bArr) {
        ArrayList arrayList = new ArrayList();
        this.zzc = arrayList;
        Objects.requireNonNull(zzjdwVar);
        this.zzb = zzjdwVar;
        Locale locale = Locale.US;
        arrayList.add(DateFormat.getDateTimeInstance(2, 2, locale));
        if (!Locale.getDefault().equals(locale)) {
            arrayList.add(DateFormat.getDateTimeInstance(2, 2));
        }
        if (zzjcr.zza()) {
            arrayList.add(new SimpleDateFormat("MMM d, yyyy h:mm:ss a", locale));
        }
    }

    private final Date zzc(zzjgw zzjgwVar) throws IOException {
        List<DateFormat> list = this.zzc;
        String strZzj = zzjgwVar.zzj();
        synchronized (list) {
            try {
                for (DateFormat dateFormat : list) {
                    TimeZone timeZone = dateFormat.getTimeZone();
                    try {
                        try {
                            return dateFormat.parse(strZzj);
                        } finally {
                            dateFormat.setTimeZone(timeZone);
                        }
                    } catch (ParseException unused) {
                        dateFormat.setTimeZone(timeZone);
                    }
                }
                try {
                    return zzjgg.zza(strZzj, new ParsePosition(0));
                } catch (ParseException e) {
                    throw new zzjba(zzjep.zzd(FastPairConstants.MESSAGE_TYPE_NETWORK_CONNECT_SEEKER, strZzj, zzjgwVar, "Failed parsing '", "' as Date; at path "), e);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final String toString() {
        DateFormat dateFormat = (DateFormat) this.zzc.get(0);
        if (dateFormat instanceof SimpleDateFormat) {
            String pattern = ((SimpleDateFormat) dateFormat).toPattern();
            StringBuilder sb = new StringBuilder(String.valueOf(pattern).length() + 24);
            sb.append("DefaultDateTypeAdapter(");
            sb.append(pattern);
            sb.append(")");
            return sb.toString();
        }
        String simpleName = dateFormat.getClass().getSimpleName();
        StringBuilder sb2 = new StringBuilder(simpleName.length() + 24);
        sb2.append("DefaultDateTypeAdapter(");
        sb2.append(simpleName);
        sb2.append(")");
        return sb2.toString();
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjbm
    public final /* synthetic */ Object zza(zzjgw zzjgwVar) throws IOException {
        if (zzjgwVar.zzu() == zzjgx.zzi) {
            zzjgwVar.zzl();
            return null;
        }
        return this.zzb.zza(zzc(zzjgwVar));
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjbm
    public final /* synthetic */ void zzb(zzjgy zzjgyVar, Object obj) throws IOException {
        String str;
        Date date = (Date) obj;
        if (date == null) {
            zzjgyVar.zzs();
            return;
        }
        List list = this.zzc;
        DateFormat dateFormat = (DateFormat) list.get(0);
        synchronized (list) {
            str = dateFormat.format(date);
        }
        zzjgyVar.zzm(str);
    }

    public /* synthetic */ zzjdx(zzjdw zzjdwVar, String str, byte[] bArr) {
        ArrayList arrayList = new ArrayList();
        this.zzc = arrayList;
        Objects.requireNonNull(zzjdwVar);
        this.zzb = zzjdwVar;
        Locale locale = Locale.US;
        arrayList.add(new SimpleDateFormat(str, locale));
        if (Locale.getDefault().equals(locale)) {
            return;
        }
        arrayList.add(new SimpleDateFormat(str));
    }
}
