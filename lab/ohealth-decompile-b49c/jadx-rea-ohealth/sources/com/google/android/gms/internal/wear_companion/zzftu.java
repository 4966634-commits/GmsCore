package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import java.util.concurrent.CancellationException;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.CoroutineContext;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CompletableJob;
import kotlinx.coroutines.CoroutineExceptionHandler;
import kotlinx.coroutines.ExceptionsKt;
import kotlinx.coroutines.Job;

/* loaded from: classes3.dex */
public final class zzftu extends AbstractCoroutineContextElement implements CoroutineExceptionHandler {
    final /* synthetic */ zzftv zza;
    final /* synthetic */ CompletableJob zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzftu(CoroutineExceptionHandler.Companion companion, zzftv zzftvVar, CompletableJob completableJob) {
        super(companion);
        this.zza = zzftvVar;
        this.zzb = completableJob;
    }

    @Override // kotlinx.coroutines.CoroutineExceptionHandler
    public final void handleException(CoroutineContext coroutineContext, Throwable th) {
        zzftv zzftvVar = this.zza;
        synchronized (zzftvVar.zzk) {
            try {
                CompletableJob completableJob = this.zzb;
                if (completableJob.isCompleted()) {
                    String[] strArr = zzftv.zzm;
                    if (Log.isLoggable(strArr[0], 4)) {
                        for (String str : StringsKt.chunked("Proxy job failed, but it has already completed.", (4063 - strArr[1].length()) - strArr[0].length())) {
                            String str2 = strArr[1];
                            Log.i(strArr[0], zzfsh.zzc(String.valueOf(str2).length(), true, str, " ", str2), th);
                        }
                    }
                } else {
                    if (zzftvVar.zzf.zzb()) {
                        String[] strArr2 = zzftv.zzm;
                        if (Log.isLoggable(strArr2[0], 6)) {
                            for (String str3 : StringsKt.chunked("Proxy job failed too many times. Stopping...", (4063 - strArr2[1].length()) - strArr2[0].length())) {
                                String str4 = strArr2[1];
                                Log.e(strArr2[0], zzfsh.zzc(String.valueOf(str4).length(), true, str3, " ", str4), th);
                            }
                        }
                        zzftvVar.zzn(zzftp.zzc);
                        Job job = zzftvVar.zzj;
                        if (job != null) {
                            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
                        }
                        Job.DefaultImpls.cancel$default((Job) completableJob, (CancellationException) null, 1, (Object) null);
                        zzftv.zzk(zzftvVar, zzftvVar.zzg.zza());
                        zzftvVar.zzg.zzc();
                    } else {
                        int i = zzftq.zza[zzftvVar.zzl.ordinal()];
                        if (i == 1 || i == 2) {
                            String[] strArr3 = zzftv.zzm;
                            if (Log.isLoggable(strArr3[0], 5)) {
                                for (String str5 : StringsKt.chunked("Proxy job failed. Already stopping.", (4063 - strArr3[1].length()) - strArr3[0].length())) {
                                    String str6 = strArr3[1];
                                    Log.w(strArr3[0], zzfsh.zzc(String.valueOf(str6).length(), true, str5, " ", str6), th);
                                }
                            }
                        } else {
                            if (i != 3 && i != 4) {
                                throw new NoWhenBranchMatchedException();
                            }
                            String[] strArr4 = zzftv.zzm;
                            if (Log.isLoggable(strArr4[0], 5)) {
                                for (String str7 : StringsKt.chunked("Proxy job failed. Restarting...", (4063 - strArr4[1].length()) - strArr4[0].length())) {
                                    String str8 = strArr4[1];
                                    Log.w(strArr4[0], zzfsh.zzc(String.valueOf(str8).length(), true, str7, " ", str8), th);
                                }
                            }
                            zzftvVar.zzn(zzftp.zzd);
                        }
                    }
                    completableJob.cancel(ExceptionsKt.CancellationException("Failed", th));
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
