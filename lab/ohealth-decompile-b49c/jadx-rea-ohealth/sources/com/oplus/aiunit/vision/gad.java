package com.oplus.aiunit.vision;

import android.content.Context;
import androidx.annotation.NonNull;
import com.heytap.health.adaptersdk.IOAFAdapterService;
import com.heytap.health.oaf.OafHost;
import java.io.PrintWriter;

/* loaded from: classes10.dex */
public class gad implements vo9<IOAFAdapterService> {
    public final Context i;

    public gad(Context context) {
        this.i = context;
    }

    @Override // com.oplus.aiunit.vision.vo9
    public void a(@NonNull Context context) {
    }

    @Override // com.oplus.aiunit.vision.vo9
    public void b(@NonNull Context context) {
        com.heytap.health.adaptersdk.a.i().j(context);
        OafHost.k(this.i).q();
    }

    @Override // com.oplus.aiunit.vision.vo9
    @NonNull
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public IOAFAdapterService c() {
        return OafHost.k(this.i).l();
    }

    @Override // com.oplus.aiunit.vision.vo9
    public void dump(@NonNull PrintWriter printWriter, String[] strArr) {
    }
}
