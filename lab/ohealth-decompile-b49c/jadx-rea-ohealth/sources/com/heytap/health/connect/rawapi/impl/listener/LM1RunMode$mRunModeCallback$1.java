package com.heytap.health.connect.rawapi.impl.listener;

import com.heytap.health.connect.rawapi.IHRunModeListener;
import com.heytap.health.connect.rawapi.impl.listener.LM0Heytap;
import com.heytap.health.connect.rawapi.impl.listener.LM1RunMode$mRunModeCallback$1;
import com.oplus.aiunit.vision.swa;
import com.oplus.aiunit.vision.t8h;
import com.oplus.wearable.linkservice.sdk.Node;
import java.util.HashSet;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

@Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J \u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H\u0016¨\u0006\t"}, d2 = {"com/heytap/health/connect/rawapi/impl/listener/LM1RunMode$mRunModeCallback$1", "Lcom/heytap/health/connect/rawapi/IHRunModeListener$Stub;", "onRunModeChanged", "", "node", "Lcom/oplus/wearable/linkservice/sdk/Node;", "preMode", "", "currentMode", "lib_heytapconnect_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLM1RunMode.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LM1RunMode.kt\ncom/heytap/health/connect/rawapi/impl/listener/LM1RunMode$mRunModeCallback$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,94:1\n1869#2,2:95\n*S KotlinDebug\n*F\n+ 1 LM1RunMode.kt\ncom/heytap/health/connect/rawapi/impl/listener/LM1RunMode$mRunModeCallback$1\n*L\n59#1:95,2\n*E\n"})
/* loaded from: classes8.dex */
public final class LM1RunMode$mRunModeCallback$1 extends IHRunModeListener.Stub {
    final /* synthetic */ LM1RunMode this$0;

    public LM1RunMode$mRunModeCallback$1(LM1RunMode lM1RunMode) {
        this.this$0 = lM1RunMode;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onRunModeChanged$lambda$2(LM1RunMode lM1RunMode, final Node node, final int i, final int i2) {
        try {
            lM1RunMode.mRunModeCallbackHolder.readLock();
            HashSet<t8h.a> hashSet = new HashSet(lM1RunMode.mRunModeCallbackHolder);
            lM1RunMode.mRunModeCallbackHolder.readUnLock();
            for (final t8h.a aVar : hashSet) {
                LM0Heytap.Companion companion = LM0Heytap.INSTANCE;
                LM0Heytap.q("onRunModeChanged", aVar, new Function0() { // from class: com.oplus.aiunit.vision.jna
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return LM1RunMode$mRunModeCallback$1.onRunModeChanged$lambda$2$lambda$1$lambda$0(aVar, node, i, i2);
                    }
                });
            }
        } catch (Throwable th) {
            lM1RunMode.mRunModeCallbackHolder.readUnLock();
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onRunModeChanged$lambda$2$lambda$1$lambda$0(t8h.a aVar, Node node, int i, int i2) {
        aVar.onRunModeChanged(node, i, i2);
        return Unit.INSTANCE;
    }

    @Override // com.heytap.health.connect.rawapi.IHRunModeListener
    public void onRunModeChanged(final Node node, final int preMode, final int currentMode) {
        Intrinsics.checkNotNullParameter(node, "node");
        swa mClientExecutor = this.this$0.getMClientExecutor();
        final LM1RunMode lM1RunMode = this.this$0;
        mClientExecutor.g(new Runnable() { // from class: com.oplus.aiunit.vision.ina
            @Override // java.lang.Runnable
            public final void run() {
                LM1RunMode$mRunModeCallback$1.onRunModeChanged$lambda$2(lM1RunMode, node, preMode, currentMode);
            }
        });
    }
}
