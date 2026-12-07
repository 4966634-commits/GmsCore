package com.google.android.libraries.wear.protogen;

import com.google.android.libraries.wear.protogen.SettingSpec;
import java.util.Arrays;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class e {
    public /* synthetic */ e(DefaultConstructorMarker defaultConstructorMarker) {
    }

    public final SettingSpec.Builder a(SettingSpec.Builder builder, String name, String featureName, List readers, List writers, Object obj) {
        Intrinsics.checkNotNullParameter(builder, "<this>");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(featureName, "featureName");
        Intrinsics.checkNotNullParameter(readers, "readers");
        Intrinsics.checkNotNullParameter(writers, "writers");
        SettingSpec.Builder name2 = builder.setName(name);
        App[] appArr = (App[]) writers.toArray(new App[0]);
        SettingSpec.Builder writers2 = name2.setWriters((App[]) Arrays.copyOf(appArr, appArr.length));
        App[] appArr2 = (App[]) readers.toArray(new App[0]);
        writers2.setReaders((App[]) Arrays.copyOf(appArr2, appArr2.length)).setFeatureName(featureName);
        if (obj != null) {
            builder.setFallbackValue(obj);
        }
        return builder;
    }
}
