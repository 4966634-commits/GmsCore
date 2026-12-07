package com.google.android.gms.internal.wear_companion;

import java.io.IOException;
import java.util.Calendar;
import java.util.GregorianCalendar;

/* loaded from: classes3.dex */
final class zzjfp extends zzjbm {
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0070  */
    @Override // com.google.android.gms.internal.wear_companion.zzjbm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final /* synthetic */ Object zza(zzjgw zzjgwVar) throws IOException, NumberFormatException {
        char c;
        if (zzjgwVar.zzu() == zzjgx.zzi) {
            zzjgwVar.zzl();
            return null;
        }
        zzjgwVar.zze();
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        while (zzjgwVar.zzu() != zzjgx.zzd) {
            String strZzi = zzjgwVar.zzi();
            int iZzo = zzjgwVar.zzo();
            switch (strZzi.hashCode()) {
                case -1181204563:
                    if (!strZzi.equals("dayOfMonth")) {
                        c = 65535;
                        break;
                    } else {
                        c = 2;
                        break;
                    }
                case -1074026988:
                    if (strZzi.equals("minute")) {
                        c = 4;
                        break;
                    }
                    break;
                case -906279820:
                    if (strZzi.equals("second")) {
                        c = 5;
                        break;
                    }
                    break;
                case 3704893:
                    if (strZzi.equals("year")) {
                        c = 0;
                        break;
                    }
                    break;
                case 104080000:
                    if (strZzi.equals("month")) {
                        c = 1;
                        break;
                    }
                    break;
                case 985252545:
                    if (strZzi.equals("hourOfDay")) {
                        c = 3;
                        break;
                    }
                    break;
            }
            if (c == 0) {
                i = iZzo;
            } else if (c == 1) {
                i2 = iZzo;
            } else if (c == 2) {
                i3 = iZzo;
            } else if (c == 3) {
                i4 = iZzo;
            } else if (c == 4) {
                i5 = iZzo;
            } else if (c == 5) {
                i6 = iZzo;
            }
        }
        zzjgwVar.zzf();
        return new GregorianCalendar(i, i2, i3, i4, i5, i6);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjbm
    public final /* synthetic */ void zzb(zzjgy zzjgyVar, Object obj) throws IOException {
        if (((Calendar) obj) == null) {
            zzjgyVar.zzs();
            return;
        }
        zzjgyVar.zzj();
        zzjgyVar.zzl("year");
        zzjgyVar.zzq(r4.get(1));
        zzjgyVar.zzl("month");
        zzjgyVar.zzq(r4.get(2));
        zzjgyVar.zzl("dayOfMonth");
        zzjgyVar.zzq(r4.get(5));
        zzjgyVar.zzl("hourOfDay");
        zzjgyVar.zzq(r4.get(11));
        zzjgyVar.zzl("minute");
        zzjgyVar.zzq(r4.get(12));
        zzjgyVar.zzl("second");
        zzjgyVar.zzq(r4.get(13));
        zzjgyVar.zzk();
    }
}
