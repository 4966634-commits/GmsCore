package com.oplus.aiunit.vision;

import android.content.Context;
import com.heytap.health.watch.contactsync.db.ContactSyncDatabase;
import java.util.List;

/* loaded from: classes2.dex */
public class po1 implements ps9<w65> {
    public final Context a;
    public final String b;
    public final ContactSyncDatabase c;

    public po1(Context context, String str) {
        Context applicationContext = context.getApplicationContext();
        this.a = applicationContext;
        this.b = str;
        this.c = ContactSyncDatabase.j(applicationContext);
    }

    @Override // com.oplus.aiunit.vision.ps9
    public void a(List<w65> list) {
        this.c.g().a(list);
    }

    @Override // com.oplus.aiunit.vision.ps9
    public List<w65> b() {
        return this.c.g().query(getMacAddress());
    }

    @Override // com.oplus.aiunit.vision.ps9
    public void c(final long j) {
        this.c.runInTransaction(new Runnable() { // from class: com.oplus.aiunit.vision.oo1
            @Override // java.lang.Runnable
            public final void run() {
                this.i.e(j);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.ps9
    public void clear() {
        this.c.g().c(getMacAddress());
    }

    public final /* synthetic */ void e(long j) {
        io1 io1VarG = this.c.g();
        io1VarG.d(getMacAddress(), 3, j);
        io1VarG.b(getMacAddress(), 0, j);
    }

    @Override // com.oplus.aiunit.vision.ps9
    public String getMacAddress() {
        return this.b;
    }
}
