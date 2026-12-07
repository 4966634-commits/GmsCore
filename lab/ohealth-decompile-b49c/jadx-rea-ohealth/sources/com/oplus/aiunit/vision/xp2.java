package com.oplus.aiunit.vision;

import android.content.Context;
import android.util.Pair;
import com.heytap.wearable.dialer.proto.ContactSyncProto;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes2.dex */
public class xp2 extends dv9<ContactSyncProto.ContactSyncCallLog, ContactSyncProto.ContactSyncCallLog.Builder, x65> {
    public xp2(Context context, ov9<ContactSyncProto.ContactSyncCallLog.Builder> ov9Var, ps9<x65> ps9Var) {
        super(context, ov9Var, ps9Var);
    }

    @Override // com.oplus.aiunit.vision.dv9
    public void A(long j, List<Integer> list, List<ContactSyncProto.ContactSyncCallLog> list2) {
        ContactSyncProto.ContactSyncCallLogList.Builder builderNewBuilder = ContactSyncProto.ContactSyncCallLogList.newBuilder();
        builderNewBuilder.setSyncTime(j);
        for (ContactSyncProto.ContactSyncCallLog contactSyncCallLog : list2) {
            q44.d(q(), "onSync(), op = %d, id = %d, number = %s, date = %s", Integer.valueOf(contactSyncCallLog.getSyncStatusValue()), Long.valueOf(contactSyncCallLog.getId()), kpl.a(contactSyncCallLog.getNumber().getValue(), 2, 2), Long.valueOf(contactSyncCallLog.getDate()));
            builderNewBuilder.addCallLogList(contactSyncCallLog);
        }
        Iterator<Integer> it = list.iterator();
        while (it.hasNext()) {
            builderNewBuilder.addSyncReasons(it.next().intValue());
        }
        com.heytap.health.watch.contactsync.a.t(n()).I(builderNewBuilder.build());
    }

    @Override // com.oplus.aiunit.vision.dv9
    public void B(boolean z, List<Integer> list, long j) {
        y(z);
    }

    @Override // com.oplus.aiunit.vision.dv9
    /* renamed from: I, reason: merged with bridge method [inline-methods] */
    public String o(ContactSyncProto.ContactSyncCallLog contactSyncCallLog) {
        return String.valueOf(contactSyncCallLog.getId());
    }

    @Override // com.oplus.aiunit.vision.dv9
    /* renamed from: J, reason: merged with bridge method [inline-methods] */
    public ContactSyncProto.ContactSyncCallLog z(Pair<ContactSyncProto.ContactSyncCallLog.Builder, x65> pair) {
        ((ContactSyncProto.ContactSyncCallLog.Builder) pair.first).setSyncStatusValue(((x65) pair.second).getStatus());
        return ((ContactSyncProto.ContactSyncCallLog.Builder) pair.first).build();
    }

    @Override // com.oplus.aiunit.vision.dv9
    public dq9<ContactSyncProto.ContactSyncCallLog.Builder, x65> l(String str, List<ContactSyncProto.ContactSyncCallLog.Builder> list, List<x65> list2) {
        return new z88(str, list, list2);
    }

    @Override // com.oplus.aiunit.vision.dv9
    public String q() {
        return "CallsPresenter" + kpl.a(p().getMacAddress(), 0, 2);
    }

    @Override // com.oplus.aiunit.vision.dv9
    public String r() {
        return "com.op.smartwear.native.call.log.RECEIVER";
    }
}
