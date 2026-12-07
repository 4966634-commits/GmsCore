package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import java.io.IOException;
import java.io.OutputStream;
import java.util.Iterator;
import kotlin.coroutines.Continuation;
import kotlin.text.StringsKt;
import kotlinx.coroutines.JobKt;

/* loaded from: classes3.dex */
public final class zzbsm implements com.google.android.libraries.wear.companion.accounts.internal.zzt {
    public static final zzbsl zza = new zzbsl(null);
    private static final String zzb;

    static {
        String strZzb = zzbne.zzb("StreamWriter");
        zzbni.zzb(strZzb);
        zzb = strZzb;
    }

    @Override // com.google.android.libraries.wear.companion.accounts.internal.zzt
    public final Object zza(byte[] bArr, OutputStream outputStream, Continuation continuation) throws IOException {
        String str = zzb;
        if (zzbne.zza() ? Log.isLoggable(str, 3) : Log.isLoggable(str, 4)) {
            Iterator<String> it = StringsKt.chunked("write", 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.d(str, it.next());
            }
        }
        try {
            if (zzbne.zza() ? Log.isLoggable(str, 3) : Log.isLoggable(str, 4)) {
                int length = bArr.length;
                StringBuilder sb = new StringBuilder(String.valueOf(length).length() + 18);
                sb.append("writing, length = ");
                sb.append(length);
                Iterator<String> it2 = StringsKt.chunked(sb.toString(), 4064 - str.length()).iterator();
                while (it2.hasNext()) {
                    Log.d(str, it2.next());
                }
            }
            outputStream.write(bArr);
            outputStream.flush();
            if (zzbne.zza() ? Log.isLoggable(str, 3) : Log.isLoggable(str, 4)) {
                int length2 = bArr.length;
                StringBuilder sb2 = new StringBuilder(String.valueOf(length2).length() + 17);
                sb2.append("finished, length ");
                sb2.append(length2);
                Iterator<String> it3 = StringsKt.chunked(sb2.toString(), 4064 - str.length()).iterator();
                while (it3.hasNext()) {
                    Log.d(str, it3.next());
                }
            }
            return com.google.android.libraries.wear.companion.accounts.internal.zzr.zza;
        } catch (IOException e) {
            if (!JobKt.isActive(continuation.getContext())) {
                return new com.google.android.libraries.wear.companion.accounts.internal.zzq(com.google.android.libraries.wear.companion.accounts.internal.zzl.zza);
            }
            String str2 = zzb;
            if (Log.isLoggable(str2, 6)) {
                Iterator<String> it4 = StringsKt.chunked("exception while writing", 4064 - str2.length()).iterator();
                while (it4.hasNext()) {
                    Log.e(str2, it4.next(), e);
                }
            }
            return new com.google.android.libraries.wear.companion.accounts.internal.zzq(com.google.android.libraries.wear.companion.accounts.internal.zzl.zzb);
        }
    }
}
