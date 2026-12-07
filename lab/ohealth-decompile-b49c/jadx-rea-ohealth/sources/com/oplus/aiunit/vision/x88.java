package com.oplus.aiunit.vision;

import com.heytap.wearable.dialer.proto.ContactSyncProto;
import com.oplus.aiunit.vision.dq9;
import java.util.List;
import java.util.Objects;

/* loaded from: classes2.dex */
public class x88 extends dq9<ContactSyncProto.ContactSyncBlockNum.Builder, w65> {
    public x88(String str, List<ContactSyncProto.ContactSyncBlockNum.Builder> list, List<w65> list2) {
        super(str, list, list2, new dq9.a() { // from class: com.oplus.aiunit.vision.w88
            @Override // com.oplus.aiunit.vision.dq9.a
            public final int a(Object obj, os9 os9Var) {
                return Long.compare(((ContactSyncProto.ContactSyncBlockNum.Builder) obj).getId(), ((w65) os9Var).c());
            }
        });
    }

    @Override // com.oplus.aiunit.vision.dq9
    /* renamed from: n, reason: merged with bridge method [inline-methods] */
    public w65 a(ContactSyncProto.ContactSyncBlockNum.Builder builder) {
        w65 w65Var = new w65(f(), builder.getId());
        if (builder.hasOriginalNumber()) {
            w65Var.g(builder.getOriginalNumber().getValue());
        }
        return w65Var;
    }

    @Override // com.oplus.aiunit.vision.dq9
    /* renamed from: o, reason: merged with bridge method [inline-methods] */
    public ContactSyncProto.ContactSyncBlockNum.Builder b(w65 w65Var) {
        ContactSyncProto.ContactSyncBlockNum.Builder id = ContactSyncProto.ContactSyncBlockNum.newBuilder().setId(w65Var.c());
        Objects.requireNonNull(id);
        y1f.a(new so1(id), w65Var.e());
        return id;
    }

    @Override // com.oplus.aiunit.vision.dq9
    /* renamed from: p, reason: merged with bridge method [inline-methods] */
    public boolean g(ContactSyncProto.ContactSyncBlockNum.Builder builder, w65 w65Var) {
        return true;
    }
}
