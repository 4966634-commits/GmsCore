package com.oplus.aiunit.vision;

import android.text.TextUtils;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.store.installer.exception.WfInstallExceptionType;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.store.installer.exception.WfInstallThrowable;
import com.heytap.health.watch.watchface.proto.Proto;
import com.oplus.aiunit.vision.up4;
import com.oplus.wearable.linkservice.sdk.Node;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes2.dex */
public class enp {
    public add<Boolean> a;

    public class a implements up4.a {
        public a() {
        }

        @Override // com.oplus.aiunit.vision.up4.a
        public void onPeerConnected(Node node) {
        }

        @Override // com.oplus.aiunit.vision.up4.a
        public void onPeerDisconnected(Node node) {
            if (enp.this.a == null || enp.this.a.isDisposed()) {
                return;
            }
            enp.this.a.onError(new WfInstallThrowable(WfInstallExceptionType.EXCEPTION_SEND_MSG_FAILED, "device disconnect error."));
        }
    }

    public class b extends s6 {
        public final /* synthetic */ String e;
        public final /* synthetic */ add f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Proto.WatchFaceMessage watchFaceMessage, String str, add addVar) {
            super(watchFaceMessage);
            this.e = str;
            this.f = addVar;
        }

        @Override // com.oplus.aiunit.vision.h6c
        public void a() {
            hnp.a("WfInstallSyncWatchClient", "[requestSendFile] onSendSuccess uniqueId = " + this.e);
            enp.this.a = this.f;
        }

