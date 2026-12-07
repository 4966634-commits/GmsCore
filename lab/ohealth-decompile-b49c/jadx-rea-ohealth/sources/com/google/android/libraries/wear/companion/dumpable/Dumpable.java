package com.google.android.libraries.wear.companion.dumpable;

import com.google.android.libraries.wear.common.annotations.PublicApi;
import java.io.PrintWriter;
import kotlin.Metadata;
import kotlin.jvm.internal.Reflection;

@PublicApi
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0003\bç\u0080\u0001\u0018\u00002\u00020\u0001J'\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0010\u0010\u0006\u001a\f\u0012\u0006\b\u0001\u0012\u00020\b\u0018\u00010\u0007H&¢\u0006\u0002\u0010\tJ\n\u0010\n\u001a\u0004\u0018\u00010\bH\u0016ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u000bÀ\u0006\u0001"}, d2 = {"Lcom/google/android/libraries/wear/companion/dumpable/Dumpable;", "", "dump", "", "writer", "Ljava/io/PrintWriter;", "args", "", "", "(Ljava/io/PrintWriter;[Ljava/lang/String;)V", "getDumpableName", "java.com.google.android.libraries.wear.companion.dumpable_dumpable"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
public interface Dumpable {
    void dump(PrintWriter writer, String[] args);

    default String getDumpableName() {
        return Reflection.getOrCreateKotlinClass(getClass()).getSimpleName();
    }
}
