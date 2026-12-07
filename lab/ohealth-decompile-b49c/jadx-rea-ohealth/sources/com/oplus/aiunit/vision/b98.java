package com.oplus.aiunit.vision;

import com.heytap.wearable.dialer.proto.ContactSyncProto;
import com.oplus.aiunit.vision.dq9;
import java.util.List;

/* loaded from: classes2.dex */
public class b98 extends dq9<ContactSyncProto.ContactSyncContact.Builder, a75> {
    public b98(String str, List<ContactSyncProto.ContactSyncContact.Builder> list, List<a75> list2) {
        super(str, list, list2, new dq9.a() { // from class: com.oplus.aiunit.vision.a98
            @Override // com.oplus.aiunit.vision.dq9.a
            public final int a(Object obj, os9 os9Var) {
                return Long.compare(((ContactSyncProto.ContactSyncContact.Builder) obj).getContactId(), ((a75) os9Var).c());
            }
        });
    }

    @Override // com.oplus.aiunit.vision.dq9
    /* renamed from: n, reason: merged with bridge method [inline-methods] */
    public a75 a(ContactSyncProto.ContactSyncContact.Builder builder) {
        a75 a75Var = new a75(f(), builder.getContactId());
        a75Var.i(builder.getContactLastUpdatedTimestamp());
        return a75Var;
    }

    @Override // com.oplus.aiunit.vision.dq9
    /* renamed from: o, reason: merged with bridge method [inline-methods] */
    public ContactSyncProto.ContactSyncContact.Builder b(a75 a75Var) {
        return ContactSyncProto.ContactSyncContact.newBuilder().setContactId(a75Var.c());
    }

    @Override // com.oplus.aiunit.vision.dq9
    /* renamed from: p, reason: merged with bridge method [inline-methods] */
    public boolean g(ContactSyncProto.ContactSyncContact.Builder builder, a75 a75Var) {
        return builder.getContactLastUpdatedTimestamp() == a75Var.e();
    }
}
