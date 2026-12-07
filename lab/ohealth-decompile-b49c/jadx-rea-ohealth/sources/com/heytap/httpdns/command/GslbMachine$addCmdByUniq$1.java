package com.heytap.httpdns.command;

import com.oplus.aiunit.vision.CommandInfo;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lcom/oplus/aiunit/vision/th3;", "it", "", "invoke", "(Lcom/oplus/aiunit/vision/th3;)Z", "<anonymous>"}, k = 3, mv = {1, 4, 0})
/* loaded from: classes2.dex */
final class GslbMachine$addCmdByUniq$1 extends Lambda implements Function1<CommandInfo, Boolean> {
    final /* synthetic */ int $cmd;
    final /* synthetic */ long $version;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GslbMachine$addCmdByUniq$1(int i, long j) {
        super(1);
        this.$cmd = i;
        this.$version = j;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Boolean invoke(CommandInfo commandInfo) {
        return Boolean.valueOf(invoke2(commandInfo));
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final boolean invoke2(@NotNull CommandInfo it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getCmd() == this.$cmd && it.getVersion() <= this.$version;
    }
}
