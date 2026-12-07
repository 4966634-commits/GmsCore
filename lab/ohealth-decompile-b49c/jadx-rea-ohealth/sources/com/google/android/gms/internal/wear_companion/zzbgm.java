package com.google.android.gms.internal.wear_companion;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.Objects;

/* loaded from: classes3.dex */
final class zzbgm extends zzbcs {
    final /* synthetic */ zzbgn zza;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzbgm(zzbgn zzbgnVar, String str) {
        super("KeyHashFileTracer.initialiseKeyHashPairs");
        Objects.requireNonNull(zzbgnVar);
        this.zza = zzbgnVar;
    }

    @Override // java.lang.Runnable
    public final void run() throws IOException {
        zzbgn zzbgnVar = this.zza;
        zzbgnVar.zze();
        File[] fileArrListFiles = zzbgnVar.zzh().listFiles();
        if (fileArrListFiles == null) {
            zzbgx.zzc("KeyHashFileTracer", "Empty list of files.");
            return;
        }
        zzbgnVar.zzg().clear();
        for (File file : fileArrListFiles) {
            if (file.isFile()) {
                try {
                    BufferedReader bufferedReader = new BufferedReader(new FileReader(file));
                    while (true) {
                        try {
                            String line = bufferedReader.readLine();
                            if (line == null) {
                                break;
                            }
                            String strTrim = line.trim();
                            if (!strTrim.isEmpty()) {
                                String[] strArrSplit = strTrim.split(":", 2);
                                if (strArrSplit.length == 2) {
                                    zzbgnVar.zzg().put(strArrSplit[0].trim(), strArrSplit[1].trim().replace("\\n", "\n").replace("\\r", "\r").replace("\\\\", "\\"));
                                } else {
                                    String name = file.getName();
                                    StringBuilder sb = new StringBuilder(String.valueOf(name).length() + 37 + strTrim.length() + 1);
                                    sb.append("Invalid line format in file: ");
                                    sb.append(name);
                                    sb.append(" (Line: ");
                                    sb.append(strTrim);
                                    sb.append(")");
                                    zzbgx.zze("KeyHashFileTracer", sb.toString());
                                }
                            }
                        } catch (Throwable th) {
                            try {
                                bufferedReader.close();
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                            }
                            throw th;
                        }
                    }
                    bufferedReader.close();
                } catch (IOException unused) {
                    zzbgx.zzf("KeyHashFileTracer", "Error reading file: ".concat(String.valueOf(file.getName())));
                }
            }
        }
    }
}
