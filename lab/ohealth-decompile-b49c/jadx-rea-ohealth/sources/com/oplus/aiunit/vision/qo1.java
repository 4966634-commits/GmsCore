package com.oplus.aiunit.vision;

import android.content.Context;
import android.util.Pair;
import com.heytap.wearable.dialer.proto.ContactSyncProto;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes2.dex */
public class qo1 extends dv9<ContactSyncProto.ContactSyncBlockNum, ContactSyncProto.ContactSyncBlockNum.Builder, w65> {
    public qo1(Context context, ov9<ContactSyncProto.ContactSyncBlockNum.Builder> ov9Var, ps9<w65> ps9Var) {
        super(context, ov9Var, ps9Var);
    }

    @Override // com.oplus.aiunit.vision.dv9
    public void A(long j, List<Integer> list, List<ContactSyncProto.ContactSyncBlockNum> list2) {
        ContactSyncProto.ContactSyncBlockNumList.Builder builderNewBuilder = ContactSyncProto.ContactSyncBlockNumList.newBuilder();
        builderNewBuilder.setSyncTime(j);
        for (ContactSyncProto.ContactSyncBlockNum contactSyncBlockNum : list2) {
            q44.d(q(), "onSync(), op = %d, id = %d, number = %s", Integer.valueOf(contactSyncBlockNum.getSyncStatusValue()), Long.valueOf(contactSyncBlockNum.getId()), kpl.a(contactSyncBlockNum.getOriginalNumber().getValue(), 2, 2));
            builderNewBuilder.addBlockNumList(contactSyncBlockNum);
        }
        Iterator<Integer> it = list.iterator();
        while (it.hasNext()) {
            builderNewBuilder.addSyncReasons(it.next().intValue());
        }
        com.heytap.health.watch.contactsync.a.t(n()).H(builderNewBuilder.build());
    }

    @Override // com.oplus.aiunit.vision.dv9
    public void B(boolean z, List<Integer> list, long j) {
        y(z);
    }

    @Override // com.oplus.aiunit.vision.dv9
    /* renamed from: I, reason: merged with bridge method [inline-methods] */
    public String o(ContactSyncProto.ContactSyncBlockNum contactSyncBlockNum) {
        return String.valueOf(contactSyncBlockNum.getId());
    }

    @Override // com.oplus.aiunit.vision.dv9
    /* renamed from: J, reason: merged with bridge method [inline-methods] */
    public ContactSyncProto.ContactSyncBlockNum z(Pair<ContactSyncProto.ContactSyncBlockNum.Builder, w65> pair) {
        ((ContactSyncProto.ContactSyncBlockNum.Builder) pair.first).setSyncStatusValue(((w65) pair.second).getStatus());
        return ((ContactSyncProto.ContactSyncBlockNum.Builder) pair.first).build();
    }

    @Override // com.oplus.aiunit.vision.dv9
    public dq9<ContactSyncProto.ContactSyncBlockNum.Builder, w65> l(String str, List<ContactSyncProto.ContactSyncBlockNum.Builder> list, List<w65> list2) {
        return new x88(str, list, list2);
    }

    @Override // com.oplus.aiunit.vision.dv9
    public String q() {
        return "BlockedPresenter" + kpl.a(p().getMacAddress(), 0, 2);
    }

    @Override // com.oplus.aiunit.vision.dv9
    public String r() {
        return "com.op.smartwear.native.blacklist.RECEIVER";
    }
}
