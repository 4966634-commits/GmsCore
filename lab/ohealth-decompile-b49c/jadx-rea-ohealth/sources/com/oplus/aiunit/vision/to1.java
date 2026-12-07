package com.oplus.aiunit.vision;

import android.content.Context;
import android.database.Cursor;
import com.heytap.wearable.dialer.proto.ContactSyncProto;
import java.util.List;

/* loaded from: classes2.dex */
public class to1 implements ov9<ContactSyncProto.ContactSyncBlockNum.Builder> {
    public Context a;

    public to1(Context context) {
        this.a = context.getApplicationContext();
    }

    @Override // com.oplus.aiunit.vision.ov9
    public lki<List<ContactSyncProto.ContactSyncBlockNum.Builder>> b() {
        return ocd.q(new odd() { // from class: com.oplus.aiunit.vision.ro1
            @Override // com.oplus.aiunit.vision.odd
            public final void a(add addVar) throws Throwable {
                this.a.c(addVar);
            }
        }).R0();
    }

    public final /* synthetic */ void c(add addVar) throws Throwable {
        try {
            Cursor cursorQuery = this.a.getContentResolver().query(uo1.a, null, "list_type=1", null, "_id");
            if (cursorQuery != null) {
                try {
                    int columnIndex = cursorQuery.getColumnIndex("_id");
                    int columnIndex2 = cursorQuery.getColumnIndex("number");
                    while (cursorQuery.moveToNext()) {
                        ContactSyncProto.ContactSyncBlockNum.Builder builderNewBuilder = ContactSyncProto.ContactSyncBlockNum.newBuilder();
                        builderNewBuilder.setId(cursorQuery.getLong(columnIndex));
                        y1f.a(new so1(builderNewBuilder), cursorQuery.getString(columnIndex2));
                        addVar.onNext(builderNewBuilder);
                    }
                } finally {
                }
            }
            addVar.onComplete();
            if (cursorQuery != null) {
                cursorQuery.close();
            }
        } catch (Exception e) {
            addVar.onError(e);
        }
    }
}
