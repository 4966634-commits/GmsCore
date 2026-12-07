package com.google.android.gms.internal.wear_companion;

import com.oplus.aiunit.vision.ytq;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.HashMap;
import java.util.Objects;

/* loaded from: classes3.dex */
final class zzbgl extends zzbcs {
    final /* synthetic */ String zza;
    final /* synthetic */ zzbgn zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzbgl(zzbgn zzbgnVar, String str, String str2) {
        super("KeyHashFileTracer.addKeyHashPair");
        this.zza = str2;
        Objects.requireNonNull(zzbgnVar);
        this.zzb = zzbgnVar;
    }

    @Override // java.lang.Runnable
    public final void run() throws IOException {
        zzbgn zzbgnVar = this.zzb;
        zzbgnVar.zze();
        HashMap mapZzg = zzbgnVar.zzg();
        String str = this.zza;
        String strZzb = zzbgn.zzb(str);
        if ((mapZzg.containsKey(strZzb) && Objects.equals(zzbgnVar.zzg().get(strZzb), str)) || ytq.a(str) || str.isEmpty()) {
            return;
        }
        String str2 = String.format("%s : %s", strZzb, str.replace("\\", "\\\\").replace("\n", "\\n").replace("\r", "\\r"));
        try {
            BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(new File(zzbgnVar.zzi(), zzbgnVar.zzf()), true));
            try {
                bufferedWriter.write(str2);
                bufferedWriter.newLine();
                zzbgnVar.zzg().put(strZzb, str);
                bufferedWriter.close();
            } finally {
            }
        } catch (IOException e) {
            zzbgx.zzf("KeyHashFileTracer", "Error occurred while adding key hash pair to the file".concat(String.valueOf(e.getMessage())));
        }
        this.zzb.zzd();
    }
}
