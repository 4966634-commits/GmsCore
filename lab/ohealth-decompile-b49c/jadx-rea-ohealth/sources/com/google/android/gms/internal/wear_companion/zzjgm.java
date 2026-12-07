package com.google.android.gms.internal.wear_companion;

import java.io.IOException;
import java.sql.Date;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.TimeZone;

/* loaded from: classes3.dex */
final class zzjgm extends zzjbm {
    static final zzjbn zza = new zzjgl();
    private final DateFormat zzb = new SimpleDateFormat("MMM d, yyyy");

    private zzjgm() {
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjbm
    public final /* synthetic */ void zzb(zzjgy zzjgyVar, Object obj) throws IOException {
        String str;
        Date date = (Date) obj;
        if (date == null) {
            zzjgyVar.zzs();
            return;
        }
        synchronized (this) {
            str = this.zzb.format((java.util.Date) date);
        }
        zzjgyVar.zzm(str);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjbm
    /* renamed from: zzc, reason: merged with bridge method [inline-methods] */
    public final Date zza(zzjgw zzjgwVar) throws IOException {
        Date date;
        if (zzjgwVar.zzu() == zzjgx.zzi) {
            zzjgwVar.zzl();
            return null;
        }
        String strZzj = zzjgwVar.zzj();
        synchronized (this) {
            DateFormat dateFormat = this.zzb;
            TimeZone timeZone = dateFormat.getTimeZone();
            try {
                try {
                    date = new Date(dateFormat.parse(strZzj).getTime());
                } catch (ParseException e) {
                    String strZzs = zzjgwVar.zzs();
                    StringBuilder sb = new StringBuilder(String.valueOf(strZzj).length() + 39 + strZzs.length());
                    sb.append("Failed parsing '");
                    sb.append(strZzj);
                    sb.append("' as SQL Date; at path ");
                    sb.append(strZzs);
                    throw new zzjba(sb.toString(), e);
                }
            } finally {
                this.zzb.setTimeZone(timeZone);
            }
        }
        return date;
    }

    public /* synthetic */ zzjgm(byte[] bArr) {
    }
}
