package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.menstrual_period.datahandler.ButtonStateHelper;
import java.time.LocalDate;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0003J\r\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0003J\u0015\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\u000b\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u000b\u0010\nJ\r\u0010\f\u001a\u00020\u0004¢\u0006\u0004\b\f\u0010\u0003J\r\u0010\r\u001a\u00020\u0004¢\u0006\u0004\b\r\u0010\u0003J\u0015\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u001d\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u0012¢\u0006\u0004\b\u0015\u0010\u0016J\u001d\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u0012¢\u0006\u0004\b\u0017\u0010\u0016J\u001d\u0010\u001b\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001b\u0010\u001cJ\u0015\u0010\u001d\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u0007¢\u0006\u0004\b\u001d\u0010\nJ\r\u0010\u001e\u001a\u00020\u0004¢\u0006\u0004\b\u001e\u0010\u0003J\r\u0010\u001f\u001a\u00020\u0004¢\u0006\u0004\b\u001f\u0010\u0003J\r\u0010 \u001a\u00020\u0004¢\u0006\u0004\b \u0010\u0003J\u0015\u0010#\u001a\u00020\u00042\u0006\u0010\"\u001a\u00020!¢\u0006\u0004\b#\u0010$¨\u0006%"}, d2 = {"Lcom/oplus/aiunit/vision/dsn;", "", "<init>", "()V", "", CmcdData.STREAM_TYPE_LIVE, "k", "", "name", "e", "(Ljava/lang/String;)V", "c", "b", "d", "Ljava/time/LocalDate;", "date", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Ljava/time/LocalDate;)V", "", "needCorrectPeriod", "needCorrectCycle", "f", "(ZZ)V", "g", "curDateDesc", "Lcom/heytap/health/menstrual_period/datahandler/ButtonStateHelper$ButtonState;", "btnStatus", CmcdData.STREAMING_FORMAT_HLS, "(Ljava/lang/String;Lcom/heytap/health/menstrual_period/datahandler/ButtonStateHelper$ButtonState;)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "o", "n", CmcdData.OBJECT_TYPE_MANIFEST, "", "postion", "j", "(I)V", "menstrual_period_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class dsn {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class a {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ButtonStateHelper.ButtonState.values().length];
            try {
                iArr[ButtonStateHelper.ButtonState.HIGHLIGHT_START.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ButtonStateHelper.ButtonState.UNHIGHLIGHT_START.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ButtonStateHelper.ButtonState.HIGHLIGHT_END.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public final void a(@NotNull String curDateDesc) {
        Intrinsics.checkNotNullParameter(curDateDesc, "curDateDesc");
        pqc.d().a("moduleid", 3).a("position1", 2).a("contents", curDateDesc).b();
    }

    public final void b() {
        pqc.d().a("moduleid", 2).a("position1", 3).a("position2", -1).b();
    }

    public final void c(@NotNull String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        pqc.a().a("moduleid", 2).a("position1", 2).a("date", name).b();
    }

    public final void d() {
        pqc.a().a("moduleid", 2).a("position1", 3).a("position2", 1).b();
    }

    public final void e(@NotNull String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        pqc.a().a("moduleid", 2).a("position1", 1).a("date", name).b();
    }

    public final void f(boolean needCorrectPeriod, boolean needCorrectCycle) {
        pqc.a().a("moduleid", 4).a("position1", 1).a("position2", 1).a("warn", Integer.valueOf((needCorrectCycle && needCorrectPeriod) ? 1 : needCorrectPeriod ? 2 : 3)).b();
    }

    public final void g(boolean needCorrectPeriod, boolean needCorrectCycle) {
        pqc.a().a("moduleid", 4).a("position1", 1).a("position2", 2).a("warn", Integer.valueOf((needCorrectCycle && needCorrectPeriod) ? 1 : needCorrectPeriod ? 2 : 3)).b();
    }

    public final void h(@NotNull String curDateDesc, @NotNull ButtonStateHelper.ButtonState btnStatus) {
        int i;
        Intrinsics.checkNotNullParameter(curDateDesc, "curDateDesc");
        Intrinsics.checkNotNullParameter(btnStatus, "btnStatus");
        int i2 = a.$EnumSwitchMapping$0[btnStatus.ordinal()];
        if (i2 != 1) {
            i = 2;
            if (i2 != 2) {
                i = i2 != 3 ? 4 : 3;
            }
        } else {
            i = 1;
        }
        pqc.a().a("moduleid", 3).a("position1", 1).a("contents", curDateDesc).a("status_value", Integer.valueOf(i)).b();
    }

    public final void i(@NotNull LocalDate date) {
        Intrinsics.checkNotNullParameter(date, "date");
        pqc.a().a("moduleid", 2).a("position1", 4).a("date", date.toString()).b();
    }

    public final void j(int postion) {
        pqc.a().a("moduleid", 9).a("position1", Integer.valueOf(postion)).b();
    }

    public final void k() {
        pqc.a().a("moduleid", 1).a("position1", 2).b();
    }

    public final void l() {
        pqc.a().a("moduleid", 1).a("position1", 1).b();
    }

    public final void m() {
        pqc.a().a("moduleid", 3).a("position1", 4).b();
    }

    public final void n() {
        pqc.a().a("moduleid", 3).a("position1", 2).b();
    }

    public final void o() {
        pqc.a().a("moduleid", 3).a("position1", 2).b();
    }
}
