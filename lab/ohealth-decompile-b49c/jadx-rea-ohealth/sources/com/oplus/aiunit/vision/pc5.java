package com.oplus.aiunit.vision;

import android.content.Context;
import androidx.annotation.NonNull;
import com.oplus.aiunit.vision.yy3;

/* loaded from: classes9.dex */
public final class pc5 implements yy3 {
    public final Context i;
    public final yy3.a j;

    public pc5(@NonNull Context context, @NonNull yy3.a aVar) {
        this.i = context.getApplicationContext();
        this.j = aVar;
    }

    public final void b() {
        xpi.a(this.i).d(this.j);
    }

    public final void e() {
        xpi.a(this.i).e(this.j);
    }

    @Override // com.oplus.aiunit.vision.xta
    public void onDestroy() {
    }

    @Override // com.oplus.aiunit.vision.xta
    public void onStart() {
        b();
    }

    @Override // com.oplus.aiunit.vision.xta
    public void onStop() {
        e();
    }
}
