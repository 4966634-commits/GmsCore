package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.model.UserInfo;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\u0007\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\t\u001a\u00020\u0005¢\u0006\u0004\b\t\u0010\u0003J\r\u0010\n\u001a\u00020\u0005¢\u0006\u0004\b\n\u0010\u0003J\r\u0010\u000b\u001a\u00020\u0005¢\u0006\u0004\b\u000b\u0010\u0003J\r\u0010\f\u001a\u00020\u0005¢\u0006\u0004\b\f\u0010\u0003J\r\u0010\r\u001a\u00020\u0005¢\u0006\u0004\b\r\u0010\u0003J\r\u0010\u000e\u001a\u00020\u0005¢\u0006\u0004\b\u000e\u0010\u0003J\u001d\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0015\u001a\u00020\u0005¢\u0006\u0004\b\u0015\u0010\u0003J\r\u0010\u0016\u001a\u00020\u0005¢\u0006\u0004\b\u0016\u0010\u0003J\r\u0010\u0017\u001a\u00020\u0005¢\u0006\u0004\b\u0017\u0010\u0003J\u001d\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0018\u0010\u0014J\r\u0010\u0019\u001a\u00020\u0005¢\u0006\u0004\b\u0019\u0010\u0003J\r\u0010\u001a\u001a\u00020\u0005¢\u0006\u0004\b\u001a\u0010\u0003J\r\u0010\u001b\u001a\u00020\u0005¢\u0006\u0004\b\u001b\u0010\u0003J\r\u0010\u001c\u001a\u00020\u0005¢\u0006\u0004\b\u001c\u0010\u0003J\u0015\u0010\u001e\u001a\u00020\u00052\u0006\u0010\u001d\u001a\u00020\u000f¢\u0006\u0004\b\u001e\u0010\u001fJ\r\u0010 \u001a\u00020\u0005¢\u0006\u0004\b \u0010\u0003J\r\u0010!\u001a\u00020\u0005¢\u0006\u0004\b!\u0010\u0003R\u0014\u0010$\u001a\u00020\u00118\u0002X\u0082D¢\u0006\u0006\n\u0004\b\"\u0010#R\u0014\u0010'\u001a\u00020%8\u0002X\u0082D¢\u0006\u0006\n\u0004\b&\u0010\r¨\u0006("}, d2 = {"Lcom/oplus/aiunit/vision/u03;", "", "<init>", "()V", "Lkotlin/Function0;", "", "block", CmcdData.STREAMING_FORMAT_SS, "(Lkotlin/jvm/functions/Function0;)V", ExifInterface.GPS_DIRECTION_TRUE, "L", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, "z", "Z", "N", "", "position", "", "text", "P", "(ILjava/lang/String;)V", "x", "v", "R", "t", "b0", "H", UserInfo.SEX_FEMALE, "X", "step", "B", "(I)V", "D", "J", "b", "Ljava/lang/String;", "page_state", "", "c", "trackEnable", "cardiovascular_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class u03 {

    @NotNull
    public static final u03 a = new u03();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final String page_state = "state";

    /* renamed from: c, reason: from kotlin metadata */
    public static final boolean trackEnable = false;

    public static final Unit A() {
        pqc.a().a("moduleid", 1).a("dialog", "cardiovascular").b();
        return Unit.INSTANCE;
    }

    public static final Unit C(int i) {
        pqc.a().a("moduleid", 1).a("position1", Integer.valueOf(i)).b();
        return Unit.INSTANCE;
    }

    public static final Unit E() {
        pqc.a().a("moduleid", 2).b();
        return Unit.INSTANCE;
    }

    public static final Unit G() {
        pqc.a().a("moduleid", 2).b();
        return Unit.INSTANCE;
    }

    public static final Unit I() {
        pqc.a().a("moduleid", 1).b();
        return Unit.INSTANCE;
    }

    public static final Unit K() {
        pqc.a().a("moduleid", 3).b();
        return Unit.INSTANCE;
    }

    public static final Unit M() {
        pqc.a().a("moduleid", 1).a(page_state, 0).b();
        return Unit.INSTANCE;
    }

    public static final Unit O() {
        pqc.a().a("moduleid", 1).a(page_state, 1).b();
        return Unit.INSTANCE;
    }

    public static final Unit Q(int i, String str) {
        pqc.a().a("moduleid", 2).a("position1", Integer.valueOf(i)).a("element", str).b();
        return Unit.INSTANCE;
    }

    public static final Unit S() {
        pqc.d().a("moduleid", -1).b();
        return Unit.INSTANCE;
    }

    public static final Unit U() {
        pqc.d().a("moduleid", -1).a(page_state, 0).b();
        return Unit.INSTANCE;
    }

    public static final Unit W() {
        pqc.d().a("moduleid", -1).a("dialog", "cardiovascular").b();
        return Unit.INSTANCE;
    }

    public static final Unit Y() {
        pqc.d().a("moduleid", -1).b();
        return Unit.INSTANCE;
    }

    public static final Unit a0() {
        pqc.d().a("moduleid", -1).a(page_state, 1).b();
        return Unit.INSTANCE;
    }

    public static final Unit c0() {
        pqc.d().a("moduleid", -1).b();
        return Unit.INSTANCE;
    }

    public static final Unit u(int i, String str) {
        pqc.a().a("moduleid", 1).a("position1", Integer.valueOf(i)).a("element", str).b();
        return Unit.INSTANCE;
    }

    public static final Unit w() {
        pqc.a().a("moduleid", 1).a("position1", 2).b();
        return Unit.INSTANCE;
    }

    public static final Unit y() {
        pqc.a().a("moduleid", 1).a("position1", 1).b();
        return Unit.INSTANCE;
    }

    public final void B(final int step) {
        s(new Function0() { // from class: com.oplus.aiunit.vision.k03
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return u03.C(step);
            }
        });
    }

    public final void D() {
        s(new Function0() { // from class: com.oplus.aiunit.vision.i03
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return u03.E();
            }
        });
    }

    public final void F() {
        s(new Function0() { // from class: com.oplus.aiunit.vision.t03
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return u03.G();
            }
        });
    }

    public final void H() {
        s(new Function0() { // from class: com.oplus.aiunit.vision.d03
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return u03.I();
            }
        });
    }

    public final void J() {
        s(new Function0() { // from class: com.oplus.aiunit.vision.h03
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return u03.K();
            }
        });
    }

    public final void L() {
        s(new Function0() { // from class: com.oplus.aiunit.vision.c03
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return u03.M();
            }
        });
    }

    public final void N() {
        s(new Function0() { // from class: com.oplus.aiunit.vision.o03
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return u03.O();
            }
        });
    }

    public final void P(final int position, @NotNull final String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        s(new Function0() { // from class: com.oplus.aiunit.vision.g03
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return u03.Q(position, text);
            }
        });
    }

    public final void R() {
        s(new Function0() { // from class: com.oplus.aiunit.vision.e03
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return u03.S();
            }
        });
    }

    public final void T() {
        s(new Function0() { // from class: com.oplus.aiunit.vision.q03
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return u03.U();
            }
        });
    }

    public final void V() {
        s(new Function0() { // from class: com.oplus.aiunit.vision.s03
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return u03.W();
            }
        });
    }

    public final void X() {
        s(new Function0() { // from class: com.oplus.aiunit.vision.f03
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return u03.Y();
            }
        });
    }

    public final void Z() {
        s(new Function0() { // from class: com.oplus.aiunit.vision.p03
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return u03.a0();
            }
        });
    }

    public final void b0() {
        s(new Function0() { // from class: com.oplus.aiunit.vision.l03
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return u03.c0();
            }
        });
    }

    public final void s(Function0<Unit> block) {
        if (trackEnable) {
            block.invoke();
        }
    }

    public final void t(final int position, @NotNull final String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        s(new Function0() { // from class: com.oplus.aiunit.vision.j03
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return u03.u(position, text);
            }
        });
    }

    public final void v() {
        s(new Function0() { // from class: com.oplus.aiunit.vision.m03
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return u03.w();
            }
        });
    }

    public final void x() {
        s(new Function0() { // from class: com.oplus.aiunit.vision.n03
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return u03.y();
            }
        });
    }

    public final void z() {
        s(new Function0() { // from class: com.oplus.aiunit.vision.r03
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return u03.A();
            }
        });
    }
}
