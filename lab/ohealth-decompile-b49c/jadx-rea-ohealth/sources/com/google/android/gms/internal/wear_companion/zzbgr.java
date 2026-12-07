package com.google.android.gms.internal.wear_companion;

import android.content.Context;
import androidx.media3.extractor.AacUtil;
import com.oplus.aiunit.vision.axa;
import java.io.File;
import java.util.List;
import java.util.logging.FileHandler;

/* loaded from: classes3.dex */
public final class zzbgr {
    private final String zza;
    private final String zzb = "lib_v1.0_log";
    private final axa zzc;
    private final Context zzd;
    private volatile File zze;

    public zzbgr(Context context, String str, String str2, int i, int i2, axa axaVar) {
        this.zzd = context;
        this.zza = str;
        this.zzc = axaVar;
    }

    private final File zzc() {
        if (this.zze == null) {
            this.zze = zzbgk.zza(this.zzd, this.zza);
        }
        return this.zze;
    }

    public final void zza(List list) {
        this.zzc.execute(new zzbgp(this, "LogFileHandler.writeToFile", list));
    }

    public final /* synthetic */ FileHandler zzb() throws SecurityException {
        File file = new File(zzc(), "log_files");
        File fileZzc = zzc();
        if (!fileZzc.exists() && !fileZzc.mkdirs()) {
            zzbgx.zze("LogFileHandler", "Error occurred while creating the logging directory");
            return null;
        }
        if (!file.exists() && !file.mkdirs()) {
            zzbgx.zze("LogFileHandler", "Error occurred while creating the sub directory for logging");
            return null;
        }
        FileHandler fileHandler = new FileHandler(new File(file, this.zzb).getAbsolutePath(), AacUtil.AAC_XHE_MAX_RATE_BYTES_PER_SECOND, 5, true);
        fileHandler.setFormatter(new zzbgq(null));
        return fileHandler;
    }
}
