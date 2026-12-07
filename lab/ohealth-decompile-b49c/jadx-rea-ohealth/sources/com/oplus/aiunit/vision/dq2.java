package com.oplus.aiunit.vision;

import android.annotation.SuppressLint;
import android.content.Context;
import android.database.Cursor;
import android.provider.CallLog;
import com.heytap.wearable.dialer.proto.ContactSyncProto;
import java.util.List;

/* loaded from: classes2.dex */
public class dq2 implements ov9<ContactSyncProto.ContactSyncCallLog.Builder> {
    public static String[] b = null;
    public static boolean c = false;
    public static boolean d;
    public final Context a;

    public dq2(Context context) {
        this.a = context.getApplicationContext();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void c(add addVar) throws Throwable {
        String[] strArr = b;
        int iT = y14.a(lo4.managerApi.getCurrentConnectId()).t();
        try {
            Cursor cursorQuery = this.a.getContentResolver().query(iT > 0 ? CallLog.Calls.CONTENT_URI.buildUpon().appendQueryParameter("limit", String.valueOf(iT)).build() : CallLog.Calls.CONTENT_URI, strArr, "date > ?", new String[]{String.valueOf(System.currentTimeMillis() - 604800000)}, "date DESC");
            try {
                if (cursorQuery != null) {
                    if (strArr == null) {
                        e(addVar, cursorQuery);
                    } else {
                        d(addVar, cursorQuery);
                    }
                }
                addVar.onComplete();
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
            } finally {
            }
        } catch (Exception e) {
            addVar.onError(e);
        }
    }

    public static void d(add<ContactSyncProto.ContactSyncCallLog.Builder> addVar, Cursor cursor) {
        while (cursor.moveToNext()) {
            ContactSyncProto.ContactSyncCallLog.Builder builderNewBuilder = ContactSyncProto.ContactSyncCallLog.newBuilder();
            builderNewBuilder.setId(cursor.getLong(0));
            builderNewBuilder.setLastModified(d ? cursor.getLong(8) : 0L);
            builderNewBuilder.setDate(cursor.getLong(1));
            y1f.a(new zp2(builderNewBuilder), cursor.getString(2));
            builderNewBuilder.setDuration(cursor.getLong(3));
            builderNewBuilder.setType(cursor.getInt(4));
            builderNewBuilder.setIsNew(cursor.getInt(5));
            y1f.a(new aq2(builderNewBuilder), cursor.getString(6));
            y1f.a(new bq2(builderNewBuilder), cursor.getString(7));
            if (c) {
                y1f.a(new cq2(builderNewBuilder), cursor.getString(d ? 9 : 8));
            } else if (xim.D()) {
                y1f.a(new cq2(builderNewBuilder), xmm.a(cursor.getString(7)));
            }
            addVar.onNext(builderNewBuilder);
        }
    }

    public static void e(add<ContactSyncProto.ContactSyncCallLog.Builder> addVar, Cursor cursor) throws IllegalArgumentException {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int columnIndexOrThrow = cursor.getColumnIndexOrThrow("_id");
        int columnIndex = cursor.getColumnIndex("last_modified");
        int columnIndexOrThrow2 = cursor.getColumnIndexOrThrow("date");
        int columnIndexOrThrow3 = cursor.getColumnIndexOrThrow("number");
        int columnIndexOrThrow4 = cursor.getColumnIndexOrThrow("duration");
        int columnIndexOrThrow5 = cursor.getColumnIndexOrThrow("type");
        int columnIndexOrThrow6 = cursor.getColumnIndexOrThrow("new");
        int columnIndexOrThrow7 = cursor.getColumnIndexOrThrow("name");
        int columnIndexOrThrow8 = cursor.getColumnIndexOrThrow("subscription_id");
        int columnIndex2 = cursor.getColumnIndex("simid");
        boolean z = columnIndex2 >= 0;
        c = z;
        boolean z2 = columnIndex >= 0;
        d = z2;
        if (!z) {
            i = columnIndexOrThrow5;
            i2 = columnIndexOrThrow6;
            i3 = columnIndexOrThrow7;
            i4 = columnIndexOrThrow8;
            i5 = columnIndex2;
            if (z2) {
                b = new String[]{"_id", "date", "number", "duration", "type", "new", "name", "subscription_id", "last_modified"};
            } else {
                b = new String[]{"_id", "date", "number", "duration", "type", "new", "name", "subscription_id"};
            }
        } else if (z2) {
            i3 = columnIndexOrThrow7;
            i4 = columnIndexOrThrow8;
            i5 = columnIndex2;
            i = columnIndexOrThrow5;
            i2 = columnIndexOrThrow6;
            b = new String[]{"_id", "date", "number", "duration", "type", "new", "name", "subscription_id", "last_modified", "simid"};
        } else {
            i = columnIndexOrThrow5;
            i2 = columnIndexOrThrow6;
            i3 = columnIndexOrThrow7;
            i4 = columnIndexOrThrow8;
            i5 = columnIndex2;
            b = new String[]{"_id", "date", "number", "duration", "type", "new", "name", "subscription_id", "simid"};
        }
        while (cursor.moveToNext()) {
            ContactSyncProto.ContactSyncCallLog.Builder builderNewBuilder = ContactSyncProto.ContactSyncCallLog.newBuilder();
            builderNewBuilder.setId(cursor.getLong(columnIndexOrThrow));
            builderNewBuilder.setLastModified(d ? cursor.getLong(columnIndex) : 0L);
            builderNewBuilder.setDate(cursor.getLong(columnIndexOrThrow2));
            y1f.a(new zp2(builderNewBuilder), cursor.getString(columnIndexOrThrow3));
            builderNewBuilder.setDuration(cursor.getLong(columnIndexOrThrow4));
            int i7 = i;
            builderNewBuilder.setType(cursor.getInt(i7));
            int i8 = i2;
            builderNewBuilder.setIsNew(cursor.getInt(i8));
            int i9 = i3;
            y1f.a(new aq2(builderNewBuilder), cursor.getString(i9));
            int i10 = i4;
            y1f.a(new bq2(builderNewBuilder), cursor.getString(i10));
            if (c) {
                i6 = i5;
                y1f.a(new cq2(builderNewBuilder), cursor.getString(i6));
            } else {
                i6 = i5;
                if (xim.D()) {
                    y1f.a(new cq2(builderNewBuilder), xmm.a(cursor.getString(i10)));
                }
            }
            addVar.onNext(builderNewBuilder);
            i3 = i9;
            i4 = i10;
            i5 = i6;
            i = i7;
            i2 = i8;
        }
    }

    @Override // com.oplus.aiunit.vision.ov9
    @SuppressLint({"MissingPermission"})
    public lki<List<ContactSyncProto.ContactSyncCallLog.Builder>> b() {
        return ocd.q(new odd() { // from class: com.oplus.aiunit.vision.yp2
            @Override // com.oplus.aiunit.vision.odd
            public final void a(add addVar) throws Throwable {
                this.a.c(addVar);
            }
        }).R0();
    }
}
