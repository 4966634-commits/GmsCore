package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\t\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\bJ\r\u0010\f\u001a\u00020\u0004¢\u0006\u0004\b\f\u0010\nJ\u0015\u0010\r\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\r\u0010\bJ\r\u0010\u000e\u001a\u00020\u0004¢\u0006\u0004\b\u000e\u0010\nJ\u0015\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u000f\u0010\bJ\r\u0010\u0010\u001a\u00020\u0004¢\u0006\u0004\b\u0010\u0010\nR\u0014\u0010\u0014\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R#\u0010\u0019\u001a\n \u0016*\u0004\u0018\u00010\u00150\u00158BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0010\u0010\u0017\u001a\u0004\b\u0012\u0010\u0018¨\u0006\u001a"}, d2 = {"Lcom/oplus/aiunit/vision/kc9;", "", "<init>", "()V", "", "isEmpty", "", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Z)V", "e", "()Z", "j", "f", CmcdData.STREAMING_FORMAT_HLS, "d", "g", "c", "", "b", "Ljava/lang/String;", "SP_NAME_HW", "Lcom/oplus/aiunit/vision/hnh;", "kotlin.jvm.PlatformType", "Lkotlin/Lazy;", "()Lcom/oplus/aiunit/vision/hnh;", "spInstance", "settings_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class kc9 {

    @NotNull
    public static final kc9 a = new kc9();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final String SP_NAME_HW = "unit_sp_" + nei.c(bm.a().getSsoid());

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final Lazy spInstance = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.jc9
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return kc9.k();
        }
    });
    public static final int d = 8;

    public static final hnh k() {
        return hnh.m(SP_NAME_HW);
    }

    public final hnh b() {
        return (hnh) spInstance.getValue();
    }

    public final boolean c() {
        return b().h("key_birthday", false);
    }

    public final boolean d() {
        return b().h("key_gender", false);
    }

    public final boolean e() {
        return b().h("key_height", false);
    }

    public final boolean f() {
        return b().h("key_weight", false);
    }

    public final void g(boolean isEmpty) {
        b().D("key_birthday", isEmpty);
    }

    public final void h(boolean isEmpty) {
        b().D("key_gender", isEmpty);
    }

    public final void i(boolean isEmpty) {
        b().D("key_height", isEmpty);
    }

    public final void j(boolean isEmpty) {
        b().D("key_weight", isEmpty);
    }
}
