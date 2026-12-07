package com.oplus.nearx.track.internal.storage;

import android.content.ContentProvider;
import android.content.Context;
import com.oplus.aiunit.vision.pf8;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\b&\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016¨\u0006\u0005"}, d2 = {"Lcom/oplus/nearx/track/internal/storage/BaseStorageProvider;", "Landroid/content/ContentProvider;", "()V", "onCreate", "", "core-statistics_release"}, k = 1, mv = {1, 1, 16})
/* loaded from: classes12.dex */
public abstract class BaseStorageProvider extends ContentProvider {
    @Override // android.content.ContentProvider
    public boolean onCreate() {
        Context it = getContext();
        if (it == null) {
            return true;
        }
        pf8 pf8Var = pf8.m;
        if (pf8Var.h()) {
            return true;
        }
        Intrinsics.checkExpressionValueIsNotNull(it, "it");
        if (it.getApplicationContext() == null) {
            pf8Var.n(it);
            return true;
        }
        Context applicationContext = it.getApplicationContext();
        Intrinsics.checkExpressionValueIsNotNull(applicationContext, "it.applicationContext");
        pf8Var.n(applicationContext);
        return true;
    }
}
