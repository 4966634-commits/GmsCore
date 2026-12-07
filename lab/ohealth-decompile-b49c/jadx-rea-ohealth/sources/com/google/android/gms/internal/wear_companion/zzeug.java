package com.google.android.gms.internal.wear_companion;

import com.google.android.gms.wearable.Node;
import com.google.android.gms.wearable.NodeClient;
import com.google.android.libraries.wear.common.result.Result;
import com.oplus.aiunit.vision.nkm;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.channels.ChannelsKt;
import kotlinx.coroutines.channels.ProducerScope;

/* loaded from: classes3.dex */
final class zzeug extends SuspendLambda implements Function2 {
    public static final /* synthetic */ int zzd = 0;
    Object zza;
    int zzb;
    final /* synthetic */ NodeClient zzc;
    private /* synthetic */ Object zze;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzeug(NodeClient nodeClient, Continuation continuation) {
        super(2, continuation);
        this.zzc = nodeClient;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void zzb(ProducerScope producerScope, List list) {
        Intrinsics.checkNotNull(list);
        ChannelsKt.trySendBlocking(producerScope, CollectionsKt.toSet(list));
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        zzeug zzeugVar = new zzeug(this.zzc, continuation);
        zzeugVar.zze = obj;
        return zzeugVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzeug) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x00ab, code lost:
    
        if (kotlinx.coroutines.channels.ProduceKt.awaitClose(r2, r3, r7) != r0) goto L27;
     */
    /* JADX WARN: Removed duplicated region for block: B:23:0x008c  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        final NodeClient.OnConnectedNodesListener onConnectedNodesListener;
        ProducerScope producerScope;
        Object zza;
        Object objZzb;
        ProducerScope producerScope2;
        Object objM4798errorOrNullimpl;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zzb;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            final ProducerScope producerScope3 = (ProducerScope) this.zze;
            onConnectedNodesListener = new NodeClient.OnConnectedNodesListener() { // from class: com.google.android.gms.internal.wear_companion.zzeuf
                @Override // com.google.android.gms.wearable.NodeClient.OnConnectedNodesListener, com.google.android.gms.wearable.zzs
                public final /* synthetic */ void onConnectedNodes(List list) {
                    zzeug.zzb(producerScope3, list);
                }
            };
            nkm<List<Node>> connectedNodes = this.zzc.getConnectedNodes();
            Intrinsics.checkNotNullExpressionValue(connectedNodes, "getConnectedNodes(...)");
            this.zze = producerScope3;
            this.zza = onConnectedNodesListener;
            this.zzb = 1;
            Object objZzc = zzbiy.zzc(connectedNodes, this);
            if (objZzc != coroutine_suspended) {
                producerScope = producerScope3;
                zza = objZzc;
            }
            return coroutine_suspended;
        }
        if (i == 1) {
            onConnectedNodesListener = (NodeClient.OnConnectedNodesListener) this.zza;
            producerScope = (ProducerScope) this.zze;
            ResultKt.throwOnFailure(obj);
            zza = ((Result) obj).getZza();
        } else {
            if (i != 2) {
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            }
            onConnectedNodesListener = (NodeClient.OnConnectedNodesListener) this.zza;
            producerScope2 = (ProducerScope) this.zze;
            ResultKt.throwOnFailure(obj);
            objZzb = ((Result) obj).getZza();
            objM4798errorOrNullimpl = Result.m4798errorOrNullimpl(objZzb);
            if (objM4798errorOrNullimpl != null) {
                producerScope2.close(new IllegalStateException("Failed to register connected nodes listener", (Exception) objM4798errorOrNullimpl));
            }
            final NodeClient nodeClient = this.zzc;
            Function0 function0 = new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzeue
                @Override // kotlin.jvm.functions.Function0
                public final /* synthetic */ Object invoke() {
                    nodeClient.removeConnectedNodesListener(onConnectedNodesListener);
                    return Unit.INSTANCE;
                }
            };
            this.zze = null;
            this.zza = null;
            this.zzb = 3;
        }
        if (Result.m4803isSuccessimpl(zza)) {
            List<Node> listEmptyList = (List) zza;
            if (listEmptyList == null) {
                listEmptyList = CollectionsKt.emptyList();
            }
            onConnectedNodesListener.onConnectedNodes(listEmptyList);
        }
        nkm<Void> nkmVarAddConnectedNodesListener = this.zzc.addConnectedNodesListener(onConnectedNodesListener);
        Intrinsics.checkNotNullExpressionValue(nkmVarAddConnectedNodesListener, "addConnectedNodesListener(...)");
        this.zze = producerScope;
        this.zza = onConnectedNodesListener;
        this.zzb = 2;
        objZzb = zzbiy.zzb(nkmVarAddConnectedNodesListener, this);
        if (objZzb != coroutine_suspended) {
            producerScope2 = producerScope;
            objM4798errorOrNullimpl = Result.m4798errorOrNullimpl(objZzb);
            if (objM4798errorOrNullimpl != null) {
            }
            final NodeClient nodeClient2 = this.zzc;
            Function0 function02 = new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzeue
                @Override // kotlin.jvm.functions.Function0
                public final /* synthetic */ Object invoke() {
                    nodeClient2.removeConnectedNodesListener(onConnectedNodesListener);
                    return Unit.INSTANCE;
                }
            };
            this.zze = null;
            this.zza = null;
            this.zzb = 3;
        }
        return coroutine_suspended;
    }
}
