package com.google.android.libraries.wear.companion.init.requirements;

import android.content.Context;
import com.google.android.libraries.wear.common.annotations.PublicApi;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@PublicApi
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bJ\u0010\u0010\f\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH&J\u0010\u0010\r\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH&R\u0012\u0010\u0004\u001a\u00020\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u000e"}, d2 = {"Lcom/google/android/libraries/wear/companion/init/requirements/SdkRequirement;", "", "<init>", "()V", "description", "", "getDescription", "()Ljava/lang/String;", "passes", "", "context", "Landroid/content/Context;", "isApplicable", "isMet", "java.com.google.android.libraries.wear.companion.init.requirements_requirements"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
public abstract class SdkRequirement {
    public abstract String getDescription();

    public abstract boolean isApplicable(Context context);

    public abstract boolean isMet(Context context);

    public final boolean passes(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return !isApplicable(context) || isMet(context);
    }
}
