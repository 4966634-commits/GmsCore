package com.oplus.aiunit.vision;

import android.content.Context;
import android.util.Pair;
import com.heytap.health.watch.contactsync.db.ContactSyncDatabase;
import com.heytap.wearable.dialer.proto.ContactSyncProto;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

/* loaded from: classes2.dex */
public class r44 extends dv9<ContactSyncProto.ContactSyncContact, ContactSyncProto.ContactSyncContact.Builder, a75> {
    public r44(Context context, ov9<ContactSyncProto.ContactSyncContact.Builder> ov9Var, ps9<a75> ps9Var) {
        super(context, ov9Var, ps9Var);
    }

    @Override // com.oplus.aiunit.vision.dv9
    public void A(long j, List<Integer> list, List<ContactSyncProto.ContactSyncContact> list2) {
        ContactSyncProto.ContactSyncContactList.Builder builderNewBuilder = ContactSyncProto.ContactSyncContactList.newBuilder();
        builderNewBuilder.setSyncTime(j);
        for (ContactSyncProto.ContactSyncContact contactSyncContact : list2) {
            q44.d(q(), "onSync(), op = %d, id = %d, displayName = %s", Integer.valueOf(contactSyncContact.getSyncStatusValue()), Long.valueOf(contactSyncContact.getContactId()), kpl.a(contactSyncContact.getDisplayName().getValue(), 1, 0));
            builderNewBuilder.addContactList(contactSyncContact);
        }
        Iterator<Integer> it = list.iterator();
        while (it.hasNext()) {
            builderNewBuilder.addSyncReasons(it.next().intValue());
        }
        com.heytap.health.watch.contactsync.a.t(n()).N(builderNewBuilder.build());
    }

    @Override // com.oplus.aiunit.vision.dv9
    public void B(boolean z, List<Integer> list, long j) {
        q44.d(q(), "onSyncDone(), isSuccess = %s", z ? "SUCCESS" : "FAIL");
        com.heytap.health.watch.contactsync.a.t(n()).O(ContactSyncProto.ContactSyncResult.newBuilder().setSyncTime(j).addAllSyncReasons(list).setStatue(z ? ContactSyncProto.ContactSyncResultStatue.CONTACT_SYNC_SUCCESS : ContactSyncProto.ContactSyncResultStatue.CONTACT_SYNC_ERROR).build());
        y(z);
    }

    @Override // com.oplus.aiunit.vision.dv9
    /* renamed from: I, reason: merged with bridge method [inline-methods] */
    public String o(ContactSyncProto.ContactSyncContact contactSyncContact) {
        return String.valueOf(contactSyncContact.getContactId());
    }

    public final boolean J(String str, long j) {
        a75 a75VarF = ContactSyncDatabase.j(n()).i().f(str, j);
        return a75VarF != null && a75VarF.getStatus() == 0;
    }

    @Override // com.oplus.aiunit.vision.dv9
    /* renamed from: K, reason: merged with bridge method [inline-methods] */
    public ContactSyncProto.ContactSyncContact z(Pair<ContactSyncProto.ContactSyncContact.Builder, a75> pair) {
        ((ContactSyncProto.ContactSyncContact.Builder) pair.first).setSyncStatusValue(((a75) pair.second).getStatus());
        if (((a75) pair.second).getStatus() != 3 && !((l54) s()).e((ContactSyncProto.ContactSyncContact.Builder) pair.first)) {
            q44.d(q(), "onPair(), contactExist = false, id = %d", Long.valueOf(((ContactSyncProto.ContactSyncContact.Builder) pair.first).getContactId()));
            ((ContactSyncProto.ContactSyncContact.Builder) pair.first).setSyncStatusValue(3);
            ((a75) pair.second).a(3);
        }
        if (((a75) pair.second).getStatus() == 2) {
            ((a75) pair.second).i(((ContactSyncProto.ContactSyncContact.Builder) pair.first).getContactLastUpdatedTimestamp());
        }
        ContactSyncProto.ContactSyncContact contactSyncContactBuildPartial = ((ContactSyncProto.ContactSyncContact.Builder) pair.first).buildPartial();
        ((ContactSyncProto.ContactSyncContact.Builder) pair.first).setContactLastUpdatedTimestamp(0L);
        String strA = aql.a(((ContactSyncProto.ContactSyncContact.Builder) pair.first).build().toByteArray());
        String strD = ((a75) pair.second).d();
        q44.d(q(), "onPair(), first MD5 = %s, id = %d", strA, Long.valueOf(((ContactSyncProto.ContactSyncContact.Builder) pair.first).getContactId()));
        q44.d(q(), "onPair(), secondMD5 = %s, id = %d", strD, Long.valueOf(((a75) pair.second).c()));
        ((a75) pair.second).h(strA);
        if (!Objects.equals(strD, strA) || !J(((a75) pair.second).f(), ((a75) pair.second).c())) {
            return contactSyncContactBuildPartial;
        }
        q44.d(q(), "onPair(), item(id = %s) is no need sync", Long.valueOf(((ContactSyncProto.ContactSyncContact.Builder) pair.first).getContactId()));
        return null;
    }

    @Override // com.oplus.aiunit.vision.dv9
    public dq9<ContactSyncProto.ContactSyncContact.Builder, a75> l(String str, List<ContactSyncProto.ContactSyncContact.Builder> list, List<a75> list2) {
        return new b98(str, list, list2);
    }

    @Override // com.oplus.aiunit.vision.dv9
    public String q() {
        return "ContactsPresenter" + kpl.a(p().getMacAddress(), 0, 2);
    }

    @Override // com.oplus.aiunit.vision.dv9
    public String r() {
        return "com.op.smartwear.native.contact.RECEIVER";
    }

    @Override // com.oplus.aiunit.vision.dv9
    public Boolean t() {
        return Boolean.TRUE;
    }
}
