package com.google.android.gms.internal.wear_companion;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.util.Log;
import com.google.android.libraries.wear.common.result.Result;
import com.google.android.libraries.wear.common.result.SuccessOrFailure;
import com.google.android.libraries.wear.common.stream.ValueStream;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes3.dex */
public final class zzidf implements zzibs {
    public static final zzicw zzb = new zzicw(null);
    private static final zzcox zzu = new zzicv();
    private final zzidl zzc;
    private final zzidk zzd;
    private final zziba zze;
    private final zzidi zzf;
    private final com.google.android.libraries.wear.companion.watchfaces.database.zza zzg;
    private final zzbgf zzh;
    private zziby zzi;
    private final String[] zzj;
    private final CoroutineScope zzk;
    private final CoroutineScope zzl;
    private final zzbpg zzm;
    private zzaso zzn;
    private int zzo;
    private final AtomicInteger zzp;
    private String zzq;
    private String zzr;
    private String zzs;
    private final ValueStream zzt;

    public zzidf(zzidl userStyleSchemaParser, zzidk complicationStatesParser, zziba channelController, CoroutineDispatcher mainDispatcher, CoroutineDispatcher backgroundDispatcher, zzidi stateHolder, com.google.android.libraries.wear.companion.watchfaces.database.zza styleSchemaDao, zzbgf crossStackLogger) {
        Intrinsics.checkNotNullParameter(userStyleSchemaParser, "userStyleSchemaParser");
        Intrinsics.checkNotNullParameter(complicationStatesParser, "complicationStatesParser");
        Intrinsics.checkNotNullParameter(channelController, "channelController");
        Intrinsics.checkNotNullParameter(mainDispatcher, "mainDispatcher");
        Intrinsics.checkNotNullParameter(backgroundDispatcher, "backgroundDispatcher");
        Intrinsics.checkNotNullParameter(stateHolder, "stateHolder");
        Intrinsics.checkNotNullParameter(styleSchemaDao, "styleSchemaDao");
        Intrinsics.checkNotNullParameter(crossStackLogger, "crossStackLogger");
        this.zzc = userStyleSchemaParser;
        this.zzd = complicationStatesParser;
        this.zze = channelController;
        this.zzf = stateHolder;
        this.zzg = styleSchemaDao;
        this.zzh = crossStackLogger;
        zzibv zzibvVar = zzibv.zza;
        this.zzi = zzibvVar;
        zzbnf zzbnfVar = zzbng.zza;
        StringBuilder sb = new StringBuilder(String.valueOf(zzibvVar).length() + 2);
        sb.append("[");
        sb.append(zzibvVar);
        sb.append("]");
        this.zzj = zzbnfVar.zza("WatchFaceEditorControl", sb.toString());
        CoroutineScope CoroutineScope = CoroutineScopeKt.CoroutineScope(backgroundDispatcher);
        this.zzk = CoroutineScope;
        CoroutineScope CoroutineScope2 = CoroutineScopeKt.CoroutineScope(mainDispatcher);
        this.zzl = CoroutineScope2;
        zzbpg zzbpgVar = new zzbpg(null);
        this.zzm = zzbpgVar;
        this.zzn = zzaso.SCREENSHOT_COMPRESSION_TYPE_WEBP_LOSSY;
        this.zzo = 100;
        this.zzp = new AtomicInteger(0);
        FlowKt.launchIn(FlowKt.onEach(channelController.zzb(), new zzicr(this, null)), CoroutineScope);
        FlowKt.launchIn(FlowKt.onEach(channelController.zzc(), new zzics(this, null)), CoroutineScope2);
        FlowKt.launchIn(FlowKt.onEach(channelController.zza(), new zzict(this, null)), CoroutineScope2);
        FlowKt.launchIn(FlowKt.onEach(stateHolder.zza(), new zzicu(this, null)), CoroutineScope2);
        this.zzt = zzbpgVar.zzc();
    }

