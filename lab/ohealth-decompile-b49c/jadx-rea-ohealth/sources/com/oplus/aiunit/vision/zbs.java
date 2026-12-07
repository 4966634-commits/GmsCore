package com.oplus.aiunit.vision;

import com.google.android.libraries.wear.protogen.App;
import com.google.common.collect.ImmutableList;

/* loaded from: classes4.dex */
public abstract class zbs {
    public static zbs c(String str, App... appArr) {
        return new ghq(str, ImmutableList.copyOf(appArr));
    }

    public abstract String a();

    public abstract ImmutableList b();
}
