package com.oplus.aiunit.vision;

import android.content.Context;
import com.heytap.health.watch.contactsync.db.ContactSyncDatabase;
import java.util.List;

/* loaded from: classes2.dex */
public class p44 implements ps9<a75> {
    public final Context a;
    public final String b;
    public final ContactSyncDatabase c;

    public p44(Context context, String str) {
        Context applicationContext = context.getApplicationContext();
        this.a = applicationContext;
        this.b = str;
        this.c = ContactSyncDatabase.j(applicationContext);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void e(long j) {
        a24 a24VarI = this.c.i();
        a24VarI.e(getMacAddress(), 3, j);
        a24VarI.b(getMacAddress(), 0, j);
    }

    @Override // com.oplus.aiunit.vision.ps9
    public void a(List<a75> list) {
        this.c.i().a(list);
    }

    @Override // com.oplus.aiunit.vision.ps9
    public List<a75> b() {
        return this.c.i().query(getMacAddress());
    }

    @Override // com.oplus.aiunit.vision.ps9
    public void c(final long j) {
        this.c.runInTransaction(new Runnable() { // from class: com.oplus.aiunit.vision.o44
            @Override // java.lang.Runnable
            public final void run() {
                this.i.e(j);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.ps9
    public void clear() {
        this.c.i().c(getMacAddress());
    }

    @Override // com.oplus.aiunit.vision.ps9
    public String getMacAddress() {
        return this.b;
    }
}