    private final Object zzv(Continuation continuation) {
        Object objZzb = this.zzf.zzb(zzibw.zza, continuation);
        return objZzb == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objZzb : Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00d4, code lost:
    
        if (r15.zzb(r2, r0) == r1) goto L56;
     */
    /* JADX WARN: Removed duplicated region for block: B:24:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzw(zzash zzashVar, Continuation continuation) {
        zzicx zzicxVar;
        zzasm zzasmVar;
        if (continuation instanceof zzicx) {
            zzicxVar = (zzicx) continuation;
            int i = zzicxVar.zzc;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzicxVar.zzc = i - Integer.MIN_VALUE;
            } else {
                zzicxVar = new zzicx(this, continuation);
            }
        }
        Object objZzf = zzicxVar.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzicxVar.zzc;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objZzf);
            zzidi zzidiVar = this.zzf;
            zzibx zzibxVar = zzibx.zza;
            zzicxVar.zzd = zzashVar;
            zzicxVar.zzc = 1;
            if (zzidiVar.zzb(zzibxVar, zzicxVar) != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i2 == 1) {
            zzashVar = zzicxVar.zzd;
            ResultKt.throwOnFailure(objZzf);
        } else {
            if (i2 != 2) {
                if (i2 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                zzashVar = zzicxVar.zzd;
                ResultKt.throwOnFailure(objZzf);
                zzbgf zzbgfVar = this.zzh;
                zzifh zzifhVar = zzifh.zzr;
                String str = this.zzs;
                StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                String str2 = String.format("favoriteId=%s,error=SessionEndedStatus.NO_RESPONSE_FROM_CHANNEL", Arrays.copyOf(new Object[]{Boxing.boxInt(zzashVar.zza().zza().zza().zzc())}, 1));
                Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
                zzbgfVar.zza(zzifhVar, str, str2);
                return zzibc.zza;
            }
            zzashVar = zzicxVar.zzd;
            ResultKt.throwOnFailure(objZzf);
            zzasmVar = (zzasm) objZzf;
            if (zzasmVar == null) {
                zzaqw zzaqwVarZzb = zzasmVar.zzd().zzb();
                Intrinsics.checkNotNullExpressionValue(zzaqwVarZzb, "getStatusCode(...)");
                String[] strArr = this.zzj;
                String str3 = strArr[0];
                if (zzbne.zza() ? Log.isLoggable(str3, 3) : Log.isLoggable(str3, 4)) {
                    for (String str4 : StringsKt.chunked("Received end session response: ".concat(zzfrt.zza(zzaqwVarZzb)), (4063 - strArr[1].length()) - strArr[0].length())) {
                        String str5 = strArr[1];
                        StringBuilder sb = new StringBuilder(String.valueOf(str5).length() + 1 + String.valueOf(str4).length());
                        sb.append(str5);
                        sb.append(" ");
                        sb.append(str4);
                        Log.d(strArr[0], sb.toString());
                    }
                }
                if (zzaqwVarZzb == zzaqw.END_STATUS_ABORTED_MANUALLY || zzaqwVarZzb == zzaqw.END_STATUS_COMMITTED) {
                    zzx();
                }
                zzbgf zzbgfVar2 = this.zzh;
                zzifh zzifhVar2 = zzifh.zzs;
                String str6 = this.zzs;
                StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
                String str7 = String.format("favoriteId=%s,status=SessionEndedStatus.%s", Arrays.copyOf(new Object[]{Boxing.boxInt(zzashVar.zza().zza().zza().zzc()), zzidh.zzb(zzaqwVarZzb)}, 2));
                Intrinsics.checkNotNullExpressionValue(str7, "format(...)");
                zzbgfVar2.zza(zzifhVar2, str6, str7);
                this.zzs = null;
                zzibc zzibcVarZzb = zzidh.zzb(zzaqwVarZzb);
                if (Log.isLoggable(strArr[0], 4)) {
                    int length = (4063 - strArr[1].length()) - strArr[0].length();
                    new StringBuilder(String.valueOf(zzibcVarZzb).length() + 27);
                    Objects.toString(zzibcVarZzb);
                    for (String str8 : StringsKt.chunked("Ending session with status ".concat(String.valueOf(zzibcVarZzb)), length)) {
                        String str9 = strArr[1];
                        StringBuilder sb2 = new StringBuilder(String.valueOf(str9).length() + 1 + String.valueOf(str8).length());
                        sb2.append(str9);
                        sb2.append(" ");
                        sb2.append(str8);
                        Log.i(strArr[0], sb2.toString());
                    }
                }
                return zzibcVarZzb;
            }
            String[] strArr2 = this.zzj;
            if (Log.isLoggable(strArr2[0], 5)) {
                for (String str10 : StringsKt.chunked("Did not receive an end session response from the channel.", (4063 - strArr2[1].length()) - strArr2[0].length())) {
                    String str11 = strArr2[1];
                    StringBuilder sb3 = new StringBuilder(String.valueOf(str11).length() + 1 + String.valueOf(str10).length());
                    sb3.append(str11);
                    sb3.append(" ");
                    sb3.append(str10);
                    Log.w(strArr2[0], sb3.toString());
                }
            }
            zzidi zzidiVar2 = this.zzf;
            zzibw zzibwVar = zzibw.zza;
            zzicxVar.zzd = zzashVar;
            zzicxVar.zzc = 3;
        }
        zziba zzibaVar = this.zze;
        zzicxVar.zzd = zzashVar;
        zzicxVar.zzc = 2;
        objZzf = zzibaVar.zzf(zzashVar, zzicxVar);
        if (objZzf != coroutine_suspended) {
            zzasmVar = (zzasm) objZzf;
            if (zzasmVar == null) {
            }
        }
        return coroutine_suspended;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzx() {
        String[] strArr = this.zzj;
        if (Log.isLoggable(strArr[0], zzbne.zza() ? 3 : 4)) {
            for (String str : StringsKt.chunked("Stopping channel controller", (4063 - strArr[1].length()) - strArr[0].length())) {
                String str2 = strArr[1];
                StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                sb.append(str2);
                sb.append(" ");
                sb.append(str);
                Log.d(strArr[0], sb.toString());
            }
        }
        this.zze.zzg();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object zzy(byte[] bArr, Continuation continuation) {
        if (!(this.zzq != null) || !(this.zzr != null)) {
            return Unit.INSTANCE;
        }
        String[] strArr = this.zzj;
        String str = null;
        if (Log.isLoggable(strArr[0], 3)) {
            int length = (4063 - strArr[1].length()) - strArr[0].length();
            String str2 = this.zzr;
            if (str2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("currentStyleHash");
                str2 = null;
            }
            String str3 = this.zzq;
            if (str3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("currentComponentName");
                str3 = null;
            }
            StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 38 + String.valueOf(str3).length());
            sb.append("Inserting style schema with hash=");
            sb.append(str2);
            sb.append(" for ");
            sb.append(str3);
            for (String str4 : StringsKt.chunked(sb.toString(), length)) {
                String str5 = strArr[1];
                StringBuilder sb2 = new StringBuilder(String.valueOf(str5).length() + 1 + String.valueOf(str4).length());
                sb2.append(str5);
                sb2.append(" ");
                sb2.append(str4);
                Log.d(strArr[0], sb2.toString());
            }
        }
        com.google.android.libraries.wear.companion.watchfaces.database.zza zzaVar = this.zzg;
        String str6 = this.zzq;
        if (str6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("currentComponentName");
            str6 = null;
        }
        String str7 = this.zzr;
        if (str7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("currentStyleHash");
        } else {
            str = str7;
        }
        Object objZza = zzaVar.zza(new com.google.android.libraries.wear.companion.watchfaces.database.zzn(str6, str, bArr), continuation);
        return objZza == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objZza : Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x007b, code lost:
    
        if (r10 != r1) goto L35;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzz(Continuation continuation) {
        zzicy zzicyVar;
        if (continuation instanceof zzicy) {
            zzicyVar = (zzicy) continuation;
            int i = zzicyVar.zzc;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzicyVar.zzc = i - Integer.MIN_VALUE;
            } else {
                zzicyVar = new zzicy(this, continuation);
            }
        }
        Object objZze = zzicyVar.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzicyVar.zzc;
        String str = null;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objZze);
            com.google.android.libraries.wear.companion.watchfaces.database.zza zzaVar = this.zzg;
            String str2 = this.zzq;
            if (str2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("currentComponentName");
                str2 = null;
            }
            String str3 = this.zzr;
            if (str3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("currentStyleHash");
                str3 = null;
            }
            zzicyVar.zzc = 1;
            objZze = zzaVar.zze(str2, str3, zzicyVar);
            if (objZze != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objZze);
            return zzbaf.zzb(((com.google.android.libraries.wear.companion.watchfaces.database.zzn) objZze).zzc());
        }
        ResultKt.throwOnFailure(objZze);
        if (!((Boolean) objZze).booleanValue()) {
            return null;
        }
        com.google.android.libraries.wear.companion.watchfaces.database.zza zzaVar2 = this.zzg;
        String str4 = this.zzq;
        if (str4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("currentComponentName");
            str4 = null;
        }
        String str5 = this.zzr;
        if (str5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("currentStyleHash");
        } else {
            str = str5;
        }
        zzicyVar.zzc = 2;
        objZze = zzaVar2.zzc(str4, str, zzicyVar);
    }

    /* JADX WARN: Code restructure failed: missing block: B:71:0x0336, code lost:
    
        if (r2 != r4) goto L72;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0184  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0189  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x018f  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x01e8  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x01ff  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x020a  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0296  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0323  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0343  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x034c  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x03cb A[PHI: r1 r2 r5 r7 r14 r15 r16 r27
  0x03cb: PHI (r1v19 int) = (r1v16 int), (r1v41 int) binds: [B:79:0x03c9, B:13:0x0044] A[DONT_GENERATE, DONT_INLINE]
  0x03cb: PHI (r2v42 java.lang.Object) = (r2v38 java.lang.Object), (r2v1 java.lang.Object) binds: [B:79:0x03c9, B:13:0x0044] A[DONT_GENERATE, DONT_INLINE]
  0x03cb: PHI (r5v38 int) = (r5v35 int), (r5v42 int) binds: [B:79:0x03c9, B:13:0x0044] A[DONT_GENERATE, DONT_INLINE]
  0x03cb: PHI (r7v26 int) = (r7v25 int), (r7v44 int) binds: [B:79:0x03c9, B:13:0x0044] A[DONT_GENERATE, DONT_INLINE]
  0x03cb: PHI (r14v14 java.lang.String) = (r14v11 java.lang.String), (r14v15 java.lang.String) binds: [B:79:0x03c9, B:13:0x0044] A[DONT_GENERATE, DONT_INLINE]
  0x03cb: PHI (r15v18 com.google.android.gms.internal.wear_companion.zzaso) = 
  (r15v15 com.google.android.gms.internal.wear_companion.zzaso)
  (r15v20 com.google.android.gms.internal.wear_companion.zzaso)
 binds: [B:79:0x03c9, B:13:0x0044] A[DONT_GENERATE, DONT_INLINE]
  0x03cb: PHI (r16v14 ??) = (r16v20 ??), (r16v15 ??) binds: [B:79:0x03c9, B:13:0x0044] A[DONT_GENERATE, DONT_INLINE]
  0x03cb: PHI (r27v11 char) = (r27v8 char), (r27v12 char) binds: [B:79:0x03c9, B:13:0x0044] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:82:0x03cf  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x045a  */
    /* JADX WARN: Type inference failed for: r16v14 */
    /* JADX WARN: Type inference failed for: r16v15 */
    /* JADX WARN: Type inference failed for: r16v20 */
    @Override // com.google.android.gms.internal.wear_companion.zzibs
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zza(int i, int i2, zzaso zzasoVar, int i3, String str, Continuation continuation) {
        zzidd zziddVar;
        char c;
        String str2;
        int i4;
        int i5;
        int i6;
        zzaso zzasoVar2;
        String str3;
        boolean z;
        int i7;
        zzaso zzasoVar3;
        int i8;
        boolean z2;
        int i9;
        zzaso zzasoVar4;
        String str4;
        boolean z3;
        String strZzb;
        boolean z4;
        int i10;
        String str5;
        zzaso zzasoVar5;
        int i11;
        boolean z5;
        ?? r16;
        zzasm zzasmVar;
        String str6;
        if (continuation instanceof zzidd) {
            zziddVar = (zzidd) continuation;
            int i12 = zziddVar.zzg;
            if ((i12 & Integer.MIN_VALUE) != 0) {
                zziddVar.zzg = i12 - Integer.MIN_VALUE;
            } else {
                zziddVar = new zzidd(this, continuation);
            }
        }
        Object objZzd = zziddVar.zze;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (zziddVar.zzg) {
            case 0:
                c = 0;
                ResultKt.throwOnFailure(objZzd);
                zzbgf zzbgfVar = this.zzh;
                zzbgfVar.zza(zzifh.zzn, this.zzs, zzibz.zza((byte) 11, i, "favoriteId="));
                if (!this.zzi.zzb()) {
                    String[] strArr = this.zzj;
                    if (Log.isLoggable(strArr[0], 5)) {
                        for (String str7 : StringsKt.chunked("Requested to start a session when one exists.", (4063 - strArr[1].length()) - strArr[0].length())) {
                            String str8 = strArr[1];
                            StringBuilder sb = new StringBuilder(String.valueOf(str8).length() + 1 + String.valueOf(str7).length());
                            sb.append(str8);
                            sb.append(" ");
                            sb.append(str7);
                            Log.w(strArr[0], sb.toString());
                        }
                    }
                    zzifh zzifhVar = zzifh.zzo;
                    String str9 = this.zzs;
                    StringBuilder sb2 = new StringBuilder(String.valueOf(i).length() + 63);
                    sb2.append("favoriteId=");
                    sb2.append(i);
                    sb2.append(",error=SessionStartedError.OTHER_SESSION_IN_PROGRESS");
                    zzbgfVar.zza(zzifhVar, str9, sb2.toString());
                    return new zzibh(zzibg.zzb);
                }
                zzidi zzidiVar = this.zzf;
                zzibu zzibuVar = zzibu.zza;
                zziddVar.zzd = zzasoVar;
                str2 = str;
                zziddVar.zzh = str2;
                zziddVar.zza = i;
                i4 = i2;
                zziddVar.zzb = i4;
                i5 = i3;
                zziddVar.zzc = i5;
                zziddVar.zzg = 1;
                if (zzidiVar.zzb(zzibuVar, zziddVar) != coroutine_suspended) {
                    i6 = i;
                    zzasoVar2 = zzasoVar;
                    String[] strArr2 = this.zzj;
                    str3 = strArr2[c];
                    if (!zzbne.zza() ? Log.isLoggable(str3, 3) : Log.isLoggable(str3, 4)) {
                        z = true;
                    } else {
                        z = true;
                        for (String str10 : StringsKt.chunked("Requesting editing session start", (4063 - strArr2[1].length()) - strArr2[c].length())) {
                            String str11 = strArr2[1];
                            StringBuilder sb3 = new StringBuilder(String.valueOf(str11).length() + 1 + String.valueOf(str10).length());
                            sb3.append(str11);
                            sb3.append(" ");
                            sb3.append(str10);
                            Log.d(strArr2[c], sb3.toString());
                        }
                    }
                    zziba zzibaVar = this.zze;
                    zziddVar.zzd = zzasoVar2;
                    zziddVar.zzh = str2;
                    zziddVar.zza = i6;
                    zziddVar.zzb = i4;
                    zziddVar.zzc = i5;
                    zziddVar.zzg = 2;
                    objZzd = zzibaVar.zzd(zziddVar);
                    if (objZzd != coroutine_suspended) {
                        i7 = i4;
                        zzasoVar3 = zzasoVar2;
                        i8 = i5;
                        z2 = z;
                        if (((SuccessOrFailure) objZzd).isSuccess()) {
                            String[] strArr3 = this.zzj;
                            if (Log.isLoggable(strArr3[c], 5)) {
                                for (String str12 : StringsKt.chunked("Failed to start channel communication", (4063 - strArr3[z2 ? 1 : 0].length()) - strArr3[c].length())) {
                                    String str13 = strArr3[z2 ? 1 : 0];
                                    StringBuilder sb4 = new StringBuilder(String.valueOf(str13).length() + 1 + String.valueOf(str12).length());
                                    sb4.append(str13);
                                    sb4.append(" ");
                                    sb4.append(str12);
                                    Log.w(strArr3[c], sb4.toString());
                                }
                            }
                            zzbgf zzbgfVar2 = this.zzh;
                            zzifh zzifhVar2 = zzifh.zzo;
                            String str14 = this.zzs;
                            StringBuilder sb5 = new StringBuilder(String.valueOf(i6).length() + 73);
                            sb5.append("favoriteId=");
                            sb5.append(i6);
                            sb5.append(",error=SessionStartedError.START_CHANNEL_COMMUNICATION_FAILURE");
                            zzbgfVar2.zza(zzifhVar2, str14, sb5.toString());
                            return new zzibh(zzibg.zza);
                        }
                        String[] strArr4 = this.zzj;
                        if (Log.isLoggable(strArr4[c], zzbne.zza() ? 3 : 4)) {
                            for (String str15 : StringsKt.chunked("Started channel communication. Sending session start request.", (4063 - strArr4[z2 ? 1 : 0].length()) - strArr4[c].length())) {
                                String str16 = strArr4[z2 ? 1 : 0];
                                String[] strArr5 = strArr4;
                                StringBuilder sb6 = new StringBuilder(String.valueOf(str16).length() + 1 + String.valueOf(str15).length());
                                sb6.append(str16);
                                sb6.append(" ");
                                sb6.append(str15);
                                Log.d(strArr5[c], sb6.toString());
                                strArr4 = strArr5;
                            }
                        }
                        com.google.android.libraries.wear.companion.watchfaces.database.zza zzaVar = this.zzg;
                        zziddVar.zzd = zzasoVar3;
                        zziddVar.zzh = str2;
                        zziddVar.zza = i6;
                        zziddVar.zzb = i7;
                        zziddVar.zzc = i8;
                        zziddVar.zzg = 3;
                        objZzd = zzaVar.zzd(str2, zziddVar);
                        if (objZzd != coroutine_suspended) {
                            String str17 = str2;
                            i9 = i6;
                            zzasoVar4 = zzasoVar3;
                            str4 = str17;
                            z3 = z2;
                            if (!((Boolean) objZzd).booleanValue()) {
                                com.google.android.libraries.wear.companion.watchfaces.database.zza zzaVar2 = this.zzg;
                                zziddVar.zzd = zzasoVar4;
                                zziddVar.zzh = str4;
                                zziddVar.zza = i9;
                                zziddVar.zzb = i7;
                                zziddVar.zzc = i8;
                                zziddVar.zzg = 4;
                                objZzd = zzaVar2.zzb(str4, zziddVar);
                                z5 = z3;
                                break;
                            } else {
                                strZzb = "";
                                z4 = z3;
                                int i13 = i7;
                                i10 = i9;
                                str5 = str4;
                                zzasoVar5 = zzasoVar4;
                                if (strZzb.length() > 0) {
                                    this.zzr = strZzb;
                                }
                                zzasj zzasjVarZza = zzasj.zza.zza(zzash.zzb());
                                zzatj builder = zzatk.zza();
                                Intrinsics.checkNotNullParameter(builder, "builder");
                                zzjjr value = zzjjr.zze(i10);
                                Intrinsics.checkNotNullExpressionValue(value, "of(...)");
                                Intrinsics.checkNotNullParameter(value, "value");
                                builder.zza(value);
                                zzjhk value2 = zzjhk.zze(z4);
                                Intrinsics.checkNotNullExpressionValue(value2, "of(...)");
                                Intrinsics.checkNotNullParameter(value2, "value");
                                builder.zzb(value2);
                                zzjjr value3 = zzjjr.zze(i13);
                                Intrinsics.checkNotNullExpressionValue(value3, "of(...)");
                                Intrinsics.checkNotNullParameter(value3, "value");
                                builder.zzd(value3);
                                zzjjr value4 = zzjjr.zze(i13);
                                Intrinsics.checkNotNullExpressionValue(value4, "of(...)");
                                Intrinsics.checkNotNullParameter(value4, "value");
                                builder.zzc(value4);
                                zzjml value5 = zzjml.zze(strZzb);
                                Intrinsics.checkNotNullExpressionValue(value5, "of(...)");
                                Intrinsics.checkNotNullParameter(value5, "value");
                                builder.zze(value5);
                                zzjjo zzjjoVarZzR = builder.zzR();
                                Intrinsics.checkNotNullExpressionValue(zzjjoVarZzR, "build(...)");
                                zzasjVarZza.zzb((zzatk) zzjjoVarZzR);
                                zzash zzashVarZza = zzasjVarZza.zza();
                                zziba zzibaVar2 = this.zze;
                                zziddVar.zzd = zzasoVar5;
                                zziddVar.zzh = str5;
                                zziddVar.zza = i10;
                                zziddVar.zzb = i8;
                                i11 = 5;
                                zziddVar.zzg = 5;
                                objZzd = zzibaVar2.zze(zzashVarZza, zziddVar);
                                r16 = z4;
                                if (objZzd != coroutine_suspended) {
                                    zzasmVar = (zzasm) objZzd;
                                    if (zzasmVar != null) {
                                        String[] strArr6 = this.zzj;
                                        if (Log.isLoggable(strArr6[c], i11)) {
                                            for (String str18 : StringsKt.chunked("Did not receive a start session response from the channel", (4063 - strArr6[r16].length()) - strArr6[c].length())) {
                                                String str19 = strArr6[r16];
                                                StringBuilder sb7 = new StringBuilder(String.valueOf(str19).length() + 1 + String.valueOf(str18).length());
                                                sb7.append(str19);
                                                sb7.append(" ");
                                                sb7.append(str18);
                                                Log.w(strArr6[c], sb7.toString());
                                            }
                                        }
                                        zzbgf zzbgfVar3 = this.zzh;
                                        zzifh zzifhVar3 = zzifh.zzo;
                                        String str20 = this.zzs;
                                        StringBuilder sb8 = new StringBuilder(String.valueOf(i10).length() + 57);
                                        sb8.append("favoriteId=");
                                        sb8.append(i10);
                                        sb8.append(",error=SessionStartedError.NO_CHANNEL_RESPONSE");
                                        zzbgfVar3.zza(zzifhVar3, str20, sb8.toString());
                                        return new zzibh(zzibg.zza);
                                    }
                                    String[] strArr7 = this.zzj;
                                    if (Log.isLoggable(strArr7[c], zzbne.zza() ? 3 : 4)) {
                                        int length = (4063 - strArr7[r16].length()) - strArr7[c].length();
                                        new StringBuilder(zzasmVar.toString().length() + 24);
                                        zzasmVar.toString();
                                        for (String str21 : StringsKt.chunked("Received start response ".concat(zzasmVar.toString()), length)) {
                                            String str22 = strArr7[r16];
                                            zzasm zzasmVar2 = zzasmVar;
                                            StringBuilder sb9 = new StringBuilder(String.valueOf(str22).length() + 1 + String.valueOf(str21).length());
                                            sb9.append(str22);
                                            sb9.append(" ");
                                            sb9.append(str21);
                                            Log.d(strArr7[c], sb9.toString());
                                            zzasmVar = zzasmVar2;
                                        }
                                    }
                                    zzasm zzasmVar3 = zzasmVar;
                                    zzarb zzarbVarZzb = zzasmVar3.zzb().zzb();
                                    Intrinsics.checkNotNullExpressionValue(zzarbVarZzb, "getStatusCode(...)");
                                    if (zzarbVarZzb != zzarb.START_SESSION_SUCCESS) {
                                        if (Log.isLoggable(strArr7[c], 5)) {
                                            int length2 = (4063 - strArr7[r16].length()) - strArr7[c].length();
                                            new StringBuilder(String.valueOf(zzarbVarZzb).length() + 25);
                                            Objects.toString(zzarbVarZzb);
                                            for (String str23 : StringsKt.chunked("Failed to start session: ".concat(String.valueOf(zzarbVarZzb)), length2)) {
                                                String str24 = strArr7[r16];
                                                StringBuilder sb10 = new StringBuilder(String.valueOf(str24).length() + 1 + String.valueOf(str23).length());
                                                sb10.append(str24);
                                                sb10.append(" ");
                                                sb10.append(str23);
                                                Log.w(strArr7[c], sb10.toString());
                                            }
                                        }
                                        zzbgf zzbgfVar4 = this.zzh;
                                        zzifh zzifhVar4 = zzifh.zzo;
                                        String str25 = this.zzs;
                                        zzibg zzibgVarZza = zzidh.zza(zzarbVarZzb);
                                        StringBuilder sb11 = new StringBuilder(String.valueOf(i10).length() + 38 + String.valueOf(zzibgVarZza).length());
                                        sb11.append("favoriteId=");
                                        sb11.append(i10);
                                        sb11.append(",error=SessionStartedError.");
                                        sb11.append(zzibgVarZza);
                                        zzbgfVar4.zza(zzifhVar4, str25, sb11.toString());
                                        return new zzibh(zzidh.zza(zzarbVarZzb));
                                    }
                                    String strZzc = zzasmVar3.zzb().zza().zzc();
                                    Intrinsics.checkNotNullExpressionValue(strZzc, "getValue(...)");
                                    if (Log.isLoggable(strArr7[c], 4)) {
                                        for (String str26 : StringsKt.chunked("Started session: ".concat(String.valueOf(strZzc)), (4063 - strArr7[r16].length()) - strArr7[c].length())) {
                                            String str27 = strArr7[r16];
                                            String[] strArr8 = strArr7;
                                            StringBuilder sb12 = new StringBuilder(String.valueOf(str27).length() + 1 + String.valueOf(str26).length());
                                            sb12.append(str27);
                                            sb12.append(" ");
                                            sb12.append(str26);
                                            Log.i(strArr8[c], sb12.toString());
                                            strArr7 = strArr8;
                                        }
                                    }
                                    this.zzs = strZzc;
                                    this.zzh.zza(zzifh.zzp, strZzc, zzibz.zza((byte) 11, i10, "favoriteId="));
                                    this.zzn = zzasoVar5;
                                    this.zzo = i8;
                                    this.zzq = str5;
                                    if (zzasmVar3.zzb().zzc()) {
                                        String strZzc2 = zzasmVar3.zzb().zzd().zzc();
                                        Intrinsics.checkNotNullExpressionValue(strZzc2, "getValue(...)");
                                        this.zzr = strZzc2;
                                    }
                                    zzidi zzidiVar2 = this.zzf;
                                    zzibt zzibtVar = new zzibt(strZzc);
                                    zziddVar.zzd = strZzc;
                                    zziddVar.zzh = null;
                                    zziddVar.zzg = 6;
                                    if (zzidiVar2.zzb(zzibtVar, zziddVar) != coroutine_suspended) {
                                        str6 = strZzc;
                                        this.zzs = str6;
                                        return zzibi.zza;
                                    }
                                }
                            }
                        }
                    }
                }
                return coroutine_suspended;
            case 1:
                c = 0;
                int i14 = zziddVar.zzc;
                int i15 = zziddVar.zzb;
                i6 = zziddVar.zza;
                str2 = zziddVar.zzh;
                zzaso zzasoVar6 = (zzaso) zziddVar.zzd;
                ResultKt.throwOnFailure(objZzd);
                i5 = i14;
                zzasoVar2 = zzasoVar6;
                i4 = i15;
                String[] strArr22 = this.zzj;
                str3 = strArr22[c];
                if (!zzbne.zza() ? Log.isLoggable(str3, 3) : Log.isLoggable(str3, 4)) {
                }
                zziba zzibaVar3 = this.zze;
                zziddVar.zzd = zzasoVar2;
                zziddVar.zzh = str2;
                zziddVar.zza = i6;
                zziddVar.zzb = i4;
                zziddVar.zzc = i5;
                zziddVar.zzg = 2;
                objZzd = zzibaVar3.zzd(zziddVar);
                if (objZzd != coroutine_suspended) {
                }
                return coroutine_suspended;
            case 2:
                c = 0;
                i8 = zziddVar.zzc;
                i7 = zziddVar.zzb;
                i6 = zziddVar.zza;
                str2 = zziddVar.zzh;
                zzasoVar3 = (zzaso) zziddVar.zzd;
                ResultKt.throwOnFailure(objZzd);
                z2 = true;
                if (((SuccessOrFailure) objZzd).isSuccess()) {
                }
                break;
            case 3:
                c = 0;
                i8 = zziddVar.zzc;
                i7 = zziddVar.zzb;
                int i16 = zziddVar.zza;
                String str28 = zziddVar.zzh;
                zzaso zzasoVar7 = (zzaso) zziddVar.zzd;
                ResultKt.throwOnFailure(objZzd);
                i9 = i16;
                zzasoVar4 = zzasoVar7;
                str4 = str28;
                z3 = true;
                if (!((Boolean) objZzd).booleanValue()) {
                }
                break;
            case 4:
                i8 = zziddVar.zzc;
                i7 = zziddVar.zzb;
                i9 = zziddVar.zza;
                str4 = zziddVar.zzh;
                c = 0;
                zzasoVar4 = (zzaso) zziddVar.zzd;
                ResultKt.throwOnFailure(objZzd);
                z5 = true;
                strZzb = ((com.google.android.libraries.wear.companion.watchfaces.database.zzn) objZzd).zzb();
                z4 = z5;
                int i132 = i7;
                i10 = i9;
                str5 = str4;
                zzasoVar5 = zzasoVar4;
                if (strZzb.length() > 0) {
                }
                zzasj zzasjVarZza2 = zzasj.zza.zza(zzash.zzb());
                zzatj builder2 = zzatk.zza();
                Intrinsics.checkNotNullParameter(builder2, "builder");
                zzjjr value6 = zzjjr.zze(i10);
                Intrinsics.checkNotNullExpressionValue(value6, "of(...)");
                Intrinsics.checkNotNullParameter(value6, "value");
                builder2.zza(value6);
                zzjhk value22 = zzjhk.zze(z4);
                Intrinsics.checkNotNullExpressionValue(value22, "of(...)");
                Intrinsics.checkNotNullParameter(value22, "value");
                builder2.zzb(value22);
                zzjjr value32 = zzjjr.zze(i132);
                Intrinsics.checkNotNullExpressionValue(value32, "of(...)");
                Intrinsics.checkNotNullParameter(value32, "value");
                builder2.zzd(value32);
                zzjjr value42 = zzjjr.zze(i132);
                Intrinsics.checkNotNullExpressionValue(value42, "of(...)");
                Intrinsics.checkNotNullParameter(value42, "value");
                builder2.zzc(value42);
                zzjml value52 = zzjml.zze(strZzb);
                Intrinsics.checkNotNullExpressionValue(value52, "of(...)");
                Intrinsics.checkNotNullParameter(value52, "value");
                builder2.zze(value52);
                zzjjo zzjjoVarZzR2 = builder2.zzR();
                Intrinsics.checkNotNullExpressionValue(zzjjoVarZzR2, "build(...)");
                zzasjVarZza2.zzb((zzatk) zzjjoVarZzR2);
                zzash zzashVarZza2 = zzasjVarZza2.zza();
                zziba zzibaVar22 = this.zze;
                zziddVar.zzd = zzasoVar5;
                zziddVar.zzh = str5;
                zziddVar.zza = i10;
                zziddVar.zzb = i8;
                i11 = 5;
                zziddVar.zzg = 5;
                objZzd = zzibaVar22.zze(zzashVarZza2, zziddVar);
                r16 = z4;
                if (objZzd != coroutine_suspended) {
                }
                return coroutine_suspended;
            case 5:
                i8 = zziddVar.zzb;
                i10 = zziddVar.zza;
                str5 = zziddVar.zzh;
                zzasoVar5 = (zzaso) zziddVar.zzd;
                ResultKt.throwOnFailure(objZzd);
                i11 = 5;
                r16 = 1;
                c = 0;
                zzasmVar = (zzasm) objZzd;
                if (zzasmVar != null) {
                }
                break;
            case 6:
                str6 = (String) zziddVar.zzd;
                ResultKt.throwOnFailure(objZzd);
                this.zzs = str6;
                return zzibi.zza;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x01d8  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x023d  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x031f  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x038c  */
    @Override // com.google.android.gms.internal.wear_companion.zzibs
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzb(String str, int i, int i2, zzaso zzasoVar, int i3, Continuation continuation) {
        zzide zzideVar;
        char c;
        int i4;
        zzaso zzasoVar2;
        int i5;
        int i6;
        String str2;
        int i7;
        int i8;
        String str3;
        zzaso zzasoVar3;
        zzasm zzasmVar;
        zzasm zzasmVar2;
        String str4;
        if (continuation instanceof zzide) {
            zzideVar = (zzide) continuation;
            int i9 = zzideVar.zzh;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                zzideVar.zzh = i9 - Integer.MIN_VALUE;
            } else {
                zzideVar = new zzide(this, continuation);
            }
        }
        Object objZzd = zzideVar.zzf;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i10 = zzideVar.zzh;
        if (i10 == 0) {
            ResultKt.throwOnFailure(objZzd);
            if (this.zzi.zzb()) {
                zzidi zzidiVar = this.zzf;
                zzibu zzibuVar = zzibu.zza;
                zzideVar.zza = str;
                zzideVar.zzb = zzasoVar;
                zzideVar.zzc = i;
                zzideVar.zzd = i2;
                c = 0;
                i4 = i3;
                zzideVar.zze = i4;
                zzideVar.zzh = 1;
                if (zzidiVar.zzb(zzibuVar, zzideVar) != coroutine_suspended) {
                    zzasoVar2 = zzasoVar;
                    i5 = i;
                    i6 = i2;
                    str2 = str;
                }
                return coroutine_suspended;
            }
            String[] strArr = this.zzj;
            if (Log.isLoggable(strArr[0], 5)) {
                int length = (4063 - strArr[1].length()) - strArr[0].length();
                StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 46);
                sb.append("Requested to transfer session ");
                sb.append(str);
                sb.append(" when one exists");
                for (String str5 : StringsKt.chunked(sb.toString(), length)) {
                    String str6 = strArr[1];
                    StringBuilder sb2 = new StringBuilder(String.valueOf(str6).length() + 1 + String.valueOf(str5).length());
                    sb2.append(str6);
                    sb2.append(" ");
                    sb2.append(str5);
                    Log.w(strArr[0], sb2.toString());
                }
            }
            return new zzibl(zzibk.zzb);
        }
        if (i10 != 1) {
            if (i10 == 2) {
                i8 = zzideVar.zze;
                i6 = zzideVar.zzd;
                i5 = zzideVar.zzc;
                zzasoVar2 = (zzaso) zzideVar.zzb;
                str2 = (String) zzideVar.zza;
                ResultKt.throwOnFailure(objZzd);
                c = 0;
                i7 = 1;
                int i11 = i5;
                str3 = str2;
                if (((SuccessOrFailure) objZzd).isSuccess()) {
                    String[] strArr2 = this.zzj;
                    if (Log.isLoggable(strArr2[c], 5)) {
                        for (String str7 : StringsKt.chunked("Failed to start channel communication for session transfer", (4063 - strArr2[i7].length()) - strArr2[c].length())) {
                            String str8 = strArr2[i7];
                            StringBuilder sb3 = new StringBuilder(String.valueOf(str8).length() + 1 + String.valueOf(str7).length());
                            sb3.append(str8);
                            sb3.append(" ");
                            sb3.append(str7);
                            Log.w(strArr2[c], sb3.toString());
                        }
                    }
                    return new zzibl(zzibk.zza);
                }
                String[] strArr3 = this.zzj;
                if (Log.isLoggable(strArr3[c], zzbne.zza() ? 3 : 4)) {
                    for (String str9 : StringsKt.chunked("Started channel communication. Sending request to transfer session ".concat(String.valueOf(str3)), (4063 - strArr3[i7].length()) - strArr3[c].length())) {
                        String str10 = strArr3[i7];
                        StringBuilder sb4 = new StringBuilder(String.valueOf(str10).length() + 1 + String.valueOf(str9).length());
                        sb4.append(str10);
                        sb4.append(" ");
                        sb4.append(str9);
                        Log.d(strArr3[c], sb4.toString());
                    }
                }
                zzasj zzasjVarZza = zzasj.zza.zza(zzash.zzb());
                zzatm builder = zzatn.zza();
                Intrinsics.checkNotNullParameter(builder, "builder");
                zzjml value = zzjml.zze(str3);
                Intrinsics.checkNotNullExpressionValue(value, "of(...)");
                Intrinsics.checkNotNullParameter(value, "value");
                builder.zza(value);
                zzjjr value2 = zzjjr.zze(i11);
                Intrinsics.checkNotNullExpressionValue(value2, "of(...)");
                Intrinsics.checkNotNullParameter(value2, "value");
                builder.zzb(value2);
                zzjjr value3 = zzjjr.zze(i6);
                Intrinsics.checkNotNullExpressionValue(value3, "of(...)");
                Intrinsics.checkNotNullParameter(value3, "value");
                builder.zzd(value3);
                zzjjr value4 = zzjjr.zze(i6);
                Intrinsics.checkNotNullExpressionValue(value4, "of(...)");
                Intrinsics.checkNotNullParameter(value4, "value");
                builder.zzc(value4);
                zzjjo zzjjoVarZzR = builder.zzR();
                Intrinsics.checkNotNullExpressionValue(zzjjoVarZzR, "build(...)");
                zzasjVarZza.zzf((zzatn) zzjjoVarZzR);
                zzash zzashVarZza = zzasjVarZza.zza();
                zziba zzibaVar = this.zze;
                zzideVar.zza = str3;
                zzideVar.zzb = zzasoVar2;
                zzideVar.zzc = i8;
                zzideVar.zzh = 3;
                objZzd = zzibaVar.zze(zzashVarZza, zzideVar);
                if (objZzd != coroutine_suspended) {
                    zzasoVar3 = zzasoVar2;
                    zzasmVar = (zzasm) objZzd;
                    if (zzasmVar != null) {
                    }
                }
                return coroutine_suspended;
            }
            if (i10 != 3) {
                if (i10 != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                str4 = (String) zzideVar.zzb;
                zzasmVar2 = (zzasm) zzideVar.zza;
                ResultKt.throwOnFailure(objZzd);
                this.zzs = str4;
                zzbaq zzbaqVarZza = zzasmVar2.zzh().zzc().zza();
                Intrinsics.checkNotNullExpressionValue(zzbaqVarZza, "getStyle(...)");
                List listZzb = zzasmVar2.zzh().zzc().zzb();
                Intrinsics.checkNotNullExpressionValue(listZzb, "getComplicationInfosList(...)");
                return new zzibm(zzbaqVarZza, listZzb);
            }
            i8 = zzideVar.zzc;
            zzasoVar3 = (zzaso) zzideVar.zzb;
            str3 = (String) zzideVar.zza;
            ResultKt.throwOnFailure(objZzd);
            c = 0;
            i7 = 1;
            zzasmVar = (zzasm) objZzd;
            if (zzasmVar != null) {
                String[] strArr4 = this.zzj;
                if (Log.isLoggable(strArr4[c], 5)) {
                    for (String str11 : StringsKt.chunked("Did not receive a start transferred session response from the channel for ".concat(String.valueOf(str3)), (4063 - strArr4[i7].length()) - strArr4[c].length())) {
                        String str12 = strArr4[i7];
                        StringBuilder sb5 = new StringBuilder(String.valueOf(str12).length() + 1 + String.valueOf(str11).length());
                        sb5.append(str12);
                        sb5.append(" ");
                        sb5.append(str11);
                        Log.w(strArr4[c], sb5.toString());
                    }
                }
                return new zzibl(zzibk.zza);
            }
            String[] strArr5 = this.zzj;
            if (Log.isLoggable(strArr5[c], zzbne.zza() ? 3 : 4)) {
                int length2 = (4063 - strArr5[i7].length()) - strArr5[c].length();
                new StringBuilder(zzasmVar.toString().length() + 34);
                zzasmVar.toString();
                for (String str13 : StringsKt.chunked("Received start transfer response: ".concat(zzasmVar.toString()), length2)) {
                    String str14 = strArr5[i7];
                    StringBuilder sb6 = new StringBuilder(String.valueOf(str14).length() + 1 + String.valueOf(str13).length());
                    sb6.append(str14);
                    sb6.append(" ");
                    sb6.append(str13);
                    Log.d(strArr5[c], sb6.toString());
                }
            }
            zzard zzardVarZzb = zzasmVar.zzh().zzb();
            Intrinsics.checkNotNullExpressionValue(zzardVarZzb, "getStatusCode(...)");
            if (zzardVarZzb != zzard.START_TRANSFERRED_SESSION_SUCCESS) {
                if (Log.isLoggable(strArr5[c], 5)) {
                    int length3 = (4063 - strArr5[i7].length()) - strArr5[c].length();
                    StringBuilder sb7 = new StringBuilder(String.valueOf(str3).length() + 29 + String.valueOf(zzardVarZzb).length());
                    sb7.append("Failed to transfer session ");
                    sb7.append(str3);
                    sb7.append(": ");
                    sb7.append(zzardVarZzb);
                    for (String str15 : StringsKt.chunked(sb7.toString(), length3)) {
                        String str16 = strArr5[i7];
                        StringBuilder sb8 = new StringBuilder(String.valueOf(str16).length() + 1 + String.valueOf(str15).length());
                        sb8.append(str16);
                        sb8.append(" ");
                        sb8.append(str15);
                        Log.w(strArr5[c], sb8.toString());
                    }
                }
                int i12 = zzidg.zzc[zzardVarZzb.ordinal()];
                return new zzibl(i12 != i7 ? i12 != 2 ? i12 != 3 ? zzibk.zza : zzibk.zze : zzibk.zzc : zzibk.zzd);
            }
            String strZzc = zzasmVar.zzh().zza().zzc();
            Intrinsics.checkNotNullExpressionValue(strZzc, "getValue(...)");
            if (Log.isLoggable(strArr5[c], 4)) {
                int length4 = (4063 - strArr5[i7].length()) - strArr5[c].length();
                StringBuilder sb9 = new StringBuilder(String.valueOf(str3).length() + 24 + String.valueOf(strZzc).length());
                sb9.append("Transferred session ");
                sb9.append(str3);
                sb9.append(" -> ");
                sb9.append(strZzc);
                for (String str17 : StringsKt.chunked(sb9.toString(), length4)) {
                    String str18 = strArr5[i7];
                    StringBuilder sb10 = new StringBuilder(String.valueOf(str18).length() + 1 + String.valueOf(str17).length());
                    sb10.append(str18);
                    sb10.append(" ");
                    sb10.append(str17);
                    Log.i(strArr5[c], sb10.toString());
                }
            }
            this.zzn = zzasoVar3;
            this.zzo = i8;
            zzidi zzidiVar2 = this.zzf;
            zzibt zzibtVar = new zzibt(strZzc);
            zzideVar.zza = zzasmVar;
            zzideVar.zzb = strZzc;
            zzideVar.zzh = 4;
            if (zzidiVar2.zzb(zzibtVar, zzideVar) != coroutine_suspended) {
                zzasmVar2 = zzasmVar;
                str4 = strZzc;
                this.zzs = str4;
                zzbaq zzbaqVarZza2 = zzasmVar2.zzh().zzc().zza();
                Intrinsics.checkNotNullExpressionValue(zzbaqVarZza2, "getStyle(...)");
                List listZzb2 = zzasmVar2.zzh().zzc().zzb();
                Intrinsics.checkNotNullExpressionValue(listZzb2, "getComplicationInfosList(...)");
                return new zzibm(zzbaqVarZza2, listZzb2);
            }
            return coroutine_suspended;
        }
        int i13 = zzideVar.zze;
        i6 = zzideVar.zzd;
        i5 = zzideVar.zzc;
        zzasoVar2 = (zzaso) zzideVar.zzb;
        str2 = (String) zzideVar.zza;
        ResultKt.throwOnFailure(objZzd);
        c = 0;
        i4 = i13;
        String[] strArr6 = this.zzj;
        String str19 = strArr6[c];
        if (zzbne.zza() ? Log.isLoggable(str19, 3) : Log.isLoggable(str19, 4)) {
            i7 = 1;
            for (String str20 : StringsKt.chunked("Requesting to transfer editing session ".concat(String.valueOf(str2)), (4063 - strArr6[1].length()) - strArr6[c].length())) {
                String str21 = strArr6[1];
                StringBuilder sb11 = new StringBuilder(String.valueOf(str21).length() + 1 + String.valueOf(str20).length());
                sb11.append(str21);
                sb11.append(" ");
                sb11.append(str20);
                Log.d(strArr6[c], sb11.toString());
            }
        } else {
            i7 = 1;
        }
        zziba zzibaVar2 = this.zze;
        zzideVar.zza = str2;
        zzideVar.zzb = zzasoVar2;
        zzideVar.zzc = i5;
        zzideVar.zzd = i6;
        zzideVar.zze = i4;
        zzideVar.zzh = 2;
        objZzd = zzibaVar2.zzd(zzideVar);
        if (objZzd != coroutine_suspended) {
            i8 = i4;
            int i112 = i5;
            str3 = str2;
            if (((SuccessOrFailure) objZzd).isSuccess()) {
            }
        }
        return coroutine_suspended;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x001f  */
    @Override // com.google.android.gms.internal.wear_companion.zzibs
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzc(zzbaq value, Iterable values, zzase value2, Integer num, Integer num2, Continuation continuation) {
        zzidc zzidcVar;
        int i;
        String str;
        char c;
        int i2;
        if (continuation instanceof zzidc) {
            zzidcVar = (zzidc) continuation;
            int i3 = zzidcVar.zzd;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                zzidcVar.zzd = i3 - Integer.MIN_VALUE;
            } else {
                zzidcVar = new zzidc(this, continuation);
            }
        }
        Object objZze = zzidcVar.zzb;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i4 = zzidcVar.zzd;
        if (i4 == 0) {
            ResultKt.throwOnFailure(objZze);
            zzbgf zzbgfVar = this.zzh;
            i = 0;
            zzbgfVar.zzb(zzifh.zzt, this.zzs);
            zziby zzibyVar = this.zzi;
            if (!(zzibyVar instanceof zzibt)) {
                zzbgfVar.zza(zzifh.zzu, this.zzs, "error=NO_SESSION_IN_PROGRESS");
                String[] strArr = this.zzj;
                if (Log.isLoggable(strArr[0], 5)) {
                    for (String str2 : StringsKt.chunked("Requested screenshot when session is not active.", (4063 - strArr[1].length()) - strArr[0].length())) {
                        String str3 = strArr[1];
                        StringBuilder sb = new StringBuilder(String.valueOf(str3).length() + 1 + String.valueOf(str2).length());
                        sb.append(str3);
                        sb.append(" ");
                        sb.append(str2);
                        Log.w(strArr[0], sb.toString());
                    }
                }
                return Result.INSTANCE.createFailure("Session not started");
            }
            String strZza = ((zzibt) zzibyVar).zza();
            int andIncrement = this.zzp.getAndIncrement();
            int iIntValue = num != null ? num.intValue() : this.zzo;
            String[] strArr2 = this.zzj;
            String str4 = strArr2[0];
            if (zzbne.zza() ? Log.isLoggable(str4, 3) : Log.isLoggable(str4, 4)) {
                int length = (4063 - strArr2[1].length()) - strArr2[0].length();
                String strZza2 = zzfrt.zza(this.zzn);
                str = strZza;
                StringBuilder sb2 = new StringBuilder(String.valueOf(andIncrement).length() + 37 + String.valueOf(iIntValue).length() + 7 + strZza2.length() + 17 + String.valueOf(num2).length() + 1);
                sb2.append("(SS");
                sb2.append(andIncrement);
                sb2.append(") Requesting screenshot: {quality=");
                sb2.append(iIntValue);
                sb2.append(", type=");
                sb2.append(strZza2);
                sb2.append(", screenshotSize=");
                sb2.append(num2);
                sb2.append("}");
                for (String str5 : StringsKt.chunked(sb2.toString(), length)) {
                    String str6 = strArr2[1];
                    StringBuilder sb3 = new StringBuilder(String.valueOf(str6).length() + 1 + String.valueOf(str5).length());
                    sb3.append(str6);
                    sb3.append(" ");
                    sb3.append(str5);
                    Log.d(strArr2[0], sb3.toString());
                }
            } else {
                str = strZza;
            }
            zzasj zzasjVarZza = zzasj.zza.zza(zzash.zzb());
            zzauf builder = zzaug.zzb();
            Intrinsics.checkNotNullParameter(builder, "builder");
            zzjjr value3 = zzjjr.zze(andIncrement);
            Intrinsics.checkNotNullExpressionValue(value3, "of(...)");
            Intrinsics.checkNotNullParameter(value3, "value");
            builder.zza(value3);
            Intrinsics.checkNotNullParameter(value, "value");
            builder.zze(value);
            List listZzf = builder.zzf();
            Intrinsics.checkNotNullExpressionValue(listZzf, "getComplicationInfosList(...)");
            Intrinsics.checkNotNullParameter(new zzjnj(listZzf), "<this>");
            Intrinsics.checkNotNullParameter(values, "values");
            builder.zzg(values);
            zzjml value4 = zzjml.zze(str);
            Intrinsics.checkNotNullExpressionValue(value4, "of(...)");
            Intrinsics.checkNotNullParameter(value4, "value");
            builder.zzb(value4);
            Intrinsics.checkNotNullParameter(value2, "value");
            builder.zzc(value2);
            zzaso value5 = this.zzn;
            Intrinsics.checkNotNullParameter(value5, "value");
            builder.zzh(value5);
            zzjjr value6 = zzjjr.zze(iIntValue);
            Intrinsics.checkNotNullExpressionValue(value6, "of(...)");
            Intrinsics.checkNotNullParameter(value6, "value");
            builder.zzd(value6);
            if (num2 != null) {
                builder.zzi(num2.intValue());
                builder.zzj(num2.intValue());
            }
            zzjjo zzjjoVarZzR = builder.zzR();
            Intrinsics.checkNotNullExpressionValue(zzjjoVarZzR, "build(...)");
            zzasjVarZza.zze((zzaug) zzjjoVarZzR);
            zzash zzashVarZza = zzasjVarZza.zza();
            zziba zzibaVar = this.zze;
            zzidcVar.zza = andIncrement;
            c = 1;
            zzidcVar.zzd = 1;
            objZze = zzibaVar.zze(zzashVarZza, zzidcVar);
            if (objZze == coroutine_suspended) {
                return coroutine_suspended;
            }
            i2 = andIncrement;
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i2 = zzidcVar.zza;
            ResultKt.throwOnFailure(objZze);
            c = 1;
            i = 0;
        }
        zzasm zzasmVar = (zzasm) objZze;
        if (zzasmVar == null) {
            String[] strArr3 = this.zzj;
            if (Log.isLoggable(strArr3[i], 5)) {
                int length2 = (4063 - strArr3[c].length()) - strArr3[i].length();
                StringBuilder sb4 = new StringBuilder(String.valueOf(i2).length() + 51);
                sb4.append("(SS");
                sb4.append(i2);
                sb4.append(") Did not receive a screenshot from the channel.");
                for (String str7 : StringsKt.chunked(sb4.toString(), length2)) {
                    String str8 = strArr3[1];
                    StringBuilder sb5 = new StringBuilder(String.valueOf(str8).length() + 1 + String.valueOf(str7).length());
                    sb5.append(str8);
                    sb5.append(" ");
                    sb5.append(str7);
                    Log.w(strArr3[i], sb5.toString());
                }
            }
            this.zzh.zza(zzifh.zzu, this.zzs, "error=NO_CHANNEL_RESPONSE");
            Result.Companion companion = Result.INSTANCE;
            StringBuilder sb6 = new StringBuilder(String.valueOf(i2).length() + 29);
            sb6.append("(SS");
            sb6.append(i2);
            sb6.append(") Did not receive response");
            return companion.createFailure(sb6.toString());
        }
        zzasr zzasrVarZze = zzasmVar.zze();
        Intrinsics.checkNotNullExpressionValue(zzasrVarZze, "getScreenshot(...)");
        String[] strArr4 = this.zzj;
        if (Log.isLoggable(strArr4[i], zzbne.zza() ? 3 : 4)) {
            int length3 = (4063 - strArr4[1].length()) - strArr4[i].length();
            int iZzc = zzasrVarZze.zza().zzc();
            String strZza3 = zzfrt.zza(zzasrVarZze.zzb());
            StringBuilder sb7 = new StringBuilder(String.valueOf(i2).length() + 38 + String.valueOf(iZzc).length() + 2 + strZza3.length());
            sb7.append("(SS");
            sb7.append(i2);
            sb7.append(") Received screenshot response: (SS");
            sb7.append(iZzc);
            sb7.append(") ");
            sb7.append(strZza3);
            for (String str9 : StringsKt.chunked(sb7.toString(), length3)) {
                String str10 = strArr4[1];
                StringBuilder sb8 = new StringBuilder(String.valueOf(str10).length() + 1 + String.valueOf(str9).length());
                sb8.append(str10);
                sb8.append(" ");
                sb8.append(str9);
                Log.d(strArr4[i], sb8.toString());
            }
        }
        if (zzasrVarZze.zzb() != zzast.SCREENSHOT_RESPONSE_STATUS_SUCCESS) {
            this.zzh.zza(zzifh.zzu, this.zzs, "error=".concat(zzfrt.zza(zzasrVarZze.zzb())));
            Result.Companion companion2 = Result.INSTANCE;
            String strZza4 = zzfrt.zza(zzasrVarZze.zzb());
            StringBuilder sb9 = new StringBuilder(String.valueOf(i2).length() + 32 + strZza4.length());
            sb9.append("(SS");
            sb9.append(i2);
            sb9.append(") Screenshot request failed: ");
            sb9.append(strZza4);
            return companion2.createFailure(sb9.toString());
        }
        byte[] bArrZzs = zzasrVarZze.zzc().zzs();
        Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArrZzs, i, bArrZzs.length);
        if (bitmapDecodeByteArray == null) {
            this.zzh.zza(zzifh.zzu, this.zzs, "error=BITMAP_DECODE_FAILURE");
            Result.Companion companion3 = Result.INSTANCE;
            StringBuilder sb10 = new StringBuilder(String.valueOf(i2).length() + 29);
            sb10.append("(SS");
            sb10.append(i2);
            sb10.append(") Could not decode bitmap!");
            return companion3.createFailure(sb10.toString());
        }
        zzbgf zzbgfVar2 = this.zzh;
        zzifh zzifhVar = zzifh.zzv;
        String str11 = this.zzs;
        int width = bitmapDecodeByteArray.getWidth();
        int height = bitmapDecodeByteArray.getHeight();
        StringBuilder sb11 = new StringBuilder(String.valueOf(width).length() + 16 + String.valueOf(height).length());
        sb11.append("screenshotSize=");
        sb11.append(width);
        sb11.append("x");
        sb11.append(height);
        zzbgfVar2.zza(zzifhVar, str11, sb11.toString());
        return bitmapDecodeByteArray;
    }

    /* JADX WARN: Code restructure failed: missing block: B:45:0x01bf, code lost:
    
        if (zzv(r3) == r4) goto L46;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    @Override // com.google.android.gms.internal.wear_companion.zzibs
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zze(zzaty zzatyVar, List list, Continuation continuation) {
        zzida zzidaVar;
        zzaty value = zzatyVar;
        if (continuation instanceof zzida) {
            zzidaVar = (zzida) continuation;
            int i = zzidaVar.zzc;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzidaVar.zzc = i - Integer.MIN_VALUE;
            } else {
                zzidaVar = new zzida(this, continuation);
            }
        }
        Object obj = zzidaVar.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzidaVar.zzc;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            String[] strArr = this.zzj;
            boolean z = false;
            String str = strArr[0];
            if (zzbne.zza() ? Log.isLoggable(str, 3) : Log.isLoggable(str, 4)) {
                for (String str2 : StringsKt.chunked("Requesting session end on watch (close session, save changes)", (4063 - strArr[1].length()) - strArr[0].length())) {
                    String str3 = strArr[1];
                    boolean z2 = z;
                    StringBuilder sb = new StringBuilder(String.valueOf(str3).length() + 1 + String.valueOf(str2).length());
                    sb.append(str3);
                    sb.append(" ");
                    sb.append(str2);
                    Log.d(strArr[z2 ? 1 : 0], sb.toString());
                    z = z2 ? 1 : 0;
                }
            }
            boolean z3 = z;
            zzbgf zzbgfVar = this.zzh;
            zzifh zzifhVar = zzifh.zzq;
            String str4 = this.zzs;
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String str5 = String.format("favoriteId=%s", Arrays.copyOf(new Object[]{Boxing.boxInt(value.zza().zzc())}, 1));
            Intrinsics.checkNotNullExpressionValue(str5, "format(...)");
            zzbgfVar.zza(zzifhVar, str4, str5);
            zziby zzibyVar = this.zzi;
            if (zzibyVar instanceof zzibt) {
                String strZza = ((zzibt) zzibyVar).zza();
                zzasj zzasjVarZza = zzasj.zza.zza(zzash.zzb());
                zzarf builder = zzarg.zzc();
                Intrinsics.checkNotNullParameter(builder, "builder");
                zzjml value2 = zzjml.zze(strZza);
                Intrinsics.checkNotNullExpressionValue(value2, "of(...)");
                Intrinsics.checkNotNullParameter(value2, "value");
                builder.zza(value2);
                Intrinsics.checkNotNullParameter(value, "value");
                builder.zzb(value);
                if (!list.isEmpty()) {
                    List listZzc = builder.zzc();
                    Intrinsics.checkNotNullExpressionValue(listZzc, "getPhotosList(...)");
                    zzjnj zzjnjVar = new zzjnj(listZzc);
                    List values = list;
                    Intrinsics.checkNotNullParameter(zzjnjVar, "<this>");
                    Intrinsics.checkNotNullParameter(values, "values");
                    builder.zzd(values);
                }
                zzjjo zzjjoVarZzR = builder.zzR();
                Intrinsics.checkNotNullExpressionValue(zzjjoVarZzR, "build(...)");
                zzasjVarZza.zzc((zzarg) zzjjoVarZzR);
                zzash zzashVarZza = zzasjVarZza.zza();
                zzidaVar.zzc = 2;
                Object objZzw = zzw(zzashVarZza, zzidaVar);
                if (objZzw != coroutine_suspended) {
                    return objZzw;
                }
            } else {
                if (!(zzibyVar instanceof zzibu)) {
                    if (Log.isLoggable(strArr[z3 ? 1 : 0], 5)) {
                        for (String str6 : StringsKt.chunked("Cannot end session: no active session", (4063 - strArr[1].length()) - strArr[z3 ? 1 : 0].length())) {
                            String str7 = strArr[1];
                            StringBuilder sb2 = new StringBuilder(String.valueOf(str7).length() + 1 + String.valueOf(str6).length());
                            sb2.append(str7);
                            sb2.append(" ");
                            sb2.append(str6);
                            Log.w(strArr[z3 ? 1 : 0], sb2.toString());
                        }
                    }
                    zzifh zzifhVar2 = zzifh.zzr;
                    String str8 = this.zzs;
                    String str9 = String.format("favoriteId=%s,error=SessionEndedStatus.NO_SESSION_IN_PROGRESS", Arrays.copyOf(new Object[]{Boxing.boxInt(value.zza().zzc())}, 1));
                    Intrinsics.checkNotNullExpressionValue(str9, "format(...)");
                    zzbgfVar.zza(zzifhVar2, str8, str9);
                    return zzibc.zzb;
                }
                if (Log.isLoggable(strArr[z3 ? 1 : 0], 4)) {
                    for (String str10 : StringsKt.chunked("Ending session during session start", (4063 - strArr[1].length()) - strArr[z3 ? 1 : 0].length())) {
                        String str11 = strArr[1];
                        StringBuilder sb3 = new StringBuilder(String.valueOf(str11).length() + 1 + String.valueOf(str10).length());
                        sb3.append(str11);
                        sb3.append(" ");
                        sb3.append(str10);
                        Log.i(strArr[z3 ? 1 : 0], sb3.toString());
                    }
                }
                zzidaVar.zzd = value;
                zzidaVar.zzc = 1;
            }
            return coroutine_suspended;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return obj;
        }
        value = zzidaVar.zzd;
        ResultKt.throwOnFailure(obj);
        zzbgf zzbgfVar2 = this.zzh;
        zzifh zzifhVar3 = zzifh.zzr;
        String str12 = this.zzs;
        StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
        String str13 = String.format("favoriteId=%s,error=SessionEndedStatus.ABORTED_WHILE_SESSION_STARTING", Arrays.copyOf(new Object[]{Boxing.boxInt(value.zza().zzc())}, 1));
        Intrinsics.checkNotNullExpressionValue(str13, "format(...)");
        zzbgfVar2.zza(zzifhVar3, str12, str13);
        return zzibc.zzg;
    }

    /* JADX WARN: Code restructure failed: missing block: B:42:0x0156, code lost:
    
        if (zzv(r0) == r1) goto L43;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.google.android.gms.internal.wear_companion.zzibs
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzf(Continuation continuation) {
        zzicz zziczVar;
        if (continuation instanceof zzicz) {
            zziczVar = (zzicz) continuation;
            int i = zziczVar.zzc;
            if ((i & Integer.MIN_VALUE) != 0) {
                zziczVar.zzc = i - Integer.MIN_VALUE;
            } else {
                zziczVar = new zzicz(this, continuation);
            }
        }
        Object obj = zziczVar.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zziczVar.zzc;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            String[] strArr = this.zzj;
            String str = strArr[0];
            if (zzbne.zza() ? Log.isLoggable(str, 3) : Log.isLoggable(str, 4)) {
                for (String str2 : StringsKt.chunked("Requesting session abort on watch (close session, discard changes)", (4063 - strArr[1].length()) - strArr[0].length())) {
                    String str3 = strArr[1];
                    StringBuilder sb = new StringBuilder(String.valueOf(str3).length() + 1 + String.valueOf(str2).length());
                    sb.append(str3);
                    sb.append(" ");
                    sb.append(str2);
                    Log.d(strArr[0], sb.toString());
                }
            }
            zziby zzibyVar = this.zzi;
            if (zzibyVar instanceof zzibt) {
                String strZza = ((zzibt) zzibyVar).zza();
                zzasj zzasjVarZza = zzasj.zza.zza(zzash.zzb());
                zzaqp builder = zzaqq.zza();
                Intrinsics.checkNotNullParameter(builder, "builder");
                zzjml value = zzjml.zze(strZza);
                Intrinsics.checkNotNullExpressionValue(value, "of(...)");
                Intrinsics.checkNotNullParameter(value, "value");
                builder.zza(value);
                zzjjo zzjjoVarZzR = builder.zzR();
                Intrinsics.checkNotNullExpressionValue(zzjjoVarZzR, "build(...)");
                zzasjVarZza.zzd((zzaqq) zzjjoVarZzR);
                zzash zzashVarZza = zzasjVarZza.zza();
                zziczVar.zzc = 2;
                Object objZzw = zzw(zzashVarZza, zziczVar);
                if (objZzw != coroutine_suspended) {
                    return objZzw;
                }
            } else {
                if (!(zzibyVar instanceof zzibu)) {
                    if (Log.isLoggable(strArr[0], 5)) {
                        for (String str4 : StringsKt.chunked("Cannot abort session: no active session", (4063 - strArr[1].length()) - strArr[0].length())) {
                            String str5 = strArr[1];
                            StringBuilder sb2 = new StringBuilder(String.valueOf(str5).length() + 1 + String.valueOf(str4).length());
                            sb2.append(str5);
                            sb2.append(" ");
                            sb2.append(str4);
                            Log.w(strArr[0], sb2.toString());
                        }
                    }
                    return zzibc.zzb;
                }
                if (Log.isLoggable(strArr[0], 4)) {
                    for (String str6 : StringsKt.chunked("Aborting session during session start", (4063 - strArr[1].length()) - strArr[0].length())) {
                        String str7 = strArr[1];
                        StringBuilder sb3 = new StringBuilder(String.valueOf(str7).length() + 1 + String.valueOf(str6).length());
                        sb3.append(str7);
                        sb3.append(" ");
                        sb3.append(str6);
                        Log.i(strArr[0], sb3.toString());
                    }
                }
                zziczVar.zzc = 1;
            }
            return coroutine_suspended;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return obj;
        }
        ResultKt.throwOnFailure(obj);
        return zzibc.zzg;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    @Override // com.google.android.gms.internal.wear_companion.zzibs
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzg(String str, List list, Continuation continuation) {
        zzidb zzidbVar;
        if (continuation instanceof zzidb) {
            zzidbVar = (zzidb) continuation;
            int i = zzidbVar.zzc;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzidbVar.zzc = i - Integer.MIN_VALUE;
            } else {
                zzidbVar = new zzidb(this, continuation);
            }
        }
        Object objZze = zzidbVar.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzidbVar.zzc;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objZze);
            String[] strArr = this.zzj;
            String str2 = strArr[0];
            if (zzbne.zza() ? Log.isLoggable(str2, 3) : Log.isLoggable(str2, 4)) {
                int length = (4063 - strArr[1].length()) - strArr[0].length();
                int size = list.size();
                StringBuilder sb = new StringBuilder(String.valueOf(size).length() + 22 + String.valueOf(str).length());
                sb.append("Sending ");
                sb.append(size);
                sb.append(" photoIds for ");
                sb.append(str);
                for (String str3 : StringsKt.chunked(sb.toString(), length)) {
                    String str4 = strArr[1];
                    StringBuilder sb2 = new StringBuilder(String.valueOf(str4).length() + 1 + String.valueOf(str3).length());
                    sb2.append(str4);
                    sb2.append(" ");
                    sb2.append(str3);
                    Log.d(strArr[0], sb2.toString());
                }
            }
            if (!this.zzi.zzc()) {
                String str5 = strArr[0];
                if (zzbne.zza() ? Log.isLoggable(str5, 3) : Log.isLoggable(str5, 4)) {
                    for (String str6 : StringsKt.chunked("Requested photos update when session is not active.", (4063 - strArr[1].length()) - strArr[0].length())) {
                        String str7 = strArr[1];
                        StringBuilder sb3 = new StringBuilder(String.valueOf(str7).length() + 1 + String.valueOf(str6).length());
                        sb3.append(str7);
                        sb3.append(" ");
                        sb3.append(str6);
                        Log.d(strArr[0], sb3.toString());
                    }
                }
                return new zzibp(zzibo.zzb);
            }
            zzavn zzavnVarZza = zzavo.zza();
            zzavnVarZza.zza(str);
            zzavnVarZza.zzb(list);
            Intrinsics.checkNotNullExpressionValue(zzavnVarZza, "addAllSelectedPhotoIds(...)");
            zzasg zzasgVarZzb = zzash.zzb();
            zzasgVarZzb.zzf(zzavnVarZza);
            zzjjo zzjjoVarZzR = zzasgVarZzb.zzR();
            Intrinsics.checkNotNullExpressionValue(zzjjoVarZzR, "build(...)");
            zziba zzibaVar = this.zze;
            zzidbVar.zzc = 1;
            objZze = zzibaVar.zze((zzash) zzjjoVarZzR, zzidbVar);
            if (objZze == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objZze);
        }
        zzasm zzasmVar = (zzasm) objZze;
        if (zzasmVar == null) {
            String[] strArr2 = this.zzj;
            if (Log.isLoggable(strArr2[0], 6)) {
                for (String str8 : StringsKt.chunked("Did not receive an update photo response from the channel.", (4063 - strArr2[1].length()) - strArr2[0].length())) {
                    String str9 = strArr2[1];
                    StringBuilder sb4 = new StringBuilder(String.valueOf(str9).length() + 1 + String.valueOf(str8).length());
                    sb4.append(str9);
                    sb4.append(" ");
                    sb4.append(str8);
                    Log.e(strArr2[0], sb4.toString());
                }
            }
            return new zzibp(zzibo.zza);
        }
        zzavl zzavlVarZzi = zzasmVar.zzi();
        Intrinsics.checkNotNullExpressionValue(zzavlVarZzi, "getMissingPhotos(...)");
        String[] strArr3 = this.zzj;
        String str10 = strArr3[0];
        if (zzbne.zza() ? Log.isLoggable(str10, 3) : Log.isLoggable(str10, 4)) {
            int length2 = (4063 - strArr3[1].length()) - strArr3[0].length();
            int iZzd = zzavlVarZzi.zzd();
            String string$ar$edu$4e6baf9f_0 = AbstractJsonLexerKt.NULL;
            new StringBuilder(String.valueOf(iZzd != 0 ? zzavk.toString$ar$edu$4e6baf9f_0(iZzd) : AbstractJsonLexerKt.NULL).length() + 32);
            if (iZzd != 0) {
                zzavk.toString$ar$edu$4e6baf9f_0(iZzd);
            }
            if (iZzd != 0) {
                string$ar$edu$4e6baf9f_0 = zzavk.toString$ar$edu$4e6baf9f_0(iZzd);
            }
            for (String str11 : StringsKt.chunked("Received updated photo response ".concat(String.valueOf(string$ar$edu$4e6baf9f_0)), length2)) {
                String str12 = strArr3[1];
                StringBuilder sb5 = new StringBuilder(String.valueOf(str12).length() + 1 + String.valueOf(str11).length());
                sb5.append(str12);
                sb5.append(" ");
                sb5.append(str11);
                Log.d(strArr3[0], sb5.toString());
            }
        }
        if (zzavlVarZzi.zzd() != zzavk.zzb) {
            return new zzibp(zzibo.zzc);
        }
        List listZza = zzavlVarZzi.zza();
        Intrinsics.checkNotNullExpressionValue(listZza, "getMissingPhotoIdsList(...)");
        return new zzibq(listZza);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzibs
    public final ValueStream zzh() {
        return this.zzt;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzibs
    public final String zzi() {
        return this.zzs;
    }
}
