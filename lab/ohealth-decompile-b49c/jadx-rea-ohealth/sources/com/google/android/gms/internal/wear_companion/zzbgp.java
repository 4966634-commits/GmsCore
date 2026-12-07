package com.google.android.gms.internal.wear_companion;

import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.logging.FileHandler;
import java.util.logging.Level;
import java.util.logging.LogRecord;

/* loaded from: classes3.dex */
final class zzbgp extends zzbcs {
    final /* synthetic */ List zza;
    final /* synthetic */ zzbgr zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzbgp(zzbgr zzbgrVar, String str, List list) {
        super("LogFileHandler.writeToFile");
        this.zza = list;
        Objects.requireNonNull(zzbgrVar);
        this.zzb = zzbgrVar;
    }

    @Override // java.lang.Runnable
    public final void run() throws SecurityException {
        FileHandler fileHandlerZzb = null;
        try {
            try {
                fileHandlerZzb = this.zzb.zzb();
                if (fileHandlerZzb != null) {
                    Iterator it = this.zza.iterator();
                    while (it.hasNext()) {
                        fileHandlerZzb.publish(new LogRecord(Level.INFO, ((zzbgs) it.next()).zza()));
                    }
                }
            } catch (IOException e) {
                zzbgx.zzg("LogFileHandler", e, "Failed to write log to files.");
            }
        } finally {
            if (fileHandlerZzb != null) {
                fileHandlerZzb.close();
            }
        }
    }
}
