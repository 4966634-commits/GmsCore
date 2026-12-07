package com.oplus.aiunit.vision;

import android.content.Context;
import androidx.annotation.NonNull;
import com.oplus.wearable.linkservice.WearableApiManager;
import com.oplus.wearable.linkservice.sdk.IWearableService;
import java.io.PrintWriter;

/* loaded from: classes12.dex */
public class efd implements vo9<IWearableService> {
    public final Context i;

    public efd(Context context) {
        this.i = context;
    }

    @Override // com.oplus.aiunit.vision.vo9
    public void a(@NonNull Context context) {
        WearableApiManager.v(this.i).y();
    }

    @Override // com.oplus.aiunit.vision.vo9
    public void b(@NonNull Context context) {
        WearableApiManager.v(this.i).w();
    }

    @Override // com.oplus.aiunit.vision.vo9
    @NonNull
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public IWearableService c() {
        return WearableApiManager.v(this.i).u();
    }

    @Override // com.oplus.aiunit.vision.vo9
    public void dump(@NonNull PrintWriter printWriter, String[] strArr) {
        WearableApiManager.v(this.i).q(printWriter, strArr);
    }
}