        @Override // com.oplus.aiunit.vision.h6c
        public void b(int i) {
            hnp.g("WfInstallSyncWatchClient", "[requestSendFile] onSendFail reason = " + i);
            add addVar = this.f;
            if (addVar == null || addVar.isDisposed()) {
                return;
            }
            this.f.onError(new WfInstallThrowable(i == 11 ? WfInstallExceptionType.EXCEPTION_SEND_FAILED_FBE : WfInstallExceptionType.EXCEPTION_SEND_MSG_FAILED, ""));
        }
    }

    public static class c {
        public static final enp a = new enp();
    }

    public static /* synthetic */ udd b(String str, int i, Boolean bool) {
        try {
            return iop.w(str, i);
        } catch (Exception unused) {
            return ocd.K(new WfInstallThrowable(WfInstallExceptionType.EXCEPTION_SEND_MSG_FAILED, "send msg to set current or style failed."));
        }
    }

    public static enp i() {
        return c.a;
    }

    public void h(String str) {
        if (TextUtils.isEmpty(str)) {
            hnp.g("WfInstallSyncWatchClient", "[cancelSendWf] taskId = null,and return .");
        } else {
            rlp.l().k(str).D0(mqh.d()).h0(mqh.d()).b(new a04() { // from class: com.oplus.aiunit.vision.anp
                @Override // com.oplus.aiunit.vision.a04
                public final void accept(Object obj) {
                    hnp.a("WfInstallSyncWatchClient", "[cancelSendWf] onNext id = " + ((String) obj));
                }
            }, new a04() { // from class: com.oplus.aiunit.vision.bnp
                @Override // com.oplus.aiunit.vision.a04
                public final void accept(Object obj) {
                    hnp.g("WfInstallSyncWatchClient", "[cancelSendWf] onError  = " + ((Throwable) obj).getMessage());
                }
            });
        }
    }

    public final void j(Proto.WatchFaceMessage watchFaceMessage) {
        hnp.a("WfInstallSyncWatchClient", "[handleAskStatusRespMessage] message " + watchFaceMessage);
        Proto.AskStatusResp askStatusRespMsg = watchFaceMessage.getEnhanceBody().getAskStatusRespMsg();
        if (askStatusRespMsg != null) {
            int result = askStatusRespMsg.getResult();
            askStatusRespMsg.getFileUnique();
            add<Boolean> addVar = this.a;
            if (addVar != null && !addVar.isDisposed()) {
                if (result == 1) {
                    this.a.onNext(Boolean.TRUE);
                } else {
                    this.a.onError(new WfInstallThrowable(result == 2 ? WfInstallExceptionType.EXCEPTION_LOW_POWER : WfInstallExceptionType.EXCEPTION_LOW_MEMORY, ""));
                }
            }
            this.a = null;
        }
    }

    public void k(int i, Proto.WatchFaceMessage watchFaceMessage) {
        if (i == 16) {
            j(watchFaceMessage);
        } else {
            l(watchFaceMessage);
        }
    }

    public final void l(Proto.WatchFaceMessage watchFaceMessage) {
        hnp.a("WfInstallSyncWatchClient", "[handleInstallStatusRespMessage] message " + watchFaceMessage);
        Proto.InstallStatusResp installStatusRespMsg = watchFaceMessage.getEnhanceBody().getInstallStatusRespMsg();
        if (installStatusRespMsg != null) {
            int installResult = installStatusRespMsg.getInstallResult();
            installStatusRespMsg.getWfUnique();
            add<Boolean> addVar = this.a;
            if (addVar != null && !addVar.isDisposed()) {
                if (installResult == 3) {
                    this.a.onNext(Boolean.TRUE);
                } else if (installResult == 1 || installResult == 2) {
                    hnp.a("WfInstallSyncWatchClient", "[handleInstallStatusRespMessage] message CHECK_SUCCESS_VALUE and START_INSTALL_VALUE,and return ");
                    return;
                } else if (installResult == 0) {
                    this.a.onError(new WfInstallThrowable(WfInstallExceptionType.EXCEPTION_CHECK_FAILED, ""));
                } else if (installResult == 4) {
                    this.a.onError(new WfInstallThrowable(WfInstallExceptionType.EXCEPTION_INSTALL_FAILED, ""));
                }
            }
            this.a = null;
        }
    }

    public final /* synthetic */ void m(String str, int i, add addVar) throws Throwable {
        Proto.AskStatus.Builder builderNewBuilder = Proto.AskStatus.newBuilder();
        builderNewBuilder.setFileUnique(str);
        builderNewBuilder.setFileSize(i);
        Proto.MessageEnhanceBody.Builder builderNewBuilder2 = Proto.MessageEnhanceBody.newBuilder();
        builderNewBuilder2.setAskStatusMsg(builderNewBuilder.build());
        Proto.WatchFaceMessage watchFaceMessageB = rvo.b(15, builderNewBuilder2.build());
        e6c.b().i(watchFaceMessageB, new b(watchFaceMessageB, str, addVar));
    }

    public final /* synthetic */ void n(add addVar) throws Throwable {
        this.a = addVar;
    }

    public final void o() {
        lo4.devicePrimary.nodeApi.h(new a());
    }

    @NotNull
    public udd<Boolean> p(final String str, final int i) {
        return ocd.q(new odd() { // from class: com.oplus.aiunit.vision.dnp
            @Override // com.oplus.aiunit.vision.odd
            public final void a(add addVar) throws Throwable {
                this.a.m(str, i, addVar);
            }
        });
    }

    @NotNull
    public ocd<Boolean> q(final String str, final int i) {
        return ocd.d0(Boolean.TRUE).N(new g98() { // from class: com.oplus.aiunit.vision.zmp
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return enp.b(str, i, (Boolean) obj);
            }
        });
    }

    public ocd<ao7> r(String str) {
        return rlp.l().D("WF://wf/add", str);
    }

    @NotNull
    public udd<Boolean> s() {
        hnp.a("WfInstallSyncWatchClient", "[waitInstallMsg] wait install msg ...");
        return ocd.q(new odd() { // from class: com.oplus.aiunit.vision.cnp
            @Override // com.oplus.aiunit.vision.odd
            public final void a(add addVar) throws Throwable {
                this.a.n(addVar);
            }
        });
    }

    public enp() {
        o();
    }
}
