package com.heytap.health.watch.initializer;

import android.util.ArraySet;
import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import com.heytap.health.rpc.RpcMsg;
import com.heytap.health.rpc.host.RpcMsgAPI;
import com.heytap.health.watch.initializer.WatchFaceMainInitializer;
import com.heytap.health.watch.watchface.business.mine.sharecode.card.TemplateShareTaskManager;
import com.heytap.health.watchface.WatchFaceApi;
import com.heytap.health.watchface.utils.WifiP2pHelper;
import com.oplus.aiunit.vision.a04;
import com.oplus.aiunit.vision.add;
import com.oplus.aiunit.vision.atc;
import com.oplus.aiunit.vision.cxe;
import com.oplus.aiunit.vision.d26;
import com.oplus.aiunit.vision.hnp;
import com.oplus.aiunit.vision.jf8;
import com.oplus.aiunit.vision.k8m;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.ml0;
import com.oplus.aiunit.vision.mvc;
import com.oplus.aiunit.vision.ocd;
import com.oplus.aiunit.vision.odd;
import com.oplus.aiunit.vision.oya;
import com.oplus.aiunit.vision.pz8;
import com.oplus.aiunit.vision.u1;
import com.oplus.aiunit.vision.up4;
import com.oplus.aiunit.vision.y6a;
import com.oplus.wearable.linkservice.sdk.Node;

@Keep
/* loaded from: classes2.dex */
public class WatchFaceMainInitializer extends y6a {
    private static final String TAG = "WatchFaceMainInitializer";

    public class a implements up4.b {
        public a() {
        }

        public static /* synthetic */ void a(String str, add addVar) {
            cxe.e().i(str, true);
            addVar.onComplete();
        }

        @Override // com.oplus.aiunit.vision.up4.b
        public void J(@NonNull Node node, @NonNull mvc mvcVar) {
            final String nodeId = node.getNodeId();
            if (mvcVar == mvc.j.e) {
                hnp.a(WatchFaceMainInitializer.TAG, "onNodeStatusChanged UnBond node " + node);
                ((WatchFaceApi) u1.c().a("/watch_face/getCurrentPreview").navigation()).E(node.getModel(), nodeId);
                return;
            }
            if (mvcVar == mvc.a.e) {
                hnp.a(WatchFaceMainInitializer.TAG, "onNodeStatusChanged NodeConn node " + node);
                k8m.f().m(nodeId);
                ocd.q(new odd() { // from class: com.oplus.aiunit.vision.mvo
                    @Override // com.oplus.aiunit.vision.odd
                    public final void a(add addVar) {
                        WatchFaceMainInitializer.a.a(nodeId, addVar);
                    }
                }).D0(pz8.a()).h0(pz8.a()).c();
            }
        }

        @Override // com.oplus.aiunit.vision.up4.b
        public void getInterestingStatus(@NonNull ArraySet<mvc> arraySet) {
            arraySet.add(mvc.a.e);
            arraySet.add(mvc.j.e);
        }
    }

    public static /* synthetic */ void a(Throwable th) {
        WifiP2pHelper.c();
        hnp.g(TAG, "RpcMsgAPI throwable " + th);
    }

    public static /* synthetic */ void b(RpcMsg rpcMsg, add addVar) {
        hnp.a(TAG, "RpcMsgAPI onMsgReceived " + rpcMsg);
        atc.a.d(rpcMsg);
        addVar.onComplete();
    }

    public static /* synthetic */ void c(Object obj) {
    }

    public static /* synthetic */ void d(int i, final RpcMsg rpcMsg) {
        if (i == 2 || i == 3 || (i == 9527 && !ml0.p())) {
            ocd.q(new odd() { // from class: com.oplus.aiunit.vision.jvo
                @Override // com.oplus.aiunit.vision.odd
                public final void a(add addVar) {
                    WatchFaceMainInitializer.b(rpcMsg, addVar);
                }
            }).D0(pz8.a()).h0(pz8.a()).b(new a04() { // from class: com.oplus.aiunit.vision.kvo
                @Override // com.oplus.aiunit.vision.a04
                public final void accept(Object obj) {
                    WatchFaceMainInitializer.c(obj);
                }
            }, new a04() { // from class: com.oplus.aiunit.vision.lvo
                @Override // com.oplus.aiunit.vision.a04
                public final void accept(Object obj) {
                    WatchFaceMainInitializer.a((Throwable) obj);
                }
            });
        }
    }

    private void registerRpcListener() {
        RpcMsgAPI.a.k(new oya() { // from class: com.oplus.aiunit.vision.ivo
            @Override // com.oplus.aiunit.vision.oya
            public final void onMsgReceived(int i, RpcMsg rpcMsg) {
                WatchFaceMainInitializer.d(i, rpcMsg);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.y6a
    public int configPriority() {
        return 200;
    }

    @Override // com.oplus.aiunit.vision.y6a
    public int configProcess() {
        return 1;
    }

    @Override // com.oplus.aiunit.vision.y6a
    public void init() {
        hnp.d(TAG, "init");
        d26 d26Var = lo4.devicePrimary;
        d26Var.messageApi.c(13, "/watch_face/MessageReceiveClient");
        d26Var.nodeApi.b(new a());
        DeviceBondListener.j.f();
        registerRpcListener();
        TemplateShareTaskManager.a.P(jf8.a());
    }
}
