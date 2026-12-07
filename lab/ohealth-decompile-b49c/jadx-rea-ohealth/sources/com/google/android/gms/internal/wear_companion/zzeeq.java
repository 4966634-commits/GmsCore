package com.google.android.gms.internal.wear_companion;

import android.content.Context;
import androidx.media3.session.MediaController;
import androidx.media3.session.SessionToken;
import java.util.UUID;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.SharedFlowKt;

/* loaded from: classes3.dex */
public final class zzeeq {
    private final CoroutineDispatcher zza;
    private final Context zzb;
    private final zzeec zzc;
    private final zzejt zzd;
    private final zzekj zze;
    private final zzegh zzf;
    private final zzehf zzg;
    private final zzbhg zzh;

    public zzeeq(CoroutineDispatcher mainDispatcher, Context context, zzeec adaptiveAssetFactory, zzejt certificateHistorySupplier, zzbhg clock, zzekj mediaNotificationTracker, zzegh mediaControllerFactory, zzehf mediaRoutesRepositoryFactory) {
        Intrinsics.checkNotNullParameter(mainDispatcher, "mainDispatcher");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(adaptiveAssetFactory, "adaptiveAssetFactory");
        Intrinsics.checkNotNullParameter(certificateHistorySupplier, "certificateHistorySupplier");
        Intrinsics.checkNotNullParameter(clock, "clock");
        Intrinsics.checkNotNullParameter(mediaNotificationTracker, "mediaNotificationTracker");
        Intrinsics.checkNotNullParameter(mediaControllerFactory, "mediaControllerFactory");
        Intrinsics.checkNotNullParameter(mediaRoutesRepositoryFactory, "mediaRoutesRepositoryFactory");
        this.zza = mainDispatcher;
        this.zzb = context;
        this.zzc = adaptiveAssetFactory;
        this.zzd = certificateHistorySupplier;
        this.zzh = clock;
        this.zze = mediaNotificationTracker;
        this.zzf = mediaControllerFactory;
        this.zzg = mediaRoutesRepositoryFactory;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zza(SessionToken sessionToken, zzeld zzeldVar, Continuation continuation) {
        zzeeo zzeeoVar;
        MutableSharedFlow mutableSharedFlow;
        zzeld zzeldVar2;
        SessionToken sessionToken2 = sessionToken;
        if (continuation instanceof zzeeo) {
            zzeeoVar = (zzeeo) continuation;
            int i = zzeeoVar.zzd;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzeeoVar.zzd = i - Integer.MIN_VALUE;
            } else {
                zzeeoVar = new zzeeo(this, continuation);
            }
        }
        Object obj = zzeeoVar.zzb;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzeeoVar.zzd;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            final MutableSharedFlow mutableSharedFlowMutableSharedFlow$default = SharedFlowKt.MutableSharedFlow$default(0, 1, BufferOverflow.DROP_OLDEST, 1, null);
            zzegh zzeghVar = this.zzf;
            Function1 function1 = new Function1() { // from class: com.google.android.gms.internal.wear_companion.zzeen
                @Override // kotlin.jvm.functions.Function1
                public final /* synthetic */ Object invoke(Object obj2) {
                    MediaController.Builder create = (MediaController.Builder) obj2;
                    Intrinsics.checkNotNullParameter(create, "$this$create");
                    create.setListener(new zzeep(mutableSharedFlowMutableSharedFlow$default));
                    return Unit.INSTANCE;
                }
            };
            zzeeoVar.zze = sessionToken2;
            zzeeoVar.zzf = zzeldVar;
            zzeeoVar.zza = mutableSharedFlowMutableSharedFlow$default;
            zzeeoVar.zzd = 1;
            Object objZza = zzeghVar.zza(sessionToken2, function1, zzeeoVar);
            if (objZza == coroutine_suspended) {
                return coroutine_suspended;
            }
            mutableSharedFlow = mutableSharedFlowMutableSharedFlow$default;
            obj = objZza;
            zzeldVar2 = zzeldVar;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            MutableSharedFlow mutableSharedFlow2 = (MutableSharedFlow) zzeeoVar.zza;
            zzeld zzeldVar3 = zzeeoVar.zzf;
            SessionToken sessionToken3 = zzeeoVar.zze;
            ResultKt.throwOnFailure(obj);
            mutableSharedFlow = mutableSharedFlow2;
            sessionToken2 = sessionToken3;
            zzeldVar2 = zzeldVar3;
        }
        zzehf zzehfVar = this.zzg;
        MediaController mediaController = (MediaController) obj;
        String packageName = sessionToken2.getPackageName();
        Intrinsics.checkNotNullExpressionValue(packageName, "getPackageName(...)");
        zzehd zzehdVarZza = zzehfVar.zza(packageName, zzeem.zza);
        String packageName2 = sessionToken2.getPackageName();
        Intrinsics.checkNotNullExpressionValue(packageName2, "getPackageName(...)");
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        SessionToken connectedToken = mediaController.getConnectedToken();
        return new zzegc(packageName2, string, mediaController, zzeldVar2, connectedToken != null && connectedToken.getSessionVersion() >= 1000000, mutableSharedFlow, this.zza, this.zzb, this.zzc, this.zzd, this.zzh, this.zze, zzehdVarZza, null);
    }
}
