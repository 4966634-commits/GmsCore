package com.oplus.aiunit.vision;

import com.heytap.health.watch.watchapp.proto.WatchAppProto$AppCommandMsg;
import com.heytap.health.watch.watchapp.proto.WatchAppProto$MsgBody;
import com.heytap.health.watch.watchapp.proto.WatchAppProto$OperateType;
import com.heytap.health.watch.watchapp.proto.WatchAppProto$PrivacyAgreement;

/* loaded from: classes10.dex */
public class dye extends i7<WatchAppProto$PrivacyAgreement> {
    public final WatchAppProto$OperateType a;

    public dye(WatchAppProto$OperateType watchAppProto$OperateType, ft9<WatchAppProto$PrivacyAgreement> ft9Var) {
        super(2, ft9Var);
        this.a = watchAppProto$OperateType;
    }

    public static dye a(ft9<WatchAppProto$PrivacyAgreement> ft9Var) {
        return new dye(WatchAppProto$OperateType.AGREEMENT_OPEN, ft9Var);
    }

    public static dye b(ft9<WatchAppProto$PrivacyAgreement> ft9Var) {
        return new dye(WatchAppProto$OperateType.AGREEMENT_QUERY, ft9Var);
    }

    @Override // com.oplus.aiunit.vision.i7
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public WatchAppProto$PrivacyAgreement getWatchAppProtoType(WatchAppProto$AppCommandMsg watchAppProto$AppCommandMsg) {
        return watchAppProto$AppCommandMsg.getBody().getPrivacyAgreement();
    }

    @Override // com.oplus.aiunit.vision.i7
    public WatchAppProto$MsgBody getMsgRequestBody() {
        return WatchAppProto$MsgBody.newBuilder().setPrivacyAgreement(WatchAppProto$PrivacyAgreement.newBuilder().setOperateType(this.a).build()).build();
    }
}
