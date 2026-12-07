package com.heytap.facekit.api.logic;

import com.heytap.facekit.platform.PlatformFileIO_androidKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes8.dex */
public /* synthetic */ class DefaultFaceKitService$fileReader$1 extends FunctionReferenceImpl implements Function1<String, String> {
    public static final DefaultFaceKitService$fileReader$1 INSTANCE = new DefaultFaceKitService$fileReader$1();

    public DefaultFaceKitService$fileReader$1() {
        super(1, PlatformFileIO_androidKt.class, "readFileAsUtf8String", "readFileAsUtf8String(Ljava/lang/String;)Ljava/lang/String;", 1);
    }

    @Override // kotlin.jvm.functions.Function1
    @NotNull
    public final String invoke(@NotNull String p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        return PlatformFileIO_androidKt.i(p0);
    }
}
