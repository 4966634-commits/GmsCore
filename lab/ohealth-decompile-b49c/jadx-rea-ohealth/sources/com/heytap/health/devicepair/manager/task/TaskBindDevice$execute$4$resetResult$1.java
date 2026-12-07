package com.heytap.health.devicepair.manager.task;

import com.heytap.health.protocol.iwatch.IWatch$IWatchResetResult;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final /* synthetic */ class TaskBindDevice$execute$4$resetResult$1 extends FunctionReferenceImpl implements Function1<byte[], IWatch$IWatchResetResult> {
    public static final TaskBindDevice$execute$4$resetResult$1 INSTANCE = new TaskBindDevice$execute$4$resetResult$1();

    public TaskBindDevice$execute$4$resetResult$1() {
        super(1, IWatch$IWatchResetResult.class, "parseFrom", "parseFrom([B)Lcom/heytap/health/protocol/iwatch/IWatch$IWatchResetResult;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final IWatch$IWatchResetResult invoke(byte[] bArr) {
        return IWatch$IWatchResetResult.parseFrom(bArr);
    }
}
