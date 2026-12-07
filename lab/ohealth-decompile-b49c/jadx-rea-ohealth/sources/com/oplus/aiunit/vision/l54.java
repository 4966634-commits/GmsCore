package com.oplus.aiunit.vision;

import android.content.Context;
import android.database.Cursor;
import android.provider.ContactsContract;
import android.text.TextUtils;
import com.google.protobuf.StringValue;
import com.heytap.health.watch.contactsync.db.ContactSyncDatabase;
import com.heytap.sporthealth.blib.Consistents;
import com.heytap.wearable.dialer.proto.ContactSyncProto;
import com.oplus.aiunit.vision.y1f;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;
import java.util.function.ToLongFunction;

/* loaded from: classes2.dex */
public class l54 implements ov9<ContactSyncProto.ContactSyncContact.Builder> {
    public static final String b = "l54";
    public static final String[] c = {"_id", "contact_last_updated_timestamp", "display_name", "starred", "name_raw_contact_id", "phonebook_label"};
    public static final String[] d = {"_id", "raw_contact_id", "mimetype", "data1", "data2", "data3", "data4", "data5", "data6", "data7", "data8", "data9", "data10", "data11", "data12", "data13", "data14"};
    public final Context a;

    public l54(Context context) {
        this.a = context.getApplicationContext();
    }

    public static String c() {
        return "phonebook_bucket,((CASE WHEN (SUBSTR(display_name,1,1) IN ('q','w','e','r','t','y','u','i','o','p','a','s','d','f','g','h','j','k','l','z','x','c','v','b','n','m','Q','W','E','R','T','Y','U','I','O','P','A','S','D','F','G','H','J','K','L','Z','X','C','V','B','N','M')) THEN 0 ELSE 1 END)) COLLATE NOCASE,display_name COLLATE PHONEBOOK";
    }

    @Override // com.oplus.aiunit.vision.ov9
    public lki<List<ContactSyncProto.ContactSyncContact.Builder>> b() {
        final w14 w14VarA = y14.a(lo4.managerApi.getCurrentConnectId());
        ocd ocdVarQ = ocd.q(new odd() { // from class: com.oplus.aiunit.vision.s44
            @Override // com.oplus.aiunit.vision.odd
            public final void a(add addVar) throws Throwable {
                this.a.d(w14VarA, addVar);
            }
        });
        return w14VarA.c6() ? ocdVarQ.R0() : ocdVarQ.T0(Comparator.comparingLong(new ToLongFunction() { // from class: com.oplus.aiunit.vision.c54
            @Override // java.util.function.ToLongFunction
            public final long applyAsLong(Object obj) {
                return ((ContactSyncProto.ContactSyncContact.Builder) obj).getContactId();
            }
        }));
    }

