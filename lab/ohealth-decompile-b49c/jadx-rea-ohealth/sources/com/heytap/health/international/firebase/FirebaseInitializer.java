package com.heytap.health.international.firebase;

import androidx.annotation.Keep;
import com.heytap.health.base.task.ThreadUtils;
import com.heytap.health.international.firebase.FirebaseInitializer;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.jf8;
import com.oplus.aiunit.vision.nr7;
import com.oplus.aiunit.vision.y6a;
import kotlin.Metadata;

@Keep
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\u0006J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\u0003J\u000f\u0010\n\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u0003¨\u0006\u000b"}, d2 = {"Lcom/heytap/health/international/firebase/FirebaseInitializer;", "Lcom/oplus/aiunit/vision/y6a;", "<init>", "()V", "", "configPriority", "()I", "configProcess", "", "init", "initAfterPrivacyAgreed", "firebase_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class FirebaseInitializer extends y6a {
    /* JADX INFO: Access modifiers changed from: private */
    public static final void initAfterPrivacyAgreed$lambda$0() {
        nr7.q(jf8.a());
        f2b.o("FirebaseInitializer", "FirebaseInitializer initAfterPrivacyAgreed");
        try {
            a.INSTANCE.a();
        } catch (NullPointerException e) {
            f2b.h("FirebaseInitializer", "FirebaseInitializer " + e.getMessage(), e);
        }
    }

    @Override // com.oplus.aiunit.vision.y6a
    public int configPriority() {
        return 300;
    }

    @Override // com.oplus.aiunit.vision.y6a
    public int configProcess() {
        return y6a.PROCESS_ALL;
    }

    @Override // com.oplus.aiunit.vision.y6a
    public void init() {
        f2b.o("FirebaseInitializer", "FirebaseInitializer init");
    }

    @Override // com.oplus.aiunit.vision.y6a
    public void initAfterPrivacyAgreed() {
        ThreadUtils.doInBackground("FirebaseInit", new Runnable() { // from class: com.oplus.aiunit.vision.wr7
            @Override // java.lang.Runnable
            public final void run() {
                FirebaseInitializer.initAfterPrivacyAgreed$lambda$0();
            }
        });
    }
}
