package com.google.android.gms.internal.wear_companion;

import android.content.Context;
import com.google.common.hash.Hashing;
import com.oplus.aiunit.vision.axa;
import com.oplus.aiunit.vision.zo8;
import java.io.File;
import java.nio.charset.StandardCharsets;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;

/* loaded from: classes3.dex */
public final class zzbgn {
    private static final SimpleDateFormat zza = new SimpleDateFormat("yyyy-MM-dd", Locale.US);
    private static final zo8 zzb = Hashing.a();
    private final HashMap zzc = new HashMap();
    private final axa zzd;
    private final Context zze;
    private volatile File zzf;
    private volatile String zzg;
    private final String zzh;
    private volatile File zzi;

    public zzbgn(String str, axa axaVar, Context context) {
        this.zzh = str;
        this.zzd = axaVar;
        this.zze = context;
    }

    public static String zzb(String str) {
        return zzb.hashString(str, StandardCharsets.UTF_8).toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: zzj, reason: merged with bridge method [inline-methods] */
    public final void zzd() {
        File[] fileArrListFiles = this.zzf.listFiles();
        Date date = new Date();
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        calendar.add(5, -5);
        Date time = calendar.getTime();
        if (fileArrListFiles != null) {
            for (File file : fileArrListFiles) {
                try {
                    if (zza.parse(file.getName()).before(time) && !file.delete()) {
                        String absolutePath = file.getAbsolutePath();
                        StringBuilder sb = new StringBuilder(String.valueOf(absolutePath).length() + 23);
                        sb.append("Failed to delete file: ");
                        sb.append(absolutePath);
                        zzbgx.zze("KeyHashFileTracer", sb.toString());
                    }
                } catch (ParseException unused) {
                    zzbgx.zze("KeyHashFileTracer", "Skipping file with incorrect date format: ".concat(String.valueOf(file.getName())));
                }
            }
        }
        zzc();
    }

    public final void zza(String str) {
        this.zzd.execute(new zzbgl(this, "KeyHashFileTracer.addKeyHashPair", str));
    }

    public final void zzc() {
        this.zzd.execute(new zzbgm(this, "KeyHashFileTracer.initialiseKeyHashPairs"));
    }

    public final /* synthetic */ void zze() {
        if (this.zzi == null) {
            this.zzi = zzbgk.zza(this.zze, this.zzh);
        }
        this.zzf = new File(this.zzi, "key_hashes");
        this.zzg = this.zzf.getPath();
        this.zzf.mkdirs();
    }

    public final /* synthetic */ String zzf() {
        return zza.format(new Date());
    }

    public final /* synthetic */ HashMap zzg() {
        return this.zzc;
    }

    public final /* synthetic */ File zzh() {
        return this.zzf;
    }

    public final /* synthetic */ String zzi() {
        return this.zzg;
    }
}
