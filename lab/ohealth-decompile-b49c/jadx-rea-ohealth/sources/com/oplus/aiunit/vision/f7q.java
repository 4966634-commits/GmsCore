package com.oplus.aiunit.vision;

import android.content.res.Configuration;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* loaded from: classes12.dex */
public final class f7q {

    @NotNull
    public static final String a;

    static {
        StringBuilder sb = new StringBuilder();
        sb.append("ro.build.version.");
        byte[] bArr = {111, 112, 112, 111};
        byte[] bArr2 = {bArr[0], bArr[1], bArr[2], bArr[3]};
        Charset UTF_8 = StandardCharsets.UTF_8;
        Intrinsics.checkNotNullExpressionValue(UTF_8, "UTF_8");
        sb.append((Object) new String(bArr2, UTF_8));
        sb.append(DBTableConstants.UserBoundDeviceTable.ROM);
        a = sb.toString();
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:23:? A[RETURN, SYNTHETIC] */
    @JvmStatic
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final String a(@Nullable String str, @Nullable String str2) {
        Object objM4889constructorimpl;
        Object objInvoke;
        String str3 = null;
        try {
            Result.Companion companion = Result.INSTANCE;
            Class<?> cls = Class.forName("android.os.SystemProperties");
            objInvoke = cls.getMethod("get", (Class[]) Arrays.copyOf(new Class[]{String.class, String.class}, 2)).invoke(cls, Arrays.copyOf(new Object[]{str, str2}, 2));
        } catch (Throwable th) {
            th = th;
        }
        if (objInvoke == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
        }
        String str4 = (String) objInvoke;
        try {
            objM4889constructorimpl = Result.m4889constructorimpl(Unit.INSTANCE);
        } catch (Throwable th2) {
            th = th2;
            str3 = str4;
            Result.Companion companion2 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
            str4 = str3;
            if (Result.m4892exceptionOrNullimpl(objM4889constructorimpl) == null) {
            }
        }
        return Result.m4892exceptionOrNullimpl(objM4889constructorimpl) == null ? str2 : str4;
    }

    @JvmStatic
    public static final boolean b(@Nullable Configuration configuration) {
        return configuration != null && (configuration.uiMode & 48) == 32;
    }
}
