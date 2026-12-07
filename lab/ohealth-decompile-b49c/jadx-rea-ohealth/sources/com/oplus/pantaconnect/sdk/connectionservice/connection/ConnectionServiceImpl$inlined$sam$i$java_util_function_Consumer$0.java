package com.oplus.pantaconnect.sdk.connectionservice.connection;

import java.util.function.Consumer;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;

@Metadata(k = 3, mv = {1, 9, 0}, xi = 176)
/* loaded from: classes12.dex */
public final class ConnectionServiceImpl$inlined$sam$i$java_util_function_Consumer$0 implements Consumer {
    private final /* synthetic */ Function1 function;

    public ConnectionServiceImpl$inlined$sam$i$java_util_function_Consumer$0(Function1 function1) {
        this.function = function1;
    }

    @Override // java.util.function.Consumer
    public final /* synthetic */ void accept(Object obj) {
        this.function.invoke(obj);
    }
}
