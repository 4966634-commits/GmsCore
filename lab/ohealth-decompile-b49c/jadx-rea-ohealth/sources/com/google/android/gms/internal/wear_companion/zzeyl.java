package com.google.android.gms.internal.wear_companion;

import android.content.Context;
import android.util.Log;
import androidx.annotation.VisibleForTesting;
import com.oplus.aiunit.vision.axa;
import com.oplus.aiunit.vision.dwa;
import com.oplus.aiunit.vision.m43;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.function.Consumer;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* loaded from: classes3.dex */
public final class zzeyl implements zzdbl {
    private final Context zza;
    private final axa zzb;
    private final zzbgf zzc;

    public zzeyl(Context context, axa backgroundExecutor, zzbgf crossStackLogger) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(backgroundExecutor, "backgroundExecutor");
        Intrinsics.checkNotNullParameter(crossStackLogger, "crossStackLogger");
        this.zza = context;
        this.zzb = backgroundExecutor;
        this.zzc = crossStackLogger;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void zzd(zzeyl zzeylVar, final zzbnc zzbncVar) {
        try {
            zzbncVar.print("Notification Debug Logs \n");
            zzbncVar.zzb(zzbncVar.zza() + 1);
            try {
                zzeylVar.zzb("log_files", zzbncVar);
                Optional optionalZzf = zzeylVar.zzc.zzf();
                final Function1 function1 = new Function1() { // from class: com.google.android.gms.internal.wear_companion.zzeyh
                    @Override // kotlin.jvm.functions.Function1
                    public final /* synthetic */ Object invoke(Object obj) {
                        List list = (List) obj;
                        Intrinsics.checkNotNullParameter(list, "list");
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            zzbncVar.println((String) it.next());
                        }
                        return Unit.INSTANCE;
                    }
                };
                optionalZzf.ifPresent(new Consumer() { // from class: com.google.android.gms.internal.wear_companion.zzeyi
                    @Override // java.util.function.Consumer
                    public final /* synthetic */ void accept(Object obj) {
                        function1.invoke(obj);
                    }
                });
                zzbncVar.zzb(zzbncVar.zza() - 1);
                zzbncVar.print("Notification Debug Logs End\n");
                zzbncVar.print("Notification KeyHash Pairs \n");
                zzbncVar.zzb(zzbncVar.zza() + 1);
                try {
                    zzeylVar.zzb("key_hashes", zzbncVar);
                    zzbncVar.zzb(zzbncVar.zza() - 1);
                    zzbncVar.print("Notification KeyHash End\n");
                } finally {
                }
            } finally {
            }
        } catch (IOException e) {
            String str = zzeym.zza;
            if (Log.isLoggable(str, 6)) {
                Iterator<String> it = StringsKt.chunked("Exception occurred while dumping the n10n debug logs to the bugreport.", 4064 - str.length()).iterator();
                while (it.hasNext()) {
                    Log.e(str, it.next(), e);
                }
            }
        }
    }

    @Override // com.google.android.gms.internal.wear_companion.zzdbl
    public final void zza(final zzbnc writer) throws ExecutionException, InterruptedException, TimeoutException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        writer.println("NotificationCrossStackLogs");
        try {
            final Runnable runnable = new Runnable() { // from class: com.google.android.gms.internal.wear_companion.zzeyk
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    zzeyl.zzd(this.zza, writer);
                }
            };
            dwa dwaVarSubmit = this.zzb.submit(new Callable() { // from class: com.google.android.gms.internal.wear_companion.zzeyj
                @Override // java.util.concurrent.Callable
                public final /* synthetic */ Object call() {
                    runnable.run();
                    return null;
                }
            });
            Intrinsics.checkNotNullExpressionValue(dwaVarSubmit, "submit(...)");
            dwaVarSubmit.get(5L, TimeUnit.SECONDS);
        } catch (Exception e) {
            String str = zzeym.zza;
            if (Log.isLoggable(str, 6)) {
                Iterator<String> it = StringsKt.chunked("Failed to extract n10n cross stack logs.", 4064 - str.length()).iterator();
                while (it.hasNext()) {
                    Log.e(str, it.next(), e);
                }
            }
        }
    }

    @VisibleForTesting
    public final void zzb(String fileSubDir, zzbnc ipw) throws IOException {
        Intrinsics.checkNotNullParameter(fileSubDir, "fileSubDir");
        Intrinsics.checkNotNullParameter(ipw, "ipw");
        zzbgw zzbgwVar = new zzbgw(this.zza, "cross_stack_logs/notification/".concat(fileSubDir));
        File[] fileArrListFiles = zzbgwVar.zza().listFiles();
        if (fileArrListFiles != null) {
            Iterator it = ArrayIteratorKt.iterator(fileArrListFiles);
            while (it.hasNext()) {
                Object next = it.next();
                Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                m43.b(new FileReader(new File(zzbgwVar.zza(), ((File) next).getName())), ipw);
            }
        }
    }
}
