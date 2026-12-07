package com.heytap.facekit.api.logic;

import com.heytap.facekit.platform.PlatformFileIO_androidKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes8.dex */
public /* synthetic */ class DefaultFaceKitService$fileWriter$1 extends FunctionReferenceImpl implements Function2<String, String, Unit> {
    public static final DefaultFaceKitService$fileWriter$1 INSTANCE = new DefaultFaceKitService$fileWriter$1();

    public DefaultFaceKitService$fileWriter$1() {
        super(2, PlatformFileIO_androidKt.class, "writeUtf8TextToFile", "writeUtf8TextToFile(Ljava/lang/String;Ljava/lang/String;)V", 1);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(String str, String str2) {
        invoke2(str, str2);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(@NotNull String p0, @NotNull String p1) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        Intrinsics.checkNotNullParameter(p1, "p1");
        PlatformFileIO_androidKt.k(p0, p1);
    }
}
