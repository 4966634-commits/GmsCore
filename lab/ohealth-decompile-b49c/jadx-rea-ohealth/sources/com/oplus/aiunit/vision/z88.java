package com.oplus.aiunit.vision;

import com.heytap.wearable.dialer.proto.ContactSyncProto;
import com.oplus.aiunit.vision.dq9;
import java.util.List;
import java.util.Objects;

/* loaded from: classes2.dex */
public class z88 extends dq9<ContactSyncProto.ContactSyncCallLog.Builder, x65> {
    public z88(String str, List<ContactSyncProto.ContactSyncCallLog.Builder> list, List<x65> list2) {
        super(str, list, list2, new dq9.a() { // from class: com.oplus.aiunit.vision.y88
            @Override // com.oplus.aiunit.vision.dq9.a
            public final int a(Object obj, os9 os9Var) {
                return Long.compare(((ContactSyncProto.ContactSyncCallLog.Builder) obj).getDate(), ((x65) os9Var).c());
            }
        });
    }

    @Override // com.oplus.aiunit.vision.dq9
    /* renamed from: n, reason: merged with bridge method [inline-methods] */
    public x65 a(ContactSyncProto.ContactSyncCallLog.Builder builder) {
        x65 x65Var = new x65(f(), builder.getId());
        if (builder.hasNumber()) {
            x65Var.k(builder.getNumber().getValue());
        }
        x65Var.i(builder.getDate());
        x65Var.j(builder.getLastModified());
        return x65Var;
    }

    @Override // com.oplus.aiunit.vision.dq9
    /* renamed from: o, reason: merged with bridge method [inline-methods] */
    public ContactSyncProto.ContactSyncCallLog.Builder b(x65 x65Var) {
        ContactSyncProto.ContactSyncCallLog.Builder lastModified = ContactSyncProto.ContactSyncCallLog.newBuilder().setId(x65Var.d()).setDate(x65Var.c()).setLastModified(x65Var.e());
        Objects.requireNonNull(lastModified);
        y1f.a(new zp2(lastModified), x65Var.g());
        return lastModified;
    }

    @Override // com.oplus.aiunit.vision.dq9
    /* renamed from: p, reason: merged with bridge method [inline-methods] */
    public boolean g(ContactSyncProto.ContactSyncCallLog.Builder builder, x65 x65Var) {
        return builder.getLastModified() == x65Var.e();
    }
}
