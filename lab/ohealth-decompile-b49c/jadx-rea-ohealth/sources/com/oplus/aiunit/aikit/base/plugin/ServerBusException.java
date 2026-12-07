package com.oplus.aiunit.aikit.base.plugin;

import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.Nullable;

/* loaded from: classes7.dex */
public final class ServerBusException extends Exception {
    private final int code;

    public ServerBusException(int i, @Nullable String str) {
        super(str);
        this.code = i;
    }

    public final int getCode() {
        return this.code;
    }

    public /* synthetic */ ServerBusException(int i, String str, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, (i2 & 2) != 0 ? null : str);
    }
}