    public final /* synthetic */ void d(w14 w14Var, add addVar) throws Throwable {
        String[] strArr;
        String string;
        if (w14Var.f0()) {
            try {
                List<bn4> listQuery = ContactSyncDatabase.j(this.a).l().query(lo4.managerApi.getCurrentConnectId());
                if (listQuery == null || listQuery.size() <= 0) {
                    addVar.onComplete();
                    return;
                }
                StringBuilder sb = new StringBuilder("_id in (");
                ArrayList arrayList = new ArrayList();
                for (bn4 bn4Var : listQuery) {
                    sb.append("?,");
                    arrayList.add(bn4Var.a() + "");
                }
                sb.deleteCharAt(sb.lastIndexOf(Consistents.CONTACT_DOS)).append(")");
                strArr = (String[]) arrayList.toArray(new String[0]);
                string = sb.toString();
            } catch (Exception e) {
                addVar.onError(e);
                return;
            }
        } else {
            string = null;
            strArr = null;
        }
        if (!w14Var.U0()) {
            q44.d(b, "not support contact sync", new Object[0]);
            addVar.onError(new Throwable("not support contact sync"));
            return;
        }
        try {
            Cursor cursorQuery = this.a.getContentResolver().query(ContactsContract.Contacts.CONTENT_URI, c, string, strArr, w14Var.c6() ? c() : null);
            if (cursorQuery != null) {
                try {
                    boolean zC6 = w14Var.c6();
                    int i = 0;
                    int i2 = 0;
                    while (cursorQuery.moveToNext()) {
                        int i3 = cursorQuery.getInt(0);
                        String string2 = cursorQuery.getString(2);
                        final ContactSyncProto.ContactSyncContact.Builder starred = ContactSyncProto.ContactSyncContact.newBuilder().setContactId(i3).setContactLastUpdatedTimestamp(cursorQuery.getLong(1)).setNameRawContactId(cursorQuery.getInt(4)).setStarred(cursorQuery.getInt(3));
                        Objects.requireNonNull(starred);
                        y1f.a(new y1f.a() { // from class: com.oplus.aiunit.vision.d54
                            @Override // com.oplus.aiunit.vision.y1f.a
                            public final void accept(Object obj) {
                                starred.setDisplayName((StringValue) obj);
                            }
                        }, string2);
                        if (zC6) {
                            if (i > 1000) {
                                break;
                            }
                            String string3 = cursorQuery.getString(5);
                            if (TextUtils.isEmpty(string3) || string3.length() > 3) {
                                string3 = "...";
                            }
                            y1f.a(new y1f.a() { // from class: com.oplus.aiunit.vision.e54
                                @Override // com.oplus.aiunit.vision.y1f.a
                                public final void accept(Object obj) {
                                    starred.setSectionName((StringValue) obj);
                                }
                            }, string3);
                            starred.setForeContactId(i2);
                            i++;
                            i2 = i3;
                        }
                        addVar.onNext(starred);
                    }
                } finally {
                }
            }
            addVar.onComplete();
            if (cursorQuery != null) {
                cursorQuery.close();
            }
        } catch (Exception e2) {
            addVar.onError(e2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0157 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0140 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:89:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean e(ContactSyncProto.ContactSyncContact.Builder builder) throws Throwable {
        boolean z;
        boolean z2;
        Exception exc;
        Throwable th;
        try {
            Cursor cursorQuery = this.a.getContentResolver().query(ContactsContract.Data.CONTENT_URI, d, "contact_id = ?", new String[]{String.valueOf(builder.getContactId())}, "_id");
            z2 = false;
            if (cursorQuery != null) {
                while (cursorQuery.moveToNext()) {
                    try {
                    } catch (Throwable th2) {
                        z = z2;
                        th = th2;
                    }
                    try {
                        String string = cursorQuery.getString(2);
                        long nameRawContactId = builder.getNameRawContactId();
                        if ("vnd.android.cursor.item/phone_v2".equals(string) || (nameRawContactId == cursorQuery.getLong(1) && ("vnd.android.cursor.item/organization".equals(string) || "vnd.android.cursor.item/name".equals(string)))) {
                            final ContactSyncProto.ContactSyncContactData.Builder builderNewBuilder = ContactSyncProto.ContactSyncContactData.newBuilder();
                            builderNewBuilder.setId(cursorQuery.getLong(0));
                            y1f.a(new y1f.a() { // from class: com.oplus.aiunit.vision.f54
                                @Override // com.oplus.aiunit.vision.y1f.a
                                public final void accept(Object obj) {
                                    builderNewBuilder.setMimeType((StringValue) obj);
                                }
                            }, string);
                            y1f.a(new y1f.a() { // from class: com.oplus.aiunit.vision.t44
                                @Override // com.oplus.aiunit.vision.y1f.a
                                public final void accept(Object obj) {
                                    builderNewBuilder.setData1((StringValue) obj);
                                }
                            }, cursorQuery.getString(3));
                            y1f.a(new y1f.a() { // from class: com.oplus.aiunit.vision.u44
                                @Override // com.oplus.aiunit.vision.y1f.a
                                public final void accept(Object obj) {
                                    builderNewBuilder.setData2((StringValue) obj);
                                }
                            }, cursorQuery.getString(4));
                            y1f.a(new y1f.a() { // from class: com.oplus.aiunit.vision.v44
                                @Override // com.oplus.aiunit.vision.y1f.a
                                public final void accept(Object obj) {
                                    builderNewBuilder.setData3((StringValue) obj);
                                }
                            }, cursorQuery.getString(5));
                            y1f.a(new y1f.a() { // from class: com.oplus.aiunit.vision.w44
                                @Override // com.oplus.aiunit.vision.y1f.a
                                public final void accept(Object obj) {
                                    builderNewBuilder.setData4((StringValue) obj);
                                }
                            }, cursorQuery.getString(6));
                            y1f.a(new y1f.a() { // from class: com.oplus.aiunit.vision.x44
                                @Override // com.oplus.aiunit.vision.y1f.a
                                public final void accept(Object obj) {
                                    builderNewBuilder.setData5((StringValue) obj);
                                }
                            }, cursorQuery.getString(7));
                            y1f.a(new y1f.a() { // from class: com.oplus.aiunit.vision.y44
                                @Override // com.oplus.aiunit.vision.y1f.a
                                public final void accept(Object obj) {
                                    builderNewBuilder.setData6((StringValue) obj);
                                }
                            }, cursorQuery.getString(8));
                            y1f.a(new y1f.a() { // from class: com.oplus.aiunit.vision.z44
                                @Override // com.oplus.aiunit.vision.y1f.a
                                public final void accept(Object obj) {
                                    builderNewBuilder.setData7((StringValue) obj);
                                }
                            }, cursorQuery.getString(9));
                            y1f.a(new y1f.a() { // from class: com.oplus.aiunit.vision.a54
                                @Override // com.oplus.aiunit.vision.y1f.a
                                public final void accept(Object obj) {
                                    builderNewBuilder.setData8((StringValue) obj);
                                }
                            }, cursorQuery.getString(10));
                            y1f.a(new y1f.a() { // from class: com.oplus.aiunit.vision.b54
                                @Override // com.oplus.aiunit.vision.y1f.a
                                public final void accept(Object obj) {
                                    builderNewBuilder.setData9((StringValue) obj);
                                }
                            }, cursorQuery.getString(11));
                            y1f.a(new y1f.a() { // from class: com.oplus.aiunit.vision.g54
                                @Override // com.oplus.aiunit.vision.y1f.a
                                public final void accept(Object obj) {
                                    builderNewBuilder.setData10((StringValue) obj);
                                }
                            }, cursorQuery.getString(12));
                            y1f.a(new y1f.a() { // from class: com.oplus.aiunit.vision.h54
                                @Override // com.oplus.aiunit.vision.y1f.a
                                public final void accept(Object obj) {
                                    builderNewBuilder.setData11((StringValue) obj);
                                }
                            }, cursorQuery.getString(13));
                            y1f.a(new y1f.a() { // from class: com.oplus.aiunit.vision.i54
                                @Override // com.oplus.aiunit.vision.y1f.a
                                public final void accept(Object obj) {
                                    builderNewBuilder.setData12((StringValue) obj);
                                }
                            }, cursorQuery.getString(14));
                            y1f.a(new y1f.a() { // from class: com.oplus.aiunit.vision.j54
                                @Override // com.oplus.aiunit.vision.y1f.a
                                public final void accept(Object obj) {
                                    builderNewBuilder.setData13((StringValue) obj);
                                }
                            }, cursorQuery.getString(15));
                            y1f.a(new y1f.a() { // from class: com.oplus.aiunit.vision.k54
                                @Override // com.oplus.aiunit.vision.y1f.a
                                public final void accept(Object obj) {
                                    builderNewBuilder.setData14((StringValue) obj);
                                }
                            }, cursorQuery.getString(16));
                            builder.addDataList(builderNewBuilder);
                        }
                        z2 = true;
                    } catch (Throwable th3) {
                        th = th3;
                        z = true;
                        try {
                            try {
                                cursorQuery.close();
                                throw th;
                            } catch (Exception e) {
                                e = e;
                                q44.c(b, e.getMessage(), new Object[0]);
                                z2 = z;
                                if (z2) {
                                }
                            }
                        } catch (Throwable th4) {
                            th.addSuppressed(th4);
                            throw th;
                        }
                    }
                }
                if (cursorQuery != null) {
                    try {
                        cursorQuery.close();
                    } catch (Exception e2) {
                        e = e2;
                        z = z2;
                        q44.c(b, e.getMessage(), new Object[0]);
                        z2 = z;
                        if (z2) {
                        }
                    }
                }
            } else if (cursorQuery != null) {
            }
        } catch (Exception e3) {
            e = e3;
            z = false;
        }
        if (z2) {
            return z2;
        }
        try {
            Cursor cursorQuery2 = this.a.getContentResolver().query(ContactsContract.Contacts.CONTENT_URI, new String[]{"_id"}, "_id = ?", new String[]{String.valueOf(builder.getContactId())}, null);
            if (cursorQuery2 != null) {
                try {
                    boolean z3 = cursorQuery2.moveToFirst();
                    if (cursorQuery2 != null) {
                        try {
                            cursorQuery2.close();
                        } catch (Exception e4) {
                            exc = e4;
                            z2 = z3;
                        }
                    }
                    return z3;
                } catch (Throwable th5) {
                    try {
                        cursorQuery2.close();
                        throw th5;
                    } catch (Throwable th6) {
                        th5.addSuppressed(th6);
                        throw th5;
                    }
                }
            }
        } catch (Exception e5) {
            exc = e5;
        }
        q44.c(b, exc.getMessage(), new Object[0]);
        return z2;
    }
}
