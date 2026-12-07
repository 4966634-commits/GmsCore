package com.google.android.datatransport.runtime.dagger.internal;

import com.oplus.aiunit.vision.hse;

/* loaded from: classes9.dex */
enum MembersInjectors$NoOpMembersInjector {
    INSTANCE;

    public void injectMembers(Object obj) {
        hse.c(obj, "Cannot inject members into a null reference");
    }
}
