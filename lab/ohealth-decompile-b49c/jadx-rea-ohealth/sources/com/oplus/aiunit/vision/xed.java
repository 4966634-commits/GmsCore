package com.oplus.aiunit.vision;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.JvmOverloads;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"com/oplus/aiunit/vision/yed", "com/oplus/aiunit/vision/zed"}, d2 = {}, k = 4, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes12.dex */
public final class xed {
    @NotNull
    public static final ypi a(@NotNull File file) throws FileNotFoundException {
        return yed.b(file);
    }

    @JvmName(name = "blackhole")
    @NotNull
    public static final ypi b() {
        return zed.a();
    }

    @NotNull
    public static final x22 c(@NotNull ypi ypiVar) {
        return zed.b(ypiVar);
    }

    @NotNull
    public static final y22 d(@NotNull ztj ztjVar) {
        return zed.c(ztjVar);
    }

    public static final boolean e(@NotNull AssertionError assertionError) {
        return yed.c(assertionError);
    }

    @JvmOverloads
    @NotNull
    public static final ypi f(@NotNull File file) throws FileNotFoundException {
        return yed.d(file);
    }

    @JvmOverloads
    @NotNull
    public static final ypi g(@NotNull File file, boolean z) throws FileNotFoundException {
        return yed.e(file, z);
    }

    @NotNull
    public static final ypi h(@NotNull OutputStream outputStream) {
        return yed.f(outputStream);
    }

    @NotNull
    public static final ypi i(@NotNull Socket socket) throws IOException {
        return yed.g(socket);
    }

    @NotNull
    public static final ztj k(@NotNull File file) throws FileNotFoundException {
        return yed.i(file);
    }

    @NotNull
    public static final ztj l(@NotNull InputStream inputStream) {
        return yed.j(inputStream);
    }

    @NotNull
    public static final ztj m(@NotNull Socket socket) throws IOException {
        return yed.k(socket);
    }
}
