package com.google.android.gms.internal.wear_companion;

import java.io.IOException;
import java.sql.Time;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.TimeZone;

/* loaded from: classes3.dex */
final class zzjgo extends zzjbm {
    static final zzjbn zza = new zzjgn();
    private final DateFormat zzb = new SimpleDateFormat("hh:mm:ss a");

    private zzjgo() {
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjbm
    public final /* synthetic */ void zzb(zzjgy zzjgyVar, Object obj) throws IOException {
        String str;
        Time time = (Time) obj;
        if (time == null) {
            zzjgyVar.zzs();
            return;
        }
        synchronized (this) {
            str = this.zzb.format((Date) time);
        }
        zzjgyVar.zzm(str);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjbm
    /* renamed from: zzc, reason: merged with bridge method [inline-methods] */
    public final Time zza(zzjgw zzjgwVar) throws IOException {
        Time time;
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
                    time = new Time(dateFormat.parse(strZzj).getTime());
                } catch (ParseException e) {
                    String strZzs = zzjgwVar.zzs();
                    StringBuilder sb = new StringBuilder(String.valueOf(strZzj).length() + 39 + strZzs.length());
                    sb.append("Failed parsing '");
                    sb.append(strZzj);
                    sb.append("' as SQL Time; at path ");
                    sb.append(strZzs);
                    throw new zzjba(sb.toString(), e);
                }
            } finally {
                this.zzb.setTimeZone(timeZone);
            }
        }
        return time;
    }

    public /* synthetic */ zzjgo(byte[] bArr) {
    }
}
