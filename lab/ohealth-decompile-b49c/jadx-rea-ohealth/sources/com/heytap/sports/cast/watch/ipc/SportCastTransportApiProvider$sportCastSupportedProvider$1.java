package com.heytap.sports.cast.watch.ipc;

import com.oplus.aiunit.vision.l0k;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final /* synthetic */ class SportCastTransportApiProvider$sportCastSupportedProvider$1 extends FunctionReferenceImpl implements Function1<String, Boolean> {
    public SportCastTransportApiProvider$sportCastSupportedProvider$1(Object obj) {
        super(1, obj, l0k.class, "isSportCastSupported", "isSportCastSupported(Ljava/lang/String;)Z", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Boolean invoke(String str) {
        return Boolean.valueOf(((l0k) this.receiver).b(str));
    }
}
