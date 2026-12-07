package com.google.android.gms.internal.wear_companion;

import com.google.android.gms.wearable.MessageClient;
import com.oplus.aiunit.vision.nkm;
import com.oplus.aiunit.vision.nlm;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;

/* loaded from: classes3.dex */
public abstract class zzbld {
    private final MessageClient.RpcService zza;
    private final CoroutineScope zzb;

    public zzbld(CoroutineDispatcher mainDispatcher) {
        Intrinsics.checkNotNullParameter(mainDispatcher, "mainDispatcher");
        this.zzb = CoroutineScopeKt.CoroutineScope(mainDispatcher);
        this.zza = new MessageClient.RpcService() { // from class: com.google.android.gms.internal.wear_companion.zzblc
            @Override // com.google.android.gms.wearable.MessageClient.RpcService
            public final /* synthetic */ nkm onRequest(String str, String str2, byte[] bArr) {
                return zzbld.zzc(this.zza, str, str2, bArr);
            }
        };
    }

    public static /* synthetic */ nkm zzc(zzbld zzbldVar, String str, String str2, byte[] bArr) {
        nlm nlmVar = new nlm();
        BuildersKt__Builders_commonKt.launch$default(zzbldVar.zzb, null, null, new zzblb(zzbldVar, str, str2, bArr, nlmVar, null), 3, null);
        return nlmVar.a();
    }

    public final MessageClient.RpcService zza() {
        return this.zza;
    }

    public abstract Object zzb(String str, String str2, byte[] bArr, Continuation continuation);
}
