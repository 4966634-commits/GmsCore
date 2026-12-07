package com.oplus.aiunit.vision;

import com.heytap.health.watch.watchface.proto.Proto;
import com.heytap.health.watch0.watchface.business.main.bean.WatchIdInfo;
import java.util.List;

/* loaded from: classes2.dex */
public class e8h extends t51 {
    public d8h h;
    public l8h i;
    public x30 j;

    public class a implements bed<WatchIdInfo> {
        public final /* synthetic */ Proto.WatchFaceMessage i;

        public a(Proto.WatchFaceMessage watchFaceMessage) {
            this.i = watchFaceMessage;
        }

        @Override // com.oplus.aiunit.vision.bed
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onNext(WatchIdInfo watchIdInfo) {
            e8h.this.s(this.i);
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onComplete() {
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onError(Throwable th) {
            hnp.g("RsWfDataManager", "[onError] onError " + th);
            e8h.this.s(this.i);
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onSubscribe(io.reactivex.rxjava3.disposables.a aVar) {
        }
    }

    public e8h(Proto.DeviceInfo deviceInfo) {
        super(deviceInfo);
    }

    @Override // com.oplus.aiunit.vision.t51
    public w71 a() {
        l8h l8hVar = new l8h(this);
        this.i = l8hVar;
        d8h d8hVar = new d8h(this, l8hVar);
        this.h = d8hVar;
        return d8hVar;
    }

    @Override // com.oplus.aiunit.vision.t51
    public void l(Proto.WatchFaceMessage watchFaceMessage) {
        if (this.j == null) {
            this.j = new x30(this.c);
        }
        this.j.g(watchFaceMessage);
    }

    @Override // com.oplus.aiunit.vision.t51
    public void m(Proto.WatchFaceMessage watchFaceMessage) {
        hnp.b("RsWfDataManager", "[onGetAppChangeEventMsg] --> " + watchFaceMessage.getHeader().getActionAnchor());
    }

    @Override // com.oplus.aiunit.vision.t51
    public void n(Proto.WatchFaceMessage watchFaceMessage) {
        synchronized (e8h.class) {
            try {
                Proto.MessageEnhanceBody enhanceBody = watchFaceMessage.getEnhanceBody();
                if (enhanceBody == null) {
                    hnp.b("RsWfDataManager", "[onGetBaseEventMsg] --> enhanceBody==null");
                    return;
                }
                Proto.WfBaseEventMessage baseEventMsg = enhanceBody.getBaseEventMsg();
                if (baseEventMsg == null) {
                    hnp.b("RsWfDataManager", "[onGetBaseEventMsg] --> baseEventMsg==null");
                    return;
                }
                List<Proto.WfEntity> operateWfList = baseEventMsg.getOperateWfList();
                if (operateWfList.isEmpty()) {
                    hnp.b("RsWfDataManager", "[onGetBaseEventMsg] --> operateWfList is empty");
                    return;
                }
                int eventType = baseEventMsg.getEventType();
                if (eventType == 1) {
                    this.h.d(operateWfList);
                } else if (eventType == 2) {
                    this.h.f(operateWfList);
                } else if (eventType == 0) {
                    this.h.g(operateWfList);
                } else if (eventType == 4) {
                    this.h.e(operateWfList);
                } else if (eventType == 3) {
                    hnp.b("RsWfDataManager", "[onGetBaseEventMsg] --> watch can not sort wf");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.oplus.aiunit.vision.t51
    public void o(Proto.WatchFaceMessage watchFaceMessage) {
        this.d.o(this.c.getModel(), this.c.getSku()).subscribe(new a(watchFaceMessage));
    }

    @Override // com.oplus.aiunit.vision.t51
    public void p(Proto.WatchFaceMessage watchFaceMessage) {
        Proto.MessageHeader header = watchFaceMessage.getHeader();
        if (header.getCommandId() == 16) {
            Proto.AskStatusResp askStatusRespMsg = watchFaceMessage.getEnhanceBody().getAskStatusRespMsg();
            if (askStatusRespMsg.getResult() == 1) {
                g7l.a(-1, 16);
                return;
            } else if (askStatusRespMsg.getResult() == 2) {
                iin.e("手表电量过低");
                return;
            } else {
                if (askStatusRespMsg.getResult() == 3) {
                    iin.e(jf8.a().getString(com.heytap.health.watch0.watchface.R$string.watch_face_store_fail));
                    return;
                }
                return;
            }
        }
        if (header.getCommandId() == 17) {
            int installResult = watchFaceMessage.getEnhanceBody().getInstallStatusRespMsg().getInstallResult();
            hnp.d("RsWfDataManager", "[onGetUniformMsg] --> installResult=" + installResult);
            if (installResult == 0 || installResult == 4) {
                g7l.a(9, 17);
            } else if (installResult == 3) {
                g7l.a(8, 17);
            }
        }
    }

    public final void s(Proto.WatchFaceMessage watchFaceMessage) {
        synchronized (e8h.class) {
            this.i.k(watchFaceMessage);
        }
    }
}
