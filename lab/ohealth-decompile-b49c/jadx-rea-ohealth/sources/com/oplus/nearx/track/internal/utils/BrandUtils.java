package com.oplus.nearx.track.internal.utils;

import android.os.Build;
import android.text.TextUtils;
import com.oplus.aiunit.vision.iz3;
import com.oplus.aiunit.vision.nim;
import com.oplus.aiunit.vision.pf8;
import com.oplus.aiunit.vision.upn;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0007\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\tJ\u000f\u0010\u000b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000b\u0010\tR\u0014\u0010\u000f\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\u0010\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u000eR\u001b\u0010\u0012\u001a\u00020\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u000b\u0010\u0011\u001a\u0004\b\r\u0010\u0006¨\u0006\u0013"}, d2 = {"Lcom/oplus/nearx/track/internal/utils/BrandUtils;", "", "<init>", "()V", "", "c", "()I", "", "f", "()Z", "e", "d", "", "b", "Ljava/lang/String;", "buildBrand", "subBrand", "Lkotlin/Lazy;", "brand", "core-statistics_release"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes12.dex */
public final class BrandUtils {

    /* renamed from: b, reason: from kotlin metadata */
    public static final String buildBrand;

    /* renamed from: c, reason: from kotlin metadata */
    public static final String subBrand;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final Lazy brand;
    public static final /* synthetic */ KProperty[] a = {Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(BrandUtils.class), "brand", "getBrand()I"))};
    public static final BrandUtils e = new BrandUtils();

    static {
        String str = Build.BRAND;
        Intrinsics.checkExpressionValueIsNotNull(str, "Build.BRAND");
        buildBrand = str;
        subBrand = nim.b.c("ro.product.brand.sub", "");
        brand = LazyKt.lazy(new Function0<Integer>() { // from class: com.oplus.nearx.track.internal.utils.BrandUtils$brand$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Integer invoke() {
                return Integer.valueOf(invoke2());
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final int invoke2() {
                return BrandUtils.e.c();
            }
        });
    }

    public final int b() {
        Lazy lazy = brand;
        KProperty kProperty = a[0];
        return ((Number) lazy.getValue()).intValue();
    }

    public final int c() {
        if (f()) {
            return 2;
        }
        if (e()) {
            return 3;
        }
        return d() ? 1 : -1;
    }

    public final boolean d() {
        String str = buildBrand;
        return !TextUtils.isEmpty(str) && StringsKt.equals(str, iz3.p.a(), true);
    }

    public final boolean e() {
        Object objM4889constructorimpl;
        String str = buildBrand;
        if (str.length() > 0 && StringsKt.equals(str, iz3.p.b(), true)) {
            return true;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(Boolean.valueOf(pf8.m.c().getPackageManager().hasSystemFeature(iz3.p.d())));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
        if (thM4892exceptionOrNullimpl != null) {
            Logger.d(upn.b(), "BrandUtils", "isBrandOneplus error = [" + upn.c(thM4892exceptionOrNullimpl) + AbstractJsonLexerKt.END_LIST, null, null, 12, null);
        }
        Boolean bool = Boolean.FALSE;
        if (Result.m4895isFailureimpl(objM4889constructorimpl)) {
            objM4889constructorimpl = bool;
        }
        return ((Boolean) objM4889constructorimpl).booleanValue();
    }

    public final boolean f() {
        String str = subBrand;
        if (TextUtils.isEmpty(str) || !StringsKt.equals(str, iz3.p.c(), true)) {
            String str2 = buildBrand;
            if (TextUtils.isEmpty(str2) || !StringsKt.equals(str2, iz3.p.c(), true)) {
                return false;
            }
        }
        return true;
    }
}
