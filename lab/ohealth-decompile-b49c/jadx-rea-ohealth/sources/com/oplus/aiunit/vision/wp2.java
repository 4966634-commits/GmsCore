package com.oplus.aiunit.vision;

import android.content.Context;
import com.heytap.health.watch.contactsync.db.ContactSyncDatabase;
import java.util.List;

/* loaded from: classes2.dex */
public class wp2 implements ps9<x65> {
    public final Context a;
    public final String b;
    public final ContactSyncDatabase c;

    public wp2(Context context, String str) {
        Context applicationContext = context.getApplicationContext();
        this.a = applicationContext;
        this.b = str;
        this.c = ContactSyncDatabase.j(applicationContext);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void e(long j) {
        pp2 pp2VarH = this.c.h();
        pp2VarH.d(getMacAddress(), 3, j);
        pp2VarH.b(getMacAddress(), 0, j);
    }

    @Override // com.oplus.aiunit.vision.ps9
    public void a(List<x65> list) {
        this.c.h().a(list);
    }

    @Override // com.oplus.aiunit.vision.ps9
    public List<x65> b() {
        return this.c.h().query(getMacAddress());
    }

    @Override // com.oplus.aiunit.vision.ps9
    public void c(final long j) {
        this.c.runInTransaction(new Runnable() { // from class: com.oplus.aiunit.vision.vp2
            @Override // java.lang.Runnable
            public final void run() {
                this.i.e(j);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.ps9
    public void clear() {
        this.c.h().c(getMacAddress());
    }

    @Override // com.oplus.aiunit.vision.ps9
    public String getMacAddress() {
        return this.b;
    }
}
