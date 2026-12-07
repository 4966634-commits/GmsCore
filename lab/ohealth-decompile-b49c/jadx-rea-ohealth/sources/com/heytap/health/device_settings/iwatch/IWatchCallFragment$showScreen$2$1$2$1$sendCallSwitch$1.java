package com.heytap.health.device_settings.iwatch;

import com.heytap.health.protocol.iwatch.IWatch$CallSwitch;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final /* synthetic */ class IWatchCallFragment$showScreen$2$1$2$1$sendCallSwitch$1 extends FunctionReferenceImpl implements Function1<byte[], IWatch$CallSwitch> {
    public static final IWatchCallFragment$showScreen$2$1$2$1$sendCallSwitch$1 INSTANCE = new IWatchCallFragment$showScreen$2$1$2$1$sendCallSwitch$1();

    public IWatchCallFragment$showScreen$2$1$2$1$sendCallSwitch$1() {
        super(1, IWatch$CallSwitch.class, "parseFrom", "parseFrom([B)Lcom/heytap/health/protocol/iwatch/IWatch$CallSwitch;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final IWatch$CallSwitch invoke(byte[] bArr) {
        return IWatch$CallSwitch.parseFrom(bArr);
    }
}
